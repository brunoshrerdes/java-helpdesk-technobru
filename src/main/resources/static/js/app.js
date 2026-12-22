const botaoTema = document.getElementById("theme-toggle");

function aplicarTema(tema) {
    document.documentElement.dataset.theme = tema;

    botaoTema.textContent =
        tema === "dark" ? "Tema claro" : "Tema escuro";

    localStorage.setItem("tema", tema);
}

const temaSalvo = localStorage.getItem("tema");

aplicarTema(temaSalvo === "dark" ? "dark" : "light");

botaoTema.addEventListener("click", () => {

    const temaAtual = document.documentElement.dataset.theme;

    aplicarTema(temaAtual === "dark" ? "light" : "dark");
});

// Controle da listagem de chamados

let chamadosCarregados = [];

let chamadosProntos = false;

let ultimaCargaChamados = 0;

// Comunicação com a API REST

async function carregarChamados() {

    const consultaAtual = ++ultimaCargaChamados;

    const mensagem = document.getElementById("mensagem");

    const tabela = document.getElementById("lista-chamados");

    chamadosProntos = false;

    mensagem.textContent = "Carregando chamados...";

    tabela.replaceChildren();

    try {

        const resposta = await fetch("/chamados");

        if (!resposta.ok) {

            throw new Error("Erro ao consultar a API.");
        }

        const chamados = await resposta.json();

        if (consultaAtual !== ultimaCargaChamados) {
            return;
        }

        chamadosCarregados = chamados;

        chamadosProntos = true;

        atualizarDashboard(chamadosCarregados);

        aplicarFiltros();

    } catch (erro) {

        if (consultaAtual !== ultimaCargaChamados) {
            return;
        }

        chamadosCarregados = [];

        chamadosProntos = false;

        mensagem.textContent =
            "Não foi possível carregar os chamados.";

        for (const id of [
            "total",
            "abertos",
            "atendimento",
            "resolvidos",
            "encerrados"
        ]) {

            document.getElementById(id).textContent = "-";
        }

        console.error(erro);
    }
}


// Atualização dos indicadores

function atualizarDashboard(chamados) {

    document.getElementById("total").textContent =
        chamados.length;

    document.getElementById("abertos").textContent =
        chamados.filter(c => c.status === "ABERTO").length;

    document.getElementById("atendimento").textContent =
        chamados.filter(c =>
            c.status === "EM_ATENDIMENTO").length;

    document.getElementById("resolvidos").textContent =
        chamados.filter(c => c.status === "RESOLVIDO").length;

    document.getElementById("encerrados").textContent =
        chamados.filter(c => c.status === "ENCERRADO").length;
}


// Exibição dos chamados na tabela

function exibirChamados(chamados) {

    const tabela = document.getElementById("lista-chamados");

    tabela.replaceChildren();

    chamados.forEach(chamado => {

        const linha = document.createElement("tr");

        const valores = [
            chamado.id,
            chamado.titulo,
            chamado.solicitante,
            chamado.prioridade,
            chamado.status.replaceAll("_", " ")
        ];

        valores.forEach(valor => {

            const coluna = document.createElement("td");

            coluna.textContent = valor;

            linha.appendChild(coluna);
        });

        // Coluna de ações

        // Coluna de ações

        const colunaAcoes = document.createElement("td");

        const botaoDetalhes = document.createElement("button");

        botaoDetalhes.type = "button";

        botaoDetalhes.textContent = "Detalhes";

        botaoDetalhes.classList.add("botao-detalhes");

        botaoDetalhes.addEventListener("click", () => {

            abrirDetalhesChamado(chamado.id);
        });

        colunaAcoes.appendChild(botaoDetalhes);

        linha.appendChild(colunaAcoes);

        tabela.appendChild(linha);
    });
}

document.getElementById("atualizar")
    .addEventListener("click", carregarChamados);

carregarChamados();

// Cadastro de chamados

const modal = document.getElementById("modal-chamado");

const formulario = document.getElementById("form-chamado");

const mensagemFormulario =
    document.getElementById("mensagem-formulario");

const botaoSalvar =
    document.getElementById("salvar-chamado");

const botaoCancelar =
    document.getElementById("cancelar-chamado");


// Abrir formulário

document.getElementById("novo-chamado")
    .addEventListener("click", () => {

        formulario.reset();

        mensagemFormulario.textContent = "";

        modal.showModal();
    });


// Fechar formulário

botaoCancelar.addEventListener("click", () => {

    modal.close();
});

modal.addEventListener("cancel", evento => {
    if (botaoSalvar.disabled) {
        evento.preventDefault();
    }
});


// Enviar formulário para a API

formulario.addEventListener("submit", async evento => {

    evento.preventDefault();

    mensagemFormulario.textContent = "";

    const chamado = {

        titulo: document.getElementById("titulo")
            .value.trim(),

        solicitante: document.getElementById("solicitante")
            .value.trim(),

        prioridade: document.getElementById("prioridade")
            .value,

        descricao: document.getElementById("descricao")
            .value.trim()
    };

    botaoSalvar.disabled = true;
    botaoCancelar.disabled = true;

    botaoSalvar.textContent = "Cadastrando...";

    try {

        const resposta = await fetch("/chamados", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(chamado)
        });

        if (!resposta.ok) {

            const erro = await resposta.json()
                .catch(() => ({}));

            throw new Error(
                erro.detail || "Erro ao cadastrar chamado."
            );
        }

        formulario.reset();

        modal.close();

        await carregarChamados();

    } catch (erro) {

        mensagemFormulario.textContent = erro.message;

    } finally {

        botaoSalvar.disabled = false;
        botaoCancelar.disabled = false;

        botaoSalvar.textContent = "Cadastrar chamado";
    }

});

// Consulta detalhada de chamados

const modalDetalhes =
    document.getElementById("modal-detalhes");

const mensagemDetalhes =
    document.getElementById("mensagem-detalhes");

const conteudoDetalhes =
    document.getElementById("conteudo-detalhes");

const botaoFecharDetalhes =
    document.getElementById("fechar-detalhes");

let ultimaConsultaDetalhes = 0;

const botaoAcaoStatus =
    document.getElementById("acao-status");

let chamadoSelecionado = null;

let alterandoStatus = false;

const transicoesStatus = {

    ABERTO: {
        texto: "Iniciar atendimento",
        novoStatus: "EM_ATENDIMENTO"
    },

    EM_ATENDIMENTO: {
        texto: "Resolver chamado",
        novoStatus: "RESOLVIDO"
    },

    RESOLVIDO: {
        texto: "Encerrar chamado",
        encerrar: true
    }

};


// Fechar modal de detalhes

botaoFecharDetalhes.addEventListener("click", () => {

    modalDetalhes.close();
});


// Consultar chamado por ID

async function abrirDetalhesChamado(id) {

    const consultaAtual = ++ultimaConsultaDetalhes;

    chamadoSelecionado = null;

    botaoAcaoStatus.hidden = true;

    conteudoDetalhes.hidden = true;

    mensagemDetalhes.textContent =
        "Carregando detalhes do chamado...";

    if (!modalDetalhes.open) {
        modalDetalhes.showModal();
    }

    try {

        const resposta = await fetch(`/chamados/${id}`);

        if (!resposta.ok) {

            const erro = await resposta.json()
                .catch(() => ({}));

            throw new Error(
                erro.detail || "Erro ao consultar chamado."
            );
        }

        const chamado = await resposta.json();

        if (consultaAtual !== ultimaConsultaDetalhes ||
            !modalDetalhes.open) {

            return;
        }

        preencherDetalhesChamado(chamado);

        configurarAcaoStatus(chamado);

        mensagemDetalhes.textContent = "";

        conteudoDetalhes.hidden = false;

    } catch (erro) {

        if (consultaAtual !== ultimaConsultaDetalhes ||
            !modalDetalhes.open) {

            return;
        }

        mensagemDetalhes.textContent =
            erro instanceof TypeError
                ? "Não foi possível comunicar com a API."
                : erro.message;
    }
}


// Preencher informações do modal

function preencherDetalhesChamado(chamado) {

    const prioridades = {
        BAIXA: "Baixa",
        MEDIA: "Média",
        ALTA: "Alta"
    };

    const status = {
        ABERTO: "Aberto",
        EM_ATENDIMENTO: "Em atendimento",
        RESOLVIDO: "Resolvido",
        ENCERRADO: "Encerrado"
    };

    document.getElementById("detalhe-id").textContent =
        chamado.id;

    document.getElementById("detalhe-titulo").textContent =
        chamado.titulo;

    document.getElementById("detalhe-solicitante").textContent =
        chamado.solicitante;

    document.getElementById("detalhe-prioridade").textContent =
        prioridades[chamado.prioridade] ?? chamado.prioridade;

    document.getElementById("detalhe-status").textContent =
        status[chamado.status] ?? chamado.status;

    document.getElementById("detalhe-descricao").textContent =
        chamado.descricao;
}

// Configuração da ação de status

function configurarAcaoStatus(chamado) {

    chamadoSelecionado = chamado;

    const acao = transicoesStatus[chamado.status];

    botaoAcaoStatus.hidden = !acao;

    botaoAcaoStatus.disabled =
        alterandoStatus || !acao;

    botaoAcaoStatus.textContent =
        acao ? acao.texto : "";
}

// Alteração de status do chamado

async function alterarStatusChamado() {

    if (!chamadoSelecionado || alterandoStatus) {
        return;
    }

    const id = chamadoSelecionado.id;

    const acao =
        transicoesStatus[chamadoSelecionado.status];

    if (!acao) {
        return;
    }

    // Confirmar encerramento

    if (acao.encerrar) {

        const confirmado = window.confirm(
            "Deseja encerrar este chamado? " +
            "Após o encerramento, ele não poderá ser reaberto."
        );

        if (!confirmado) {
            return;
        }
    }

    alterandoStatus = true;

    botaoAcaoStatus.disabled = true;

    botaoFecharDetalhes.disabled = true;

    botaoAcaoStatus.textContent = "Atualizando...";

    mensagemDetalhes.textContent = "";

    try {

        let resposta;

        if (acao.encerrar) {

            resposta = await fetch(
                `/chamados/${id}/encerrar`,
                {
                    method: "PATCH"
                }
            );

        } else {

            resposta = await fetch(
                `/chamados/${id}/status`,
                {
                    method: "PATCH",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify({
                        status: acao.novoStatus
                    })
                }
            );
        }

        if (!resposta.ok) {

            const erro = await resposta.json()
                .catch(() => ({}));

            throw new Error(
                erro.detail ||
                "Não foi possível alterar o status."
            );
        }

        // Atualizar informações do sistema

        await abrirDetalhesChamado(id);

        await carregarChamados();

        if (chamadoSelecionado) {

            mensagemDetalhes.textContent =
                "Status atualizado com sucesso.";
        }

    } catch (erro) {

        const mensagem = erro instanceof TypeError
            ? "Não foi possível comunicar com a API."
            : erro.message;

        mensagemDetalhes.textContent =
            mensagem +
            " Feche e reabra o chamado para consultar o status atual.";

        chamadoSelecionado = null;

        botaoAcaoStatus.hidden = true;

    } finally {

        alterandoStatus = false;

        botaoFecharDetalhes.disabled = false;

        if (chamadoSelecionado) {

            configurarAcaoStatus(chamadoSelecionado);
        }
    }
}

// Evento do botão de alteração de status

botaoAcaoStatus.addEventListener(
    "click",
    alterarStatusChamado
);


// Impedir fechamento durante a atualização

modalDetalhes.addEventListener("cancel", evento => {

    if (alterandoStatus) {
        evento.preventDefault();
    }
});

// Normalização dos textos para pesquisa

function normalizarTexto(valor) {

    return String(valor ?? "")
        .normalize("NFD")
        .replace(/[\u0300-\u036f]/g, "")
        .toLowerCase()
        .trim();
}

// Filtrar chamados

function aplicarFiltros() {

    if (!chamadosProntos) {
        return;
    }

    const pesquisa = normalizarTexto(
        document.getElementById("pesquisa-chamados").value
    );

    const status =
        document.getElementById("filtro-status").value;

    const prioridade =
        document.getElementById("filtro-prioridade").value;

    const chamadosFiltrados = chamadosCarregados.filter(chamado => {

        const correspondePesquisa = [
            chamado.id,
            chamado.titulo,
            chamado.solicitante
        ].some(valor =>
            normalizarTexto(valor).includes(pesquisa)
        );

        const correspondeStatus =
            status === "" || chamado.status === status;

        const correspondePrioridade =
            prioridade === "" || chamado.prioridade === prioridade;

        return correspondePesquisa &&
               correspondeStatus &&
               correspondePrioridade;
    });

    exibirChamados(chamadosFiltrados);

    const mensagem = document.getElementById("mensagem");

    if (chamadosCarregados.length === 0) {

        mensagem.textContent =
            "Nenhum chamado cadastrado.";

    } else if (chamadosFiltrados.length === 0) {

        mensagem.textContent =
            "Nenhum chamado encontrado com os filtros selecionados.";

    } else {

        mensagem.textContent =
            `${chamadosFiltrados.length} de ` +
            `${chamadosCarregados.length} chamados exibidos.`;
    }
}

// Eventos da pesquisa e dos filtros

document.getElementById("pesquisa-chamados")
    .addEventListener("input", aplicarFiltros);

document.getElementById("filtro-status")
    .addEventListener("change", aplicarFiltros);

document.getElementById("filtro-prioridade")
    .addEventListener("change", aplicarFiltros);


// Limpar filtros

document.getElementById("limpar-filtros")
    .addEventListener("click", () => {

        document.getElementById("pesquisa-chamados").value = "";

        document.getElementById("filtro-status").value = "";

        document.getElementById("filtro-prioridade").value = "";

        aplicarFiltros();
    });
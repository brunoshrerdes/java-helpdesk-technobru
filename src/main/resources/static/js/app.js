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

let paginaAtual = 0;

let totalPaginas = 0;

let ultimaCargaChamados = 0;

let ultimaCargaResumo = 0;

let temporizadorPesquisa;

const botaoPaginaAnterior =
    document.getElementById("pagina-anterior");

const botaoPaginaProxima =
    document.getElementById("pagina-proxima");

const informacaoPagina =
    document.getElementById("informacao-pagina");

const tamanhoPagina =
    document.getElementById("tamanho-pagina");

// Comunicação com a API REST

async function carregarChamados() {

    await Promise.all([

        carregarPaginaChamados(),

        carregarResumo()

    ]);
}


// Atualização dos indicadores

function atualizarDashboard(resumo) {

    document.getElementById("total").textContent =
        resumo.total;

    document.getElementById("abertos").textContent =
        resumo.abertos;

    document.getElementById("atendimento").textContent =
        resumo.atendimento;

    document.getElementById("resolvidos").textContent =
        resumo.resolvidos;

    document.getElementById("encerrados").textContent =
        resumo.encerrados;
}

// Consultar indicadores do dashboard

async function carregarResumo() {

    const consultaAtual = ++ultimaCargaResumo;

    try {

        const resposta = await fetch("/chamados/resumo");

        if (!resposta.ok) {

            throw new Error(
                "Não foi possível consultar os indicadores."
            );
        }

        const resumo = await resposta.json();

        if (consultaAtual !== ultimaCargaResumo) {
            return;
        }

        atualizarDashboard(resumo);

    } catch (erro) {

        if (consultaAtual !== ultimaCargaResumo) {
            return;
        }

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

        paginaAtual = 0;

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

// Eventos da pesquisa e dos filtros

document.getElementById("pesquisa-chamados")
    .addEventListener("input", () => {

        clearTimeout(temporizadorPesquisa);

        paginaAtual = 0;
        ultimaCargaChamados++;

        botaoPaginaAnterior.disabled = true;
        botaoPaginaProxima.disabled = true;

        document.getElementById("lista-chamados")
            .replaceChildren();

        document.getElementById("mensagem").textContent =
            "Pesquisando chamados...";

        informacaoPagina.textContent = "Pesquisando...";

        temporizadorPesquisa = setTimeout(() => {
            carregarPaginaChamados();
        }, 300);
    });

document.getElementById("filtro-status")
    .addEventListener("change", () => {

        paginaAtual = 0;
        carregarPaginaChamados();
    });

document.getElementById("filtro-prioridade")
    .addEventListener("change", () => {

        paginaAtual = 0;
        carregarPaginaChamados();
    });


// Limpar filtros

document.getElementById("limpar-filtros")
    .addEventListener("click", () => {

        document.getElementById("pesquisa-chamados").value = "";

        document.getElementById("filtro-status").value = "";

        document.getElementById("filtro-prioridade").value = "";

        paginaAtual = 0;
        carregarPaginaChamados();
    });

// Consulta paginada de chamados

async function carregarPaginaChamados() {

    clearTimeout(temporizadorPesquisa);

    const consultaAtual = ++ultimaCargaChamados;

    const mensagem =
        document.getElementById("mensagem");

    const tabela =
        document.getElementById("lista-chamados");

    const pesquisa =
        document.getElementById("pesquisa-chamados")
            .value.trim();

    const status =
        document.getElementById("filtro-status").value;

    const prioridade =
        document.getElementById("filtro-prioridade").value;

    const parametros = new URLSearchParams({

        pagina: paginaAtual,

        tamanho: tamanhoPagina.value

    });

    if (pesquisa) {
        parametros.set("pesquisa", pesquisa);
    }

    if (status) {
        parametros.set("status", status);
    }

    if (prioridade) {
        parametros.set("prioridade", prioridade);
    }

    mensagem.textContent = "Carregando chamados...";

    tabela.replaceChildren();

    botaoPaginaAnterior.disabled = true;

    botaoPaginaProxima.disabled = true;

    informacaoPagina.textContent = "Carregando...";

    try {

        const resposta = await fetch(
            `/chamados/paginados?${parametros}`
        );

        if (!resposta.ok) {

            throw new Error(
                "Não foi possível carregar os chamados."
            );
        }

        const resultado = await resposta.json();

        if (consultaAtual !== ultimaCargaChamados) {
            return;
        }

        totalPaginas = resultado.totalPaginas;

        // Corrigir a página caso ela deixe de existir

        if (totalPaginas > 0 &&
            resultado.pagina >= totalPaginas) {

            paginaAtual = totalPaginas - 1;

            return carregarPaginaChamados();
        }

        paginaAtual = totalPaginas === 0
            ? 0
            : resultado.pagina;

        exibirChamados(resultado.itens);

        atualizarPaginacao();

        if (resultado.totalElementos === 0) {

            mensagem.textContent =
                "Nenhum chamado encontrado.";

        } else {

            const inicio =
                resultado.pagina * resultado.tamanho + 1;

            const fim =
                inicio + resultado.itens.length - 1;

            mensagem.textContent =
                `Exibindo ${inicio} a ${fim} de ` +
                `${resultado.totalElementos} chamados.`;
        }

    } catch (erro) {

        if (consultaAtual !== ultimaCargaChamados) {
            return;
        }

        mensagem.textContent =
            "Não foi possível carregar os chamados.";

        informacaoPagina.textContent =
            "Consulta indisponível";

        console.error(erro);
    }
}

function atualizarPaginacao() {

    informacaoPagina.textContent = totalPaginas === 0
        ? "Página 0 de 0"
        : `Página ${paginaAtual + 1} de ${totalPaginas}`;

    botaoPaginaAnterior.disabled =
        paginaAtual === 0;

    botaoPaginaProxima.disabled =
        totalPaginas === 0 ||
        paginaAtual >= totalPaginas - 1;
}

// Eventos de paginação

botaoPaginaAnterior.addEventListener("click", () => {

    if (paginaAtual > 0) {

        paginaAtual--;

        carregarPaginaChamados();
    }
});

botaoPaginaProxima.addEventListener("click", () => {

    if (paginaAtual < totalPaginas - 1) {

        paginaAtual++;

        carregarPaginaChamados();
    }
});

tamanhoPagina.addEventListener("change", () => {

    paginaAtual = 0;

    carregarPaginaChamados();
});

// Carregamento inicial

carregarChamados();
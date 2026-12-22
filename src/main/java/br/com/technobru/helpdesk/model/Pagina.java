package br.com.technobru.helpdesk.model;

import java.util.List;

public record Pagina<T>(
        List<T> itens,
        int pagina,
        int tamanho,
        long totalElementos,
        long totalPaginas) {

    public Pagina(
            List<T> itens,
            int pagina,
            int tamanho,
            long totalElementos) {

        this(
                List.copyOf(itens),
                pagina,
                tamanho,
                totalElementos,
                totalElementos / tamanho
                        + (totalElementos % tamanho == 0 ? 0 : 1));
    }
}
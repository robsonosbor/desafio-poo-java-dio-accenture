package br.com.dio.desafio.dominio;

/**
 * Classe abstrata que representa um conteúdo de aprendizado.
 * Define o contrato para cursos e mentorias com cálculo de XP.
 */
public abstract class Conteudo {

    protected static final double XP_PADRAO = 10;

    private String titulo;
    private String descricao;

    /**
     * Calcula o XP (experiência) ganho ao completar este conteúdo.
     * @return valor de XP a ser adicionado ao Dev
     */
    public abstract double calcularXp();

    public String getTitulo() {
        return titulo;
    }

    /**
     * Define o título do conteúdo.
     * @param titulo título não pode ser nulo ou vazio
     * @throws IllegalArgumentException se título for vazio
     */
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Define a descrição do conteúdo.
     * @param descricao descrição não pode ser nula
     * @throws IllegalArgumentException se descrição for nula
     */
    public void setDescricao(String descricao) {
        if (descricao == null) {
            throw new IllegalArgumentException("Descrição não pode ser nula");
        }
        this.descricao = descricao;
    }
}

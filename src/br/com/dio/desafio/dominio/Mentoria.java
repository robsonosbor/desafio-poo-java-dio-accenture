package br.com.dio.desafio.dominio;

import java.time.LocalDate;

/**
 * Representa uma mentoria com data de realização.
 * O XP é calculado como XP padrão + bônus de 20 pontos.
 */
public class Mentoria extends Conteudo{
    private LocalDate data;

    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d;
    }

    public Mentoria() {
    }

    public LocalDate getData() {
        return data;
    }

    /**
     * Define a data da mentoria.
     * @param data não pode ser nula
     * @throws IllegalArgumentException se data for nula
     */
    public void setData(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("Data não pode ser nula");
        }
        this.data = data;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", data=" + data +
                '}';
    }
}

package model;

public class Posicao {
    private int codigo;
    private String nomePosicao;
    private int idModalidade; 

    public Posicao(int codigo, String nomePosicao, int idModalidade) {
        this.codigo = codigo;
        this.nomePosicao = nomePosicao;
        this.idModalidade = idModalidade;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomePosicao() {
        return nomePosicao;
    }

    public int getIdModalidade() {
        return idModalidade;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNomePosicao(String nomePosicao) {
        this.nomePosicao = nomePosicao;
    }

    public void setIdModalidade(int idModalidade) {
        this.idModalidade = idModalidade;
    }

    @Override
    public String toString() { return nomePosicao; }
}

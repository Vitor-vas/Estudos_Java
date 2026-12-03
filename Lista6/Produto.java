public class Produto {
    private int codigo;
    private String nome;
    private String categoria;
    private int qntd;
    private double preco;

    public Produto(int codigo, String nome, String categoria, int qntd, double preco){
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.qntd = qntd;
        this.preco = preco;
    }

    public String toString(){
        return (
            "codigo "+ codigo+
            "nome " + nome+
            "categoria "+ categoria+
            "quantidade " + qntd+
            "preco "+ preco
        );
    }
}

public class EncomendaNormal {
    private int numeroPedido;
    private String dataPostagem;
    private float peso;

    public EncomendaNormal(int numeroPedido, String dataPostagem, float peso) { // construtor
        this.numeroPedido = numeroPedido;
        this.dataPostagem = dataPostagem;
        this.peso = peso;
    }

    public float calcularFrete(float precoKg) {
        return this.peso * precoKg;
    }





    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public String getDataPostagem() {
        return dataPostagem;
    }

    public void setDataPostagem(String dataPostagem) {
        this.dataPostagem = dataPostagem;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }
}
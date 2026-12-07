public class EncomendaExpressa extends EncomendaNormal {
    private int prazoEntrega;
    private String foneContato;

    public EncomendaExpressa(int numeroPedido, String dataPostagem, float peso, int prazoEntrega, String foneContato) {
        super(numeroPedido, dataPostagem, peso);
        this.prazoEntrega = prazoEntrega;
        this.foneContato = foneContato;
    }

    @Override
    public float calcularFrete(float precoKg) {
        float valorBase = super.calcularFrete(precoKg);
        if (this.prazoEntrega <= 2) {
            return valorBase * 1.25f;
        }
        return valorBase;
    }

    public int getPrazoEntrega() {
        return prazoEntrega;
    }

    public void setPrazoEntrega(int prazoEntrega) {
        this.prazoEntrega = prazoEntrega;
    }

    public String getFoneContato() {
        return foneContato;
    }

    public void setFoneContato(String foneContato) {
        this.foneContato = foneContato;
    }
}
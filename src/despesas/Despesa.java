package despesas;

public abstract class Despesa implements Pagavel {

    private static int contador = 0;

    protected int id;
    protected String descricao;
    protected double valor;
    protected String dataVencimento;
    protected String categoria;
    protected boolean paga = false;
    protected double valorPago = 0;
    protected String dataPagamento = "";

    
    public Despesa(String descricao, double valor, String dataVencimento, String categoria) {
        this.id = ++contador;
        this.descricao = descricao;
        this.valor = valor;
        this.dataVencimento = dataVencimento;
        this.categoria = categoria;
    }

    
    public Despesa(String descricao, double valor) {
        this(descricao, valor, "sem data", "geral");
    }

    
    @Override
    public void registrarPagamento(double valor, String data) {
        this.paga = true;
        this.valorPago = valor;
        this.dataPagamento = data;
    }

    @Override
    public boolean isPaga() {
        return paga;
    }

    public int getId() { return id; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        return id + ";" + descricao + ";" + valor + ";" + dataVencimento + ";" + categoria + ";" + paga;
    }
}

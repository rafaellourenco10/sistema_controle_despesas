package despesas;

public class Transporte extends Despesa {

    public Transporte(String descricao, double valor, String dataVencimento) {
        super(descricao, valor, dataVencimento, "Transporte");
    }

    @Override
    public void registrarPagamento(double valor, String data) {
        System.out.println("Registrando pagamento de transporte...");
        super.registrarPagamento(valor, data);
    }
}

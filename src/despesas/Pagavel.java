package despesas;

public interface Pagavel {
    void registrarPagamento(double valor, String data);
    boolean isPaga();
}

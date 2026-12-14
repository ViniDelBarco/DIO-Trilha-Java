import java.math.BigDecimal;

public class ContaTerminal {

    private int numeroConta;
    private String agenciaConta;
    private Usuario usuario;
    private BigDecimal saldo =  BigDecimal.ZERO;

    public ContaTerminal(int numeroConta, String agenciaConta, Usuario usuario) {
        if (numeroConta <= 0 || agenciaConta == null || agenciaConta.isBlank() || usuario == null) {
            throw new IllegalArgumentException("É obrigatório preencher todas as informações da conta.");
        }
        this.numeroConta = numeroConta;
        this.agenciaConta = agenciaConta;
        this.usuario = usuario;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public String getAgenciaConta() {
        return agenciaConta;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void depositar(BigDecimal valor){
        if (valor == null) {
            throw new IllegalArgumentException("É obrigatório preencher o valor");
        }

        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor inválido.");
        }

        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor){
        if (valor == null) {
            throw new IllegalArgumentException("É obrigatório preencher o valor");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor inválido.");
        }
        if (valor.compareTo(this.saldo) > 0){
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        this.saldo = this.saldo.subtract(valor);
    }

    public void transferir (BigDecimal valor, ContaTerminal contaDestino){

        if (contaDestino == null) {
            throw new IllegalArgumentException("A conta de destino é obrigatória.");
        }
        if (valor == null) {
            throw new IllegalArgumentException("É obrigatório preencher o valor.");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor inválido.");
        }
        if (contaDestino.numeroConta == this.numeroConta){
            throw new IllegalArgumentException("A conta de origem não pode ser a mesma de destino.");
        }
        if (valor.compareTo(this.saldo) > 0){
            throw new IllegalArgumentException("Saldo insuficiente. Transferência não realizada.");
        }

        this.sacar(valor);
        contaDestino.depositar(valor);
    }

}

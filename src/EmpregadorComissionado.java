public class EmpregadorComissionado extends Empregado {
    double totalDeVendas;
    double comissao;

    public EmpregadorComissionado(long matricula, String nome, double totalDeVendas, double comissao) {
        super(matricula, nome);
        this.totalDeVendas = totalDeVendas;
        this.comissao = comissao;
    }

    public double calcularSalario() {
        return totalDeVendas * comissao / 100;
    }

    @Override
    public String toString() {
        return "EmpregadorComissionado{" +
                "comissao=" + comissao +
                ", totalDeVendas=" + totalDeVendas +
                ", matricula=" + matricula +
                ", nome='" + nome + '\'' +
                '}';
    }
}

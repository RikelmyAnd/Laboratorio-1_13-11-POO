public class RegistroVendas {
    private int diaDoMES;
    private double valorVenda;

    public RegistroVendas(int diaDoMES, double valorVenda) {
        this.diaDoMES = diaDoMES;
        this.valorVenda = valorVenda;
    }

    public RegistroVendas() {
    }

    public int getDiaDoMES() {
        return diaDoMES;
    }

    public void setDiaDoMES(int diaDoMES) {
        this.diaDoMES = diaDoMES;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }
}

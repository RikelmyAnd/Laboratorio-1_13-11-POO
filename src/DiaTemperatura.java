public class DiaTemperatura {
    private String diaSemana;
    private double temperatura;

    public DiaTemperatura(String diaSemana, double temperatura) {
        this.diaSemana = diaSemana;
        this.temperatura = temperatura;
    }

    public DiaTemperatura() {
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
}

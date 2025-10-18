public class Secretaria extends Funcionario {
    private String turno;

    public Secretaria(String nome, int idade, int experiencia, int matricula, String turno) {
        super(nome, idade, experiencia, matricula);
        this.turno = turno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public double calcularSalario() {
        double salarioBase = super.calcularSalario();
        return salarioBase + 600.0;
    }

}

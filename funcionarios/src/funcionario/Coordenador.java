public class Coordenador extends Funcionario {
    private String departamento;

    public Coordenador(String nome, int idade, int experiencia, int matricula, String departamento) {
        super(nome, idade, experiencia, matricula);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public double calcularSalario() {
        double salarioBase = super.calcularSalario();
        return salarioBase + 800.0; 
    }

}

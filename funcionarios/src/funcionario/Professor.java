public class Professor extends Funcionario {
    private String disciplina;

    public Professor(String nome, int idade, int experiencia, int matricula, String disciplina) {
        super(nome, idade, experiencia, matricula);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public double calcularSalario() {
        double salarioBase = super.calcularSalario();
        return salarioBase + 1000.0; 
    }

}

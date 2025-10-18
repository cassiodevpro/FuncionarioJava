public class Diretor extends Funcionario {
    private String areaDeAtuacao;

    public Diretor(String nome, int idade, int experiencia, int matricula, String areaDeAtuacao) {
        super(nome, idade, experiencia, matricula);
        this.areaDeAtuacao = areaDeAtuacao;
    }

    public String getAreaDeAtuacao() {
        return areaDeAtuacao;
    }

    public void setAreaDeAtuacao(String areaDeAtuacao) {
        this.areaDeAtuacao = areaDeAtuacao;
    }

    @Override
    public double calcularSalario() {
        double salarioBase = super.calcularSalario();
        return salarioBase + 1500.0; 
    }

}

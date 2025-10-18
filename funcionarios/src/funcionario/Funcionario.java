public class Funcionario {
    private String nome;
    private int idade;
    private int experiencia;
    private int matricula;

public Funcionario(String nome, int idade, int experiencia, int matricula) {
        this.nome = nome;
        this.idade = idade;
        this.experiencia = experiencia;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void baterPonto() {
        System.out.println("Ponto batido para o funcionário: " + nome);
    }
    public double calcularSalario() {
        return 2000.0 + (experiencia * 150);
    }

    public int bonificacaoIdade() {
        if (idade > 50) {
            return 500;
        } else if (idade >= 30) {
            return 300;
        } else {
            return 50;
        }
    }

 public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Experiência: " + experiencia + " anos");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário: R$ " + calcularSalario());
        System.out.println("Bonificação por idade: R$ " + bonificacaoIdade());
        System.out.println("---------------------------");
    }

}

public class App {
    public static void main(String[] args) throws Exception {
        Secretaria secretaria = new Secretaria("Ana", 28, 3, 1001, "Manhã");
        secretaria.exibirInformacoes();
        Professor professor = new Professor("Bruno", 35, 10, 1002, "Matemática");
        professor.exibirInformacoes();
        Coordenador coordenador = new Coordenador("Carla", 40, 15, 1003, "Ciências");
        coordenador.exibirInformacoes();
        Diretor diretor = new Diretor("Daniel", 50, 25, 1004, "Administração");
        diretor.exibirInformacoes();
    }
}

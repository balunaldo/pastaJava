public class Funcionario {
    String cpf;
    String nome;
    String cargo;
    double salario;
    int diasTrabalhados;
    
    public void imprimeInfo() {
        System.out.println(this.nome + "(" + this.cpf + ") - Dias: " + this.diasTrabalhados + " - Salario: " + this.salario);
    }
}

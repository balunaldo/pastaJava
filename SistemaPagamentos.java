import java.util.Scanner;

public class SistemaPagamentos {
    private static final double VALOR_DIARIA = 100.0; // Valor fixo da diária
    
    public static void main(String args[]) {
        
        final int QTDFUNCIONARIOS = 2;
        Scanner entrada = new Scanner(System.in);
        
        Funcionario listaFuncionarios[] = new Funcionario[QTDFUNCIONARIOS];
    
        // leitura das informações dos funcionários
        for(int i = 0; i < QTDFUNCIONARIOS; i++) {
            // instanciação do objeto da classe funcionario para cada elemento do vetor
            listaFuncionarios[i] = new Funcionario();
            System.out.println("\nFuncionario " + (i+1) );
            System.out.println("CPF: ");
            listaFuncionarios[i].cpf = entrada.nextLine();
            System.out.println("Nome: ");
            listaFuncionarios[i].nome = entrada.nextLine();
            System.out.println("Dias trabalhados:");
            listaFuncionarios[i].diasTrabalhados = entrada.nextInt();
            
            // Calcular o salário do funcionário
            listaFuncionarios[i].salario = calculaSalario(listaFuncionarios[i].diasTrabalhados, VALOR_DIARIA);
            
            entrada.nextLine(); // esvazia o buffer do teclado
        }

        entrada.close();
        
        gerarFolhaPagamento(listaFuncionarios);        
        System.out.println("\n\nTotal da folha de pagamentos: " + calcularTotalFolha(listaFuncionarios));
    }
    
    public static void gerarFolhaPagamento(Funcionario[] listaFunc) {
        System.out.println("\nFolha:");
        if (listaFunc == null) return;
        for (Funcionario f : listaFunc) {
            if (f != null) {
                f.imprimeInfo();
            }
        }
    }

    public static double calculaSalario(int qtdDiasTrabalhados, double valorDiaria){
        return qtdDiasTrabalhados * valorDiaria;
    }    
    
    public static double calcularTotalFolha(Funcionario[] listaFunc) {
        // CALCULAR E RETORNAR O TOTAL DA FOLHA DE PAGAMENTO
        double total = 0.0;
        if(listaFunc == null) return total;
        for(Funcionario f : listaFunc){
            if(f != null){
                total += f.salario;
            }
        }
        return total;
    }

}

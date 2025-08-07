import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*# Lista 4 - Estruturas de Repetição (05/08)

## While

### Fundamentais
**1 - Repetir Mensagem**
Pergunte uma senha para o usuário, enquanto ele não acertar a senha `123` pergunte novamente.
*/
/*  Resposta:

        Scanner sc = new Scanner(System.in);

        String senha = "";

        while (!senha.equals("123")){
            System.out.println("Digite a senha:");
            senha = sc.nextLine();
        }
*/
/*
## Do-While

### Fundamentais
**1 - Repetição de Processo**
Escreva um programa que imprime a mensagem "Executando o processo..." e, em seguida,
pergunta ao usuário se ele deseja executar o processo novamente.
Se o usuário digitar 's' (ou 'S'), o processo se repete. Caso contrário,
o programa é encerrado. O do-while é ideal aqui, pois o processo sempre executa pelo menos uma vez.
*/
//Resposta

        Scanner sc = new Scanner(System.in);
        String opcao  = "";
        do{
            System.out.println("Executando o processo...");
            System.out.println("Executar novamente?");
            opcao = sc.nextLine();
        }while(opcao.equals("s") || opcao.equals("S"));

/*
**2 - Somador de Números**
Faça um programa que peça ao usuário para inserir números inteiros.
O programa deve somar todos os números inseridos. O laço deve parar quando o usuário
inserir o número 0. No final, mostre a soma total dos números inseridos.
 */
//Resposta:

    }
}
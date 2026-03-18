import java.util.Scanner;

public class projeto2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double n1, n2 ,res;
        String operacao;

        System.out.println("Digite o número 1: ");
        n1 = input.nextDouble();
        System.out.println("Digite o número 2: ");
        n2 = input.nextDouble();

        System.out.println("agora digite a operação(): ");
        System.out.println("'+' soma");
        System.out.println("'-' subtracão");
        System.out.println("'*' multiplicação");
        System.out.println("'/' divisão");
        System.out.println("----------------------------");
        System.out.print(">> ");
        operacao = input.next();

        switch (operacao) {
            case "+":
                res = n1 + n2;
                System.out.println("O resultado é: " + res);
                break;
            case "-":
                res = n1 - n2;
                System.out.println("O resultado é: " + res);
                break;
            case "*":
                res = n1* n2;
                System.out.println("O resultado é: " + res);
                break;
            case "/":
                res = n1 / n2;
                System.out.println("O resultado é: " + res);
                break;
        
            default:
                System.out.println("Recompile o programa e insira um operador válido!");
                break;
        }


        input.close();
    }
}
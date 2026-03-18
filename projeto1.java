import java.util.Scanner;

public class projeto1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double altura, peso, imc;

        System.out.println("Bem vindo ao 'calculador' imc");
        System.out.println("--------------------------------------");

        System.out.println("Digite o seu peso: ");
        peso = input.nextDouble();
        System.out.println("Digite a sua altura: ");
        altura = input.nextDouble();

        imc = peso / (altura * altura);

        if (imc < 18.5) {
            System.out.println("O seu peso está meio abaixo, come mininu.");
        } else if (imc < 25.0) {
            System.out.println("Teu peso tá normal");
        } else if (imc < 30) {
            System.out.println("Acima do peso (obesidade I)");
        } else if (imc < 35) {
            System.out.println("Acima do peso(gordo, obesidade II)");
        } else {
            System.out.println(
                "Misericórdia... Obesidade III( fecha a boa meu fih(a) )"
            );
        }
        input.close();
    }
}

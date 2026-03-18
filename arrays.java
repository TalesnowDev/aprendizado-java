import java.util.ArrayList;
import java.util.Arrays;

public class arrays {
    public static void main(String args[]){
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Roberto");
        nomes.add("Geraldo");
        nomes.add("Julia");
        nomes.add("Jeremias");

        /*metodos*/
        // toString() retorna um novo array como se fosse uma string

        String[] frase = {"O", "l", "à"};
        String letras = Arrays.toString(frase);
        System.out.println(letras);

        // sort() ordena
        int[] numeros = {23, 1, 413, 64, 23 , 734};
        Arrays.sort(numeros); 
        System.out.println(numeros);

        // Arrays.copyOf(array, novoTamanho) - Esse método recebe uma array 
        // e um novo tamanho e como retorno tem a mesma array com o 
        // tamanho novo passado.

        int[] idadeAlunos2 = Arrays.copyOf(numeros, 10);
        //IdadeAlunos2 vai ter os mesmos valores mas invés de 5 irá ter 10 de tamanho.
    

    }
}

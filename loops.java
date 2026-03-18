public class loops {
    public static void main(String args[]){

        //----------do while-----------
        /*
        int contador = 0;
        do {
            System.out.println("O Contador está em: " + contador);
            contador++;
        } while (contador <= 15);*/

        //---------While-----------
        /*
        int contador = 0;
        while (contador <= 15){
            System.out.println("O contador está em: " + contador);
            contador++;
        }*/

        //------------------for-----------------
        /*for(int contador = 0; contador < 10; contador++) { //declara a variável inicializando-a, coloca a condição de parada, e o passo.

            System.out.println(contador); //mostra a variável contador até o fim da condição de parada.
        }*/

        //------------foreach----------
        String nomes[] = {"Roberta", "Geraldo", "Alessandra", "Lorenzo", "Kyle"};
        for (String nome : nomes) {
            System.out.println(nome);
        }

    }
}
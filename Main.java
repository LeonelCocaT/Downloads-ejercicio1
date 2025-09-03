public class Main {
    public static void main(String[] args) {
       
        CalculadoraEstadisticas calculadora = new CalculadoraEstadisticas();

     
        double[] numeros = {10, 20, 30, 40, 50};

        
        System.out.println(" números: {10, 20, 30, 40, 50}");
        calculadora.imprimirEstadisticas(numeros);

        System.out.println("\n-VALORES");
        double[] otrosNumeros = {2, 4, 4, 4, 5, 5, 7, 9};
        System.out.println(" números: {2, 4, 4, 4, 5, 5, 7, 9}");
        calculadora.imprimirEstadisticas(otrosNumeros);
    }


}

public class CalculadoraEstadisticas {

  
    public double calcularMedia(double[] numeros) {
        if (numeros == null || numeros.length == 0) {
            return 0; 
        }
        double suma = 0;
        for (double num : numeros) {
            suma += num;
        }
        return suma / numeros.length;
    }

  
    public double calcularVarianza(double[] numeros, double media) {
        if (numeros == null || numeros.length == 0) {
            return 0;
        }
        double sumaDiferenciasCuadradas = 0;
        for (double num : numeros) {
            sumaDiferenciasCuadradas += Math.pow(num - media, 2);
        }
        return sumaDiferenciasCuadradas / numeros.length;
    }

    
    public double calcularDesviacionEstandar(double varianza) {
        return Math.sqrt(varianza);
    }

   
    public void imprimirEstadisticas(double[] numeros) {
        double media = calcularMedia(numeros);
        double varianza = calcularVarianza(numeros, media);
        double desviacion = calcularDesviacionEstandar(varianza);

        System.out.println("Media: " + media);
        System.out.println("Varianza: " + varianza);
        System.out.println("Desviación: " + desviacion);
    }
}
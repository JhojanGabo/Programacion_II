package prog2;
import java.util.Scanner;
public class EstadisticaEstructurada {
		// TODO Auto-generated method stub
		    public static double promedio(double[] datos) {
		        double suma = 0;
		        for (double x : datos) {
		            suma += x;
		        }
		        return suma / datos.length;
		    }
		    public static double desviacion(double[] datos) {
		        double prom = promedio(datos);
		        double suma = 0;
		        for (double x : datos) {
		            suma += Math.pow(x - prom, 2);
		        }
		        return Math.sqrt(suma / (datos.length - 1));
		    }
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        double[] numeros = new double[10];

		        System.out.println("Ingrese 10 números: ");
		        for (int i = 0; i < 10; i++) {
		            numeros[i] = sc.nextDouble();
		        }

		        System.out.println("El promedio es " + promedio(numeros));
		        System.out.println("La desviación estándar es " + desviacion(numeros));
		    }
		}

package prog2;
import java.util.Scanner;
public class Estadistica {
		// TODO Auto-generated method stub
		    private double[] datos;
		    public Estadistica(double[] datos) {
		        this.datos = datos;
		    }
		    public double promedio() {
		        double suma = 0;
		        for (double x : datos) suma += x;
		        return suma / datos.length;
		    }
		    public double desviacion() {
		        double prom = promedio();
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
		        Estadistica est = new Estadistica(numeros);
		        System.out.printf("El promedio es %.5f%n", est.promedio());
		        System.out.printf("La desviación estándar es %.5f%n", est.desviacion());
		    }
		}


package ejercicios_prog2;
import java.util.*;
public class appfiguras {
	    public static void main(String[] args) {
	        Random rnd = new Random();
	        Figura[] arr = new Figura[5];

	        for (int i = 0; i < arr.length; i++) {
	            int tipo = rnd.nextInt(2) + 1; 
	            double valor = 1 + rnd.nextDouble() * 9; 
	            String color = randomColor(rnd);
	            if (tipo == 1) {
	                arr[i] = new cuadrado(valor, color);
	            } else {
	                arr[i] = new Circulo(valor, color);
	            }
	        }

	        for (int i = 0; i < arr.length; i++) {
	            Figura f = arr[i];
	            System.out.println("Objeto " + (i+1) + ": " + f);
	            System.out.printf("Área = %.4f\n", f.getArea());
	            System.out.printf("Perímetro = %.4f\n", f.getPerimetro());
	            if (f instanceof Coloreado) {
	                System.out.println("comoColorear(): " + ((Coloreado)f).comoColorear());
	            }
	            System.out.println("-------------------------");
	        }
	    }

	    public static String randomColor(Random rnd) {
	        String[] colores = {"rojo","azul","verde","amarillo","naranja","morado"};
	        return colores[rnd.nextInt(colores.length)];
	    }
	}


 

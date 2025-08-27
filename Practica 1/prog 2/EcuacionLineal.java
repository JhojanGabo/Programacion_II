package prog2;
import java.util.Scanner;
public class EcuacionLineal {
    private double a, b, c, d, e, f;
    public EcuacionLineal(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
    private double determinante() {
        return a * d - b * c;
    }
    public boolean tieneSolucion() {
        return Math.abs(determinante()) > 1e-12;
    }
    public double obtenerX() {
        return (e * d - b * f) / determinante();
    }
    public double obtenerY() {
        return (a * f - e * c) / determinante();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Resolver el sistema de ecuaciones:");
        System.out.println("a*x + b*y = e");
        System.out.println("c*x + d*y = f");
        System.out.print("Ingrese los valores de a, b, c, d, e, f separados por espacios: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = sc.nextDouble();
        double f = sc.nextDouble();
       
        EcuacionLineal sistema = new EcuacionLineal(a, b, c, d, e, f);

        if (sistema.tieneSolucion()) {
            System.out.printf("Solución encontrada: x = %.6f, y = %.6f%n", 
                              sistema.obtenerX(), sistema.obtenerY());
        } else {
            System.out.println("El sistema no tiene solución única.");
        }
    }
}


package prac3;
	import java.util.Scanner;

	public class JuegoAdivinaNumero extends juego {
	    public int numeroAAdivinar;
	    public Scanner sc = new Scanner(System.in);

	    public JuegoAdivinaNumero(int numeroDeVidas) {
	        super(numeroDeVidas);
	    }

	    public boolean validaNumero(int n) {
	        return (n >= 0 && n <= 10);
	    }

	    public void juega() {
	        reiniciaPartida();
	        numeroAAdivinar = (int)(Math.random() * 11); // número entre 0 y 10
	        System.out.println("\n--- Juego: Adivina el número (0-10) ---");

	        while (true) {
	            System.out.print("Adivina un número: ");
	            int n = sc.nextInt();

	            if (!validaNumero(n)) {
	                System.out.println("Número fuera de rango (0-10). Intenta otra vez.");
	                continue;
	            }

	            if (n == numeroAAdivinar) {
	                System.out.println("¡Acertaste!!");
	                actualizaRecord();
	                return;
	            } else {
	                if (quitaVida()) {
	                    System.out.println("No acertaste.");
	                    if (n < numeroAAdivinar) {
	                        System.out.println("El número a adivinar es mayor.");
	                    } else {
	                        System.out.println("El número a adivinar es menor.");
	                    }
	                    System.out.println("Te quedan " + vidas + " vidas. Intenta de nuevo.");
	                } else {
	                    System.out.println("Se te acabaron las vidas. Fin del juego.");
	                    System.out.println("El número era: " + numeroAAdivinar);
	                    return;
	                }
	            }
	        }
	    }
	}



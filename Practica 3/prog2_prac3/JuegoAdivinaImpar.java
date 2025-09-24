package prac3;
	public class JuegoAdivinaImpar extends JuegoAdivinaNumero {

	    public JuegoAdivinaImpar(int numeroDeVidas) {
	        super(numeroDeVidas);
	    }

	    @Override
	    public boolean validaNumero(int n) {
	        if (!super.validaNumero(n)) {
	            return false;
	        }
	        if (n % 2 == 0) {
	            System.out.println("Error: debe ingresar un número IMPAR.");
	            return false;
	        }
	        return true;
	    }
	}




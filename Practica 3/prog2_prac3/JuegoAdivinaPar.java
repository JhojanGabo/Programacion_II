package prac3;
	public class JuegoAdivinaPar extends JuegoAdivinaNumero {

	    public JuegoAdivinaPar(int numeroDeVidas) {
	        super(numeroDeVidas);
	    }

	    @Override
	    public boolean validaNumero(int n) {
	        if (!super.validaNumero(n)) {
	            return false;
	        }
	        if (n % 2 != 0) {
	            System.out.println("Error: debe ingresar un número PAR.");
	            return false;
	        }
	        return true;
	    }
	}



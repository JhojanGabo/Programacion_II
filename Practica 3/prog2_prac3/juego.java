package prac3;

	public class juego {
	    public int numeroDeVidas;
	    public int vidas;
	    public int record;

	    public juego(int numeroDeVidas) {
	        this.numeroDeVidas = numeroDeVidas;
	        this.vidas = numeroDeVidas;
	        this.record = 0;
	    }

	    public void reiniciaPartida() {
	        vidas = numeroDeVidas;
	    }

	    public void actualizaRecord() {
	        if (vidas > record) {
	            record = vidas;
	            System.out.println("(Nuevo record: " + record + " vidas restantes)");
	        }
	    }

	    public boolean quitaVida() {
	        vidas--;
	        return vidas > 0;
	    }
	}



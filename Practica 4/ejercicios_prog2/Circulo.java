package ejercicios_prog2;

	public class Circulo extends Figura {
	    private double radio;

	    public Circulo(double radio, String color) {
	        super(color);
	        this.radio = radio;
	    }

	    @Override
	    public double getArea() {
	        return Math.PI * radio * radio;
	    }

	    @Override
	    public double getPerimetro() {
	        return 2 * Math.PI * radio;
	    }

	    @Override
	    public String toString() {
	        return "Circulo[" + super.toString() + ", radio=" + radio + "]";
	    }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

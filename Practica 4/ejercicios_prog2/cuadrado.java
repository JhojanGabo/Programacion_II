package ejercicios_prog2;


	public class cuadrado extends Figura implements Coloreado {
	    private double lado;

	    public cuadrado(double lado, String color) {
	        super(color);
	        this.lado = lado;
	    }

	    @Override
	    public double getArea() {
	        return lado * lado;
	    }

	    @Override
	    public double getPerimetro() {
	        return 4 * lado;
	    }

	    @Override
	    public String comoColorear() {
	        return "Colorear los cuatro lados";
	    }

	    @Override
	    public String toString() {
	        return "Cuadrado[" + super.toString() + ", lado=" + lado + "]";
	    }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

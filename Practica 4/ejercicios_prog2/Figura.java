package ejercicios_prog2;
	public abstract class Figura {
	    private String color;

	    protected Figura() {
	        this.color = "blanco";
	    }
	    protected Figura(String color) {
	        this.color = color;
	    }
	    public String getColor() {
	        return color;
	    }
	    public void setColor(String color) {
	        this.color = color;
	    }
	    @Override
	    public String toString() {
	        return "color: " + color;
	    }
	    public abstract double getArea();
	    public abstract double getPerimetro();
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

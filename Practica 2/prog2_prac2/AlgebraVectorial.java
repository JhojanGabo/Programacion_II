package prog2_prac2;

public class AlgebraVectorial {
	
	    private double x, y, z;
	    public AlgebraVectorial() {
	        this(0, 0, 0);
	    }

	    public AlgebraVectorial(double x, double y, double z) {
	        this.x = x; this.y = y; this.z = z;
	    }
	    public double norma() {
	        return Math.sqrt(x*x + y*y + z*z);
	    }
	    public double dot(AlgebraVectorial v) {
	        return x*v.x + y*v.y + z*v.z;
	    }
	    public boolean esPerpendicular(AlgebraVectorial v) {
	        return this.dot(v) == 0;
	    }
	    public boolean esPerpendicular(AlgebraVectorial a, AlgebraVectorial b) {
	        return (a.dot(b) == 0);
	    }
	    public boolean esParalelo(AlgebraVectorial v) {
	        double cx = y*v.z - z*v.y;
	        double cy = z*v.x - x*v.z;
	        double cz = x*v.y - y*v.x;
	        return (cx == 0 && cy == 0 && cz == 0);
	    }
	    public AlgebraVectorial proyeccion(AlgebraVectorial b) {
	        double esc = this.dot(b) / Math.pow(b.norma(), 2);
	        return new AlgebraVectorial(esc*b.x, esc*b.y, esc*b.z);
	    }

	    
	    public double componente(AlgebraVectorial b) {
	        return this.dot(b) / b.norma();
	    }

	    @Override
	    public String toString() {
	        return "(" + x + ", " + y + ", " + z + ")";
	    }

	    public static void main(String[] args) {
	        AlgebraVectorial a = new AlgebraVectorial(1, 0, 0);
	        AlgebraVectorial b = new AlgebraVectorial(0, 1, 0);

	        System.out.println("a: " + a);
	        System.out.println("b: " + b);
	        System.out.println("¿Perpendiculares? " + a.esPerpendicular(b));
	        System.out.println("¿Paralelos? " + a.esParalelo(b));
	        System.out.println("Proyección de a sobre b: " + a.proyeccion(b));
	        System.out.println("Componente de a en dirección de b: " + a.componente(b));
	    }
	}

	



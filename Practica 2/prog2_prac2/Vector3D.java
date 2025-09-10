package prog2_prac2;

public class Vector3D {
	    private double x, y, z;

	    public Vector3D(double x, double y, double z) {
	        this.x = x; this.y = y; this.z = z;
	    }

	    public Vector3D sumar(Vector3D v) {
	        return new Vector3D(x+v.x, y+v.y, z+v.z);
	    }

	    public Vector3D multiplicar(double escalar) {
	        return new Vector3D(x*escalar, y*escalar, z*escalar);
	    }

	    public double longitud() {
	        return Math.sqrt(x*x + y*y + z*z);
	    }

	    public Vector3D normalizar() {
	        double l = this.longitud();
	        return new Vector3D(x/l, y/l, z/l);
	    }

	    public double productoEscalar(Vector3D v) {
	        return x*v.x + y*v.y + z*v.z;
	    }

	    public Vector3D productoVectorial(Vector3D v) {
	        double cx = y*v.z - z*v.y;
	        double cy = z*v.x - x*v.z;
	        double cz = x*v.y - y*v.x;
	        return new Vector3D(cx, cy, cz);
	    }

	    @Override
	    public String toString() {
	        return "(" + x + ", " + y + ", " + z + ")";
	    }

	    public static void main(String[] args) {
	        Vector3D a = new Vector3D(1, 2, 3);
	        Vector3D b = new Vector3D(4, 5, 6);

	        System.out.println("a+b = " + a.sumar(b));
	        System.out.println("2a = " + a.multiplicar(2));
	        System.out.println("|a| = " + a.longitud());
	        System.out.println("Normal(a) = " + a.normalizar());
	        System.out.println("a·b = " + a.productoEscalar(b));
	        System.out.println("a×b = " + a.productoVectorial(b));
	    }
	}



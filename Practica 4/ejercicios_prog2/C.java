package ejercicios_prog2;
	public class C implements I {

	    private String nombre;

	    public C(String nombre) {
	        this.nombre = nombre;
	    }

	    @Override
	    public void m1() {
	        System.out.println("m1 implementado en C. Nombre: " + nombre);
	    }

	    @Override
	    public void m2() {
	        System.out.println("m2 implementado en C. Nombre en mayúsculas: " + nombre.toUpperCase());
	    }

	    public static void main(String[] args) {
	        C obj = new C("Ejemplo");
	        obj.m1();
	        obj.m2();
	    }
	}





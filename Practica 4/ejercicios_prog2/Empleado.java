package ejercicios_prog2;

public abstract class Empleado {
	    protected String nombre;

	    public Empleado(String nombre) {
	        this.nombre = nombre;
	    }

	    public abstract double calcularSalarioMensual();

	    @Override
	    public String toString() {
	        return "Nombre: " + nombre;
	    }

	    public String getNombre() {
	        return nombre;
	    }
	}





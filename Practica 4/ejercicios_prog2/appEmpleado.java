package ejercicios_prog2;
import java.util.Scanner; 
public class appEmpleado {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Empleado[] arr = new Empleado[5];

	        System.out.println("Ingrese datos de 3 empleados a tiempo completo:");
	        for (int i = 0; i < 3; i++) {
	            System.out.printf("Empleado TC %d - nombre: ", i+1);
	            String nombre = sc.nextLine();
	            System.out.printf("Empleado TC %d - salario anual: ", i+1);
	            double salarioAnual = Double.parseDouble(sc.nextLine());
	            arr[i] = new EmpleadoTiempoCompleto(nombre, salarioAnual);
	        }

	        System.out.println("\nIngrese datos de 2 empleados a tiempo horario:");
	        for (int i = 3; i < 5; i++) {
	            System.out.printf("Empleado TH %d - nombre: ", i-2);
	            String nombre = sc.nextLine();
	            System.out.printf("Empleado TH %d - horas trabajadas (mensuales): ", i-2);
	            double horas = Double.parseDouble(sc.nextLine());
	            System.out.printf("Empleado TH %d - tarifa por hora: ", i-2);
	            double tarifa = Double.parseDouble(sc.nextLine());
	            arr[i] = new EmpleadoTiempoHorario(nombre, horas, tarifa);
	        }

	        System.out.println("\nNOMBRE - SALARIO MENSUAL");
	        for (Empleado e : arr) {
	            System.out.printf("%s - %.2f\n", e.getNombre(), e.calcularSalarioMensual());
	        }

	        sc.close();
	    }
	

}

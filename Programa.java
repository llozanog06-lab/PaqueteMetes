import java.util.Scanner;
public class Programa{
	static Scanner teclado = new Scanner(System.in);
	static Envio[] envios = new Envio[50];
	static Integer iEnvios = 0;
	
	
	public static void main(String[] args){
		Scanner teclado = new Scanner(System.in);
		//Menu
		Boolean repetirMenu = true;
		do{
			switch(verMenu()){
				case "1":
					registrarEnvio();
					break;
				case "2":
					verEnvio();
					break;
				case "X":
				case "x":
					repetirMenu = false;
					break;
				default:
					System.out.println("Opción desconocida");
			}
		}while(repetirMenu);
		teclado.close();
		System.out.println("Fin del programa. Espero verte pronto.");
	
	
	}
	public static void registrarEnvio(){
		while(true){
			try{
				System.out.println("\nRegistro de Envío");
				System.out.print("\tNúmero: ");
				String numero = teclado.nextLine();
				System.out.print("\tPrecio: ");
				Float precio = Float.valueOf(teclado.nextLine());
				
				
				Envio envio = new Envio();
				envio.numero = numero;
				envio.precio = precio;
				envios[iEnvios++] = envio;
				System.out.println("Registro ok");
			}
			catch(Exception exception){
				System.out.println("Registro KO");
			}
		}
	}
	public static void verEnvio(){
		System.out.println("\n Mostrador de registros");
		System.out.println("\n Envio 1:" );
	}
	public static String verMenu(){
		System.out.println("APLICACIÓN DE PAQUETEMETES");
		System.out.println("\t1. Registrar Envío");
		System.out.println("\t2. Ver Informe de Envíos");
		System.out.println("\tX. Salir");
		System.out.print("\tOpción: ");
		return teclado.nextLine();
	}
}

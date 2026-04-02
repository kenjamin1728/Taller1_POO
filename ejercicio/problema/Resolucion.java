package problema;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Resolucion {
	
	//Metodo main, incializa el scanner y se generan los arrays correspondientes
	
	public static void main(String[] args) {
		//Benjamin Mundaca 22171210-2 ICCI
		
		Scanner scan = new Scanner(System.in);
		
				
		String[] IDS = new String[4];
		String[] Claves = new String[4];
		String [] Actividades = new String [300];
		
		leerUsuarios("Usuarios.txt", IDS, Claves);
		leerActividades("Registros.txt" , Actividades);
		boolean verificadorUsuario = false;
		subMenu(scan, verificadorUsuario, IDS, Claves, Actividades );
		
		
	}
	
	//Metodo utlizado para leer el archivo de Usuarios usando BufferedReader
	
	public static void leerUsuarios(String nombreArchivo, String[] arreglo1 , String[] arreglo2) {
	
	try (BufferedReader arch = new BufferedReader(new FileReader(nombreArchivo))) {
		
		String linea;
		
		int indice = 0;
		
		while ((linea = arch.readLine()) != null){
			
			String[] partes = linea.split(";");
			
			arreglo1 [indice] = partes[0];
			arreglo2 [indice] = partes[1];
				
			indice++;
			
		}
		
	} catch (IOException e) {
		
		System.out.println("Error archivo no encontrado");
	  }
	
	}
	
	//Metodo utilizado para leer el archivo de Registros usando BufferedReader
	
	public static void leerActividades(String nombreArchivo, String[] arreglo1) {
		try (BufferedReader arch = new BufferedReader(new FileReader(nombreArchivo))) {
			
			String linea;
			
			int indice = 0;
			
			while ((linea = arch.readLine()) != null){
				
				arreglo1 [indice] = linea;
					
				indice++;
			}
			
		} catch (IOException e) {
			
			System.out.println("Error archivo no encontrado");
		  }
	}
	
	//Metodo invocado por main, el cual genera el menu principal, encargado de derivar a los otros menus
	
	public static void subMenu(Scanner sc, boolean verificador, String[] arreglo1, String[] arreglo2, String[] arreglo3) {
		boolean Salir = false;
		while(!Salir) {
			System.out.println("1) Menu de Usuarios");
			System.out.println("2) Menu de Analisis");
			System.out.println("3) Salir");
			boolean valido = false;
			int opcion = 0;
			
			while (valido== false) {
				try {		
					opcion = Integer.parseInt(sc.nextLine());

					if (opcion<1 || opcion>3) {
						throw new Exception("Opcion no valida");
					}
					
					valido = true;
					
				} catch(Exception e) {
					System.out.println(e.getMessage() + " Inserte una opcion valida");
					}
				}
				
			String nombre = "" ;
			do {
				if (opcion>=1 && opcion<=3 && verificador == false) {
					System.out.println("Nombre:");
					nombre = sc.nextLine();
					
					verificador =Verificador(sc, verificador, arreglo1, arreglo2, nombre);
					
				}
			}while(verificador==false);
			
			if (opcion == 1) {
				boolean  confirmador = true;
				menuUsuarios(sc,arreglo3, nombre, confirmador);
			}
			else if (opcion == 2) {
				menuAnalisis(sc,arreglo1,arreglo2,arreglo3, nombre);
			}
			else {
				Salir = true;
			}
		}
	}
				
	//Metodo invocado por subMenu para Verificar el Usuario y contraseña
	
	public static boolean Verificador(Scanner sc, boolean verificador, String [] arreglo1, String[] arreglo2, String nombre) {
		System.out.println("Clave:");
		String clave = sc.nextLine();
		
		try {
		
			for (int i = 0; i< arreglo1.length; i++ ) {
				if (nombre.equals(arreglo1[i]) && clave.equals(arreglo2[i])){
					System.out.printf("Bienvenido %s!\n", arreglo1[i]);
					return true;
				}	
			}	
			throw new Exception("Usuario o contraseña incorrecta");
	
		}catch(Exception e){
			System.out.println("ocurrio un error " + e.getMessage());	
		}
		return false;
		
		
	}
	
	//Metodo invocado por SubMenu luego de verificar Usuario y contraseña, encargado de derivar al menuUsuario
	
	public static void menuUsuarios(Scanner sc, String[]arreglo3, String usuario, boolean verificador) {
		
		while (verificador) {
			int opcion = 0;
			System.out.println("Que deseas hacer?");
			System.out.println("1) Registrar actividad. ");
			System.out.println("2) Modificar actividad. ");
			System.out.println("3) Eliminar actividad. ");
			System.out.println("4) Cambiar Contraseña. ");
			System.out.println("5) Salir. ");
			
			boolean valido = false;
			
			while (valido== false) {
				try {		
					opcion = Integer.parseInt(sc.nextLine());
					
					if (opcion<1 || opcion>5) {
						throw new Exception("Opcion no valida");
					}
					
					valido = true;
					
				} catch(Exception e) {
					System.out.println(e.getMessage() + " Inserte una opcion valida");
					
				
					
				}
				
			}
			if(opcion == 1) {
				String linea = generarLinea(sc,usuario);
				if(!linea.equals("")) {
					agregarLinea(linea);	
				}
				else {
					continue;
				}
			}
			
			
			if(opcion == 2 ) {
				int[] indices= buscarActividades(arreglo3, usuario);
				String actividad= SelectorActividad(sc, indices, arreglo3);
				if (!actividad.equals("")) {
					
					String[] datos = actividad.split(";");
					String nombre= datos[0];
					String fecha = datos[1];
					
					menuModificador(sc,nombre,fecha);
					
				}else {
					continue;
				}
			}
			if(opcion == 3) {
				int[] indices = buscarActividades(arreglo3,usuario);
				String actividad = SelectorActividad(sc,indices,arreglo3);
				if(!actividad.equals("")) {
					
					String[] datos = actividad.split(";");
					String nombre = datos[0];
					String fecha = datos[1];
					
					eliminarActividad(nombre,fecha);
				}else {
					continue;
				}
			}
			if(opcion == 4) {
				System.out.println("0) Regresar");
				System.out.println("Inserte su nueva contraseña:");
				String nuevaClave = sc.nextLine();
				if(!nuevaClave.equals("0")) {
					cambiarClave(nuevaClave,usuario);
					System.out.println("Clave cambiada con exito");
				}else {
					continue;
				}
			}
			
			if (opcion == 5) {
				verificador = false;
			}
			
		}
		
			
		
	}
	
	//Metodo invocado por la opcion2/3 del menu, encargado de imprimir las actividades correspondientes al Usuario
	
	public static int[] buscarActividades(String[] arreglo1, String usuario) {
		int cont = 0;
		int[] indices = new int[300];
		System.out.println("¿Que actividad deseas?");
		System.out.println("0) Regresar");
		for(int i = 0 ; i<arreglo1.length;i++) {
			indices[i]= -1;
			if (arreglo1[i] != null) {
				String[] datos= arreglo1[i].split(";");
				String nombre = datos[0];
				if (usuario.equals(nombre)) {
					indices[cont] = i;
					cont++;
					System.out.println(cont + ") " + arreglo1[i]);
				}
				
			}
			
		} return indices;
		
	}
	
	//Metodo usado luego de buscarActividad para seleccionar una de las lineas que se imprimen y retornarla
	
	public static String SelectorActividad(Scanner sc,int[] indices, String[]arreglo1) {
		boolean opcionValida = false;
		String lineaSelect="";
		while(!opcionValida) {
			try {
				
				System.out.println("Selecciona una actividad");
				int actividad = Integer.parseInt(sc.nextLine());
				if (actividad>indices.length || actividad<0) {
					throw new Exception();
				} else if(actividad!=0) {
					lineaSelect = arreglo1[indices[actividad-1]];
					opcionValida = true;
					
				  } else {
					  return("");
					
					  
				  }
				System.out.println("");
			} catch(NumberFormatException e) {
				System.out.println("Debes elegir un numero");
				
			} catch(Exception e) {
				System.out.println("Ha ocurrido un error ");
				System.out.println("Ingrese una actividad existente");
				
				
			}
		}return (lineaSelect);
	}
	
	//Metodo usado para acceder al submenu que permite la seleccion de lo que se desea modificar
	
	public static void menuModificador(Scanner sc,String nombreaBuscar, String fechaaBuscar) {
		boolean Salir = false;
		
		while (!Salir) {
			int opcion = 0;
			System.out.println("Que deseas modificar?");
			System.out.println("0) Regresar");
			System.out.println("1) Fecha");
			System.out.println("2) Duracion");
			System.out.println("3) Tipo de actividad");
			
			boolean valido = false;
			
			while (valido== false) {
				try {		
					
					opcion = Integer.parseInt(sc.nextLine());
					if (opcion<0 || opcion>3) {
						throw new Exception("Opcion no valida");
					}
					
					valido = true;
					
				} catch(Exception e) {
					System.out.println(e.getMessage() + " Inserte una opcion valida");
					
				  }	
				
			}
			if (opcion == 1) {
				String FechaaCambiar = revisarFormatoHora(sc);
				if (!FechaaCambiar.equals("")) {
			
					modificarActividad(opcion,FechaaCambiar,nombreaBuscar,fechaaBuscar);
					System.out.println("Fecha modificada con exito");
				
				}else {
					continue;
				}
			}
			if (opcion == 2) {
				String duracion= revisarFormatoDuracion(sc);
				if(!duracion.equals("")) {
					
					modificarActividad(opcion,duracion,nombreaBuscar,fechaaBuscar);
					System.out.println("Duracion modificada con exito");
					
				}else {
					continue;
				}
			}
			if (opcion == 3) {
				String actividad = revisarFormatoActividad(sc);
				if(!actividad.equals("")) {
					
					modificarActividad(opcion,actividad,nombreaBuscar,fechaaBuscar);
					System.out.println("Actividad modificada con exito");
					
				}else {
					continue;
				}
			}else {
				Salir = true;
			}
			
			
		}
	}
		
	//Metodo que se usa para verificar si el formato es el requerido para el archivo
	
	public static String revisarFormatoHora(Scanner sc) {
		boolean valido = false;
		String fechaaCambiar = "";
		while (!valido) {
			System.out.println("0) Regresar");
			System.out.println("Ingrese una nueva fecha (formato: dia/mes/año): ");
			fechaaCambiar = sc.nextLine();
			if (!fechaaCambiar.equals("0")) {
	
				try {
					String[] datos=fechaaCambiar.split("/");
					if(datos.length<3) {
						throw new Exception("formato inadecuado");
					} 
					valido = true;
					
				}catch (Exception e){
					System.out.println("Ha ocurrido un error " + e.getMessage());
					System.out.println("ingrese una fecha correcta");
				}
				
			} else 
			{
				return("");
			}
			
			}
		return (fechaaCambiar);	
	}
	
	//Metodo que utiliza BufferedReader/writer para escribir un archivo temporal y remplazarlo por el original con los cambios correspondientes
	
	public static void modificarActividad(int seleccion, String modificacion , String nombreaBuscar, String FechaaBuscar) {
		String archivoOriginal ="Registros.txt";
		String textoModificado = "";
		
		try (BufferedReader arch = new BufferedReader(new FileReader(archivoOriginal))) {
			String linea;
			
			while ((linea= arch.readLine()) !=null) {
				String[] partes= linea.split(";");
				
				if(partes.length>=4 && seleccion == 1 && partes[0].equals(nombreaBuscar) && partes[1].equals(FechaaBuscar) )
				{
					linea = partes[0] + ";" + modificacion + ";" + partes[2] + ";" + partes[3];
				}
				else if(partes.length>=4 && seleccion == 2 && partes[0].equals(nombreaBuscar) && partes[1].equals(FechaaBuscar)) 
				{
					linea = partes[0] + ";" + partes[1] + ";" + modificacion + ";" + partes[3];
				}
				else if(partes.length>=4 && seleccion == 3 && partes[0].equals(nombreaBuscar) && partes[1].equals(FechaaBuscar)) 
				{
					linea = partes[0] + ";" + partes[1] + ";" + partes[2] + ";" + modificacion;
				}
				textoModificado += linea + "\n";
			}
		} catch(IOException e) {
			System.out.println("Fallo al leer");
		}
		
		try (BufferedWriter bw =new BufferedWriter(new FileWriter(archivoOriginal))) {
			bw.write(textoModificado);
			
		}catch(IOException e) {
			System.out.println("Error al reescribir");
		}
		
	}
	
	//Metodo para verificar el formato en la duracion, para que sea compatible con el archivo
	
	public static String revisarFormatoDuracion(Scanner sc) {
		boolean valido = false;
		String duracion = "";
		while (!valido) {
			System.out.println("0) Regresar");
			System.out.println("Ingrese una nueva duracion: ");
			duracion =sc.nextLine();
			if (duracion.equals("0")) {
				
				return("");
			}
			try {
				
				Integer.parseInt(duracion);
		
				valido = true;
			} catch(Exception e) {
				System.out.println("ingrese un valor valido");
			}
			
			
		}
		return (duracion);
	}
	
	//Mismo metodo que el anterior pero con la actividad
	
	public static String revisarFormatoActividad(Scanner sc) {
		boolean valido = false;
		String actividad = "";
		while (!valido) {
			System.out.println("0) Regresar");
			System.out.println("Ingrese una nueva actividad: ");
			actividad = sc.nextLine();
			if (actividad.equals("0") || actividad.isEmpty()) {
				
				return("");
			}
			valido = true;
		}
		return(actividad);
	}
	
	//Metodo usado para generar la linea con el formato adecuado, para mas tarde agregarlo al txt
	
	public static String generarLinea(Scanner sc,String nombre) {
		boolean valido = false;
		String linea = "";
		while(!valido) {
			
			String fecha = revisarFormatoHora(sc);
			String duracion = revisarFormatoDuracion(sc);
			String actividad = revisarFormatoActividad(sc);
			if(!fecha.equals("")|| (!duracion.equals(""))){
				 linea = nombre + ";" + fecha + ";" + duracion + ";" + actividad;
				 System.out.println("Linea generada con exito");
				valido = true;
				
				
			}else {
				System.out.println("Error no se pudo generar la linea");
				return ("");
				
			}
		}
		return linea;
		
		
	}
	
	//Metodo usado para agregar una linea al final del txt
	
	public static void agregarLinea(String linea) {
		try(BufferedWriter arch= new BufferedWriter(new FileWriter("Registros.txt", true))){
			arch.newLine();
			arch.write(linea);
			arch.newLine();
		}catch(Exception e) {
			System.out.println("Error al añadir nueva linea");
		}
	}
	
	//metodo usado para eliminar una actividad seleccionada
	
	public static void eliminarActividad(String nombreaBuscar, String FechaaBuscar) {
		String archivoOriginal ="Registros.txt";
		String textoMantenido = "";
		
		try (BufferedReader arch = new BufferedReader(new FileReader(archivoOriginal))) {
			String linea;
			
			while ((linea= arch.readLine()) !=null) {
				String[] partes= linea.split(";");
				
				if(partes.length>=4  && partes[0].equals(nombreaBuscar) && partes[1].equals(FechaaBuscar) )
				{
					System.out.println("Eliminando linea");
					continue;
				}
				textoMantenido += linea +"\n";
			}
		}catch(Exception e) {
			System.out.print("Error borrando la linea");
			
		}
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(archivoOriginal))){
			bw.write(textoMantenido);
		}catch(Exception e) {
			System.out.println("No se pudo escribir el archivo modificado");
		}
	}
	
	//metodo invocado por opcion 4 para cambiar la contraseña en el txt de Usuarios
	
	public static void cambiarClave(String modificacion,String nombreaBuscar) {
		String archivoOriginal ="Usuarios.txt";
		String textoModificado = "";
		
		try (BufferedReader arch = new BufferedReader(new FileReader(archivoOriginal))) {
			String linea;
			
			while ((linea= arch.readLine()) !=null) {
				String[] partes= linea.split(";");
				
				if(partes.length>=2 && partes[0].equals(nombreaBuscar) )
				{
					linea = nombreaBuscar + ";" + modificacion;
				}
				textoModificado += linea +"\n";
			}
		} catch(IOException e) {
			System.out.println("Fallo al leer");
		}
		
		try (BufferedWriter bw =new BufferedWriter(new FileWriter(archivoOriginal))) {
			bw.write(textoModificado);
			
		}catch(IOException e) {
			System.out.println("Error al reescribir");
		}
		
		
	}
	
	//metodo usado para invocar el menu de analisis y sus opciones
	
	public static void menuAnalisis(Scanner sc,String[] arreglo1, String[] arreglo2, String[] arreglo3, String Usuario) {
		boolean Salir = false;
		
		while(!Salir) {
			int opcion = 0;
			System.out.println("Bienvenido al menu de Analisis!");
			System.out.println("1) Actividad mas realizada");
			System.out.println("2) Actividad mas realizada por cada usuario");
			System.out.println("3) Usuario con mayor procastinacion");
			System.out.println("4) Ver todas las actividades");
			System.out.println("5) Salir");
			
			boolean valido = false;
			
			while (valido== false) {
				try {		
					opcion = Integer.parseInt(sc.nextLine());
					
					if (opcion<1 || opcion>5) {
						throw new Exception("Opcion no valida");
					}
					
					valido = true;
					
				} catch(Exception e) {
					System.out.println(e.getMessage() + " Inserte una opcion valida");
				  }
				
			}
			if (opcion == 1) {
				String [] actividadesUnicas=almacenarActividadesUnicasxNombre( arreglo3, Usuario);
				actividadMasRealizada(arreglo3, actividadesUnicas, Usuario);
			}
			if (opcion == 2) {
				String[] actividadesUnicas =almacenarActividadesUnicas(arreglo3);
				actividadMasRealizadaxUsuario(arreglo1, arreglo3, actividadesUnicas);
			}
			if (opcion == 3) {
				mayorProcastinador(arreglo3,arreglo1);
			}
			if(opcion == 4) {
				mostrarActividades(arreglo3);
			}
			
			if (opcion == 5) {
				Salir = true;
			}
		}
	}
	
	//Metodo que genera un array con las actividades del usuario sin repetirlas
	
	public static String[] almacenarActividadesUnicasxNombre(String[] arreglo3, String usuario) {
		int contador = 0;
		String[] actividadesUnicas = new String[300];
		for (int i = 0; i<arreglo3.length; i++) {
			if (arreglo3[i] == null) {
				continue;
			}
			String[] partes = arreglo3[i].split(";");
			String nombre = partes[0];
			String Actividad = partes[3];
			
			if ( usuario.equals(nombre)) {
				boolean Existe = false ;
				
				for (int j = 0; j<contador; j++) {
					if (actividadesUnicas[j].equals(Actividad)){
						Existe = true ;
						break;
					}

				}
				if(!Existe) {
					actividadesUnicas[contador] = Actividad;
					contador++;
					
				}
			}
			
		}
		return actividadesUnicas;
	}
	
	//Metodo para calcular la actividad mas realizada
	
	public static void actividadMasRealizada(String[] arreglo3, String[] unicos, String usuario) {
		int mayor = -10000;
		String actividades="";
		String actividad = "";
		String actividadMay = "";
		for (int i = 0 ; i<unicos.length ; i++) {
			if (unicos[i] == null) {
				break;
			}
			int sumador = 0;
			actividad = unicos[i];
			for(int j = 0 ; j<arreglo3.length ; j++) {
				if (arreglo3[j] == null) {
					break;
				}
				String[] partes = arreglo3[j].split(";");
				String nombres = partes[0];
				if(usuario.equalsIgnoreCase(nombres)) {
					 actividades = partes[3];
					if(unicos[i].equals(actividades)) {
						int duracion = Integer.parseInt(partes[2]);
						sumador += duracion;
					}
				}
			}	
			if(sumador>mayor) {
				mayor = sumador;
				actividadMay = actividad;
			}
		}
		System.out.println("Tu actividad mas realizada ha sido: " + actividadMay + " con " + mayor + " horas");
		System.out.println();
	}
	
	//Metodo que genera un array con todas las actividades sin repeticion
	
	public static String[] almacenarActividadesUnicas(String[] arreglo3) {
		
		int contador = 0;
		String[] actividadesUnicas = new String[300];
		for (int i = 0; i<arreglo3.length; i++) {
			if (arreglo3[i] == null) {
				continue;
			}
			String[] partes = arreglo3[i].split(";");
			String Actividad = partes[3];
			boolean Existe = false ;
			
			for (int j = 0; j<contador; j++) {
				if (actividadesUnicas[j].equals(Actividad)){
					Existe = true ;
					break;
				}

			}
			if(!Existe) {
				actividadesUnicas[contador] = Actividad;
				contador++;
				
			}
			
			
		}
		return actividadesUnicas;
	}
	
	//Metodo para calcular la actividad mas realizada de cada uno de los usuarios
	
	public static void actividadMasRealizadaxUsuario(String[] arreglo1,String[] arreglo3, String[]unicos) {
		System.out.println("Actividades mas realizadas por usuario: ");
		for (int k = 0 ; k<arreglo1.length; k++) {
			if(arreglo1[k] == null) {
				break;
			}
			String nombreActual = arreglo1[k];
			int mayor = -10000;
			String actividad = "";
			String actividadMay = "";
			int sumador = 0;
			for (int i = 0 ; i<unicos.length ; i++) {
				
				if (unicos[i] == null) {
					
					break;
				}
				
				sumador = 0;
				actividad = unicos[i];
				
				for(int j = 0 ; j<arreglo3.length ; j++) {
					
					if (arreglo3[j] == null) {
						
						break;
					}
					String[] partes = arreglo3[j].split(";");
					
					if(partes[0].equals(nombreActual) && partes[3].equals(actividad)) {
						
						int duracion = Integer.parseInt(partes[2]);
						sumador += duracion;
					}
				}
				if(sumador>mayor) {
					mayor = sumador;
					actividadMay = actividad;
				}
			}
			System.out.println(nombreActual +"-->" + actividadMay + " --> " + "con " + mayor + " horas");
		}
		System.out.println();
	}
	
	//Metodo usado para calcular la persona con mas cantidad de horas 
	
	public static void mayorProcastinador(String[] arreglo3, String[] arreglo1) {
		int mayor = -100;
		String nombreMayor ="";
		int total = 0;
		for (int i = 0; i<arreglo1.length; i++) {
			String nombre = arreglo1[i];
			 total = 0;
			for (int j = 0; j<arreglo3.length; j++) {
				if(arreglo3[j] == null) {
					break;
				}
				String[] partes = arreglo3[j].split(";");
				if (partes[0].equals(nombre)) {
					total += Integer.parseInt(partes[2]);
				}
				
			}
			if (total>mayor) {
				nombreMayor=nombre;
				mayor=total;
			}
		}
		System.out.println("el procastinador maximo es: " + nombreMayor + " con " + mayor + " horas procastinadas");
		System.out.println();
		
		
	}
	
	//Metodo usado para imprimir todas las actividades
	
	public static void mostrarActividades(String[] arreglo3) {
		for (int i = 0 ; i<arreglo3.length ; i++) {
			if(arreglo3[i] == null) {
				break;
			}
			System.out.println(arreglo3[i]);
		}
		System.out.println();
	}
	
	
}



	




import java.util.Scanner;

public class MenuRegistro {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){

        Registro registro = new Registro (30);
        boolean ACTIVO = true;

        while (ACTIVO) {
            char opcion = menu();
            switch (opcion) {
                case '1':
                    Usuario nuevo = crearUsuario();
                    registro.agregarUsuario(nuevo);
                    break;

                case '2':
                    registro.showUsers();
                    break;

                case '3':
                    if (registro.getCantidadUsuarios() == 0) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        System.out.println("Ingrese el número del usuario a editar (1 a " + registro.getCantidadUsuarios() + "): ");
                        int posicion = input.nextInt() - 1;
                        Usuario editado = crearUsuario();
                        registro.editarUsuario(posicion, editado);
                    }
                    break;

                case '4':
                    if (registro.getCantidadUsuarios() == 0) {
                        System.out.println("No hay usuarios para eliminar.");
                    } else {
                        System.out.println("Ingrese número del usuario a eliminar (1 a " + registro.getCantidadUsuarios() + "): ");
                        int posicion = input.nextInt() - 1;
                        input.nextLine();
                        registro.eliminarUsuario(posicion);
                    }
                    break;

                case '5':
                    ACTIVO=false;
                    break;

                default:
                    System.out.println("Opción no reconocida.");
            }
        }
    }

        public static char menu (){
            System.out.print(
            "----------------------\n" +
            "|                    |\n" +
            "|       Registro     |\n" +
            "|                    |\n" +
            "| 1. Crear Usuario   |\n" +
            "| 2. Ver Usuario     |\n" +
            "| 3. Editar Usuario  |\n" +   
            "| 4. Borrar Usuario  |\n" +
            "| 5. Terminar        |\n" +
            "----------------------\n");
            return input.next().charAt(0);
        }

        public static Usuario crearUsuario() {
            System.out.println("Ingrese su nombre completo.");
            input.nextLine();
            String nombre = input.nextLine();

            System.out.println("Ingrese su nuevo salario (sin puntos.)");
            float salario= input.nextFloat();

            System.out.println("Ingrese su nuevo sexo.");
            input.nextLine();
            char sexo= input.next().charAt(0);

            System.out.println("Ingrese su cargo.");
            input.nextLine();
            String cargo= input.nextLine();

            return new Usuario (nombre, salario, sexo, cargo);
        }    
}

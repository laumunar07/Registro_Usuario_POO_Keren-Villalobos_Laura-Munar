public class Registro {
    private Usuario [] usuarios;
    private int contador;

    public Registro (int capacidad){
        usuarios = new Usuario[capacidad];
        contador = 0;
    }

    public void agregarUsuario(Usuario u) {
        if (contador < usuarios.length) {
            usuarios[contador] = u;
            contador ++;
            System.out.println("Usuario registrado con éxito.");
        } else {
            System.out.println("Almacenamiento de usuarios lleno.");
        }
    }

    public void showUsers(){
        if (contador == 0) {
            System.out.println("No hay usuarios registrados.");
        } else {
            System.out.println("Listado de usuarios: ");
            for (int i = 0; i < contador; i++){
                System.out.println((i+1) + ". " + usuarios[i]);
            }
        }
    }

    public void editarUsuario(int indice, Usuario nuevo) {
        if (indice >= 0 && indice < contador) {
            usuarios[indice] = nuevo;
            System.out.println("Usuario actualizado con éxito.");
        } else {
            System.out.println("Posición no válida.");
        }
    }

    public void eliminarUsuario(int indice) {
        if (indice >= 0 && indice < contador) {
            for (int i = indice; i < contador -1; i++){
                usuarios [i] = usuarios[i+1];
            }
            usuarios[contador -1] = null;
            contador--;
            System.out.println("Usuario eliminado con éxito.");
        } else {
            System.out.println("Posición inválida.");
        }
    }

    public int getCantidadUsuarios() {
        return contador;
    }
}

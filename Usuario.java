public class Usuario {
    private String nombre;
    private float salario;
    private char sexo;
    private String cargo;

    public Usuario(){
    }
    
    public Usuario (String nombre, float salario, char sexo, String cargo) {
        this.nombre = nombre;
        this.salario = salario;
        this.sexo = sexo;
        this.cargo = cargo;
    }

    public String getNombre (){
        return this.nombre;
    }
    public void setNombre (String nombre){
        this.nombre = nombre;
    }

    public float getSalario (){
        return this.salario;
    }
    public void setSalario (float salario){
        this.salario = salario;
    }

    public char getSexo (){
        return this.sexo;
    }
    public void setSexo (char sexo){
        this.sexo = sexo;
    }

    public String getCargo (){
        return this.cargo;
    }
    public void setCargo(String cargo){
        this.cargo = cargo;
    }

    public String toString (){
        return  "----------------------\n" +
                "Registro\n\n" + 
                "Nombre: " + nombre + "\n" +
                "Salario: " + salario + "\n" +
                "Sexo: " + sexo + "\n" +
                "Cargo: " + cargo + "\n" +
                "----------------------";
    }
}

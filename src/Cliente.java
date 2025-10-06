import java.io.Serializable;

public class Cliente implements Serializable {
    private int id;
    private String nombre;
    private String email;
    private static final Long serialVersionUID = 321L;


    public Cliente(int id, String nombre, String email){
        this.id=id;
        this.nombre=nombre;
        this.email=email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }



    @java.lang.Override
    public java.lang.String toString() {
        return String.format("%d,%s,%s",id, nombre,email);
    }
}



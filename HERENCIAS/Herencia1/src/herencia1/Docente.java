
package herencia1;
  
public class Docente extends Persona {

    String rfc;
    int clavePlaza;
    String correo;

    public Docente(String nombre,
                   String apellidos,
                   String domicilio,
                   String telefono,
                   String correo,
                   String rfc,
                   int clavePlaza) {

        super(nombre, apellidos, domicilio, telefono);

        this.correo = correo;
        this.rfc = rfc;
        this.clavePlaza = clavePlaza;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public void setClavePlaza(int clavePlaza) {
        this.clavePlaza = clavePlaza;
    }

    public String getCorreo() {
        return correo;
    }

    public String getRfc() {
        return rfc;
    }

    public int getClavePlaza() {
        return clavePlaza;
    }
}
            


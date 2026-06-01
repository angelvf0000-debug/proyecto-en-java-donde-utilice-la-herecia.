package herencia1;

import javax.swing.JOptionPane;

public class Herencia1 {

       public static void main(String[] args) {
        // TODO code application logic here
        //Registrar y listar un estudiante hacia un objeto usando herencia
        String numControl, nombre, apellidos, domicilio, telefono, carrera;
        int semestre;
        char grupo;
        
        numControl = JOptionPane.showInputDialog("Numero de control");
        nombre = JOptionPane.showInputDialog("Nombre del estudiante");
        apellidos = JOptionPane.showInputDialog("Apellidos");
        domicilio = JOptionPane.showInputDialog("Domicilio");
        telefono = JOptionPane.showInputDialog("Telefono");
        semestre = Integer.parseInt(JOptionPane.showInputDialog("Semestre (1-10)"));
        grupo = JOptionPane.showInputDialog("Grupo (a,B,C)").charAt(0);
        carrera = JOptionPane.showInputDialog("Carrera");
        //Crear el objeto y Registrar los datos en el objeto
        Estudiante objEst = new Estudiante(numControl,nombre,apellidos,
                                          domicilio, telefono,semestre,
                                          grupo,carrera);
        
        //Extraer los datos del objeto y guardar en una var Cadena
        String registro ="Num Control:" + objEst.getNumControl() +"\n" +
                         "Nombre:" + objEst.getNombre() + "\n" +
                         "Apellidos:" + objEst.getApellidos()+ "\n"+
                         "Domicilio:" + objEst.getDomicilio()+ "\n"+
                         "Telefono:" + objEst.getTelefono()+ "\n"+
                         "Semestre:" + objEst.getSemestre()+"\n"+
                         "Grupo:" + objEst.getGrupo()+"\n"+
                         "Carrera" + objEst.getCarrera();
        
        //Mostrar el registro
        JOptionPane.showMessageDialog(null,registro);
        
        //Terminen haciendo los mismo para un docente.
        //Los datos del docente son RFC y Clave (10,20,30, 40)
        
        JOptionPane.showMessageDialog(null,"Inicia capura del docente");
          
        String nombreDoc, apellidosDoc, domicilioDoc, telefonoDoc, correoDoc, rfcDoc;
        int clavePlaza;
        
        nombreDoc = JOptionPane.showInputDialog("Nombre del docente");
        apellidosDoc = JOptionPane.showInputDialog("ApellidosDoc");
        domicilioDoc = JOptionPane.showInputDialog("DomicilioDoc");
        telefonoDoc = JOptionPane.showInputDialog("TelefonoDoc");
        correoDoc = JOptionPane.showInputDialog("CorreoDoc");
        rfcDoc = JOptionPane.showInputDialog("rfcDoc");

        clavePlaza = Integer.parseInt(
        JOptionPane.showInputDialog(
        "Clave de plaza (10,20,30,40)")
       
        );      
                
        Docente objDoc = new Docente(nombreDoc, apellidosDoc, domicilioDoc, telefonoDoc, 
                                                          correoDoc, rfcDoc,clavePlaza);
       
        String registroDoc ="Nombre: " + objDoc.getNombre() + "\n" +
                           "ApellidosDoc: " + objDoc.getApellidos() + "\n" +
                           "DomicilioDoc: " + objDoc.getDomicilio() + "\n" +
                           "TelefonoDoc: " + objDoc.getTelefono() + "\n" +
                           "CorreoDoc: " + objDoc.getCorreo() + "\n" +
                           "rfcDoc " + objDoc.getRfc() + "\n" +
                           "Clave Plaza: " + objDoc.getClavePlaza();
                         
       

        JOptionPane.showMessageDialog(null, registroDoc);         



        
    }
    
}

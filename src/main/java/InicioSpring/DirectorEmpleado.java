package InicioSpring;

import org.springframework.beans.factory.annotation.Autowired;

public class DirectorEmpleado implements Empleados {

    //CREACION DE CAMPO TIPO INFORME (INTERFAZ)
    private CreacionInformaes informeNuevo;
    private String email;
    private String nomreEmpresa;

    public CreacionInformaes getInformeNuevo() {
        return informeNuevo;
    }

    public void setInformeNuevo(CreacionInformaes informeNuevo) {
        this.informeNuevo = informeNuevo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomreEmpresa() {
        return nomreEmpresa;
    }

    public void setNomreEmpresa(String nomreEmpresa) {
        this.nomreEmpresa = nomreEmpresa;
    }

    //CREACION DEL CONSTRUCTOR QUE INYECTA LA DEPENDENCIA
    public DirectorEmpleado(CreacionInformaes informe){
        this.informeNuevo=informe;
    }
    @Override
    public String getInformes() {
        return "Informe creado por el director "+informeNuevo.getInformes();
    }

    public String getTareas(){
        return "Gestionar la plantilla dela empresa";
    }

    //METODO INIT ANTES DE QUE EL BEAN ESTE DISPONIBLE

    public void metodoInicial(){
        System.out.println("dentro del metodo init. aqui irian las tareas a ejecutar antes de que el bean este listo");
    }
    //METODO DESTROY DE EJECUTAR TAREAS DESPUES DE QUE EL BEAN HALLA SIDO UTILIZADO
    public void metodoFinal(){
        System.out.println("dentro del metodo destroy.aqui irian las tareas a ejecutar despues de utilizar el bean");
    }
}

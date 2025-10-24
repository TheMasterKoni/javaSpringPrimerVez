package InicioSpring;

public class JefeEmpleado implements Empleados {
    private CreacionInformaes informe;

    public JefeEmpleado(CreacionInformaes informe) {
        this.informe = informe;
    }

    @Override
    public String getInformes() {
        return "Informe creado por el jefe con arreglos: "+informe.getInformes();
    }

    public  String getTareas(){
        return "jestiono las cuestiones relativas a mis empleados de seccion";
    }
}

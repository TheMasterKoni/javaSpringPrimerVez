package InicioSpring;

public class SecretarioEmpleado implements Empleados {
    private CreacionInformaes informeNuevo;
    private String email;
    private String nomreEmpresa;

    public String getInformeNuevo() {
        return null;
    }

    public void setInformeNuevo(CreacionInformaes informeNuevo) {
        this.informeNuevo = informeNuevo;
    }

    @Override
    public String getInformes() {
        return "infrome generado por el Secreatario: "+informeNuevo.getInformes();
    }

    public String getTareas(){
        return "Gestionar la agenda de los jefes";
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


}

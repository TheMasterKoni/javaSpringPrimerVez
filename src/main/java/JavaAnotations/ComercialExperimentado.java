package JavaAnotations;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("comercialExperimentado")
//@Scope("prototype") //modificar el xml atraves de la misma clase el scope


public class ComercialExperimentado implements Empleados2 {
    //EJECUCION DEL CODIGO DESPUES DE CREACIÓN DEL BEAN
    @PostConstruct
    public void ejecutaDespuesCreacion(){
        System.out.println("ejecucion tras creacion de bean");
    }

    //EJECUCIÓN DEL CODIGO DESPUES DE APAGADO CONTENEDOR SPRING
    @PreDestroy
    public void ejecutaAntesDestruccion(){
        System.out.println("ejecutando antes de la destrucción");
    }
    @Override
    public String tareas() {
        return "Vender mas";
    }

    @Override
    public String informes() {
        return "esto es un informe generado por el comercial";
    }
}

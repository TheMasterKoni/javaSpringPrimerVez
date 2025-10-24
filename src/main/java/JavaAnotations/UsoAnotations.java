package JavaAnotations;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//PRESINDIMOS DEL ARCHIVO XML Y DE LA CLASE  ClassPathXmlApplicationContext para usar en su lugar AnnotationConfigApplicationContext
public class UsoAnotations  {
    public static void main(String[] args) {
        //USAR XML DE CONFIG
       // ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("ApplicationContextAnotations.xml");

        //LEER EL CLASS DE CONFIGURACIÓN
        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(EmpleadosConfig.class);

        //PEDIR EL BEAN
        Empleados2 koni=context.getBean("comercialExperimentado",Empleados2.class);
        Empleados2 konichi=context.getBean("comercialExperimentado",Empleados2.class);

        System.out.println(koni.informes());
        System.out.println(koni.tareas());
        System.out.println(konichi.informes());
        System.out.println(konichi.tareas());

        //APUNTAN AL MISMO LUGAR EN MEMORIA?
        if (koni==konichi){
            System.out.println("Apuntan al mismo lugar en memoria");
            System.out.println(koni +"\n"+konichi);
        }else {
            System.out.println("no apuntan al mismo lugar de memoria");
            System.out.println(koni +"\n"+konichi);
        }
        //CERRAR CONTEXTO
        context.close();
    }
}

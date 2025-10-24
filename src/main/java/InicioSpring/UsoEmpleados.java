package InicioSpring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoEmpleados {
    //CREACION DE TIPO EMPLEADO
    //USO DE LOS OBJ CREADOS
    public static void main(String[] args) {
       /* Empleados empleado1=new JefeEmpleado();
        Empleados empleado2=new SecretarioEmpleado();
        Empleados empleado3=new DirectorEmpleado();*/

        //USA BEAN
        //PASO 1
        ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("ApplicationContext.xml");
        //PASO 2
        //INYECCION ATRAVES DE CONTRUCTOR
       /* Empleados koni=context.getBean("misEmpleados", Empleados.class);
        //PASO 3
        System.out.println(koni.getTareas());
        System.out.println(koni.getInformes());*/


        //INYECCION ATRAVES DE METODOS SETTERS
       /* Empleados navas=context.getBean("miSecretarioEmpleado",Empleados.class);
        System.out.println(navas.getTareas());
        System.out.println(navas.getInformes());*/

        //INYECCION DE CAMPOS siguiendo el consecto de la herencia "es un..."
        SecretarioEmpleado navas=context.getBean("miSecretarioEmpleado",SecretarioEmpleado.class);
        System.out.println(navas.getTareas());
        System.out.println(navas.getInformes());
        System.out.println(navas.getNomreEmpresa());
        System.out.println(navas.getEmail());



        //PASO 4
        context.close();
    }
}

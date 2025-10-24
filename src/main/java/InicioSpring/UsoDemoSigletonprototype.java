package InicioSpring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoDemoSigletonprototype {
    public static void main(String[] args) {
        //CARGA XML de configuracion
        ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("ApplicationContext2.xml");

        //PETICION DE BEAN AL CONTENEDOR SPRING
        SecretarioEmpleado koni=context.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
        SecretarioEmpleado sarai=context.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);

        System.out.println(koni);//aqui se puede aprecior el singleton cuando vemos que ambos obj hacen referencia
        System.out.println(sarai);// a la misma unidad de memoria

        //AHORA QUE SE HA CAMBIADO A PROTOTYPE APUNTAN A OBJ DIFERENTES

        context.close();
    }
}

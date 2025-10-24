package InicioSpring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoCicloVidaBean {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("ApplicationContext3.xml");
        Empleados koni=context.getBean("misEmpleados",Empleados.class);
        System.out.println(koni.getInformes());
        context.close();

    }
}

package cas.SpringSetterInjection02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("config/applicationContext.xml");
        
        ToyCar toycar = context.getBean("toyCar", ToyCar.class);
        System.out.println(toycar);
    }
}

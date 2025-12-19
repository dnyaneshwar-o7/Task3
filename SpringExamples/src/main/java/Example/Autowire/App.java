package Example.Autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("Autowire.xml");
        Car mycar= (Car) applicationContext.getBean("mycar");
       mycar.Display();

    }
}

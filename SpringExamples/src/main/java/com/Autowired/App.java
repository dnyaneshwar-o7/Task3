package com.Autowired;

import ComponentScan.Empolyee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("Autowired.xml");
       Empolyee empolyee=context.getBean("empolyee", Empolyee.class);
        System.out.println(empolyee.toString());

        Manager manager=context.getBean("manager", Manager.class);
        System.out.println(manager.toString());

    }
}

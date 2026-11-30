package org.example.BeanScope;

import org.example.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main2 {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        A a = context.getBean(A.class);
        A a1=context.getBean(A.class);


        // it returns true it means to one definition have one bean that is called singalton Scope
        // only one bean object per ioc container
        System.out.println(a==a1);

    }
}
package org.example;

import org.example.Circualar_dependencyDemo.OS;
import org.example.HandleObject.ObjectConfig;
import org.example.HandleObject.User;
import org.example.PAYMENT.OrderServices;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main {
        public static void main(String[] args){
            ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
//            OrderServices o=context.getBean(OrderServices.class);
//            o.order();

//            User u=context.getBean(User.class);
//            System.out.println(u.getName());
//            System.out.println(u.getRoll());

            OS o=context.getBean(OS.class);
            o.placedO();

        }
}

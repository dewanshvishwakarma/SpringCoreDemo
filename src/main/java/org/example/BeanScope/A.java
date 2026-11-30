package org.example.BeanScope;

import org.springframework.stereotype.Component;

@Component
public class A {
    public A(){
        System.out.println("A object are created");
    }
}

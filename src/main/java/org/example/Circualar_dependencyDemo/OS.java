package org.example.Circualar_dependencyDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OS {

    @Autowired
    private PS p;

    public void placedO(){
        p.pay();
        OrderDetails();
    }

    public void OrderDetails(){
        System.out.println("order details are ---- ");
    }
}

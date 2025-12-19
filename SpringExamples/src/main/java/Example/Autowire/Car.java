package Example.Autowire;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {
    private Specification specification;

    @Autowired
    public Car(Specification specification) {
        this.specification = specification;
    }

    public void Display(){
        System.out.println("Display specification" + specification.toString());
    }
}

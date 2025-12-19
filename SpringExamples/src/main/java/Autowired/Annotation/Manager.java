package Autowired.Annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("Manager")
public class Manager {
    private Empolyee empolyee;

    @Autowired
    public Manager(Empolyee empolyee) {
        this.empolyee = empolyee;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "empolyee=" + empolyee +
                '}';
    }
}

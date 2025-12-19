package com.Autowired;

import ComponentScan.Empolyee;
import org.springframework.beans.factory.annotation.Autowired;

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

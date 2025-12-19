package Autowired.Annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("empolyee")
public class Empolyee {
    @Value("101")
    private int Emp_id;
    @Value("Ram")
    private String Fname;
    @Value("Shyamrao")
    private String Lname;
    @Value("90000")
    private String Salary;

    public int getEmp_id() {
        return Emp_id;
    }

    public void setEmp_id(int emp_id) {
        Emp_id = emp_id;
    }

    public String getFname() {
        return Fname;
    }

    public void setFname(String fname) {
        Fname = fname;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String lname) {
        Lname = lname;
    }

    public String getSalary() {
        return Salary;
    }

    public void setSalary(String salary) {
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Empolyee{" +
                "Emp_id=" + Emp_id +
                ", Fname='" + Fname + '\'' +
                ", Lname='" + Lname + '\'' +
                ", Salary='" + Salary + '\'' +
                '}';
    }
}

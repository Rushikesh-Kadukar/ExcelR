package Collections;

import java.util.ArrayList;
import java.util.Collections;

public class Employee implements Comparable<Employee>{
    int eid;
    String ename;

    public Employee(int eid,String ename){
        this.eid=eid;
        this.ename=ename;
    }
    @Override
    public int compareTo(Employee e){
        if(eid>e.eid) return 1;
        else return -1;
    }
    @Override
    public String toString(){
        return eid+" "+ename;
    }
}

class Demo{
    public static void main(String[] args) {
        Employee e1=new Employee(1,"e1");
        Employee e2=new Employee(2,"e2");
        Employee e3=new Employee(3,"e3");
        Employee e4=new Employee(6,"e6");
        Employee e5=new Employee(5,"e5");

        ArrayList<Employee> l=new ArrayList<Employee>();
        l.add(e1);l.add(e2);l.add(e3);l.add(e4);l.add(e5);

        System.out.println(l);
        Collections.sort(l);
        System.out.println(l);

    }

}
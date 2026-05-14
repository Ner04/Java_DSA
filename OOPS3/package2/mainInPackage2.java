package OOPS3.package2;

import OOPS3.learnPackage.Person;
import OOPS3.learnPackage.Teacher;

public class mainInPackage2 {
    public static void main(String[] args) {
        Teacher obj = new Teacher();
        obj.teacherClass=12;

        Person p =new Person();
        p.age=50;

        Person p2 = new Person();
        System.out.println(  p2.age
        );
    }
}

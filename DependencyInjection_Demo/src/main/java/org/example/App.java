package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //Constructor Dependency Injection
//       Student student = new Student(new Java());
/*
    This part is the dependency injection which we are doing manually but now no more
    to need to manually Spring will perform it automatically.
    //Setter Injection
       Course course = new DSA();
       student.setCourse(course);
*/
//         variable Dependency
        Student student = new Student();
        //this is variable dependency.
        student.course = new Java();
       student.study();

    }
}

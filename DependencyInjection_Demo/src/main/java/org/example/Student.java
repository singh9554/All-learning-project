package org.example;

public class Student {

//    private Course course;
    // Variable dependency -> In manual dependency make Course public or else it will not be available
//  to access from outside but in Spring core we don't have to make it public it will handle it by own automatically
    //By using reflection API to access Private variable.
     public Course course;
  /*
  * This programme will through null pointer exception as course as no object;
  * we have to give object to course
  * And this can be done by Dependency injection
  * perform dependency injection using setter injection.
  * */
    //Default constructor need to be created so that program won't show compiler error while creating
    //student object if no argument pass.
   public Student(){

   }
    //Constructor Injection
    public Student(Course course) {
        this.course = course;
    }

    //Setter Injection
    public void setCourse(Course course) {
        this.course = course;
    }

    public void study(){
        int start = course.enroll();

        if(start == 1){
            System.out.println("Journey Started...");
        }
        else{
            System.out.println("Payment Failed");
        }
    }
}

package studentManagementSystem;

import java.util.*;


    class studentDetails{
        int id;
        String name;
        int age;
        String course;

        static int studentCount = 0;


        studentDetails(int id, String name, int age, String course){
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        studentCount++;
    }

    public void getStudentDetails(){
        System.out.println("Enter Details");
        System.out.println("id" +id);
        System.out.println("Name" +name);
        System.out.println("Age" +age);
        System.out.println("Course" +course);
    }

    public void getStudentsCount(){
        System.out.println("Students Count is " + studentCount);

    }
    }
    public class Main { 
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            studentDetails Students[] = new studentDetails[n];

            for(int i =0; i < n; i++){
                System.out.println("---Enter the details-----");
                System.out.println("Enter the id: ");
                int id = sc.nextInt();
                System.out.println("Enter the Name:");
                String name = sc.next();
                System.out.println("Enter the Age:");
                int age = sc.nextInt();
                System.out.println("Enter the couse:");
                String course = sc.next();
                studentDetails[i] = new studentDetails(id, name, age, course);        
                }
        }
    

    }


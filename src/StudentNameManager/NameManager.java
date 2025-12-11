package StudentNameManager;

import java.util.*;

class Name{
    ArrayList<String> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addStudentName(){
        for(int i = 1; i <= 5; i ++){
            System.out.println("enter name: ");
            String input = sc.next();
            list.add(input);
        }
    }

    public void displayStudents(){
        System.out.println("Students List");
        for(String name : list){
            System.out.println(name);
        }

    }

    public void searchName(String inputName){
        if(list.contains(inputName)){
            System.out.println("found");
        }
        else{
            System.out.println("does not exist");
        }
    }

    public void removeName(int inputIndex){
        if(inputIndex>=0 && inputIndex< list.size()){
            list.remove(inputIndex);
            System.out.println("Successfully removed");
        }
        else{
            System.out.println("Index not found");
        }
    }

    public ArrayList<String> updatedList(){
        return list;
    }
}

public class NameManager {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Name obj = new Name();
        
        while(true){
            System.out.println("---------Menu----------");
            System.out.println("1. Add students");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Updated List");
            System.out.println("6. Exit");
            System.out.println("Enter the option: ");

            int userChoice = sc.nextInt();

            switch(userChoice){
                case 1:
                    obj.addStudentName();
                    break;
                case 2:
                    obj.displayStudents();
                    break;
                case 3:
                    System.out.println("Enter Student Name: ");
                    String inputName = sc.next();
                    obj.searchName(inputName);
                    break;
                case 4:
                    try{
                        System.out.println("Enter Index num: ");
                        int inputIndex = sc.nextInt();
                        obj.removeName(inputIndex);
                    }catch(InputMismatchException e){
                        System.out.println("enter valid integer");
                        sc.nextLine();
                    }
                    break;
                case 5:
                    System.out.println(obj.updatedList());
                    break;
                case 6:
                    System.out.println("Exiting program----");
                    System.exit(0);
                default:
                    System.out.println("Invalid input");
            }
        }
    }
}

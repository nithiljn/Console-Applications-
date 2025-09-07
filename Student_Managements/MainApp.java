package Student_Managements;
import java.util.*;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		StudentManager mng= new StudentManager();
		boolean loop = true;
		
		while(loop) {
			System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. display all");
      
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Delete");
            System.out.println("6. Sort by Name");
            System.out.println("7. Sort by Marks");
            System.out.println("8. Display Top 3 Students");
            System.out.println("9. Calculate Average Marks");
            System.out.println("10.update by name");
            System.out.println("11.exit");
	
			int n = sc.nextInt();
			sc.nextLine();
			
			switch(n) {
			
			
			case 1:
			{
			    int ids = 0;
			    while (true) {
			        System.out.println("Enter the student id: ");
			        try {
			            ids = sc.nextInt();
			            break; // valid input, exit loop
			        } catch (InputMismatchException e) {
			            System.out.println("Invalid input! Please enter a valid integer for ID.");
			            sc.nextLine(); // clear the invalid input
			        }
			    }

			    sc.nextLine(); // clear leftover newline

			    String name;
			    while (true) {
			        System.out.println("Enter the student name: ");
			        name = sc.nextLine();
			        if (name.matches("^[A-Za-z ]+$")) {
			            break;
			        } else {
			            System.out.println("Invalid name! Please enter only alphabets (no numbers or special characters).");
			        }
			    }


			    int age = 0;
			    while (true) {
			        System.out.println("Enter the student age: ");
			        try {
			            age = sc.nextInt();
			            break;
			        } catch (InputMismatchException e) {
			            System.out.println("Invalid input! Please enter a valid integer for age.");
			            sc.nextLine();
			        }
			    }

			    double mark = 0;
			    while (true) {
			        System.out.println("Enter the student marks: ");
			        try {
			            mark = sc.nextDouble();
			            break;
			        } catch (InputMismatchException e) {
			            System.out.println("Invalid input! Please enter a valid number for marks.");
			            sc.nextLine();
			        }
			    }

			    sc.nextLine(); // clear leftover newline

			    mng.addStudents(new Students(ids, name, age, mark));
			    System.out.println("Student added successfully!");
			    break;
			}

			case 2:
			{
				mng.displayall();
				break;
			}
			case 3:
			{
				System.out.println("Enter the id of an Student to get details ");
				int id= sc.nextInt();
				Students s =mng.getDeatilsById(id);
				if(s==null) {
					System.out.println("There is no Student id  found on our database");
				}
				else {
					System.out.println(s);
				}
				
				break;
			}
			case 4:
			{
				System.out.println("Enter the name Student");
				String name = sc.nextLine();
				Students s = mng.searchByName(name);
				if(s==null) {
					System.out.println("There is no Student name found on our database");
				}
				else {
					System.out.println(s);
				}
				break;
				
			}
			case 5:
			{
				System.out.println("Enter the Student name");
				int num = sc.nextInt();
				 System.out.println(mng.DeleteStudentData(num));
				 break;
			}
			case 6:{
				System.out.println("Do you want to sort by name  true/false ");
				 boolean b=sc.nextBoolean();
				 if(b==true) {
					System.out.println(mng.sortByName());					 
				 }else {
					 System.out.println("Okay ..");
				 }
				 break;
				
			}
			case 7:
				
			{
				System.out.println("Do you want to sort by marks");
				boolean bo = sc.nextBoolean();
				if(bo == true) {
					System.out.println(mng.sortByMark());
				}
				else {
					 System.out.println("Okay ..");
				}
			}
			case 8:
			{
				System.out.println("top three are ");
				mng.topThree();
				break;
			}
			case 9:
			{
				 mng.calculateAverage();
				 break;
			}
			case 10:
				
			{
				System.out.println("Enter the name you want update ");
				String name = sc.nextLine();
				System.out.println("Ente the id ");
				int num = sc.nextInt();
				mng.Updatename(name, num);
				break;
			}
			case 11:{
				loop=false;
				System.out.println("Thank you ....");
			}
			
			}
		}
		
		
		
		
   }

}

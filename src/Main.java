import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	static class Student { 
		int id;
		String name;
		
		Student(int id, String name) { 
			this.id = id;
			this.name = name;
			
		}
		
		@Override
		
		public String toString() {
			
			return String.format("| %-3d | %-15s |", id, name);
			
		} 
		
	} 
	
	public static void main(String[] args) {
		
		ArrayList<Student> students = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		int choice;
		
		while (true) { //8
			
			System.out.println("\n1. Add Student");
			System.out.println("2. View Students");
			System.out.println("3. Search Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			
			choice = sc.nextInt();
			
			switch (choice) {
			
			case 1:
				
				System.out.print("Enter Student ID: ");
			    int id = sc.nextInt();
			    sc.nextLine();  // consume leftover newline

			    System.out.print("Enter Student Name: ");
			    String name = sc.nextLine();

			    students.add(new Student(id, name));
			    System.out.println("Student Added Successfully!");
			    
			    break;
				
			case 2:
				
				if (students.isEmpty()) {
			        System.out.println("Student Not Found.");
			    } 
				
				else {
			        for (int index = 0; index < students.size(); index++) {
			            students.get(index);
			            System.out.println(students.get(index));
			        }
			    }
				
				break;
				
			case 3:
				
				System.out.print("Enter Student ID: ");
			    id = sc.nextInt();
			    
			    boolean found = false;
			    
			    for (int index = 0; index < students.size(); index++) {
			    	
			    	if (students.get(index).id == id) {
			    		System.out.println(students.get(index));
			    		found = true;
			    		break;
			    	}
			    }
			    
			    if (!found) {
			    	System.out.println("Student Not Found.");
			    }
			    
				break;
				
			case 4:
				
				System.out.print("Enter Student ID: ");
				int idToDelete = sc.nextInt();
				
				found = false;
				
				for (int index = 0; index < students.size(); index++) {
					
					if (students.get(index).id == idToDelete) {
			    		System.out.println(students.remove(index));
			    		found = true;
			    		break;
			    		
					}
				}
				
				if (found) {
					System.out.println("Student Deleted Successfully");
				}
				
				else {
					System.out.println("Student Not Found.");
				}
				
				break;
				
			case 5:
				
				System.out.println("Exit System.");
				System.exit(0);
				return;
				
			default:
				System.out.println("Invalid choice!");
				
			} 
			
		}
		
	}
    
}

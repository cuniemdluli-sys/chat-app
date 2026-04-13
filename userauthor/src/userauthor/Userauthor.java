
package userauthor;
import java.util.Scanner;


public class Userauthor {
    public static final String data = "Userpartl.txt";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("l. Register\n2. Login\n3. Exit");
            System.out.println("Choose an option:");
            String choice= sc.nextLine(). trim();
            switch(choice){
                case "1":
                    register();
                   break;
                case "2":
                    login();
                case "3":
                    System.out.println("Goodbye");
                    return;
                default:
                    System.out.println("Invalid selection");
               
            }
        }
    }
    
private static void register(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter your username");
    String user = sc.nextLine();
    System.out.println("Please enter your username");
    
} 
private static void login(){
    Scanner sc =new Scanner(System.in);
    System.out.println("Please enter your password");
    String user = sc.nextLine();
    System.out.println("Please enter your password");
}
   
}
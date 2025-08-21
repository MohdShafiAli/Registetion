package Register;
import java.util.Scanner;
import java.sql.*;
public class MainClass {
    private static final String url="jdbc:mysql://localhost:3306/register";
    private static final String username="root";
    private static final String password1="root";
    public static void main(String argc[]){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        Scanner scanner=new Scanner(System.in);
        try{
            Connection connection=DriverManager.getConnection(url,username,password1);
            Login login=new Login(connection,scanner);
            SignUp signUp=new SignUp(connection,scanner);
            while(true){
                System.out.println("Enter eny choise");
                System.out.println("1.new registetion ");
                System.out.println("2.show all registered data");
                System.out.println("3.login if you already registered ");
                int choise=scanner.nextInt();
                switch (choise){
                    case 1:Login.addLogin();
                    break;
                    case 2:Login.loginshow();
                    break;
                    case 3:SignUp.Sign();
                    break;
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}

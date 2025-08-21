package Register;
import java.sql.*;
import java.util.Scanner;

public class Registerd {
   static private Connection connection;
   static private Scanner scanner;
    public SignUp(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;
    }
    public static void Sign(){
        String query="select * from data where email=? and password=?";
        try {
            System.out.println("Enter email : ");
            String email = scanner.next();
            System.out.println("Enter password : ");
            String password = scanner.next();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                System.out.println("your successfully logig \n start shoping");
            } else {
                System.out.println("your not register pleas register by cliking register");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}

package Register;
import java.util.Scanner;
import java.sql.*;
public class Login {
   static private Connection connection;
   static private Scanner scanner;
    public Login(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;
    }
    public static void addLogin(){
        System.out.println("Enter email : ");
        String email=scanner.next();
        System.out.println("Enter password : ");
        String password=scanner.next();

        try{
            String query= "insert into data values(?,?)";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setString(1,email);
            preparedStatement.setString(2,password);
            int effectedrows=preparedStatement.executeUpdate();
            if(effectedrows>0){
                System.out.println(" register successfully ");
            }
            else{
                System.out.println("registetion falled");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

    }
    public static void loginshow() {
        String query="select * from data ";
       try{
           PreparedStatement preparedStatement=connection.prepareStatement(query);
           ResultSet resultset=preparedStatement.executeQuery();
           int n=0;
           System.out.println("All registered data with email and passwords");
           while(resultset.next()){
               String email=resultset.getString("email");
               String password=resultset.getString("password");
               n++;
               System.out.println(n+" . "+email+" and "+password);
           }

       }catch(SQLException e){
           e.printStackTrace();
       }
    }
}

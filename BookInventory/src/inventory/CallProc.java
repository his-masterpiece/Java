package inventory;
import java.sql.*;
import java.util.concurrent.Callable;

public class CallProc {
    public static void main(String args[]) {
        String id, name, address, city;
        try {
            String str = "{call authors_info_prmtz(?, ?, ?, ?)";
            /*Initialize and load Type 4 JDBC driver*/
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            try (Connection con = DriverManager.getConnection("jdbc:sqlserver01; databaseName=Library; user=user1; password=password#1234"); CallableStatement cstmt = con.prepareCall(str);)
            /*Process the Stored procedure*/
            {
                cstmt.setString(1,"A001");

                cstmt.registerOutParameter(2,Types.VARCHAR);
                cstmt.registerOutParameter(2,Types.VARCHAR);
                cstmt.registerOutParameter(2,Types.VARCHAR);

                cstmt.execute();

            /*Retrieve authors information*/
            name = cstmt.getString(2);
            address = cstmt.getString(3);
            city = cstmt.getString(4);
            /*Display author information*/
            System.out.println("");
            System.out.println("Displaying Author Information");
            System.out.println("------------------------");
            System.out.println("First name: "+ name);
            System.out.println("Address: "+ address);
            System.out.println("City "+ city);

            }
        } catch (Exception e) {
            System.out.println("Error" + e);
        }
    }
}



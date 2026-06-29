
package database;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private Connection dbpointer;
    public DatabaseConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbpointer = DriverManager.getConnection("jdbc:mysql://localhost:3306/cryptopulse2","root","");

        }catch(ClassNotFoundException pepe){
            System.out.println("Hubo un error: "+ pepe.getMessage());

        }catch(SQLException pepe2){
            System.out.println("Hubo un error: "+ pepe2.getMessage());
        }
    }

    public DatabaseConnection(Connection connection) {
        this.dbpointer = connection;
    }
    
     public Connection getDbpointer() {
        return dbpointer;
    }

    public void setDbpointer(Connection dbpointer) {
        this.dbpointer = dbpointer;
    }
}

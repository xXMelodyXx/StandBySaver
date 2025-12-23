package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

    public Connection databaseLink;

    public Connection getConnection(){
        String databaseName = "standbysaverdb";
        String databaseUser = "root";
        String databasePassword = "challenge1";//Je password zetten van je localhost. Moet nog beter voor security
        String url = "jdbc:mysql://localhost:3306/" + databaseName;

        try{
            databaseLink = DriverManager.getConnection(url, databaseUser, databasePassword);


            //Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, databaseUser, databasePassword);

        }catch (Exception e){
            e.printStackTrace();
        }

        return databaseLink;
    }


}

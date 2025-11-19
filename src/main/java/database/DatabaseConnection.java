package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

    public Connection databaseLink;

    public Connection getConnection(){
        String databaseName = "standbysaverdb";
        String databaseUser = "root";
        String databasePassword = "";//Je password zetten van je localhost. Moet nog beter voor security
        String url = "jdbc:mysql://localhost:3306/" + databaseName;

        try{
           // Class.forName("com.mysql.cj.jdbc.Driver");
            databaseLink = DriverManager.getConnection(url, databaseUser, databasePassword);

        //Method that ChatGPT wrote so not everyone knows your password
//        try {
//            Properties props = new Properties();
//            props.load(getClass().getResourceAsStream("/application.properties"));
//
//            String url = props.getProperty("db.url");
//            String user = props.getProperty("db.user");
//            String pass = props.getProperty("db.pass");

            //Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, databaseUser, databasePassword);

        }catch (Exception e){
            e.printStackTrace();
        }

        return databaseLink;
    }


}

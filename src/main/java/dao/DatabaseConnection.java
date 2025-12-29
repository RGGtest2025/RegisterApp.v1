package dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;



public class DatabaseConnection {
	
	
	private static Properties props = new Properties();

    static {
        try (InputStream in=DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {

            props.load(in);
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	
	
	
	
	public Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(props.getProperty("db.url"),
	            props.getProperty("db.user"),
	            props.getProperty("db.password"));

	}
	
	
}

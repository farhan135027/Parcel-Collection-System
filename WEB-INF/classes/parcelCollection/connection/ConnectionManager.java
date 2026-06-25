package parcelCollection.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
	private static Connection con;
	
	private static final String DB_DRIVER = "com.mysql.jdbc.Driver";
	private static final String DB_CONNECTION ="jdbc:mysql://database/parcel_collection";
	private static final String DB_USER = "root";
	private static final String DB_PASSWORD = "password";
	
	public static Connection getConnection() {
		System.out.println(DB_CONNECTION);

		try {
			Class.forName(DB_DRIVER);
			
			try {
				con = DriverManager.getConnection(DB_CONNECTION, DB_USER, DB_PASSWORD);
			} catch(SQLException e) {
				e.printStackTrace();
			}
		} catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		return con;
	}
}

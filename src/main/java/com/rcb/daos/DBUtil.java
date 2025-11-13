package com.rcb.daos;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
	public static final Properties props = new Properties();
	private static volatile boolean initialized = false;

	private static synchronized void init() {
		if (initialized) return;
		try {	
			InputStream in = DBUtil.class.getResourceAsStream("db.properties");
			if (in == null) {
				in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
			}
			if (in == null) {
				throw new IllegalStateException("db.properties is not found on the classpath; tried /com/rcb/resources/db.properties and db.properties");
			}
			try (InputStream is = in) {
				props.load(is);
			}
			// Try to load the JDBC driver if present; if not, we'll surface a clear error when creating a connection.
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			}
			catch (ClassNotFoundException e) {
				// Don't wrap as ExceptionInInitializerError; let getConnection throw a descriptive exception later.
				// We log by rethrowing a runtime exception with a clear message.
				throw new IllegalStateException("JDBC Driver class not found. Make sure the JDBC driver JAR (e.g. MySQL Connector/J) is on the webapp classpath (WEB-INF/lib) or Tomcat's lib/).", e);
			}
			initialized = true;
		}
		catch (IOException e) {
			throw new IllegalStateException("Failed to load db.properties", e);
		}
	}

	public static Connection getConnection() throws SQLException{
		if (!initialized) {
			init();
		}
		String url = props.getProperty("db.url");
		String user = props.getProperty("db.username");
		String pass = props.getProperty("db.password");
		if (url == null || user == null) {
			throw new SQLException("Database configuration is incomplete: db.url or db.username is missing in db.properties");
		}
		return DriverManager.getConnection(url, user, pass);
	}
}
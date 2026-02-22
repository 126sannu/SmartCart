package com.dao;
import java.sql.Connection;
import java.sql.DriverManager;

public class JDBConnection 
{

  public static Connection getConnection() 
  {
	 Connection con = null;

	  try
		      
		{
		    Class.forName("com.mysql.cj.jdbc.Driver");

 con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/smartcart","root", "root" );

		            System.out.println("Database Connected Successfully");

		        } 
	  catch (Exception e) 
	  {
		            e.printStackTrace();
		        }

		        return con;
		    }
		
	}



package com.nt.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class SelectTest2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Connection conn=null;
        Statement st=null;
        ResultSet rs=null;
        String JOB="";
        try{
            String url="jdbc:mysql://localhost:3306/testdb";
            String userName="root";
            String password="Mohit@5500";
            System.out.println("Enter the jpob name:");
            JOB=sc.next();
            String query = "SELECT * FROM EMP WHERE JOB = '" + JOB +
                    "' AND JOB IN ('CLEKR','MANAGER','SALESWOMEN') ORDER BY JOB";
            conn=DriverManager.getConnection(url,userName,password);
            if(conn==null){
                System.out.println("Connection Unsuccessfull");
            }
            else{
                st=conn.createStatement();
                rs=st.executeQuery(query);
                while(rs.next()==true){
                    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
                }
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally {
            try{
                if(rs!=null) rs.close();
                if(st!=null) st.close();
                if(conn!=null) st.close();
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }



    }
}

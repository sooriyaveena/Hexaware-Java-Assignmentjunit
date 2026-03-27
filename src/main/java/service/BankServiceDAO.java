package service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.leanjunitassignment.com.leanjunitassignment.Bank;

import util.DbConnection;

public class BankServiceDAO {
	

	

	    public void addAccount(Bank b){
	        try(Connection con = DbConnection.getConnection()){
	            String q = "INSERT INTO Bank VALUES (?,?,?,?)";
	            PreparedStatement ps = con.prepareStatement(q);

	            ps.setString(1, b.getAccount());
	            ps.setString(2, b.getName());
	            ps.setString(3, b.getEmail());
	            ps.setInt(4, b.getBalance());

	            int rows= ps.executeUpdate();

	            if(rows > 0){
	                System.out.println("Account added successfully");
	            }
	        } catch (Exception e){
	            e.printStackTrace();
	        }
	    }

	    public boolean deposit(String account, int amount) {
	        try(Connection con = DbConnection.getConnection()){
	            String q = "UPDATE Bank SET balance = balance + ? WHERE account = ?";
	            PreparedStatement ps = con.prepareStatement(q);

	            ps.setInt(1, amount);
	            ps.setString(2, account);

	            int rows = ps.executeUpdate();
	            return rows > 0;

	        } catch(Exception e){
	            e.printStackTrace();
	        }
	        return false;
	    }

	    public boolean withdraw(String account, int amount) {
	        try(Connection con = DbConnection.getConnection()){
	            String sql = "UPDATE Bank SET balance = balance - ? WHERE account = ?";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setInt(1, amount);
	            ps.setString(2, account);

	            int r = ps.executeUpdate();
	            return r > 0;

	        } catch(Exception e){
	            e.printStackTrace();
	        }
	        return false;
	    }
	}


package com.leanjunitassignment.com.leanjunitassignment;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;

import org.junit.jupiter.api.*;

import service.BankServiceDAO;
import util.DbConnection;

public class TestBank {

    static BankServiceDAO dao;
    static Bank b;

    @BeforeAll
    static void testConnection(){
        Connection con = DbConnection.getConnection();
        assertNotNull(con);

        dao = new BankServiceDAO();
    }

    @BeforeEach
    void setup(){
        b = new Bank("ACC101", "Veena", "veena@gmail.com", 2000);
        dao.addAccount(b);
    }

    @Test
    void testAddAccount(){
        Bank newAcc = new Bank("ACC102", "Test", "test@gmail.com", 1800);
        dao.addAccount(newAcc);

        assertTrue(newAcc.getBalance() >= 1500);
    }

    @Test
    void testDeposit(){
        boolean result = dao.deposit("ACC101", 500);
        assertTrue(result);
    }

    @Test
    void testWithdraw(){
        boolean result = dao.withdraw("ACC101", 200);
        assertTrue(result);
    }

    @AfterEach
    void cleanup(){
        System.out.println("Cleaned");
    }

    @AfterAll
    static void closeConnection(){
        System.out.println("Connection Closed");
    }
}
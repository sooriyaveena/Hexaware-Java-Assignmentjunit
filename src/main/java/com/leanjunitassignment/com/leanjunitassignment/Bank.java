package com.leanjunitassignment.com.leanjunitassignment;

public class Bank {
    String account;
    String name;
    String email;
    int balance;
    public Bank() {}

    public Bank(String account, String name, String email, int balance) {
        this.account = account;
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
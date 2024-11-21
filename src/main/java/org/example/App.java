package org.example;

public class App {
    public static void main(String[] args) {
        DatabaseManager dbManager = new DatabaseManager(
                "jdbc:mysql://localhost:3306/mi_base",
                "root",
                "root");

        dbManager.createTable();
        dbManager.insertData();
        dbManager.queryData();
        dbManager.close();
    }
}

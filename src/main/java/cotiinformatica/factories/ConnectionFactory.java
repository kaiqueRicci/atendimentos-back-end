package cotiinformatica.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {


    public Connection openConnection() throws Exception {
        return DriverManager.getConnection
                ("jdbc:postgresql://localhost:5434/bd-atendimentos", "coti", "coti");
    }
}

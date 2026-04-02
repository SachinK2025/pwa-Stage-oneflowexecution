package demo.new_util;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DBUtility {
    private Connection connection;
    private Statement statement;
    private ResultSet resultSet;

    public DBUtility() {
        // Constructor for initializing DBUtility class
    }

    public void createConnection() throws SQLException {
        switch (EnvReader.getEnv("DB_TYPE")) {
            case "oracle":
                connection = DriverManager.getConnection(EnvReader.getEnv("ORACLE_URL"),
                        EnvReader.getEnv("ORACLE_USERNAME"),
                        EnvReader.getEnv("ORACLE_PASSWORD"));
                break;
            case "mysql":
                // Create connection for MySQL
                break;
            default:
                connection = null;
        }
    }

    public List<Map<Object, Object>> executeQuery(String query) throws SQLException {
        statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        resultSet = statement.executeQuery(query);

        ResultSetMetaData metaData = resultSet.getMetaData();
        int numberOfColumns = metaData.getColumnCount();

        List<Map<Object, Object>> data = new ArrayList<>();

        while (resultSet.next()) {
            Map<Object, Object> map = new HashMap<>();
            for (int i = 1; i <= numberOfColumns; i++) {
                map.put(metaData.getColumnName(i), resultSet.getObject(i));
            }
            data.add(map);
        }

        return data;
    }

    public void close() throws SQLException {
        if (statement != null) {
            statement.close();
        }
        if (connection != null) {
            connection.close();
        }
        if (resultSet != null) {
            resultSet.close();
        }
    }
}

package com.khresna.util;
// khresna 2572032
import java.sql.SQLException;
import java.util.List;

public interface DAOServices<T> {
    List<T>  fetchAll() throws SQLException,ClassNotFoundException;
}

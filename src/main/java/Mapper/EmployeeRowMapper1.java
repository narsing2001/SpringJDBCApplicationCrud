package Mapper;

import beans.Employee;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeRowMapper1  implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee employee1 = new Employee(rs.getInt("rollNo"), rs.getString("name"), rs.getFloat("marks"));

        return employee1;
    }
}
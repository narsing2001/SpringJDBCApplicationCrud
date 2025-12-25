package Mapper;

import beans.Employee;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

 public class EmployeeRowMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee employee = new Employee();
        employee.setRollNo(rs.getInt("rollNo"));
        employee.setName(rs.getString("name"));
        employee.setMarks(rs.getFloat("marks"));
        return employee;
    }
}

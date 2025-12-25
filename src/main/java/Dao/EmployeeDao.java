package Dao;
import Mapper.EmployeeRowMapper1;
import beans.Employee;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class EmployeeDao {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insert(Employee emp) {
        String sql = "INSERT INTO EMPLOYEE (rollNo, name, marks) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,emp.getRollNo(),emp.getName(), emp.getMarks());
    }

    public int update(Employee emp) {
        String sql = "UPDATE EMPLOYEE SET marks = ? WHERE rollNo = ?";
        return jdbcTemplate.update(sql,emp.getMarks(),emp.getRollNo());
    }

    public int delete(int rollNo) {
        String sql ="DELETE FROM EMPLOYEE WHERE rollNo = ?";
        return jdbcTemplate.update(sql, rollNo);
    }

    public List<Employee> getAll() {
        String sql = "SELECT * FROM EMPLOYEE";
        return jdbcTemplate.query(sql, new EmployeeRowMapper1());
    }
}

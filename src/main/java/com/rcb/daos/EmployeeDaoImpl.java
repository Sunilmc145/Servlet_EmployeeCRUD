package com.rcb.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



import com.rcb.models.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public List<Employee> findAll() {
		String sql = "SELECT id, name, email, salary, department, created_at FROM employees ORDER  BY id DESC;";
		List<Employee> elist = new ArrayList<Employee>();
		try (
			Connection conn = DBUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
		) {
			while (rs.next()) {
				elist.add(mapRow(rs));
			}
		}
		catch(SQLException e) {
			throw new RuntimeException(e);
		}
		return elist;

	}

	@Override
	public Optional<Employee> findById(Integer id) {
		String sql = "SELECT id, name, email, salary, department, created_at FROM employees WHERE id = ?;";
		try (
			Connection conn = DBUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
		) {
			ps.setInt(1,id);
			try (ResultSet rs = ps.executeQuery()) {
				if(rs.next()) {
					return Optional.of(mapRow(rs));
				}
			}
		}
		catch(SQLException e) {
			throw new RuntimeException(e);
		}
		return Optional.empty();
	}

	@Override
	public int insert(Employee e) {
		String sql = "INSERT INTO employees (name, email, salary, department) VALUES (?,?,?,?);";
		int rows = 0;
		try (
			Connection conn = DBUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
		) {
			ps.setString(1, e.getName());
			ps.setString(2, e.getEmail());
			ps.setDouble(3, e.getSalary());
			ps.setString(4, e.getDepartment());
			rows = ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys != null && keys.next()) {
					e.setId(keys.getInt(1));
				}
			}
		}
		catch(SQLException ex) {
			throw new RuntimeException(ex);
		}
		return rows;
	}

	@Override
	public int update(Employee e) {
		String sql = "UPDATE employees SET name =?, email =? , salary =? , department =? where id =?;";
		int rows = 0;
		try (
			Connection conn = DBUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)
		) {
			ps.setString(1, e.getName());
			ps.setString(2, e.getEmail());
			ps.setDouble(3, e.getSalary());
			ps.setString(4, e.getDepartment());
			ps.setInt(5,e.getId());
			rows = ps.executeUpdate();
		}
		catch (SQLException ex) {
			throw new RuntimeException(ex);
		}
		return rows;
	}

	@Override
	public int delete(Integer id) {
		String sql = "DELETE FROM employees WHERE id=?;";
		int rows = 0;
		try (
			Connection conn = DBUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)
		) {
			ps.setInt(1, id);
			rows = ps.executeUpdate();
		}
		catch(SQLException ex) {
			throw new RuntimeException(ex);
		}
		return rows;
	}

	private Employee mapRow(ResultSet rs)throws SQLException{
		Employee e = new Employee();
		e.setId(rs.getInt("id"));
		e.setName(rs.getString("name"));
		e.setEmail(rs.getString("email"));
		Double salary = rs.getDouble("salary");
		e.setSalary(salary != null ? salary : 0.0);
		e.setDepartment(rs.getString("department"));
		Timestamp ts = rs.getTimestamp("created_at");
		e.setCreatedAt(ts != null ? ts.toLocalDateTime() : LocalDateTime.now());
		return e;
	} 

}
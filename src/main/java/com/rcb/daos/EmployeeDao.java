package com.rcb.daos;

import java.util.List;
import java.util.Optional;

import com.rcb.models.Employee;

public interface EmployeeDao {
	List<Employee> findAll();
	Optional<Employee> findById(Integer id);
	int insert(Employee e);
	int update(Employee e);
	int delete(Integer id);
}

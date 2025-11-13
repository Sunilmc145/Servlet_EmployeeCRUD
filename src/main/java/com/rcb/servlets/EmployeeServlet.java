package com.rcb.servlets;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import com.rcb.daos.EmployeeDaoImpl;
import com.rcb.models.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name="EmployeeServlet", urlPatterns = {"/employees", "/employees/new", 
		"/employees/edit", "/employees/delete","/employees/view", "/employees/update",
"/employees/insert"})
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private EmployeeDaoImpl dao;
	@Override
	public void init() throws ServletException{
		this.dao = new EmployeeDaoImpl();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws 
	ServletException, IOException {
		req.setCharacterEncoding("UTF-8");//optional
		resp.setCharacterEncoding("UTF-8");//optional
		String path  = req.getServletPath();
		switch(path) {
		case "/employees":
			listEmployees(req, resp);
			break;
		case "/employees/new":
			showForm(req, resp, null);
			break;
		case "/employees/edit":
			editForm(req, resp);
			break;
		case "/employees/delete":
			deleteEmployee(req, resp);
			break;
		case "/employees/view":
			viewEmployee(req, resp);
			break;

		}
	}

	private void listEmployees(HttpServletRequest req, HttpServletResponse resp) throws ServletException, 
	IOException {
		List<Employee> employees;
		try {
			employees = dao.findAll();
			req.setAttribute("employees", employees);
		}
		catch(Exception ex) {
			// Log to server logs and forward a readable error to the JSP so the page can show diagnostics
			ex.printStackTrace();
			req.setAttribute("error", "Failed to load employees: " + ex.getMessage());
			// ensure we still forward an empty list to avoid NPE in JSP
			employees = new ArrayList<>();
			req.setAttribute("employees", employees);
		}
		req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
	}

	private void showForm(HttpServletRequest req, HttpServletResponse resp, Employee e) throws ServletException, IOException {
		req.setAttribute("employee", e);
		req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp); 
	}

	private void editForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String idString = req.getParameter("id");
		if(idString == null) {
			resp.sendRedirect(req.getContextPath()+"/employees");
			return;
		}

		int id = Integer.parseInt(idString);
		Optional<Employee> emp = dao.findById(id);
		if(emp.isPresent()) {
			showForm(req, resp, emp.get());
		}
		else {
			resp.sendRedirect(req.getContextPath()+"/employees");
		}
		
	}

	private void deleteEmployee(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String idStr = req.getParameter("id");
		if(idStr != null) {
			dao.delete(Integer.parseInt(idStr));
		}
		else {
			resp.sendRedirect(req.getContextPath()+"/employees");
		}
	}

	private void viewEmployee(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String idStr = req.getParameter("id");
		if(idStr == null) {
			resp.sendRedirect(req.getContextPath()+"/employees");
			return;
		}
		int id = Integer.parseInt(idStr);
		Optional<Employee> emp = dao.findById(id);
		if(emp.isPresent()) {
			req.setAttribute("employee", emp.get());
			req.getRequestDispatcher("/WEB-INF/views/view.jsp").forward(req, resp);
		}
		else {
			resp.sendRedirect(req.getContextPath()+"/employees");
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws 
	ServletException, 
	IOException {

		req.setCharacterEncoding("UTF-8");//optional
		resp.setCharacterEncoding("UTF-8");//optional
		String path = req.getServletPath();
		switch(path) {
		case "/employees/insert":
			insertEmployee(req, resp);
			break;
		case "/employees/update":
			updateEmployee(req,resp);
			break;
		default:
			resp.sendError(HttpServletResponse.SC_NOT_FOUND);
		}

	}

	private void insertEmployee(HttpServletRequest req, HttpServletResponse resp) throws 
	ServletException, 
	IOException {
		Employee e = bindEmployee(req);
		dao.insert(e);
		resp.sendRedirect(req.getContextPath() + "/employees");
	}

	private Employee bindEmployee(HttpServletRequest req) {
		String name = trim(req.getParameter("name"));
		String email = trim(req.getParameter("email"));
		String salstr = trim(req.getParameter("salary"));
		Double salary = 0.0;
		try {
			if(salstr != null && !salstr.isBlank()) {
				salary = Double.parseDouble(salstr);
			}
		}
		catch(NumberFormatException ex) {
			throw new RuntimeException(ex);
		}
		String depart = trim(req.getParameter("department"));

		Employee e = new Employee();
		e.setName(name);
		e.setEmail(email);
		e.setSalary(salary);
		e.setDepartment(depart);
		return e;
	}

	private String trim(String s) {
		return s == null ?null : s.trim();
	}

	private void updateEmployee(HttpServletRequest req, HttpServletResponse resp) throws 
	ServletException, 
	IOException {
		String idstr = req.getParameter("id");
		if(idstr  == null) {
			resp.sendRedirect(req.getContextPath() + "/employees");
			return;
		}
		Employee e = bindEmployee(req);
		e.setId(Integer.parseInt(idstr));
		dao.update(e);
		resp.sendRedirect(req.getContextPath() + "/employees");
	}
}
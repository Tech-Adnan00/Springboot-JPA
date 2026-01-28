package com.crud;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.crud.dao.EmployeeRepository;
import com.crud.entities.Employee;

@SpringBootApplication
public class CrudJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CrudJpaApplication.class, args);
		EmployeeRepository employeeRepository = context.getBean(EmployeeRepository.class);

		// 1.insert data
		/*
		 * Employee employee = new Employee(); employee.setName("Adnan");
		 * employee.setAddress("basti");
		 * 
		 * Employee employee1 = new Employee(); employee1.setName("Sharukh");
		 * employee1.setAddress("Rashni");
		 * 
		 * List<Employee> list = List.of(employee, employee1); Iterable<Employee>
		 * saveAll = employeeRepository.saveAll(list); saveAll.forEach(data -> {
		 * System.out.println(data); });
		 */

		/*
		 * List<Employee> list=new ArrayList<>(); list.add(employee);
		 * list.add(employee1); Iterable<Employee> saveAll2 =
		 * employeeRepository.saveAll(list); for (Employee employee2 : saveAll2) {
		 * System.out.println(saveAll2); }
		 * 
		 * 
		 * List<Employee> list=new ArrayList<>(); list.add(employee);
		 * list.add(employee1); Iterable<Employee> saveAll3 =
		 * employeeRepository.saveAll(list); Iterator<Employee> iterator =
		 * saveAll3.iterator(); while (iterator.hasNext()) { Employee employee3 =
		 * (Employee) iterator.next(); System.out.println(employee3); }
		 */

		// 2.Update operation
		/*
		 * Optional<Employee> byId = employeeRepository.findById(2); Employee employee2
		 * = byId.get(); employee2.setName("Rayyan"); employee2.setAddress("semriyawa");
		 * Employee update = employeeRepository.save(employee2);
		 * System.out.println(update);
		 */
		// 3. Get All Element
		/*
		 * Iterable<Employee> all = employeeRepository.findAll(); for (Employee
		 * employee3 : all) { System.out.println(all); }
		 */

		// 4.Get Element By Id
		/*
		 * Optional<Employee> byId2 = employeeRepository.findById(2);
		 * System.out.println(byId2);
		 */ 
		// 5.deleted By Id
		/*
		 * employeeRepository.deleteById(2); System.out.println("Deleted");
		 */
		/*
		 * // 6.deleted all Iterable<Employee> all2 = employeeRepository.findAll();
		 * employeeRepository.deleteAll(all2);
		 */
        
		
		List<Employee> byName = employeeRepository.findByName("adnan");
		byName.forEach(e->System.out.println(e));
		
		List<Employee> byNameAndAddress = employeeRepository.findByNameAndAddress("adnan", "basti");
		byNameAndAddress.forEach(e->System.out.println(e));
	}

}

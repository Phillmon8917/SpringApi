package net.javaguides.springboot.repository;

import net.javaguides.springboot.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    //Contains all the crud methods related to the database

}

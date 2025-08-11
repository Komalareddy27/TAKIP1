package com.TATA._STRIVE.TAKIP;

import com.TATA._STRIVE.TAKIP.Entity.CEO;
import com.TATA._STRIVE.TAKIP.Entity.Employee;
import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TakipApplication{

	public static void main(String[] args) {
		SpringApplication.run(TakipApplication.class, args);
	}
	@Autowired
	private CEORepository ceoRepository;
	@Autowired
	private ManagerRepository managerRepository;
  @Autowired
	private EmployeeRepository employeeRepository;
  @Autowired
	private AttendanceRepository attendanceRepository;
  @Autowired
   private ClientRepository clientRepository;
  @Autowired
	private ProjectRepository projectRepository;

}

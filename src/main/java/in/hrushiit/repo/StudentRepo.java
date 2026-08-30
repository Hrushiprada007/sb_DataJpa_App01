 package in.hrushiit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.hrushiit.entity.Student;

public interface StudentRepo extends JpaRepository<Student ,Integer> {
	
	
	

}

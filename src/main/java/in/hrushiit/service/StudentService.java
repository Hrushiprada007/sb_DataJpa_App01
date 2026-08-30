package in.hrushiit.service;

import java.util.List;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.hrushiit.entity.Student;
import in.hrushiit.repo.StudentRepo;

@Service
public class StudentService {
	private static final int pageSize = 3;
	private StudentRepo studentrepo;
	
	public StudentService(StudentRepo studentrepo) {
		this.studentrepo = studentrepo;
	}
	public void saveStudent() {
		Student std1 = new Student();
		std1.setStdId(103);
		std1.setStdName("Pratismaya");
		std1.setStdEmail("pratismaya@gmail.com");
		std1.setStdPhoneno("9238561456");
		studentrepo.save(std1);
	}
	public void getStuds() {
//		List<Student> allstd = studentrepo.findAll(Sort.by("stdName").ascending());
		List<Student> allstd = studentrepo.findAll(Sort.by("stdName").descending());
		allstd.forEach(System.out::println);
	}
	public void getStudespage(int pageNum) {
		Pageable page = PageRequest.of(pageNum-1,pageSize);
		
		Page<Student> studes= studentrepo.findAll(page);
		
		studes.get().forEach(System.out::println);
	}
	
	//Using Query By Example
	
	public void getStdWithQBE(Student std) {
		Example<Student> std1 = Example.of(std);
		List<Student> stds = studentrepo.findAll(std1);
		stds.forEach(System.out::println);
	}
		
		
	}



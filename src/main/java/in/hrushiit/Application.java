package in.hrushiit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.hrushiit.entity.Student;
import in.hrushiit.service.StudentService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =SpringApplication.run(Application.class, args);
		StudentService sver=context.getBean(StudentService.class);
		//sver.saveStudent();
		//sver.getStuds();
		
		//PAGINATION
		
		//sver.getStudespage(1);
		//sver.getStudespage(2);
		
		//QUERY BY EXAMPLE
		
		//sver.getStdWithQBE();
		Student st1 = new Student();
		//st1.setStdName("Avisek");
		st1.setStdId(104);
		st1.setStdName("Avisek");
		sver.getStdWithQBE(st1);
	}

}

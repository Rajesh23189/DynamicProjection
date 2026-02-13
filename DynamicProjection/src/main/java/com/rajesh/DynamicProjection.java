package com.rajesh;


import com.rajesh.Services.VaccineService;
import com.rajesh.View.ResultView1;
import com.rajesh.View.ResultView2;
import com.rajesh.View.ResultView3;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;

@SpringBootApplication
public class DynamicProjection {

	public static void main(String[] args) {

		ConfigurableApplicationContext container
		 = SpringApplication.run(DynamicProjection.class, args);

		VaccineService vaccineService = container.getBean(VaccineService.class);


		//In ResultView2 We get Name , Cost ,  CompanyName
		List<ResultView2> list = vaccineService.fetchByCostLessThan(650.23, ResultView2.class);
		list.forEach(vaccine -> System.out.println(vaccine.getVaccineCompany()+" "+vaccine.getVaccineName()+" "+vaccine.getCost()));


		//In ResultView2 We get Name , Cost ,  CompanyName , id
		List<ResultView3> list1 = vaccineService.fetchByCostLessThan(750.23, ResultView3.class);
		list1.forEach(vaccine -> System.out.println(vaccine.getVaccineCompany()+" "+vaccine.getVaccineName()+" "+vaccine.getCost()+vaccine.getCost()));

		//In ResultView1 we get Name  ,  CompanyName
		List<ResultView1> list2 = vaccineService.fetchByCostLessThan(550.23, ResultView1.class);
		list2.forEach(vaccine -> System.out.println(vaccine.getVaccineCompany()+" "+vaccine.getVaccineName()));



	}

}

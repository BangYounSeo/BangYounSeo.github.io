package com.exe.springmybatis;

import java.util.List;

import org.springframework.context.support.GenericXmlApplicationContext;

public class CustomMain {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext context = 
				new GenericXmlApplicationContext("app-context.xml");
		
		CustomDAO dao = (CustomDAO)context.getBean("customDAO"); //dao의 객체를 받아냄
		
		CustomDTO dto;
		
		/*
		// insert
		dto = new CustomDTO();
		
		dto.setId(555);
		dto.setName("무덕이");
		dto.setAge(32);
		
		dao.insertData(dto);
		
		System.out.println("insert 완료!!");
		
		
		
		//select
		List<CustomDTO> lists = dao.getLists();
		
		for(CustomDTO vo : lists) {
			System.out.printf("%d %s %d\n",
					vo.getId(), vo.getName(), vo.getAge());
		}
		
		System.out.println("select 완료!!");
		
		
		// 하나의 데이터 select
		dto = dao.getReadData(222);
		
		// 출력
		if(dto!=null) {
			System.out.printf("%d %s %d\n",
					dto.getId(), dto.getName(), dto.getAge());
		}
		
		System.out.println("하나의 select 완료!!");
		*/
		
		/*
		// update
		dto = new CustomDTO();
		
		dto.setId(444);
		dto.setName("서예지");
		dto.setAge(32);
		
		dao.updateData(dto);
		
		System.out.println("update 완료!!!");
		*/
		
		/*
		// delete
		dao.deleteData(444);
		
		System.out.println("delete 완료!!");
		*/
		
	}
	
	
	
	
	
	
	

}

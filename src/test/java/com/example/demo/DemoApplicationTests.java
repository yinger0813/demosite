package com.example.demo;


import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;

//import com.example.service.IUserService;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Mapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import javax.sql.DataSource;
//import com.example.service.IUserService;

@SpringBootTest
class DemoApplicationTests {

//JPA
//	@Resource
////  AccountRepository repository;
//	DataSource source;
//@Resource
//private IUserService service;
//	@Test
//	void contextLoads() {
//		System.out.println(service.query().list());
//
//	}
//===================================测试自动生成代码功能
//	@Test
//	void contextLoads() {
//		FastAutoGenerator
//				.create(new DataSourceConfig.Builder(source))
//				.globalConfig(builder -> {
//					builder.author("eric");              //作者信息，一会会变成注释
//					builder.commentDate("2025-06-21");  //日期信息，一会会变成注释
//					builder.outputDir("src/main/java"); //输出目录设置为当前项目的目录
//							//打包设置，这里设置一下包名就行，注意跟我们项目包名设置为一致的
//
//				})
//				.packageConfig(builder -> builder.parent("com.example"))
//				.strategyConfig(builder -> {
//							//设置为所有Mapper添加@Mapper注解
//							builder
//									.mapperBuilder()
//									.mapperAnnotation(Mapper.class)
//									.build();
//				})
//				.execute();
//	}

//===================================测试自动生成代码功能

//	@Test
//	void contextLoads() {
////		repository.findAllByUsernameLike("%红%").forEach(System.out::println);
//		repository.deleteById(1);
//
//	}


	//JPA ADD

//	@Test
//	void contextLoads() {
//		Account account = new Account();
//		account.setUsername("小红");
//		account.setPassword("1234567");
//		System.out.println(repository.save(account).getId());   //使用save来快速插入数据，并且会返回插入的对象，如果存在自增ID，对象的自增id属性会自动被赋值，这就很方便了
//	}

	//jdbc测试
//	@Resource
//	JdbcTemplate template;

	//查寻
//	@Test
//	void contextLoads() {
//		Map<String, Object> map = template.queryForMap("select * from user where id = ?", 1);
//		System.out.println(map);
//	}


	// 插入
//	@Test
//	void contextLoads() {
//		int update = template.update("insert into user values(3, 'admin1', '11', '4')");
//		System.out.println("更新了 "+update+" 行");
//	}

// 发邮件测试
//	@Autowired
//	JavaMailSender sender;
//
//	@Test
//	void contextLoads() {
//		//SimpleMailMessage是一个比较简易的邮件封装，支持设置一些比较简单内容
//		SimpleMailMessage message = new SimpleMailMessage();
//		//设置邮件标题
//		message.setSubject("恭喜你当选总统成功");
//		//设置邮件内容
//		message.setText("XXX您好，恭喜你当选总统成功。");
//		//设置邮件发送给谁，可以多个，这里就发给你的QQ邮箱
//		message.setTo("zgf@lzm.net");
//		//邮件发送者，这里要与配置文件中的保持一致
//		message.setFrom("zgf@lzm.net");
//		//OK，万事俱备只欠发送
//		sender.send(message);
//	}

}

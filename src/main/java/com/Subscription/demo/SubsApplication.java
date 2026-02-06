package com.Subscription.demo;

import com.Subscription.demo.Models.Subscription;
import com.Subscription.demo.Models.User;
import com.Subscription.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SubsApplication{
	public static void main(String[] args) {
		SpringApplication.run(SubsApplication.class, args);
	}

}


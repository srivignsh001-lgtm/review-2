package com.smartcampus.eventmgmt;

import com.smartcampus.eventmgmt.model.Event;
import com.smartcampus.eventmgmt.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class SmartCampusEventMgmtApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartCampusEventMgmtApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(EventRepository repository) {
        return (args) -> {
            repository.saveAll(List.of(
                new Event(null, "AI & Robotics Workshop", "Deep dive into future tech with hands-on robotics sessions.", LocalDateTime.now().plusDays(10), "Block Auditorium", "Computer Science", "Workshop", 15, 50),
                new Event(null, "Innovative Management", "A seminar on modern leadership and agile management practices.", LocalDateTime.now().plusDays(15), "Management Hall A", "Management", "Seminar", 10, 100),
                new Event(null, "Annual Tech Fest 2026", "The biggest electronics and hardware fest of the year.", LocalDateTime.now().plusDays(40), "Main Campus Ground", "Electronics", "Fest", 25, 500),
                new Event(null, "Cloud Computing Trends", "Webinar on AWS, Azure and the future of serverless.", LocalDateTime.now().plusDays(5), "Virtual (Zoom Link)", "Computer Science", "Webinar", 5, 200)
            ));
        };
    }
}

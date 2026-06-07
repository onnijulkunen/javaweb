package com.example;

import com.example.entities.FourthEntity;
import com.example.entities.MyEntity;
import com.example.entities.SecondEntity;
import com.example.entities.ThirdEntity;
import com.example.entities.User;
import com.example.repositories.FourthEntityRepository;
import com.example.repositories.MyEntityRepository;
import com.example.repositories.SecondEntityRepository;
import com.example.repositories.ThirdEntityRepository;
import com.example.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class DataGenerator implements CommandLineRunner {

    private final MyEntityRepository myEntityRepository;
    private final SecondEntityRepository secondEntityRepository;
    private final ThirdEntityRepository thirdEntityRepository;
    private final FourthEntityRepository fourthEntityRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataGenerator(MyEntityRepository myEntityRepository,
                         SecondEntityRepository secondEntityRepository,
                         ThirdEntityRepository thirdEntityRepository,
                         FourthEntityRepository fourthEntityRepository,
                         UserRepository userRepository,
                         PasswordEncoder passwordEncoder) {
        this.myEntityRepository = myEntityRepository;
        this.secondEntityRepository = secondEntityRepository;
        this.thirdEntityRepository = thirdEntityRepository;
        this.fourthEntityRepository = fourthEntityRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Create Users
        User admin = new User();
        admin.setUsername("admin");
        admin.setHashedPassword(passwordEncoder.encode("admin123"));
        admin.setRoles(Set.of(User.Role.ADMIN));
        userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setHashedPassword(passwordEncoder.encode("user123"));
        user.setRoles(Set.of(User.Role.USER));
        userRepository.save(user);

        // Create FourthEntity instances first since MyEntity depends on them
        FourthEntity fourthA = new FourthEntity();
        fourthA.setStatus("Active");
        FourthEntity fourthB = new FourthEntity();
        fourthB.setStatus("Inactive");
        fourthEntityRepository.saveAll(List.of(fourthA, fourthB));

        // Create MyEntity instances
        MyEntity myEntity1 = new MyEntity();
        myEntity1.setName("Company A");
        myEntity1.setEmail("contact@companya.com");
        myEntity1.setPhoneNumber("123-456-7890");
        myEntity1.setAddress("1 Tech Park");
        myEntity1.setCity("Metropolis");
        myEntity1.setFourthEntities(Set.of(fourthA));
        myEntityRepository.save(myEntity1);

        MyEntity myEntity2 = new MyEntity();
        myEntity2.setName("Organization B");
        myEntity2.setEmail("info@orgb.org");
        myEntity2.setPhoneNumber("987-654-3210");
        myEntity2.setAddress("2 Innovation Ave");
        myEntity2.setCity("Gotham");
        myEntity2.setFourthEntities(Set.of(fourthA, fourthB));
        myEntityRepository.save(myEntity2);
        
        MyEntity myEntity3 = new MyEntity();
        myEntity3.setName("Startup C");
        myEntity3.setEmail("hello@startupc.io");
        myEntity3.setPhoneNumber("555-555-5555");
        myEntity3.setAddress("3 Enterprise Way");
        myEntity3.setCity("Star City");
        myEntity3.setFourthEntities(Set.of(fourthB));
        myEntityRepository.save(myEntity3);

        // Create SecondEntity (1:1)
        SecondEntity second1 = new SecondEntity();
        second1.setDescription("Details for Company A");
        second1.setNote("This is a note for Company A.");
        second1.setPriority(5);
        second1.setCategory("Internal");
        second1.setStatus("In Progress");
        second1.setMyEntity(myEntity1);
        secondEntityRepository.save(second1);

        SecondEntity second2 = new SecondEntity();
        second2.setDescription("Details for Organization B");
        second2.setNote("This is a note for Organization B.");
        second2.setPriority(8);
        second2.setCategory("External");
        second2.setStatus("Completed");
        second2.setMyEntity(myEntity2);
        secondEntityRepository.save(second2);

        // Create ThirdEntity (1:N)
        ThirdEntity third1 = new ThirdEntity();
        third1.setItemName("Project Alpha");
        third1.setSku("PA-001");
        third1.setPrice(100.0);
        third1.setStockQuantity(10);
        third1.setManufacturer("ACME Corp");
        third1.setMyEntity(myEntity1);
        
        ThirdEntity third2 = new ThirdEntity();
        third2.setItemName("Project Beta");
        third2.setSku("PB-001");
        third2.setPrice(200.0);
        third2.setStockQuantity(20);
        third2.setManufacturer("Globex Inc.");
        third2.setMyEntity(myEntity1);

        ThirdEntity third3 = new ThirdEntity();
        third3.setItemName("Project Gamma");
        third3.setSku("PG-001");
        third3.setPrice(300.0);
        third3.setStockQuantity(30);
        third3.setManufacturer("Stark Industries");
        third3.setMyEntity(myEntity2);
        thirdEntityRepository.saveAll(List.of(third1, third2, third3));
    }
}

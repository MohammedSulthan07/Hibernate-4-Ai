package com.hibernate.crud;

import java.util.List;
import java.util.Scanner;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.OwnerPetPrimaryKey;
import com.hibernate.crud.service.OwnerService;
import com.hibernate.crud.service.impl.OwnerServiceImpl;
import com.hibernate.crud.util.InputUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
public class App implements CommandLineRunner {
    private OwnerService ownerService;

    public App(OwnerService ownerService){
        this.ownerService=ownerService;
    }

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Petistaan");
                int menuOption = InputUtil.acceptMenuOption(sc);
                switch (menuOption) {
                    case 1:
                        OwnerDTO ownerDTO = InputUtil.acceptOwnerDetailsToSave(sc);
                        ownerService.saveOwner(ownerDTO);
                        System.out.println("Owner has been saved successfully.");
                        break;
                    case 2:
                        OwnerPetPrimaryKey ownerId = InputUtil.getOwnerPetPrimaryKey(sc);
                        ownerDTO = ownerService.findOwner(ownerId);
                        System.out.println("Owner has been fetched successfully.");
                        System.out.println(ownerDTO);
                        break;
                    case 3:
                        OwnerPetPrimaryKey ownerPetId = InputUtil.getOwnerPetPrimaryKey(sc);
                        String petName = InputUtil.acceptPetDetailsToUpdate(sc);
                        ownerService.updatePetDetails(ownerPetId, petName);
                        System.out.println("Pet details of owner have been updated successfully.");
                        break;
                    case 4:
                        ownerPetId = InputUtil.getOwnerPetPrimaryKey(sc);
                        ownerService.deleteOwner(ownerPetId);
                        System.out.println("Owner has been deleted successfully.");
                        break;
                    case 5:
                        List<OwnerDTO> owners = ownerService.findAllOwners();
                        for (OwnerDTO o : owners) {
                            System.out.println(o);
                        }
                        break;
                    default:
                        System.out.println("Invalid option entered.");
                }
            } while (InputUtil.wantToContinue(sc));

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}
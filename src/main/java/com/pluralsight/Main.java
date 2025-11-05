package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        //this is where I am adding to the array list:
        List<Person> people = new ArrayList<>();
        people.add(new Person("Luna", "Garcia"));
        people.add(new Person("Mateo", "Lopez"));
        people.add(new Person("Sofia", "Reyes"));
        people.add(new Person("Isabella", "Martinez"));
        people.add(new Person("Diego", "Santos"));
        people.add(new Person("Camila", "Hernandez"));
        people.add(new Person("Valentina", "Perez"));
        people.add(new Person("Santiago", "Diaz"));
        people.add(new Person("Emilia", "Ruiz"));
        people.add(new Person("Julian", "Castro"));

        // Prompt the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim().toLowerCase();

        // Search appears
        List<Person> matches = new ArrayList<>();
        for (Person person : people) {
            if (person.getFirstName().toLowerCase().equals(searchName)
                    || person.getLastName().toLowerCase().equals(searchName)) {
                matches.add(person);
            }
        }

        // Step 4: Display matches
        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("Matches found:");
            for (Person match : matches) {
                System.out.println(match);
            }
            scanner.close();
        }

    }
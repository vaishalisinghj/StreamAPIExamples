package org.example;

import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static List<Person> getPeople() {
        return List.of(
        new Person("Vaishali", 26,Gender.FEMALE),
        new Person("Karan", 28,Gender.MALE),
        new Person("Antonio", 20, Gender.MALE),
        new Person("Alina Smith", 33, Gender.FEMALE),
        new Person("Helen White", 57, Gender.FEMALE),
        new Person("Alex Boz", 14, Gender.MALE),
        new Person("Jamie Goa", 99, Gender.MALE),
        new Person("Anna Cook", 7, Gender.FEMALE),
        new Person("Zelda Brown", 120, Gender.FEMALE)
        );
    }
    public static void main(String[] args) {

        List<Person> people = getPeople();

        // Imperative approach ❌ - You tell the system step-by-step instructions
   /*
        List<Person> female = new ArrayList<>();

        for(Person person : people) {
            if(person.getGender() == Gender.FEMALE ) {
                female.add(person);
            }
        }

        System.out.println(female);*/

        // Declarative approach ✅ - You tell the system what result you want

        //filter
        List<Person> females = people.stream()
                        .filter(person -> person.getGender().equals(Gender.FEMALE))
                        .collect(Collectors.toList());


        //females.forEach(System.out::println);

        //Sort

        List<Person> sortedbyAge =  people.stream()
                        .sorted(Comparator.comparing(Person::getAge).reversed())
                        .collect(Collectors.toList());

        //sortedbyAge.forEach(System.out::println);

        //allMatch

       /* How it works internally
        Iterates through each person
        Applies condition: person.getAge() > 50*
        Stops early (short-circuit) if any element fails */

        boolean allMatchPeopleGreaterThan50  = people.stream()
                        .allMatch(person -> person.getAge() >50);
        //System.out.println(allMatchPeopleGreaterThan50);

        //anyMatch
        /*terates over the stream
        Applies condition: person.getAge() > 50
        ✅ Returns true immediately when it finds the first match
        ❌ Returns false if no one matches*/

        boolean anyMatchPeopleGreaterThan50 = people.stream()
                        .anyMatch(person -> person.getAge() >50);

        //System.out.println(anyMatchPeopleGreaterThan50);

        //None Matched
        /*Returns true → if zero people match the condition
        Returns false → if even one person matches*/

        boolean noneMatchPeopleGreaterThan50 = people.stream()
                        .noneMatch(person -> person.getAge() > 50);

        //System.out.println(noneMatchPeopleGreaterThan50);

        //Max
        Optional<Person> max =
                        people.stream().max(Comparator.comparing(Person::getAge));
        System.out.println(max);

        //Min

        Optional<Person> min = people.stream().min(Comparator.comparing(Person::getAge));
        System.out.println(min);

        //Group
        Map<Gender, List<Person>> groupByGender  =
                        people.stream().collect(Collectors.groupingBy(Person::getGender));

        System.out.println(groupByGender );

        groupByGender.forEach((gender, people1) -> {
            System .out.println(gender);
            people1.forEach(System.out::println);
            System.out.println();
        });

    }
}
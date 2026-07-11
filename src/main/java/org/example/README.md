# Java Stream API Practice Project

## 📌 Overview

This project demonstrates the usage of **Java Stream API** with a `Person` dataset. It covers both **imperative** and **declarative** approaches and showcases commonly used stream operations such as filtering, sorting, matching, finding min/max, and grouping.

---

## 🧑‍💻 Data Model

### `Person` Class

Each `Person` object contains:

* `name` (String)
* `age` (int)
* `gender` (enum: MALE / FEMALE)

---

## 📂 Sample Data

The dataset includes multiple people with different ages and genders:

```java
new Person("Vaishali", 26, Gender.FEMALE)
new Person("Karan", 28, Gender.MALE)
new Person("Antonio", 20, Gender.MALE)
...
```

---

## ⚙️ Features Implemented

### 1. Imperative vs Declarative Approach

#### ❌ Imperative

* Uses loops and conditions
* Step-by-step instructions

#### ✅ Declarative (Stream API)

* Focuses on *what* result is needed
* Cleaner and more readable

---

### 2. Filtering

```java
List<Person> females = people.stream()
    .filter(person -> person.getGender().equals(Gender.FEMALE))
    .collect(Collectors.toList());
```

👉 Filters only female persons.

---

### 3. Sorting

```java
List<Person> sortedByAge = people.stream()
    .sorted(Comparator.comparing(Person::getAge).reversed())
    .collect(Collectors.toList());
```

👉 Sorts people by age in descending order.

---

### 4. Matching Operations

#### ✔️ allMatch

```java
boolean allAbove50 = people.stream()
    .allMatch(person -> person.getAge() > 50);
```

#### ✔️ anyMatch

```java
boolean anyAbove50 = people.stream()
    .anyMatch(person -> person.getAge() > 50);
```

#### ✔️ noneMatch

```java
boolean noneAbove50 = people.stream()
    .noneMatch(person -> person.getAge() > 50);
```

---

### 5. Finding Max & Min

```java
Optional<Person> max = people.stream()
    .max(Comparator.comparing(Person::getAge));

Optional<Person> min = people.stream()
    .min(Comparator.comparing(Person::getAge));
```

👉 Finds oldest and youngest person.

---

### 6. Grouping

```java
Map<Gender, List<Person>> groupByGender =
    people.stream()
          .collect(Collectors.groupingBy(Person::getGender));
```

👉 Groups people based on gender.

---

### 7. Iterating Over Grouped Data

```java
groupByGender.forEach((gender, peopleList) -> {
    System.out.println(gender);
    peopleList.forEach(System.out::println);
    System.out.println();
});
```

👉 Prints:

* Gender
* List of people in that group

---

## 🧠 Key Concepts Covered

* Stream API basics
* Lambda expressions
* Method references (`System.out::println`)
* Functional interfaces
* `Optional` usage
* `Comparator`
* `Collectors.groupingBy`
* Map iteration with `forEach`

---

## 🚀 How to Run

1. Clone the repository
2. Open in IntelliJ / Eclipse
3. Run `Main.java`

---

## 🎯 Learning Outcome

After this project, you will be able to:

* Convert imperative code to declarative style
* Use Stream API effectively
* Perform real-world data transformations
* Write cleaner and more maintainable Java code

---

## 🔥 Future Enhancements

* Add grouping with counting
* Average age per gender
* Partitioning (true/false grouping)
* Parallel streams

---

## 📌 Author

Vaishali Jadon

---

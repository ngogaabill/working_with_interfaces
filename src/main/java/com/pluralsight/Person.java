package com.pluralsight;

public class Person implements Comparable<Person> {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.age = age;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getAge() {
        return age;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public int compareTo(Person that) {
        int compLastName = this.lastName.compareTo(that.lastName);
        if (compLastName != 0) {//if not equal return the value
            return compLastName;
        }
        int compFirstName = this.firstName.compareTo(that.firstName);//compare first names if last names are equal
        if (compFirstName != 0) {
            return compFirstName;
        }
        return Integer.compare(this.age, that.age);//compare age if both names are same
    }

    @Override
    public String toString() {
        return "firstName = " + firstName +
                ", lastName = " + lastName +
                ", age = " + age + "\n";
    }
}

package com.sana.model;

public class Member {

    private final Long id;
    private String name;
    private String family;
    private int age;

    public Member(Long id, String name, String family,
                  int age) {
        this.id = id;
        this.name = name;
        this.family = family;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family){
        this.family = family;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age='" + age +
                '}';
    }
}
package com.student.app;

public class Course {
    private int id;
    private String name;
    private String code;
    private String duration;
    private String instructor;

    public Course(int id, String name, String code, String duration, String instructor) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.duration = duration;
        this.instructor = instructor;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCode() { return code; }
    public String getDuration() { return duration; }
    public String getInstructor() { return instructor; }
}

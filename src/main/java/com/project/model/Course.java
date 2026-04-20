package com.project.model;

import jakarta.validation.constraints.*;

public class Course {
    private Long id;

    @NotBlank(message = "Tên khoá học không được để trống!")
    @Size(min = 5, max = 100, message = "Tên từ 5 đến 100 ký tự!")
    private String courseName;

    @NotBlank(message = "Giảng viên không được để trống!")
    private String instructor;

    @NotNull(message = "Thời lượng khoá học không được để trống!")
    @Min(value = 1, message = "Thời lượng khoá học phải lớn hơn 0!")
    @Max(value = 500, message = "Thời lượng khoá học phải nhỏ hơn 0!")
    private Integer duration;

    private String thumbnail;

    public Course() {
    }

    public Course(Long id, String courseName, String instructor, Integer duration, String thumbnail) {
        this.id = id;
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
        this.thumbnail = thumbnail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}

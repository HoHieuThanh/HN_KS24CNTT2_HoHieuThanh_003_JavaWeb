package com.project.controller;

import com.project.model.Course;
import com.project.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @GetMapping
    public String home(
            @RequestParam(value = "keyword", required = false) String keyword,Model model) {
        model.addAttribute("courses", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        return "home";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("course") Course course, BindingResult result,
            @RequestParam(value = "file", required = false) MultipartFile file, Model model) {
        if (result.hasErrors()) {
            return "form";
        }

        if (file != null && !file.isEmpty()) {
            try {
                Path uploadDir = Paths.get("uploads");
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }
                String originalFileName = file.getOriginalFilename();
                String fileName = System.currentTimeMillis() + "_" + originalFileName;
                Path filePath = uploadDir.resolve(fileName);
                Files.write(filePath, file.getBytes());
                course.setThumbnail(fileName);
            } catch (Exception e) {
                model.addAttribute("uploadError", "Upload file thất bại");
                return "form";
            }
        } else {
            course.setThumbnail("default-course.png");
        }
        service.save(course);
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", service.findById(id));
        return "form";
    }

    @PostMapping("/edit")
    public String update(@Valid @ModelAttribute("course") Course course,BindingResult result,
                         @RequestParam("file") MultipartFile file, Model model) {
        if (result.hasErrors()) return "form";
        if (!file.isEmpty()) {
            try {
                Path uploadDir = Paths.get("uploads");
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }
                String fileName = file.getOriginalFilename();
                Path path = uploadDir.resolve(fileName);
                Files.write(path, file.getBytes());
                course.setThumbnail(fileName);
            } catch (Exception e) {
                model.addAttribute("uploadError", "Upload file thất bại");
            }
        } else {
            Course old = service.findById(course.getId());
            if (old != null) {
                course.setThumbnail(old.getThumbnail());
            }
        }

        service.update(course);
        return "redirect:/courses";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/courses";
    }
}

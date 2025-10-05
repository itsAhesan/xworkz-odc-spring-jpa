package com.xworkz.task.controller;

import com.xworkz.task.dto.TaskDTO;
import com.xworkz.task.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@Repository("/")
public class TaskController {

    @Autowired
    private TaskService service;



    @GetMapping("home")
    public String home() {
        System.out.println("home working");
        return "index";
    }

    @GetMapping("taskAddForm")
    public String taskAddForm() {
        System.out.println("taskAddForm working");
        return "taskAdd";
    }

    @PostMapping("taskAdd")
    public String addTask(TaskDTO dto) {

        service.addTask(dto);

        return "taskAddSuccess";
    }

    @GetMapping("taskList")
    public String taskList(Model model) {
        System.out.println("taskList working");

        List<TaskDTO> list =service.taskList();

        model.addAttribute("list", list);
        return "taskList";
    }

    @GetMapping("view/{id}")
    public String getById(@PathVariable Long id, Model model){

        System.out.println("Id ========"+id);

        //  Long id=1L;
        TaskDTO byId = service.getById(id);

        System.out.println("controller "+byId);

        model.addAttribute("taskId",byId);



        return "getById";
    }

    @GetMapping("edit/{id}")
    public String edit(@PathVariable Long id,Model model){
        TaskDTO byId = service.getByIdQuery(id);
        model.addAttribute("task",byId);
        return "edit";
    }

    @PostMapping("taskUpdate")
    public String update(TaskDTO dto,Model model) {
        service.taskUpdateById(dto);

        List<TaskDTO> list = service.taskList();

        model.addAttribute("list", list);
        return "taskList";

    }

    @GetMapping("delete/{id}")
    public String delete(@PathVariable Long id,Model model){
        service.deleteById(id);

        List<TaskDTO> list = service.taskList();

        model.addAttribute("list", list);
        return "taskList";
    }




}

package com.xworkz.task.service;

import com.xworkz.task.dto.TaskDTO;
import com.xworkz.task.entity.TaskEntity;
import com.xworkz.task.repo.TaskRepo;
import com.xworkz.task.repo.TaskRepoImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    @Override
    public void deleteById(Long id) {

        Boolean b = repo.deleteById(id);

        if (b) {
            System.out.println("Task deleted successfully");
        } else {
            System.out.println("Task not deleted");
        }

    }

    @Override
    public void taskUpdateById(TaskDTO dto) {

        TaskEntity entity = new TaskEntity();

        if (dto != null) {
            BeanUtils.copyProperties(dto, entity);
            Boolean b = repo.updateById(entity);

            if (b) {
                System.out.println("Task updated successfully");
            } else {
                System.out.println("Task not updated");
            }

        }

    }

    @Override
    public TaskDTO getByIdQuery(Long id) {

        TaskEntity byIdQuery = repo.getByIdQuery(id);

        if (byIdQuery != null) {
            TaskDTO dto = new TaskDTO();
            BeanUtils.copyProperties(byIdQuery, dto);
            return dto;
        }


        return null;
    }

    @Autowired
    private TaskRepo repo;

    @Override
    public void addTask(TaskDTO dto) {

        TaskEntity entity = new TaskEntity();

        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());
        entity.setDueDate(dto.getDueDate());

        Boolean save = repo.save(entity);

        if (save) {
            System.out.println("Task added successfully");
        } else {
            System.out.println("Task not added");
        }
    }

    @Override
    public List<TaskDTO> taskList() {

        List<TaskEntity> list = repo.findAll();
        List<TaskDTO> dtos = new ArrayList<>();

        for (TaskEntity entity : list) {
            TaskDTO dto = new TaskDTO();
            dto.setId(entity.getId());
            dto.setTitle(entity.getTitle());
            dto.setDescription(entity.getDescription());
            dto.setStatus(entity.getStatus());
            dto.setDueDate(entity.getDueDate());
            dtos.add(dto);

            // System.out.println(dto);
        }

        return dtos;
    }

    @Override
    public TaskDTO getById(Long id) {

        TaskEntity entity = repo.getById(id);
        TaskDTO dto = new TaskDTO();

        if (entity != null) {
            BeanUtils.copyProperties(entity, dto);
        }

        return dto;
    }
}

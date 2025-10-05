package com.xworkz.task.service;

import com.xworkz.task.dto.TaskDTO;

import java.util.List;

public interface TaskService {
    void addTask(TaskDTO dto);

    List<TaskDTO> taskList();

    TaskDTO getById(Long id);

    TaskDTO getByIdQuery(Long id);

    void taskUpdateById(TaskDTO dto);

    void deleteById(Long id);
}

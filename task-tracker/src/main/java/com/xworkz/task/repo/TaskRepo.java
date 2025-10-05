package com.xworkz.task.repo;

import com.xworkz.task.entity.TaskEntity;

import java.util.List;

public interface TaskRepo {

    public Boolean save(TaskEntity entity);

    public List<TaskEntity> findAll();

    public TaskEntity getById(Long id);

     TaskEntity getByIdQuery(Long id);

    Boolean updateById(TaskEntity entity);

    Boolean deleteById(Long id);
}
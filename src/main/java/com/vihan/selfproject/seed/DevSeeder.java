package com.vihan.selfproject.seed;

import com.vihan.selfproject.entity.SubTask;
import com.vihan.selfproject.entity.Task;
import com.vihan.selfproject.repository.SubTaskRepository;
import com.vihan.selfproject.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class DevSeeder implements CommandLineRunner {

    final private SubTaskRepository subTaskRepository;
    final private TaskRepository taskRepository;

    public DevSeeder(SubTaskRepository subTaskRepository, TaskRepository taskRepository) {
        this.subTaskRepository = subTaskRepository;
        this.taskRepository = taskRepository;
    }
@Override
    public void run(String... args) {
   Task t = new Task();
   t.setTitle("Task Forge");

   taskRepository.save(t);

   SubTask s = new SubTask();
   s.setTitle("Vihan Yadav");
   s.setTask(t);
   subTaskRepository.save(s);
    }


}

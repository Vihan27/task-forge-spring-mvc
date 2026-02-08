package com.vihan.selfproject.seed;

import com.vihan.selfproject.entity.SubTask;
import com.vihan.selfproject.entity.Task;
import com.vihan.selfproject.repository.SubTaskRepository;
import com.vihan.selfproject.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("prod")
@Component
public class ProdSeeder implements CommandLineRunner {
  final private SubTaskRepository subTaskRepository;
  final private TaskRepository taskRepository;

  public ProdSeeder(SubTaskRepository subTaskRepository, TaskRepository taskRepository) {
      this.subTaskRepository = subTaskRepository;
      this.taskRepository = taskRepository;
  }

    @Override
    public void run(String... args)  {

      Task t1 = new Task();
      t1.setTitle("Do Groceries");
      t1.setDescription("Milk,Eggs,Veggies");

      SubTask s1 = new SubTask();
      s1.setTitle("Milk and Eggs");
      s1.setIsComplete(false);
      s1.setTask(t1);

      t1.getSubTasks().add(s1);
      taskRepository.save(t1);

      Task t2 = new Task();
      t2.setTitle("Gym plan");
      t2.setDescription("Chest and Triceps");

      SubTask s2 = new SubTask();
      s2.setTitle("Chest ");
      s2.setIsComplete(false);
      s2.setTask(t2);

      t2.getSubTasks().add(s2);
      taskRepository.save(t2);

      Task t3 = new Task();
      t3.setTitle("Study Spring Boot and Java");
      t3.setDescription("JPA and Thymeleaf");

      SubTask s3 = new SubTask();
      s3.setTitle("Spring boot");
      s3.setIsComplete(false);
      s3.setTask(t3);

      t3.getSubTasks().add(s3);
      taskRepository.save(t3);



    }

}

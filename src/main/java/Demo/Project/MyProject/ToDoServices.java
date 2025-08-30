package Demo.Project.MyProject;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import Demo.Project.MyProject.models.ToDo;



@Service
public class ToDoServices {
    @Autowired
    private ToDoRepository todoRepo;
    
    public ToDo createToDo (ToDo todo){
       return todoRepo.save(todo);
    }

    public ToDo getByIdToDo(Long id) {
        return todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("ToDo not found with id " + id));
    }

    public ToDo upToDoDateByID(long id, ToDo todo){
        ToDo toUpDate = todoRepo.findById(id).orElseThrow(() -> new RuntimeException("ToDo not found with id " + id));
        String title = todo.getTitle();
        String description = todo.getDescription();
        boolean isComplete = todo.getIsComplete();

        toUpDate.setComplete(isComplete);
        toUpDate.setTitle(title);
        toUpDate.setDescription(description);
        
        return todoRepo.save(toUpDate);
    }


    public Page<ToDo> getAllToDoPage(int page, int size){
          Pageable pageable = PageRequest.of(page, size);
          return todoRepo.findAll(pageable);
    }


    public List<ToDo> getAllToDo(){
       return todoRepo.findAll();
    }
    
    

    public String deleteToDoById(long id){
        todoRepo.deleteById(id);
        return "ToDo is deleted successfully";
    }
}

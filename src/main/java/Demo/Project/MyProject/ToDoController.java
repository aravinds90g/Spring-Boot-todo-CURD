package Demo.Project.MyProject;

import org.springframework.web.bind.annotation.RestController;

import Demo.Project.MyProject.models.ToDo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/todo")
public class ToDoController {
    @Autowired
    private ToDoServices services;
    // ToDoServices services = new ToDoServices();

    @PostMapping("/create")
    ResponseEntity<ToDo> newToDo(@RequestBody ToDo todo) {
        return new ResponseEntity<>(services.createToDo(todo), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<ToDo> getById(@PathVariable long id) {
        return new ResponseEntity<>(services.getByIdToDo(id), HttpStatus.OK);
    }

    @PutMapping("update/{id}")
    ResponseEntity<ToDo> upDateByID(@PathVariable long id, @RequestBody ToDo todo) {
        return new ResponseEntity<>(services.upToDoDateByID(id, todo), HttpStatus.OK);
    }

    @GetMapping("/")
    ResponseEntity<List<ToDo>> getAll() {
        return new ResponseEntity<>(services.getAllToDo(), HttpStatus.OK);
    }

    @GetMapping("/page")
    
    ResponseEntity<Page<ToDo>> getPage(@RequestParam int page, @RequestParam int size) {
           return new ResponseEntity<>(services.getAllToDoPage(page, size), HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    ResponseEntity<String> deleteById(@PathVariable long id) {
        return new ResponseEntity<>(services.deleteToDoById(id), HttpStatus.OK);
    }
}

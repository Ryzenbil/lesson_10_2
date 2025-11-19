package practice;

import net.sf.saxon.type.StringConverter;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoList {

    private final ArrayList<String> todoList = new ArrayList<>();

    public void add(String todo) {
        // TODO: добавьте переданное дело в конец списка
        todoList.add(todo);
        System.out.println("Добавлено дело \"" + todo + "\"");
    }

    public void add(int index, String todo) {
        // TODO: добавьте дело на указаный индекс,
        //  проверьте возможность добавления
        if (index >= 0 && index < todoList.size()) {
            todoList.add(index, todo);
            System.out.println("Добавлено дело \"" + todo + "\"");
        } else {
            todoList.add(todo);
            System.out.println("Добавлено дело \"" + todo + "\"");
        }
    }


    public void edit(int index, String todo) {
        // TODO: заменить дело на index переданным todo индекс,
        //  проверьте возможность изменения
        if (index >= 0 && index < todoList.size()) {
            String oldTodo = todoList.get(index);
            todoList.set(index, todo);
            System.out.println("Дело \"" + oldTodo + "\" заменено на \"" + todo + "\"");
        } else {
            System.out.println("Дело с таким номером не существует");
        }
    }

    public void delete(int index) {
        // TODO: удалить дело находящееся по переданному индексу,
        //  проверьте возможность удаления дела
        if (index >= 0 && index < todoList.size()) {
            String removed = todoList.remove(index);
            System.out.println("Дело \"" + removed + "\" удалено");
        } else {
            System.out.println("Дело с таким номером не существует");
        }
    }

    public ArrayList<String> getTodos() {
        // TODO: вернуть список дел
        return todoList;
    }

}
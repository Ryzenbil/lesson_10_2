package practice;

import java.util.Scanner;

public class Main {
    private static TodoList todoList = new TodoList();

    public static void main(String[] args) {
        // TODO: написать консольное приложение для работы со списком дел todoList
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String input = scanner.nextLine();

            String[] parts = input.split(" ", 3);
            String command = parts[0];


            switch (command) {
                case "LIST" -> {
                    for (int i = 0; i < todoList.getTodos().size(); i++) {
                        System.out.println(i + " - " + todoList.getTodos().get(i));
                    }
                }
                case "ADD" -> {
                    if (parts.length == 2) {
                        todoList.add(parts[1]);
                    } else if (parts.length == 3 && parts[1].matches("\\d+")) {
                        int index = Integer.parseInt(parts[1]);
                        todoList.add(index, parts[2]);
                    }
                }
                case "EDIT" -> {
                    if (parts.length == 3 && parts[1].matches("\\d+")) {
                        int index = Integer.parseInt(parts[1]);
                        todoList.edit(index, parts[2]);
                    }
                }
                case "DELETE" -> {
                    if (parts.length == 2 && parts[1].matches("\\d+")) {
                        int index = Integer.parseInt(parts[1]);
                        todoList.delete(index);
                    }
                }
                default -> System.out.println("Неизвестная команда");
            };
        }
    }
}


# To-Do List Application

A simple, console-based Java application that allows users to manage their daily tasks. This project demonstrates fundamental Object-Oriented Programming (OOP) principles and basic data structure management using `ArrayList`.

## ✨ Features

* **Add Tasks:** Easily add new tasks with a description.

* **View Tasks:** See all existing tasks with their current status.

* **Mark Tasks Complete:** Change the status of a task to complete.

* **Delete Tasks:** Remove unwanted tasks from your list.

* **Error Handling:** Basic input validation for a smoother user experience.

## 🚀 How to Run

1.  **Save the code:** Save the provided Java code as `TodoListApp.java` and `Task.java` in the same directory.

    * *Self-correction: Actually, the provided code is a single file, so it should be saved as `TodoListApp.java`.*

2.  **Compile:** Open a terminal or command prompt, navigate to the directory where you saved the files, and compile the Java code:

    ```bash
    javac TodoListApp.java
    ```

3.  **Run:** After successful compilation, run the application:

    ```bash
    java TodoListApp
    ```

## 📝 Usage

Once the application is running, you'll be presented with a menu of options:

```
--- To-Do List Application ---
1. Add a task
2. View all tasks
3. Mark a task as complete
4. Delete a task
5. Exit
Enter your choice:
```

* Enter `1` to add a new task. You'll be prompted for a description.

* Enter `2` to view your current list of tasks.

* Enter `3` to mark a task as complete. You'll need to enter the number corresponding to the task.

* Enter `4` to delete a task, also by its number.

* Enter `5` to exit the application.

## 💡 Concepts Covered

This application provides a practical example of:

* **Object-Oriented Programming (OOP):** The `Task` class encapsulates task data (description, status) and behavior (marking as complete).

* **Encapsulation:** Private fields and public getter/setter-like methods (`markAsComplete`) protect the internal state of `Task` objects.

* **`ArrayList`:** Used to dynamically store and manage a collection of `Task` objects.

* **Basic Error Handling:** `try-catch` blocks are used to handle `NumberFormatException` for invalid user input.

* **Console I/O:** Interacting with the user via `Scanner` for input and `System.out.println` for output.

## 🔮 Future Enhancements

* **Persistence:** Save tasks to a file (e.g., text file, CSV, or a simple database) so they are not lost when the application closes.

* **Priority Levels:** Add a priority level (e.g., High, Medium, Low) to tasks.

* **Due Dates:** Include a due date for tasks and implement reminders.

* **Editing Tasks:** Allow users to edit the description of an existing task.

* **Filtering/Sorting:** Implement options to filter tasks (e.g., show only incomplete tasks) or sort them (e.g., by priority or due date).

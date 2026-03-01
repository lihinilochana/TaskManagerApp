# Task Manager App – Mini Project

## App Description
Task Manager App is a simple Android application that allows users to create, view, edit, and manage personal tasks or notes.  
The app demonstrates:
- UI design with input fields and task list (RecyclerView)
- Data persistence using Room database
- State management via ViewModel
- Basic architecture and secure coding practices

Users can:
- Add a new task with title and description
- Edit an existing task
- Delete a task
- Mark tasks as completed
- Tasks persist even after app restarts

---

## Screenshots
1. **Main Screen (Task List + Add Task)**  
   
   ![img.png](img.png)
   ![img_2.png](img_2.png)

2. **Edit Task Dialog**  
   ![img_3.png](img_3.png)

3. **Task Completed State**  
   ![img_4.png](img_4.png)



---

## Design Choices

1. **UI Design**
- ConstraintLayout used for flexible layout
- RecyclerView used for dynamic task list
- Simple EditText + Button for adding tasks
- AlertDialog used for editing tasks for clarity and simplicity

2. **Data Persistence**
- Room database (Task, TaskDao, TaskDatabase) used to store tasks locally
- LiveData observed in MainActivity to automatically update RecyclerView

3. **State Management**
- ViewModel preserves tasks across screen rotations
- Optional: unsaved text can be preserved with ViewModel or `onSaveInstanceState`

4. **Secure Coding Practices**
- Input validation: Task title cannot be empty
- Data storage: Room database avoids storing sensitive data in plain text
- Safe click handling: RecyclerView item clicks check adapter position before action

5. **Technical Choices**
- Minimum SDK API 26+ for modern Android features
- Java used for simplicity and compatibility
- No internet or backend dependencies to focus on local app features

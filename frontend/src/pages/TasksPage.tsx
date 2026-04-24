import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import TaskForm from "../components/TaskForm";
import { completeTask, createTask, deleteTask, getTasks } from "../api/taskApi";
import type { Task, TaskRequest } from "../types";

function TasksPage() {
  const [tasks, setTasks] = useState<Task[]>([]);

  useEffect(() => {
    void loadTasks();
  }, []);

  const loadTasks = async () => {
    try {
      const data = await getTasks();
      setTasks(data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleCreate = async (task: TaskRequest) => {
    await createTask(task);
    await loadTasks();
  };

  const handleComplete = async (id: number) => {
    await completeTask(id);
    await loadTasks();
  };

  const handleDelete = async (id: number) => {
    await deleteTask(id);
    await loadTasks();
  };

  return (
    <>
      <Navbar />
      <div className="p-6 grid grid-cols-1 lg:grid-cols-3 gap-6">
        <div>
          <TaskForm onSubmit={handleCreate} />
        </div>

        <div className="lg:col-span-2 space-y-4">
          <h1 className="text-3xl font-bold text-slate-800">Tasks</h1>

          {tasks.map((task) => (
            <div key={task.id} className="bg-white shadow rounded-2xl p-5">
              <div className="flex items-start justify-between">
                <div>
                  <h2 className="text-xl font-semibold">{task.title}</h2>
                  <p className="text-slate-600">{task.description}</p>
                  <p className="text-sm mt-2">Priority: {task.priority}</p>
                  <p className="text-sm">Status: {task.status}</p>
                </div>

                <div className="flex gap-2">
                  {task.status !== "COMPLETED" && (
                    <button
                      onClick={() => void handleComplete(task.id)}
                      className="bg-green-600 text-white px-3 py-2 rounded-lg"
                    >
                      Complete
                    </button>
                  )}

                  <button
                    onClick={() => void handleDelete(task.id)}
                    className="bg-red-500 text-white px-3 py-2 rounded-lg"
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          ))}

          {tasks.length === 0 && (
            <div className="bg-white shadow rounded-2xl p-5 text-slate-500">
              No tasks yet.
            </div>
          )}
        </div>
      </div>
    </>
  );
}

export default TasksPage;
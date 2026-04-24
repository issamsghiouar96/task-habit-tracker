import { useState, type FormEvent, type ChangeEvent } from "react";
import type { TaskRequest } from "../types";

interface TaskFormProps {
  onSubmit: (task: TaskRequest) => void | Promise<void>;
}

function TaskForm({ onSubmit }: TaskFormProps) {
  const [form, setForm] = useState<TaskRequest>({
    title: "",
    description: "",
    priority: "MEDIUM",
  });

  const handleChange = (
    e: ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>
  ) => {
    setForm((prev) => ({
      ...prev,
      [e.target.name]: e.target.value,
    }));
  };

  const handleSubmit = async (e: FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    await onSubmit(form);
    setForm({ title: "", description: "", priority: "MEDIUM" });
  };

  return (
    <form onSubmit={handleSubmit} className="bg-white rounded-2xl shadow p-6 space-y-4">
      <h2 className="text-xl font-semibold">Add Task</h2>

      <input
        type="text"
        name="title"
        placeholder="Task title"
        value={form.title}
        onChange={handleChange}
        className="w-full border rounded-lg px-3 py-2"
        required
      />

      <textarea
        name="description"
        placeholder="Task description"
        value={form.description}
        onChange={handleChange}
        className="w-full border rounded-lg px-3 py-2"
      />

      <select
        name="priority"
        value={form.priority}
        onChange={handleChange}
        className="w-full border rounded-lg px-3 py-2"
      >
        <option value="LOW">LOW</option>
        <option value="MEDIUM">MEDIUM</option>
        <option value="HIGH">HIGH</option>
      </select>

      <button className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700">
        Add Task
      </button>
    </form>
  );
}

export default TaskForm;
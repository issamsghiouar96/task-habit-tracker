import { useState, type ChangeEvent, type FormEvent } from "react";
import type { HabitRequest } from "../types";

interface HabitFormProps {
  onSubmit: (habit: HabitRequest) => void | Promise<void>;
}

function HabitForm({ onSubmit }: HabitFormProps) {
  const [form, setForm] = useState<HabitRequest>({
    name: "",
    frequency: "DAILY",
  });

  const handleChange = (
    e: ChangeEvent<HTMLInputElement | HTMLSelectElement>
  ) => {
    setForm((prev) => ({
      ...prev,
      [e.target.name]: e.target.value,
    }));
  };

  const handleSubmit = async (e: FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    await onSubmit(form);
    setForm({ name: "", frequency: "DAILY" });
  };

  return (
    <form onSubmit={handleSubmit} className="bg-white rounded-2xl shadow p-6 space-y-4">
      <h2 className="text-xl font-semibold">Add Habit</h2>

      <input
        type="text"
        name="name"
        placeholder="Habit name"
        value={form.name}
        onChange={handleChange}
        className="w-full border rounded-lg px-3 py-2"
        required
      />

      <select
        name="frequency"
        value={form.frequency}
        onChange={handleChange}
        className="w-full border rounded-lg px-3 py-2"
      >
        <option value="DAILY">DAILY</option>
        <option value="WEEKLY">WEEKLY</option>
      </select>

      <button className="bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700">
        Add Habit
      </button>
    </form>
  );
}

export default HabitForm;
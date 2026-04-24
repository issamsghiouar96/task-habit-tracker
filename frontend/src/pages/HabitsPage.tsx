import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import HabitForm from "../components/HabitForm";
import { createHabit, deleteHabit, getHabits } from "../api/habitApi";
import type { Habit, HabitRequest } from "../types";

function HabitsPage() {
  const [habits, setHabits] = useState<Habit[]>([]);

  useEffect(() => {
    void loadHabits();
  }, []);

  const loadHabits = async () => {
    try {
      const data = await getHabits();
      setHabits(data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleCreate = async (habit: HabitRequest) => {
    await createHabit(habit);
    await loadHabits();
  };

  const handleDelete = async (id: number) => {
    await deleteHabit(id);
    await loadHabits();
  };

  return (
    <>
      <Navbar />
      <div className="p-6 grid grid-cols-1 lg:grid-cols-3 gap-6">
        <div>
          <HabitForm onSubmit={handleCreate} />
        </div>

        <div className="lg:col-span-2 space-y-4">
          <h1 className="text-3xl font-bold text-slate-800">Habits</h1>

          {habits.map((habit) => (
            <div
              key={habit.id}
              className="bg-white shadow rounded-2xl p-5 flex items-center justify-between"
            >
              <div>
                <h2 className="text-xl font-semibold">{habit.name}</h2>
                <p className="text-slate-600">Frequency: {habit.frequency}</p>
              </div>

              <button
                onClick={() => void handleDelete(habit.id)}
                className="bg-red-500 text-white px-3 py-2 rounded-lg"
              >
                Delete
              </button>
            </div>
          ))}

          {habits.length === 0 && (
            <div className="bg-white shadow rounded-2xl p-5 text-slate-500">
              No habits yet.
            </div>
          )}
        </div>
      </div>
    </>
  );
}

export default HabitsPage;
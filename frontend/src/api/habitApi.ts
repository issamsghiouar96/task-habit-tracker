import api from "./axios";
import type { Habit, HabitRequest } from "../types";

export const getHabits = async (): Promise<Habit[]> => {
  const response = await api.get<Habit[]>("/habits");
  return response.data;
};

export const createHabit = async (data: HabitRequest): Promise<Habit> => {
  const response = await api.post<Habit>("/habits", data);
  return response.data;
};

export const deleteHabit = async (id: number): Promise<void> => {
  await api.delete(`/habits/${id}`);
};
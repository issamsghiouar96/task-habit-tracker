import api from "./axios";
import type { Task, TaskRequest } from "../types";

export const getTasks = async (): Promise<Task[]> => {
  const response = await api.get<Task[]>("/tasks");
  return response.data;
};

export const createTask = async (data: TaskRequest): Promise<Task> => {
  const response = await api.post<Task>("/tasks", data);
  return response.data;
};

export const completeTask = async (id: number): Promise<Task> => {
  const response = await api.patch<Task>(`/tasks/${id}/complete`);
  return response.data;
};

export const deleteTask = async (id: number): Promise<void> => {
  await api.delete(`/tasks/${id}`);
};
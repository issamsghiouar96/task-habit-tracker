export interface AuthResponse {
  token: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  fullName: string;
  email: string;
  password: string;
}

export interface Task {
  id: number;
  title: string;
  description: string;
  status: "PENDING" | "COMPLETED";
  priority: "LOW" | "MEDIUM" | "HIGH";
}

export interface TaskRequest {
  title: string;
  description: string;
  priority: "LOW" | "MEDIUM" | "HIGH";
}

export interface Habit {
  id: number;
  name: string;
  frequency: "DAILY" | "WEEKLY";
}

export interface HabitRequest {
  name: string;
  frequency: "DAILY" | "WEEKLY";
}

export interface DashboardStats {
  totalTasks: number;
  completedTasks: number;
  pendingTasks: number;
  totalHabits: number;
}

export interface ApiErrorResponse {
  timestamp: string;
  status: number;
  error: string;
  message: string;
  path: string;
  validationErrors?: Record<string, string>;
}
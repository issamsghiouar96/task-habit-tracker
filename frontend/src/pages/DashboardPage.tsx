import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import StatsCard from "../components/StatsCard";
import { getDashboardStats } from "../api/dashboardApi";
import type { DashboardStats } from "../types";

function DashboardPage() {
  const [stats, setStats] = useState<DashboardStats>({
    totalTasks: 0,
    completedTasks: 0,
    pendingTasks: 0,
    totalHabits: 0,
  });

  useEffect(() => {
    void loadStats();
  }, []);

  const loadStats = async () => {
    try {
      const data = await getDashboardStats();
      setStats(data);
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <>
      <Navbar />
      <div className="p-6 space-y-6">
        <h1 className="text-3xl font-bold text-slate-800">Dashboard</h1>

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
          <StatsCard title="Total Tasks" value={stats.totalTasks} />
          <StatsCard title="Completed Tasks" value={stats.completedTasks} />
          <StatsCard title="Pending Tasks" value={stats.pendingTasks} />
          <StatsCard title="Total Habits" value={stats.totalHabits} />
        </div>
      </div>
    </>
  );
}

export default DashboardPage;
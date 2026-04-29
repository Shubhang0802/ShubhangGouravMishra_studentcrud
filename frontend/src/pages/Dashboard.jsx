import React, { useEffect, useState } from 'react';
import { Users, BookOpen } from 'lucide-react';
import { getStudents } from '../api';

const Dashboard = () => {
  const [stats, setStats] = useState({ totalStudents: 0, uniqueCourses: 0 });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const response = await getStudents(0, 1000);
        const students = response.data;
        const courses = new Set(students.map(s => s.course));
        
        setStats({
          totalStudents: students.length,
          uniqueCourses: courses.size
        });
      } catch (error) {
        console.error('Failed to fetch dashboard stats:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchStats();
  }, []);

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-gray-900">Dashboard Overview</h1>
        <p className="text-gray-500 mt-1">Welcome back. Here's what's happening today.</p>
      </div>

      {loading ? (
        <div className="flex space-x-4">
          <div className="h-32 w-full md:w-1/3 bg-gray-200 rounded-xl animate-pulse"></div>
          <div className="h-32 w-full md:w-1/3 bg-gray-200 rounded-xl animate-pulse"></div>
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <div className="bg-white rounded-xl shadow-sm border border-gray-100 p-6 flex items-center space-x-4 hover:shadow-md transition-shadow">
            <div className="bg-blue-50 text-blue-600 p-4 rounded-lg">
              <Users size={28} />
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500 uppercase tracking-wider">Total Students</p>
              <p className="text-3xl font-bold text-gray-900">{stats.totalStudents}</p>
            </div>
          </div>

          <div className="bg-white rounded-xl shadow-sm border border-gray-100 p-6 flex items-center space-x-4 hover:shadow-md transition-shadow">
            <div className="bg-emerald-50 text-emerald-600 p-4 rounded-lg">
              <BookOpen size={28} />
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500 uppercase tracking-wider">Active Courses</p>
              <p className="text-3xl font-bold text-gray-900">{stats.uniqueCourses}</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default Dashboard;

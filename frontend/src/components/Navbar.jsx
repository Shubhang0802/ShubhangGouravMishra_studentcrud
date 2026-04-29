import React from 'react';
import { User, Bell } from 'lucide-react';

const Navbar = () => {
  return (
    <nav className="bg-white border-b border-gray-200 h-16 flex items-center justify-between px-6 shadow-sm z-10">
      <div className="font-semibold text-xl text-blue-600 tracking-tight">Admin Dashboard</div>
      <div className="flex items-center space-x-4">
        <button className="text-gray-500 hover:text-blue-600 transition-colors">
          <Bell size={20} />
        </button>
        <div className="flex items-center space-x-2 text-sm text-gray-700 bg-gray-100 py-1.5 px-3 rounded-full">
          <User size={16} />
          <span className="font-medium">Admin User</span>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;

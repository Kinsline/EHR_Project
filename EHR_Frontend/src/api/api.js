import axios from "axios";

const API_URL = "http://localhost:8080"; // your Spring Boot backend

export const api = axios.create({
  baseURL: API_URL,
});

// JWT Interceptor
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

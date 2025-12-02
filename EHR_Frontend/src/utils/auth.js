export const saveAuth = (data) => {
  localStorage.setItem("token", data.token);
  localStorage.setItem("userRole", data.role);
  localStorage.setItem("userId", data.userId);
};

export const logout = () => {
  localStorage.clear();
};

export const getToken = () => localStorage.getItem("token");
export const getUserRole = () => localStorage.getItem("userRole");
export const getUserId = () => localStorage.getItem("userId");

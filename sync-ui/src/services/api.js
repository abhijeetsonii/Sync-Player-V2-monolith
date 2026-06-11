//change to ngrok website when testing with ngrok, otherwise use localhost for local testing
const API_BASE_URL = '/api'; 

export const registerUser = async (username, email, password) => {
  const response = await fetch(`${API_BASE_URL}/users/register`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    // Add 'password' to the JSON body so Spring Boot can see it
    body: JSON.stringify({ username, email, password }), 
  });

  if (!response.ok) {
    const errorMessage = await response.text(); 
    throw new Error(errorMessage);
  }
  return response.json();
};

export const createRoom = async (roomName, ownerUsername) => {
  // 1. Grab the token we saved during login
  const token = localStorage.getItem('syncwatch_token'); 

  const response = await fetch(`${API_BASE_URL}/rooms/create`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      // 2. Attach the token as a Bearer token!
      'Authorization': `Bearer ${token}` 
    },
    body: JSON.stringify({ roomName, ownerUsername }),
  });

  if (!response.ok) {
    const errorMessage = await response.text();
    throw new Error(errorMessage);
  }
  return response.json();
};

export const loginUser = async (username, password) => {
  const response = await fetch(`${API_BASE_URL}/auth/login`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ username, password }),
  });

  if (!response.ok) {
    // If Spring Security rejects the password, it throws a 403 Forbidden
    throw new Error('Invalid username or password');
  }
  
  // Returns the AuthenticationResponse object containing the JWT
  return response.json(); 
};

export const checkRoomCapacity = async (roomCode) => {
  const token = localStorage.getItem('syncwatch_token');
  
  const response = await fetch(`${API_BASE_URL}/rooms/capacity/${roomCode}`, {
    method: 'GET',
    headers: {
      'Authorization': `Bearer ${token}`
    }
  });

  if (!response.ok) {
    throw new Error("Failed to check room capacity");
  }

  const hasSpace = await response.json();
  
  // If the backend returns false, throw an error to stop the user
  if (!hasSpace) {
    throw new Error("Room is currently full! Please wait for someone to leave.");
  }
  
  return true;
};
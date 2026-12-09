
import { getCsrfToken } from "./csrfService";

/**
 *  kay this mainly verifies a user's email and password through Spring Security.
 * and then a successful response creates an authenticated server session teehee UwU.
 */
export async function login(
  email: string,
  password: string
): Promise<void> {

 
  const csrf = await getCsrfToken();


  const response = await fetch("/api/auth/login", {
    method: "POST",
    credentials: "same-origin",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
      [csrf.headerName]: csrf.token,
    },
    body: new URLSearchParams({
      email,
      password,
    }).toString(),
  });


  if (response.status === 401) {
    throw new Error("Incorrect email or password.");
  }

  if (!response.ok) {
    throw new Error("Login failed. Please try again.");
  }
}

/**
 * And then this part logs out whoever the current user is UwU
 * 
 *  Also sends a protected request to Spring Security
 * to invalidate the authenticated session.
 */
export async function logout(): Promise<void> {
  const csrf = await getCsrfToken();

  const response = await fetch("/api/auth/logout", {
    method: "POST",
    credentials: "same-origin",
    headers: {
      [csrf.headerName]: csrf.token,
    },
  });

  if (!response.ok) {
    throw new Error("Unable to log out. Please try again.");
  }
}
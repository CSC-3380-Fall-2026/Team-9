# CyberSense : Team 9 
# Members
Project Manager: Marie O'Connell (moconnell556)\
Communications Lead: Taliyah Applewhite ([taliyahjulia])\
Git Master: Pape Diagne (pape-stem-lsu)\
Design Lead: Krishna Conerly (KrishnaV193)\
Quality Assurance Tester: Triston Blue (thxRealBLue)\
Quality Assurance Tester: Kauai Cooper 
# About Our Software

An interactive website that focuses on both the technical and social factors behind cyber attacks. Users will encounter simulated cyber threats such as phishing emails, suspicious messages, fake log in pages, and impersonation attempts. What sets this apart from other cybersecurity training sites, is the focus on social factors that can influence decisions. After each scenario, users will receive feedback detailing the technical warning signs as well as the human factors used in the attack.

## Platforms Tested on
- MacOs
- Windows 11
# Important Links
Kanban Board: https://csc3380-team9.atlassian.net/jira/software/projects/KAN/boards/2?filter=&groupBy=none&atlOrigin=eyJpIjoiZDljMjUxZmI5YjJjNGY4M2I0YWRiNTI4YTQ1N2I5MjAiLCJwIjoiaiJ9              
Designs:(https://www.figma.com/design/8RIFweSApHNXGXOVTV3foG/Cyber?node-id=15-263&t=cGKl1aNjq2jeBx8O-1)\
Styles Guide(s): [link]

## Dependencies
- Node.js
- npm
- Java 25 (JDK)
- Maven (included in our files)
### Downloading Dependencies
n/a - All dependencies should auto-install the first time it runs.

# How to Run and Test Environment
The project is running online http://cybersenselsu.netlify.app with Netlify (frontend) and Render (backend and database), however render spins down after 50 sec of inactivity for the free version. So the project has to run locally. 
For running the project locally:
- Step 1: Download the repository
- Step 2: Open command or terminal and cd into Team-9/frontend
- Step 3: Install npm and run the frontend
```sh
npm install
npm run dev 
```
- Step 4: Open a new window in Command prompt/ Terminal (DO NOT CLOSE ORIGINAL WINDOW)
- Step 5: cd into Team-9/backend
- Step 6: Run the backend.
```sh
./mvnm spring-boot:run
```
on windows use  "mvnw.cmd spring-boot:run"
> **Note:** This project requires **Java 25** specifically (not Java 8 or another older version). If running "./mvnw spring-boot:run" (or "mvnw.cmd") fails with a "JAVA_HOME" error, make sure:
> - You have a JDK 25 installed (e.g. [Eclipse Temurin](https://adoptium.net)), not just a JRE.
> - Your "JAVA_HOME" environment variable points directly at that JDK's install folder.
> - You opened a new terminal window after installing/changing it, environment variable changes don't apply to terminals already open.
- Step 7: Open your browser and go to  'http://localhost:5173'

## H2 Database
you can browse the at 'http://localhost:8080/h2-console' 
JDBC URL: 'jdbc:h2:file:./data/cybersense', username 'sa', blank password



#Brute-Force Protection Middleware

Spring Boot that detects brute-force attacks on an API endpoint by
tracking repeated failed login attempts. If an IP address exceeds a set threshold, it should be banned
for 24 hours.

#Tech Stack
- Java
- Spring Boot
- In-memory storage(Concurrent HashMap)

## Run application : 
on 8080 default

below is the curl of postman to execute : 

curl --location 'http://localhost:8080/api/login' \
--header 'Content-Type: application/json' \
--data '{
"username": "admin",
"password": "p45"
}'
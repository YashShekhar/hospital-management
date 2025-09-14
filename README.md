# Hospital Management System

Extensive use of Java, Spring Boot, PostgreSQL, Spring Data JPA and Spring Security with email, oauth2 github and google with permissions roles and authority.

To run the application create a env.properties file int the root directory with the following properties:

```properties
DATABASE_URL=jdbc:postgresql://localhost:5432
DATABASE_USERNAME=database_user_name
DATABASE_PASSWORD=database_password
OAUTH2_GITHUB_CLIENT_ID=oauth_github_client_id
OAUTH2_GITHUB_CLIENT_SECRET=oauth_github_client_secret
OAUTH2_GOOGLE_CLIENT_ID=oauth_google_client_id
OAUTH2_GOOGLE_CLIENT_SECRET=oauth_google_client_secret
```
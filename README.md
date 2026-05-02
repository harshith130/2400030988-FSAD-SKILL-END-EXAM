# 🏥 Hospital Management System
### Spring Boot + Hibernate (JPA) + H2 / MySQL

---

## 📁 Project Structure

```
hospital-management/
├── pom.xml
└── src/
    └── main/
        ├── java/com/hospital/
        │   ├── HospitalManagementApplication.java   ← Main class + Data Seeder
        │   ├── entity/
        │   │   └── Hospital.java                    ← Persistent Entity
        │   ├── repository/
        │   │   └── HospitalRepository.java          ← JPA + Custom HQL Queries
        │   ├── service/
        │   │   ├── HospitalService.java             ← Service Interface
        │   │   └── HospitalServiceImpl.java         ← Business Logic
        │   ├── controller/
        │   │   └── HospitalController.java          ← REST API Endpoints
        │   └── exception/
        │       ├── HospitalNotFoundException.java
        │       └── GlobalExceptionHandler.java
        └── resources/
            └── application.properties
```

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps

```bash
# 1. Navigate to project root
cd hospital-management

# 2. Build
mvn clean install

# 3. Run
mvn spring-boot:run
```

App runs at → `http://localhost:8080`

---

## 🔌 API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/hospitals` | Create hospital |
| GET | `/api/hospitals` | Get all hospitals |
| GET | `/api/hospitals/{id}` | Get by ID |
| GET | `/api/hospitals/active` | Get active hospitals |
| GET | `/api/hospitals/search?name=Apollo` | Search by name |
| GET | `/api/hospitals/city/{city}` | Filter by city |
| GET | `/api/hospitals/state/{state}` | Filter by state |
| GET | `/api/hospitals/type/{type}` | Filter by type |
| GET | `/api/hospitals/available-beds` | Hospitals with beds |
| GET | `/api/hospitals/specialization/{spec}` | Filter by specialization |
| GET | `/api/hospitals/stats/city-count` | Count per city |
| PUT | `/api/hospitals/{id}` | Full update |
| PATCH | `/api/hospitals/{id}/beds?availableBeds=50` | Update beds |
| PATCH | `/api/hospitals/{id}/deactivate` | Soft delete |
| DELETE | `/api/hospitals/{id}` | Hard delete |

---

## 🗃️ H2 Console

Access at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:hospitaldb`
- Username: `sa`
- Password: *(leave blank)*

---

## 🐬 Switch to MySQL

1. Add MySQL dependency in `pom.xml` (already commented in)
2. In `application.properties`, comment out H2 block and uncomment MySQL block:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospitaldb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

---

## 📦 Sample Request Body (POST)

```json
{
  "hospitalName": "Apollo Hospitals",
  "address": "Jubilee Hills",
  "city": "Hyderabad",
  "state": "Telangana",
  "pinCode": "500033",
  "phoneNumber": "4023607777",
  "email": "hyd@apollo.com",
  "hospitalType": "Private",
  "totalBeds": 550,
  "availableBeds": 120,
  "specializations": "Cardiology,Neurology",
  "accreditation": "NABH",
  "establishedYear": 1988
}
```

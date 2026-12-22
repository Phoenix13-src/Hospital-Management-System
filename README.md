**Hospital Management System**
Features and Functionality
- Patient Profile Management: Manage patient profiles, including personal information, medical history, and current treatment plans.
- Doctor Profile Management: Manage doctor profiles, including personal information, qualifications, and specialties.
- Appointment Scheduling: Schedule and reschedule appointments, with automated notifications to patients and doctors.
- Billing and Payment Management: Manage billing and payments, with automated invoice generation and payment tracking.

API Calls for the Hospital Management System
For Patients
- POST /api/v1/patient — Creates a new patient record.
- GET /patient — Retrieves a list of all patients.
- GET /patient/:id — Retrieves a patient’s details by their ID.
- PUT /patient/:id — Updates a patient’s details by their ID.
- DELETE /patient/:id — Deletes a patient’s record by their ID.

API Calls
For Doctors
- POST /doctor — Creates a new doctor record.
- GET /doctor — Retrieves a list of all doctors.
- GET /doctor/:id — Retrieves a doctor’s details by their ID.
- PUT /doctor/:id — Updates a doctor’s details by their ID.
- DELETE /doctor/:id — Deletes a doctor’s record by their ID.

For Appointments
- POST /appointment — Creates a new appointment record.
- GET /appointment — Retrieves a list of all appointments.
- GET /appointment/:id — Retrieves an appointment’s details by its ID.
- PUT /appointment/:id — Updates an appointment’s details by its ID.
- DELETE /appointment/:id — Deletes an appointment’s record by its ID.

For Billing
- POST /bill — Creates a new bill record.
- GET /bill — Retrieves a list of all bills.
- GET /bill/:id — Retrieves a bill’s details by its ID.
- PUT /bill/:id — Updates a bill’s details by its ID.
- DELETE /bill/:id — Deletes a bill’s record by its ID.

Log4j2 Library: 
-Widely used logging library in the java ecosystem
-performant
-flexible

-- Logger Interface
- errors
- warn
- info
- debug
  
## Pagination in Spring Boot

Spring Boot provides built-in support for pagination via the Spring Data JPA repository. The core concept involves the `Pageable` interface and the `Page` class[cite: 3].

### Key Components:
1. `Pageable`: Interface for pagination information (like page number and size)[cite: 3].
2. `Page`: Interface for a page of data, including the content and pagination metadata[cite: 3].

---

## Explanation of Response Fields

* `content`: An array of patient records for the current page.
* `pageable`: Metadata about the pageable request.
* `last`: Indicates if this is the last page.
* `totalElements`: The total number of records in the dataset.
* `totalPages`: The total number of pages available.
* `size`: The number of records per page (page size).
* `number`: The current page number (starting from 0).
* `first`: Indicates if this is the first page.
* `numberOfElements`: The number of records in the current page.
* `empty`: Indicates if the current page is empty[cite: 2].

## Monitoring

Monitoring refers to the process of continuously observing and checking the performance, health, and functionality of an application or system. The goal is to ensure the system operates as expected, to detect issues promptly, and to gather data for analysis and improvement. Monitoring typically involves tracking metrics such as CPU usage, memory usage, response times, error rates, and application logs[cite: 4].

---

## Monitoring with Respect to Spring Boot

In Spring Boot, monitoring involves using various tools and techniques to track the performance and health of your application. Spring Boot provides several built-in and external tools to facilitate monitoring, including[cite: 4]:

1. **Spring Boot Actuator:** A set of built-in endpoints that provide insights into the application.
2. **Micrometer:** An application metrics facade to integrate with various monitoring systems.
3. **External Monitoring Tools:** Tools like Prometheus, Grafana, ELK Stack (Elasticsearch, Logstash, Kibana), and others can be used to collect and visualize metrics and logs[cite: 4].

YOU CAN CREATE A DASHBOARD WHICH CAN INTERNALLY CONNECT TO THIS MONITORING AND CAN HIT THESE

**Webhooks:**

* **Definition:** Webhooks are automated messages sent from apps when something happens. They have a message (or payload) and are sent to a unique URL (webhook URL) defined by the user.
* **Usage:** Commonly used to send real-time data to other applications. For example, GitHub sends webhooks when code is pushed, and payment gateways send webhooks when a transaction is completed.

* **Example:** A webhook URL might look like: `[https://yourapp.com/webhook](https://yourapp.com/webhook)`. When an event occurs, an HTTP POST request with event data is sent to this URL

order food -> swiggy(unique URL) -> redirected to payment page -> successful payment

/swiggy/webhook

------
Use Case: Whenever you try to schedule an appointment, and if the appointment is successfully scheduled, I want to send a automated message on the webhook URL.
-Webhook Producer Application -> Unique URL -> http::localhost:8081/webhook

HMS
-> appointment entity

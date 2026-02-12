# 🚀 AIHire — AI Powered Recruitment Platform

AIHire is an AI-driven recruitment platform built with Spring Boot that automates resume analysis, job matching, interview question generation, and candidate evaluation using Large Language Models.

The system helps recruiters quickly identify the best candidates using intelligent scoring and AI insights.

---

# 🎯 Problem Solved

Recruiters spend hours manually screening resumes and evaluating candidates.  
AIHire reduces hiring time by:

- Automatically analyzing resumes
- Matching candidates to job roles
- Generating technical interview questions
- Evaluating candidate answers with AI scoring
- Producing fit summaries and hiring recommendations

---

# 🧠 AI Features

- ✅ Resume skill extraction
- ✅ Candidate role detection
- ✅ Experience estimation
- ✅ Job–Resume matching score
- ✅ Missing skills detection
- ✅ AI interview question generator
- ✅ AI interview evaluation
- ✅ Hire recommendation engine

---

# 🏗 Tech Stack

**Backend**
- Java
- Spring Boot
- Spring Security + JWT
- Spring Data JPA
- Hibernate

**Database**
- PostgreSQL / MySQL

**AI Integration**
- Groq LLM API
- Prompt-based structured JSON outputs

**Tools**
- Swagger / OpenAPI
- Maven
- Lombok

---

# 📦 Core Modules

auth → JWT authentication  
resume → resume upload + parsing  
job → job creation & management  
matching → AI job-resume scoring  
interview → AI interview generation  
evaluation → AI answer evaluation  
ai → Groq LLM client integration

---

# 🔐 Authentication

Role-based JWT security:

- CANDIDATE
- RECRUITER

Swagger supports Bearer token authorization for secured endpoints.

---

# 🧪 API Testing (Swagger)

Open Swagger UI:

http://localhost:8080/swagger-ui.html

**Recommended Test Flow**

1. Register user
2. Login → get JWT token
3. Authorize in Swagger
4. Upload resume
5. Analyze resume
6. Create job
7. Match resume to job
8. Generate interview questions
9. Evaluate candidate answers

---

# ⚙️ Environment Configuration

Set these in application.properties or environment variables:

GROQ_API_KEY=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
spring.datasource.url=jdbc:postgresql://localhost:5432/aihire  
spring.datasource.username=postgres  
spring.datasource.password=2611

---

# ▶️ Run Project

Build and run:

mvn clean install  
mvn spring-boot:run

---

# 📊 Example AI Outputs

**Resume Analysis**
- skills extracted
- primary role detected
- experience estimated
- seniority level
- confidence score

**Job Matching**
- match_score
- missing_skills
- fit_summary

**Interview Evaluation**
- technical_score
- communication_score
- strengths & weaknesses
- hire_recommendation

---

# 🧩 Architecture Flow

Controller → Service → AI Client → LLM → Structured JSON → Database

AI responses are constrained to strict JSON format for reliable parsing and scoring.

---

# 🏁 Hackathon Value

This project demonstrates:

- AI + Backend integration
- Real-world hiring automation use case
- LLM prompt engineering with structured outputs
- Production-style REST API architecture
- Secure role-based access control
- End-to-end intelligent evaluation pipeline

---

# 👨‍💻 Author

Amardeep Singh  
Backend + AI Systems Developer

---

# 📄 License

MIT License

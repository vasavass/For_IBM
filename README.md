# AI Support Triage System (PulseDesk)

## 📌 Description
This backend application processes user comments and determines if a comment should be escalated into a support ticket. When a comment is submitted, it is saved in the database and sent to an AI model hosted on Hugging Face. If the AI identifies a real issue or request, it automatically creates a ticket with an assigned title, summary, category, and priority.

## 🛠 Tech Stack
* **Java:** 21
* **Framework:** Spring Boot 4.0.5 (Web, Data JPA, Validation)
* **Database:** H2 Database (In-Memory)
* **AI Integration:** Hugging Face API (Model `Qwen/Qwen2.5-7B-Instruct`)
* **HTTP Client:** Spring `RestClient`
* **JSON Processing:** Jackson (`ObjectMapper`)

## 🚀 How to Run the Project Locally

### 1. Configure the Hugging Face API Key
The application requires an API key to call the Hugging Face Chat Completions endpoint.
Open the file `src/main/resources/application.properties` and insert your token:

```properties
huggingface.api.key=YOUR_HF_API_KEY_HERE
huggingface.api.url=https://router.huggingface.co/v1/chat/completions
```

### 2. Start the Application
You can run the project in two ways. No database installation is required as H2 runs in memory.

**Option A :IntelliJ IDEA:** Open the project and run the main class `org.example.ibm.IbmApplication`.

**Option B :Maven:** From the project root, run the following command in your terminal:
```bash
mvn spring-boot:run
```

## 📡 API Endpoints

### 1. Submit a comment for AI analysis
* **Method:** `POST`
* **URL:** `/comments`
* **Description:** The comment is saved and sent to the AI. If the AI marks it as a ticket, a new ticket is generated and linked to the comment.
* **Request Body (JSON):**
```json
{
  "text": "The app crashes when I try to open the settings menu. Please help!"
}
```

### 2. Get all generated tickets
* **Method:** `GET`
* **URL:** `/tickets`

### 3. Get a specific ticket
* **Method:** `GET`
* **URL:** `/tickets/{id}`

## 💡 Implementation Notes
* **Custom LLM Response Parsing:** Large Language Models often return markdown wrappers or conversational text alongside the requested JSON. To ensure stability, a custom JSON extractor was implemented to strip out extraneous text before passing the payload to Jackson's `ObjectMapper`.
* **Project Structure:** By agreement with the recruiter to expedite the test assignment delivery, a flat package structure is used without a deep base package hierarchy.

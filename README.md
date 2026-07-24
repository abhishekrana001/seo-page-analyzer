# 🚀 SEO Page Analyzer

A Spring Boot web application that analyzes any website and provides useful SEO insights such as HTTP status, response time, page title, meta description, H1 count, images without alt text, and total word count.

## ✨ Features

- Analyze any public website URL
- HTTP Status Code
- Response Time
- Page Title
- Meta Description
- H1 Tag Count
- Images Without Alt Attribute
- Word Count
- URL Validation
- Exception Handling
- Responsive User Interface

## 🛠️ Tech Stack

### Backend
- Java 17
- Spring Boot 3.5.4
- Maven
- Jsoup
- REST API

### Frontend
- HTML5
- CSS3
- JavaScript

### Deployment
- Render
- GitHub

## 📁 Project Structure

```
src
├── controller
├── service
├── dto
├── exception
├── util
└── resources
```

## 🚀 Running Locally

### Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/seo-page-analyzer.git
```

### Go to Project

```bash
cd seo-page-analyzer
```

### Run

```bash
./mvnw spring-boot:run
```

Application will start on:

```
http://localhost:8080
```

## 📡 API Endpoint

### Analyze Website

```
POST /api/analyze
```

### Request

```json
{
  "url": "https://google.com"
}
```

### Response

```json
{
  "httpStatus": 200,
  "responseTime": 180,
  "pageTitle": "Google",
  "metaDescription": "...",
  "h1Count": 1,
  "imagesWithoutAlt": 0,
  "wordCount": 1250
}
```

## 🌐 Live Demo

**Render:**

```
Paste your Render URL here
```

## 📷 Screenshots

Add screenshots of:
- Home Page
- Analysis Result
- Error Handling

## 👨‍💻 Author

**Abhishek Rana**

- GitHub: https://github.com/abhishekrana001

## 📄 License

This project is created for learning and internship assignment purposes.

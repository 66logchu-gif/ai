# API Integration Guide for Spring AI Gemini Service

This document provides instructions on how to integrate other applications with this Spring AI Gemini web service. The service is designed to be standalone and can be accessed via its RESTful API.

## Core Concepts

The service operates in two stages:
1.  **Configuration**: You must first provide a valid Gemini API Token. This token is held in memory and is required for all subsequent API calls.
2.  **Interaction**: Once the token is configured, you can use the chat and document processing functionalities.

---

## API Endpoints

### 1. Configure API Token

-   **Endpoint**: `POST /api/config/token`
-   **Description**: Sets the Gemini API Token for the service. This must be called before any other API.
-   **Request Body**:
    ```json
    {
      "token": "YOUR_GEMINI_API_TOKEN"
    }
    ```
-   **Success Response** (`200 OK`):
    ```json
    {
      "message": "Token updated successfully"
    }
    ```

### 2. Chat Interaction

-   **Endpoint**: `POST /api/chat`
-   **Description**: Sends a single message to the Gemini model and receives a response.
-   **Request Body**:
    ```json
    {
      "message": "Hello, what is Spring AI?"
    }
    ```
-   **Success Response** (`200 OK`):
    ```json
    {
      "message": "Spring AI is a project that aims to simplify the development of applications that incorporate artificial intelligence functionality."
    }
    ```
-   **Error Response** (`401 Unauthorized` if token is not set):
    ```json
    {
      "message": "Error: Gemini token not configured."
    }
    ```

### 3. Document Processing (Translate & Polish)

-   **Endpoint**: `POST /api/document/process`
-   **Description**: Translates and polishes a Markdown document into a specified target language, preserving the original formatting.
-   **Request Body**:
    ```json
    {
      "markdownText": "# Example\n\nThis is a *test*.",
      "targetLanguage": "Chinese"
    }
    ```
-   **Success Response** (`200 OK`):
    ```json
    {
      "processedText": "# 示例\n\n这是一个*测试*。"
    }
    ```

---

## How to Integrate

To integrate this service with your existing project:

1.  **Run the Service**: Ensure this Spring Boot application is running and accessible from your other project's environment.
2.  **Configure the Token**: From your application, make a `POST` request to `/api/config/token` with a valid Gemini API token.
3.  **Call the APIs**:
    -   For chat functionality, send `POST` requests to `/api/chat`.
    -   For document processing, send `POST` requests to `/api/document/process`.
4.  **Handle Responses**: Process the JSON responses in your application as needed.

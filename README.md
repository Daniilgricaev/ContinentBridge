# Continent-Bridge

A lightweight, single-threaded HTTP chat server built from scratch using pure **Java NIO** without heavy frameworks(for now :) ). It implements the **Long Polling** pattern for real-time message delivery.

## Architecture

![Continent-Bridge Architecture](docs/ContinentBridge.png)

### How It Works
1. **`ServerSocket` & `Accept`** — accepts incoming TCP connections in non-blocking mode using a `Selector` and registers them for read events (`OP_READ`).
2. **`HandleRequest`** — parses raw HTTP requests and routes them based on the HTTP method and path:
   * **`GET /`** — renders the HTML chat page along with the message history using the **JTE** template engine (`index.jte`).
   * **`GET /poll`** — registers the client in `PollingManager.waitMessage()`, keeping the connection open until a new message arrives.
   * **`POST`** — saves the new message to a thread-safe queue (`Messages`) and notifies all waiting clients.
3. **`PollingManager`** — manages active long-polling connections and broadcasts JSON notifications when the chat updates.

## Tech Stack
* **Java** (Java NIO: `ServerSocketChannel`, `SocketChannel`, `Selector`, `ByteBuffer`)
* **JTE (Java Template Engine)** — for server-side HTML rendering
## Future Stack
* **Java**
* **Spring framework**
* **PostgreSql**
* **Docker**
## Getting Started

1. Clone the repository in your directory:
   **if you use https:**
   ```bash
   https://github.com/Daniilgricaev/ContinentBridge.git
   ```
   **if you use ssh:**
   ```bash
   git@github.com:Daniilgricaev/ContinentBridge.git
   ```
2. Build and run the project using Maven/Gradle (or run the `ServerSocket` main class directly from your IDE).
   **If you want to use Maven**
    ```bash
   mvn package
   java -jar {your path}.jar
   ```
3. Open your browser and navigate to:
   ```text
   http://localhost:8080
   ```

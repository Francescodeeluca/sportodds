# SportOdds

A client/server communication example in Java using TCP sockets. A terminal client connects to a server, asks for a list of sports events and looks up their odds.

> Events and odds are made up. The program does not connect to any bookmaker, does not provide real odds and does not allow betting.

## Requirements

- JDK 8 or later (`javac` is needed to compile)
- Two terminals, one for the server and one for the client

## Compiling and running

From the project folder:

```
javac QuoteServer.java ClientHandler.java QuoteClient.java
```

Start the server first, then the client in a second terminal:

```
java QuoteServer
java QuoteClient
```

The client connects to `localhost` on port `1234`. To use another computer or another port, change the `SERVER` and `PORT` constants in `QuoteClient.java` (and `PORT` in `QuoteServer.java`) and recompile.

## Example

```
Welcome to SportOdds!

===== MENU SPORTODDS =====
1. List events
2. Event odds
3. Exit
Choose an option: 1
AVAILABLE EVENTS:
E1 - ... vs ... | 1: 1.80 | X: 3.40 | 2: 4.20
E2 - ... FC vs ... | 1: 2.10 | X: 3.20 | 2: 3.50
E3 - ... FC vs ... | 1: 1.65 | X: 3.60 | 2: 4.80

===== MENU SPORTODDS =====
1. List events
2. Event odds
3. Exit
Choose an option: 2
Enter the event ID (E1, E2, E3): E2
EVENT: ... FC vs ... | 1: 2.10 | X: 3.20 | 2: 3.50
SIMULATED DATA
```

## Protocol

Client and server exchange lines of text ending with a newline. Commands are case-insensitive.

| Command       | Server response                                                                  |
|---------------|----------------------------------------------------------------------------------|
| `LIST`        | `AVAILABLE EVENTS:`, one line per event, then `END`                              |
| `QUOTE <ID>`  | `EVENT: ...` and `SIMULATED DATA`, or `ERROR: event not found.`, then `END`      |
| `EXIT`        | `Connection closed. Goodbye!` and the connection is closed                       |
| anything else | `ERROR: invalid command.`, then `END`                                            |

Responses spanning several lines end with the `END` line, which tells the client when to stop reading. When a client connects, the server sends a welcome line.

## How it works

The server creates a `ServerSocket` on port 1234 and waits with `accept()`. For each connection it creates a `ClientHandler` and runs it in a new `Thread`, so several clients can be served at the same time. The client opens a `Socket`, reads responses with a `BufferedReader` and sends commands with a `PrintWriter`.

## Structure

| File                  | Contents                                            |
|-----------------------|-----------------------------------------------------|
| `QuoteServer.java`    | Starts the server and accepts connections           |
| `ClientHandler.java`  | Handles one client and holds the simulated events   |
| `QuoteClient.java`    | Terminal client with a menu                         |

## Limitations

- Events are hard-coded and never change.
- There is no authentication or encryption.
- The server can only be stopped manually (`Ctrl+C`).

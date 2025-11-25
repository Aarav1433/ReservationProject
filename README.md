# Movie Theater Reservation System

---

## Compilation and Execution

### Compiling
```bash
javac *.java
```

### Running the Server (start this first)
```bash
java Server
```

### Running the Client
```bash
java Client
```
You can run multiple clients at the same time in different terminals.

### Running Test Classes

#### ReservationTest: 
```bash
javac -cp .:/usr/lib/junit-platform-console-standalone.jar *.java
java -jar /usr/lib/junit-platform-console-standalone.jar --class-path . --scan-class-path
```

#### UserTest: 
```bash
javac -cp .:/usr/share/java/junit4.jar *.java
java -cp .:/usr/share/java/junit4.jar org.junit.runner.JUnitCore UserTest
```

---

## Submission

Carson Chan - Submitted Vocareum workspace for phase 1
Archisha Turkane - Submitted Vocareum workspace for phase 2

---

## Class Descriptions

### Client.java
**Functionality:** Handles the client side communication with the server. Connects to localhost on port 4242 and uses BufferedReader and PrintWriter to send and receive messages. The main loop keeps running until the server sends a message starting with "Bye".

**Testing:** Manually tested by starting the server then starting multiple clients. Verified that each client could register/login and make reservations without issues. Tested with 3+ clients at the same time.

**Relationship:** Implements ClientInterface. Talks to the Server class through socket connection. Does not store any data locally.

---

### ClientInterface.java
**Functionality:** Empty interface for Client implementations.

**Relationship:** Implemented by Client.

---

### Server.java
**Functionality:** Handles all the server side processing. Implements Runnable so each client gets their own thread. The run() method handles the full login/registration flow and then the reservation creation flow. Uses synchronized(lock) blocks around all file operations to prevent multiple threads from corrupting the data. The main method creates a ServerSocket on port 4242 and accepts new client connections in a loop.

**Testing:** Manually tested by connecting 5+ clients at once. Had multiple clients try to register the same username at the same time - only one succeeded. Had multiple clients try to book the same seat at the same time - only one succeeded. Verified the database files had no corrupted data after all the concurrent operations.

**Relationship:** Implements ServerInterface and Runnable. Uses User class for login/registration. Uses Reservation class for making reservations. Does all the computation while clients just handle input/output.

---

### ServerInterface.java
**Functionality:** Interface that defines run() method for the server.

**Relationship:** Implemented by Server.

---

### User.java
**Functionality:** Represents a user account with username, password, and a unique UUID passkey. Has static methods to add users, check if users exist, login with username/password or passkey, and delete users. Writes to and reads from database/users.txt file. Validates that usernames and passwords are not null, not empty, and don't contain commas (which would break the CSV format).

**Testing:** JUnit tests for creating users, checking if users exist, both login methods, deleting users, and handling null/empty inputs. Tested edge cases like empty files and files that don't exist yet. All constructors and methods except run were tested.

**Relationship:** Implements UserInterface. Used by Server for authentication. Used by UserDriver for standalone testing.

---

### UserInterface.java
**Functionality:** Defines methods that User class needs to implement: getUsername(), getPassword(), getUniquePasskey(), printUserInfo(), and toString().

**Relationship:** Implemented by User.

---

### UserDriver.java
**Functionality:** Standalone program to test the user system without running the server. Has a menu that lets you register or login using either username/password or passkey.

**Testing:** Manually tested registration, both login methods, duplicate username rejection, and wrong password handling.

**Relationship:** Uses User class methods. Separate from the Client/Server.

---

### Reservation.java
**Functionality:** Represents a reservation with username, party size, price, datetime, and seat array. Has methods to write to file, read from file, get seats taken for a specific datetime, and validate seat names. Seat names are like "5C" and there are 40 total seats (1A-10A, 1B-10B, 1C-10C, 1D-10D).

**Testing:** JUnit tests for creating reservations, all getters, writing to file, reading from file, getSeatsTaken(), and isValidSeat(). Tested edge cases like empty files and invalid seat names. All constructors and methods except run were tested.

**Relationship:** Implements ReservationInterface. Used by Server to create and manage reservations. Used by ReservationDriver for standalone testing.

---

### ReservationInterface.java
**Functionality:** Defines methods for Reservation class: getUserName(), getDateTime(), getPartySize(), getPrice(), getSeats(), writeToFile(), and toString().

**Relationship:** Implemented by Reservation.

---

### ReservationDriver.java
**Functionality:** Standalone program to test the reservation system without the server. Shows a menu to create, delete, or view reservations. Walks you through entering party size, date, time, and selecting seats.

**Testing:** Manually tested creating reservations, selecting seats, checking that taken seats can't be selected again, and file writing.

**Relationship:** Uses Reservation and MovieTheater classes. Separate from Client/Server.

---

### MovieTheater.java
**Functionality:** Represents the theater with a 4x10 seat grid (40 seats total). Has methods to print the seats (* = available, X = reserved), get the price based on demand (19 + 10^(seatsReserved/28)), count reserved and available seats, and reserve a seat.

**Testing:** JUnit tests for seat counting, price calculation, price rounding, and reserving seats. Tested that IndexOutOfBoundsException is thrown for invalid coordinates.

**Relationship:** Implements MovieTheaterInterface. Uses Reservation objects. Used by ReservationDriver.

---

### MovieTheaterInterface.java
**Functionality:** Defines methods for MovieTheater: printSeats(), getSeatPrice(), getSeatsReserved(), getSeatsLeft(), and reserveSeat().

**Relationship:** Implemented by MovieTheater.

---

### UserTest.java
**Functionality:** JUnit test class for User.java. Tests user creation, duplicate checking, both login methods, delete user with different return codes (1=success, 2=wrong password, 0=not found), and null/empty input handling.

**Relationship:** Tests User class.

---

### ReservationTest.java
**Functionality:** JUnit test class for Reservation.java. Tests constructor, getters, file writing and reading, getSeatsTaken(), isValidSeat(), and edge cases.

**Relationship:** Tests Reservation class.

---

### MovieTheaterTest.java
**Functionality:** JUnit test class for MovieTheater.java. Tests seat counting, price calculation, and seat reservation.

**Relationship:** Tests MovieTheater class.

---

## Manual Testing for IO

Can't test network stuff with JUnit so we tested it manually:

### Test 1: Single Client
Started the server, then started a client. Registered a new account and made a reservation. Checked that the files database/users.txt and database/reservations.txt were created and had the right data.

### Test 2: Multiple Clients
Started the server and then 3 clients at the same time. Each one registered a different username and made reservations for the same time slot with different seats. Everything worked and no data got corrupted.

### Test 3: Duplicate Usernames
Started 2 clients at the exact same time and had both try to register with username "test". Only one got it and the other one got an error message. Checked the file and there was only one entry.

### Test 4: Double Booking Seats
Made a reservation with seat 5C, then started 2 clients and had both try to book seat 5C for the same time. Only one succeeded. No double booking happened.

### Test 5: Both Login Methods
Tested logging in with username/password and with the passkey. Both worked. Also tested wrong password and it gave an error.

### Test 6: Bad Input
Tried entering invalid seat names like "11A" or "5E" and it rejected them. Tried invalid dates and they were handled properly.

### Test 7: Disconnecting
Started a client and killed it with Ctrl+C in the middle of making a reservation. The server kept running and other clients could still connect.

### Test 8: File Corruption Check
Did 10+ reservations with multiple clients running at the same time. Checked both database files and they had no corrupted data. All the CSV formatting was correct.

All tests passed. The synchronized blocks work and prevent race conditions.

---

## Database Files

**database/users.txt** - Format: username,password,UUID

**database/reservations.txt** - Format: username,partySize,price,dateTime,[seats]

Files are created automatically if they don't exist.

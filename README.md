# ReservationProject

---

## Part 1: Compile & Run:

### ReservationTest.java: 
- Compile by typing javac -cp .:/usr/lib/junit-platform-console-standalone.jar *.java into the terminal and pressing enter
- Run by typing java -jar /usr/lib/junit-platform-console-standalone.jar --class-path . --scan-class-path into the terminal and pressing enter
  
### UserTest.java: 
Compile by typing javac -cp .:/usr/share/java/junit4.jar *.java into the terminal and pressing enter
Run by typing java -cp .:/usr/share/java/junit4.jar org.junit.runner.JUnitCore UserTest into the terminal and pressing enter

---

## Part 2: Team Submission Responsibilities

**Archisha Turkane**  
- Completed interfaces and test cases for all classes  
- Wrote Java documentation for all classes  
- Debugged `User.java`, `Reservation.java`, `MovieTheater.java`  
- Completed Part 2 of the README documentation  

**Carson Chan**  
- Completed `User.java`, `Reservation.java`, `MovieTheater.java`, `UserDriver.java`, and `ReservationDriver.java`  
- Debugged `ReservationTest.java`  
- Wrote Java documentation for all completed files  

**Aarav Patel**  
- Contributed to `User.java`, `Reservation.java`, and `MovieTheater.java`  

**Avaneesh Konda**  
- Wrote Part 1 of the README documentation  

**Shane Wolosyzn**  
- Wrote Part 3 of the README documentation, documenting functionality, test cases, and relationship for all classes.
- Debugged test classes


## Part 3: Class Descriptions

---

### **MovieTheater Class**
**Functionality:** Represents a 4x10 seat grid and implements `MovieTheaterInterface`. Contains methods:
- `printSeats()` – displays `*` for available and `X` for reserved.
- `getSeatPrice()` – dynamically generates prices based on demand.
- `getSeatsReserved()` – returns total reserved seats.
- `getSeatsLeft()` – returns remaining seats.
- `reserveSeat()` – reserves a specific seat.

**Testing:** Reserved a seat using `reserveSeat()`, confirmed seat shows `X`, `getSeatsReserved()` increments, `getSeatsLeft()` decrements, and `getSeatPrice()` increases slightly. Tested invalid seat coordinates to confirm `IndexOutOfBoundsException`.

**Relationship:** Uses `Reservation` for seat bookings, implements `MovieTheaterInterface`, and acts as the seat manager. Used by `ReservationDriver` to check availability before booking.

---

### **Reservation Class**
**Functionality:** Represents a single booking, storing customer name, seat coordinates, and price. Includes:
- `getName()`, `getRow()`, `getColumn()`, `getPrice()`
- `toString()` for formatted output.

**Testing:** Created multiple `Reservation` objects and verified data via getters and `toString()`. Confirmed invalid or duplicate seats are rejected by `MovieTheater`.

**Relationship:** Used by `MovieTheater` to record bookings. Acts as data unit for reservations and accessed by `ReservationDriver` for confirmations.

---

### **MovieTheaterInterface**
**Functionality:** Defines behavior for any `MovieTheater` implementation. Declares:
- `printSeats()`, `reserveSeat()`, `getSeatPrice()`, `getSeatsReserved()`, `getSeatsLeft()`.

**Testing:** Verified `MovieTheater` correctly implements all methods. Confirmed polymorphism through interface reference.

**Relationship:** Implemented by `MovieTheater` for consistent behavior. Enables `ReservationDriver` to interact without knowing details.

---

### **ReservationDriver Class**
**Functionality:** Main driver handling user input, seat reservations, and output. Interacts with `MovieTheater` for seat layout and reservation processing.

**Testing:** Simulated user input to confirm updates in seat layout and exception handling for invalid data. Checked final summary output.

**Relationship:** Uses `MovieTheater` (via `MovieTheaterInterface`) and `Reservation` objects. Connects user actions to backend logic.

---

### **ReservationInterface**
**Functionality:** Defines structure for reservation-related classes. Declares:
- `getUserName()`, `getDateTime()`, `getPartySize()`, `getPrice()`, `getSeats()`, `writeToFile(File f)`, `toString()`.

**Testing:** Confirmed `Reservation` implements all methods. Tested method outputs and file writing format:  
`username, party_size, price, date_time, seats`.

**Relationship:** Implemented by `Reservation`. Used by `MovieTheater` and `ReservationDriver` for consistent booking management.

---

### **User Class**
**Functionality:** Manages account creation, login, and deletion. Implements `UserInterface`. Supports username/password and passkey authentication with file persistence. Includes:
- `userExists()`, `login()`, `deleteUser()`, `printUserInfo()`.

**Testing:** Added valid/invalid users to confirm validation. Verified `userExists()` and `deleteUser()` behavior. Tested both login types.

**Relationship:** Implements `UserInterface`. Used by `UserDriver` for account operations. Indirectly linked with reservations through authentication.

---

### **UserInterface**
**Functionality:** Defines required structure for user-related classes. Declares:
- `getUsername()`, `getPassword()`, `getUniquePasskey()`, `printUserInfo(File file)`.

**Testing:** Verified `User` implements all methods. Confirmed polymorphism works via interface references.

**Relationship:** Implemented by `User`. Used by `UserDriver` to handle users without depending on implementation.

---

### **UserDriver Class**
**Functionality:** Controls user registration and login via console input. Uses methods from `User` like `addUser()`, `login()`, and `userExists()`.

**Testing:** Simulated login and registration flows. Verified correct/incorrect credentials, duplicate detection, and both login modes.

**Relationship:** Directly interacts with `User`. Acts as front-end for all user operations before integration with reservation and theater systems.

---

### **MovieTheaterTest Class**
**Functionality:** JUnit test class verifying `MovieTheater` logic, seat boundaries, and dynamic pricing. Uses `@Before` for setup and helper method `expectedPrice()`.

**Testing:** Checked seat counts, price increase, and invalid coordinates using `@Test(expected = IndexOutOfBoundsException.class)`.

**Relationship:** Tests `MovieTheater` with `Reservation` objects. Depends on JUnit assertions and indirectly validates interface implementation.

---

### **ReservationTest Class**
**Functionality:** JUnit test for `Reservation`. Verifies creation, file operations, getters, and seat data.

**Testing:** Checked data accuracy, file writing/reading, and `toString()` formatting. Ensured proper cleanup and exception handling.

**Relationship:** Tests `Reservation` and indirectly supports `MovieTheater` by validating reservation storage and retrieval.

---

### **UserTest Class**
**Functionality:** JUnit test for `User`. Validates creation, login, deletion, and file persistence with `@Before` and `@After`.

**Testing:** Checked getter accuracy, add/delete functionality, file writing, and both login methods. Verified return codes from `deleteUser()`.

**Relationship:** Tests `User`, supports integration with `UserInterface` and `UserDriver`. Uses Java I/O to validate persistent data.


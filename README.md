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

Carson Chan - Submitted project repository on Vocareum

## Part 3: Class Descriptions

---

### **Reservation Class**
**Functionality:** Represents a single booking, storing customer name, seat coordinates, and price. Includes:
- `getUserName()` - returns the name of the User who booked the reservation.
- `getPartySize()` - returns the integer party size.
- `getPrice()` - returns the price of the reservation.
- `getDateTime()` - returns the date time object of the reservation.
- `getSeats()` - returns the seats that were reserved.
- `getSeatsTaken()` - returns an array of the seats taken at a specific date and time.
- `writeToFile()` - writes the current Reservation object to the designated text file.
- `readFromFile()` - returns an array of reservation object derived from the text file.
- `toString()` for formatted output.

**Testing:** Created multiple `Reservation` objects and verified data via getters, file reading/writing and `toString()`. Tests functionality of `getSeatsTaken()`

**Relationship:** Used by `Server` to record bookings. 

---

### **ReservationInterface**
**Functionality:** Defines structure for reservation-related classes. Declares:
- `getUserName()`, `getDateTime()`, `getPartySize()`, `getPrice()`, `getSeats()`, `writeToFile(File f)`, `toString()`.

**Testing:** Confirmed `Reservation` implements all methods. Tested method outputs and file writing format:  
`username, party_size, price, date_time, seats`.

**Relationship:** Implemented by `Reservation`.

---

### **User Class**
**Functionality:** Manages account creation, login, and deletion. Implements `UserInterface`. Supports username/password and passkey authentication with file persistence. Includes:
- `getUsername()` - returns the username of the current User object.
- `getPassword()` - returns the password associated with the user.
- `getUniquePasskey()` - returns the unique UUID passkey assigned to the user.
- `addUser()` - Adds user object to the users.txt file.
- `userExists()` - Reads through the users.txt file and returns whether the user exists in the file.
- `login()` - Method that allows for the instantiation of the User object during execution. Password/passkey protected.
- `deleteUser()` - Deletes the user information from the users.txt file.
- `printUserInfo()` - Prints the username of each user in the text file.

**Testing:** Added valid/invalid users to confirm validation. Verified `userExists()` and `deleteUser()` behavior. Tested both login types.

**Relationship:** Implements `UserInterface`. Executed through `Server`. Indirectly linked with reservations through authentication.

---

### **UserInterface**
**Functionality:** Defines required structure for user-related classes. Declares:
- `getUsername()`, `getPassword()`, `getUniquePasskey()`, `printUserInfo(File file)`.

**Testing:** Verified `User` implements all methods. Confirmed polymorphism works via interface references.

**Relationship:** Implemented by `User`.

---

### **ReservationTest Class**
**Description:** test-cases class for Reservation.java

**Functionality:** tests Reservation constructor/getters/setters, writeToFile and readFromFile, multiple reservations, empty file, edge cases with party size, setTime(), setDate().

**Relationship:** Tests `Reservation` objects.

---

### **UserTest Class**
**Description:** test-cases class for User.java

**Functionality:** tests addUser creates accounts, userExists detects duplicates, login by username/password, login by passkey (UUID), deleteUser return codes (1 = deleted, 2 = username found/wrong password, 0 = username not found), printUserInfo() prints correct information, addUser() and login() with null and empty username and password, deleteUser with null password

### **ReservationGUI Class**
**Description:** GUI part of the program that enables interaction with the program visually.

**Functionality:** Creates a main JFrame and JPanel with a card layout, then has functions that switch to a certain panel based on what button is selected. A new GUI is made everytime the program is run, acting as the client half of the client-server interaction. Calls multiple methods for retrieving/manipulating data by sending data through the client class to the server class. 

**Relationship:** Uses `Client` and `Server` to communicate information retrieved from the GUI. Uses `ReservationGUIInterface` for declared methods 

### **ReservationGUI Interface**
**Description:** Interface for the GUI program that includes documentation for its methods

**Relationship** Interface for the GUI

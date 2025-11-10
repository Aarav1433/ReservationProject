# ReservationProject

Compile & Run:
ReservationTest.java: 
Compile by typing javac -cp .:/usr/lib/junit-platform-console-standalone.jar *.java into the terminal and pressing enter
Run by typing java -jar /usr/lib/junit-platform-console-standalone.jar --class-path . --scan-class-path into the terminal and pressing enter
UserTest.java: 
Compile by typing javac -cp .:/usr/share/java/junit4.jar *.java into the terminal and pressing enter
Run by typing java -cp .:/usr/share/java/junit4.jar org.junit.runner.JUnitCore UserTest into the terminal and pressing enter

### Team Responsibilities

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
- Debugged ReservationTest.java


### Class Descriptions:
MovieTheater Class: 
	Functionality: Represents a 4x10 seat grid, implements the MovieTheaterInterface. Contains methods printSeats(), displaying * for available and X for reserved. getSeatPrice(): generates price dynamically based on demand. getSeatsReserved: returns total number of reserved seats. getSeatsLeft(): returns number of remaining seats. reserveSeat() places a reservation at a specific seat.
	Testing: Reserved a seat using the reserveSeat() function, confirmed seat shows X after printing, getSeatsReserved increments, getSeatsLeft decrements, and getSeatPrice increases slightly. Tested invalid seat coordinates to confirm IndexOutOfBoundsException is thrown.
	Relationship to other classes: Uses Reservation class for seat bookings, implements MovieTheaterInterface, acts as the seat manager, whereas reservation is the booking record. Used by ReservationDriver to check availability before writing a reservation.

Reservation Class:
 Functionality: Represents an individual seat booking, storing customer name, seat coordinates, and price. Includes methods like getName(), getRow(), getColumn(), and getPrice() to access reservation details. Also includes a toString() method for formatted output of reservation information.
 Testing: Created multiple Reservation objects with various seat positions and confirmed data integrity through getters and toString() output. Verified that invalid or duplicate seat inputs are rejected by the MovieTheater class rather than Reservation itself.
 Relationship to other classes: Used by MovieTheater to record and manage booked seats. Acts as the data unit for each reservation stored within the theater system. Accessed by ReservationDriver for displaying confirmation details after booking.

MovieTheaterInterface:
 Functionality: Defines the required behaviors for any MovieTheater implementation. Declares abstract methods such as printSeats(), reserveSeat(), getSeatPrice(), getSeatsReserved(), and getSeatsLeft() to enforce consistent functionality across different theater models.
 Testing: Verified that MovieTheater properly implements all interface methods and adheres to the defined signatures. Confirmed polymorphism works by referencing MovieTheater objects through the interface type.
 Relationship to other classes: Implemented by MovieTheater to ensure consistent behavior. Allows ReservationDriver to interact with any class following this interface without knowing implementation details.

ReservationDriver Class:
 Functionality: Acts as the main program driver, handling user input, seat reservation requests, and output display. Interacts with the MovieTheater to print seat layouts, process reservations, and calculate total sales.
 Testing: Simulated multiple user interactions to ensure seat reservations updated the MovieTheater display correctly. Verified exception handling for invalid input and seat coordinates. Checked final output summary for accuracy.
 Relationship to other classes: Uses MovieTheater (through MovieTheaterInterface) to manage seat data and Reservation objects to record bookings. Serves as the controller connecting user actions to backend theater logic.

ReservationInterface:
 Functionality: Defines the core structure for all reservation-related classes, ensuring standardized data handling and output formatting. Declares essential methods including getUserName(), getDateTime(), getPartySize(), getPrice(), and getSeats() to retrieve reservation details. Also includes writeToFile(File f) for saving reservation records and toString() for displaying formatted reservation information.
 Testing: Confirmed that the Reservation class fully implements each declared method. Tested method outputs to ensure accurate data return (e.g., correct date, price, and seat list). Verified that writeToFile() correctly formats and writes data in the specified CSV structure: username, party_size, price, date_time, seats.
 Relationship to other classes: Implemented by the Reservation class to standardize booking operations. Used by MovieTheater to manage seat reservations and by ReservationDriver to process and display booking confirmations. Enables consistent structure across potential extensions like group or VIP reservations.

User Class:
 Functionality: Manages user accounts including creation, login, and deletion. Implements UserInterface. Handles file-based persistence through reservations.txt, supporting both username/password and passkey authentication. Generates unique passkeys for each new user and provides validation to prevent duplicate or invalid entries. Includes helper methods like userExists(), login(), deleteUser(), and printUserInfo().
 Testing: Added new users with valid and invalid data to confirm validation logic. Verified userExists() correctly detects existing users. Tested both login methods (with credentials and passkey). Confirmed deleteUser() removes entries properly and returns correct status codes. Checked printed user info output.
 Relationship to other classes: Implements UserInterface. Used by UserDriver for account management operations. Interacts indirectly with Reservation and MovieTheater via user authentication before booking.

UserInterface:
 Functionality: Defines the required structure for user-related classes. Declares methods like getUsername(), getPassword(), getUniquePasskey(), and printUserInfo(File file) to standardize how user data is accessed and displayed. Ensures consistent design between different user-handling implementations.
 Testing: Confirmed User properly implements all interface methods. Verified interface-based polymorphism works by referencing User objects through UserInterface.
 Relationship to other classes: Implemented by User to enforce a consistent contract for user operations. Utilized by UserDriver to perform actions without depending on implementation details.

UserDriver Class:
 Functionality: Acts as the controller for user interactions within the application. Handles user registration and login via console input, supporting both traditional (username/password) and unique passkey authentication. Guides users through input prompts and leverages methods from the User class for all backend operations such as addUser(), login(), and userExists().
 Testing: Simulated full login and registration flows. Verified that correct credentials allow access, incorrect ones display error messages, and duplicate usernames trigger retry prompts. Tested both login options (username/password and passkey) for accuracy. Confirmed the program terminates correctly upon successful login or registration.
 Relationship to other classes: Directly interacts with the User class (which implements UserInterface). Serves as the front-end driver for all user-related actions and data entry before integrating with reservation and theater components. Does not modify user data directly — all persistence and validation are handled by User.

MovieTheaterTest Class:  
     Functionality: Unit test class designed to verify the behavior of MovieTheater. Uses JUnit to test seat reservation logic, boundary conditions, and dynamic pricing accuracy. Includes setup through @Before to initialize a fresh MovieTheater object before each test. Private helper method expectedPrice() calculates the theoretical ticket price for comparison against the program’s dynamic pricing formula. 
     Testing: Validated initial state values for seat availability and price. Confirmed that reserving seats updates reserved and remaining counts correctly, and that price increases dynamically with demand. Tested multiple valid reservations to ensure no data overwriting occurs. Used @Test(expected = IndexOutOfBoundsException.class) to verify that invalid seat coordinates throw exceptions. All assertions confirmed accurate and stable functionality.
   Relationship to other classes: Tests the MovieTheater class using Reservation objects. Depends on Reservation for simulating seat bookings and on JUnit for assertion validation. Does not directly interact with the MovieTheaterInterface, but indirectly validates its implemented behavior through the MovieTheater class.

ReservationTest Class:
  Functionality: Unit test class for Reservation. Uses JUnit to verify correct functionality of reservation creation, file operations, getters, and seat management. Employs @Before to set up a consistent Reservation instance and @After to clean up test artifacts. Tests cover both object-level and file-level behavior.
  Testing: Validated getter methods for accurate retrieval of username, price, date/time, and seat information. Confirmed that multiple reservations can be written to and read from a text file without overwriting. Ensured correct string formatting in toString() and verified that file content matches expected output. Tested getSeatsTaken() for correct seat lookup by date and verified readFromFile() to ensure accurate deserialization of multiple reservations. Exception handling tests ensure robust I/O performance.  
     Relationship to other classes: Directly tests and depends on Reservation. Indirectly supports MovieTheater by validating that reservation data can be accurately stored and retrieved from persistent storage. Uses standard Java I/O classes (File, BufferedReader, Files) for file manipulation.

UserTest Class: 
  Functionality: Unit test class for User. Uses JUnit to validate core user account management features including account creation, authentication, deletion, and file-based persistence. Employs @Before to initialize a consistent user state before each test and @After to remove test artifacts. Verifies that user data is correctly written to and read from the designated file. 
  Testing: Validated getter methods (getUsername) and string representation (toString). Confirmed that users are successfully added and stored in files via addUser(), and verified that userExists() returns accurate results. Tested printUserInfo() output redirection to ensure formatted console display. Verified login() using both username/password and passkey authentication signatures. Confirmed that deleteUser() correctly handles all return codes (invalid password, successful deletion, user not found). 
  Relationship to other classes: Directly tests the User class. Supports integration with UserInterface and UserDriver by ensuring that underlying user management operations function correctly for higher-level system interactions. Utilizes Java I/O for persistent storage validation (File, BufferedReader, Files).


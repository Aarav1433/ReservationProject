import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.*;


public class ReservationGUI extends Thread {
    private static JFrame frame;
    private static Client client;
    private static final String[] TIMES = {"12:00 p.m.","02:00 p.m.","04:00 p.m.","06:00 p.m.","08:00 p.m.","10:00 p.m."};
    private static User user;
    private static String currentPage;
    private static LocalDateTime dateTime;
    private static double price;
    private static ArrayList<String> seatsSelected;
    private static ArrayList<String> seatsTaken;
    private static ArrayList<JToggleButton> seatButtons;
    private static HashMap<String, String> map;
    private static final Object LOCK = new Object();

    private static JList<Object> reservationList;
    private static JPanel mainPanel;
    private static JPanel welcomePanel;
    private static JPanel loginPanel;
    private static JPanel loginWithPasskeyPanel;
    private static JPanel registerPanel;
    private static JPanel reservationPanel;
    private static JPanel reservationViewPanel;
    private static JPanel reservationBookPanel;
    private static JPanel confirmReservationPanel;

    private static CardLayout cardLayout;
    private static JTextField usernameLoginField;
    private static JTextField passwordLoginField;
    private static JTextField passwordRegisterField;
    private static JTextField usernameRegisterField;
    private static JTextField passkeyField;
    private static JComboBox<String> yearField;
    private static JComboBox<Object> monthField;
    private static JComboBox<String> dayField;
    private static JComboBox<String> timeField;

    private static JButton backButton;
    private static JButton logoutButton;
    private static JButton loginButton;
    private static JButton passkeyLoginInsteadButton;
    private static JButton loginWithPasskeyButton;
    private static JButton registerButton;
    private static JButton confirmRegisterButton;
    private static JButton confirmLoginButton;
    private static JButton deleteReservationButton;
    private static JButton bookReservationButton;
    private static JButton viewReservationsButton;
    private static JButton confirmReservationButton;
    private static JButton createReservationButton;

    private static JLabel welcomeMessage;
    private static JLabel confirmationTitle;
    private static JLabel priceLabel;
    private static JLabel finalUsername;
    private static JLabel finalPartySize;
    private static JLabel finalDate;
    private static JLabel finalTime;
    private static JLabel finalSeats;

    public static void makeMap() {
        map = new LinkedHashMap<>();
        map.put("January", "01");
        map.put("February", "02");
        map.put("March", "03");
        map.put("April", "04");
        map.put("May", "05");
        map.put("June", "06");
        map.put("July", "07");
        map.put("August", "08");
        map.put("September", "09");
        map.put("October", "10");
        map.put("November", "11");
        map.put("December", "12");
    }
    public static void showError(String message) {
        JOptionPane.showMessageDialog(frame, "Error: " + message, "Error", JOptionPane.ERROR_MESSAGE);
    }



    static ItemListener itemListener = new ItemListener() {

        @Override
        public void itemStateChanged(ItemEvent e) {
            if (yearField.getSelectedIndex() == -1 || monthField.getSelectedIndex() == -1 ||
                    dayField.getSelectedIndex() == -1 || timeField.getSelectedIndex() == -1) {
                return;
            }
            try {
                dateTime = LocalDateTime.parse(yearField.getSelectedItem() + "-" +
                                map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem() + "T" +
                                timeField.getSelectedItem().toString().substring(0, 5));
                SeatsPanel.updateSeatsTaken(dateTime);
            } catch (DateTimeParseException ex) {
                showError("Invalid date format");
            } catch (DateTimeException ex) {
                showError("Invalid date");
            }
        }

    };

    static ActionListener actionListener = new ActionListener() {
        /**
         * Invoked when an action occurs.
         *
         * @param e the event to be processed
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == loginButton) {
                openLoginPanel();
            }
            if (e.getSource() == registerButton) {
                openRegisterPanel();
            }
            if (e.getSource() == confirmLoginButton) {
                try {
                    client.sendMessage(usernameLoginField.getText() + "," + passwordLoginField.getText() + ",LOGIN");
                    user = (User) client.readObject();
                    if (user == null) {
                        JOptionPane.showMessageDialog(frame, "Invalid username or password!", "Error", JOptionPane.ERROR_MESSAGE);
                        usernameLoginField.setText("");
                        passwordLoginField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        usernameLoginField.setText("");
                        passwordLoginField.setText("");
                        openReservationPanel();
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if  (e.getSource() == confirmRegisterButton) {
                synchronized (LOCK) {
                    try {
                        client.sendMessage(usernameRegisterField.getText() + ","
                                + passwordRegisterField.getText() + ",MAKEUSER");
                        user = (User) client.readObject();
                        JOptionPane.showMessageDialog(frame, "Registration Successful!\n Remember your passkey: " + user.getUniquePasskey(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        openReservationPanel();
                    } catch (IOException ex) {
                        showError("IO Exception.");
                    } catch (InvalidUserException ex) {
                        showError(ex.getMessage());
                    }
                }
            }
            if (e.getSource() == loginWithPasskeyButton) {
                try {
                    client.sendMessage(passkeyField.getText() + ",PASSKEY");
                    user = (User) client.readObject();
                    if (user == null) {
                        JOptionPane.showMessageDialog(frame, "Invalid passkey!", "Error", JOptionPane.ERROR_MESSAGE);
                        passkeyField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        passkeyField.setText("");
                        openReservationPanel();
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if (e.getSource() == bookReservationButton) {
                openReservationBookPanel();
            }
            if (e.getSource() == viewReservationsButton) {
                try {
                    openReservationsViewPanel();
                } catch (IOException ex) {
                    showError("Reservation file not found!");
                }
            }
            if (e.getSource() == backButton) {
                openLastPage();
            }
            if (e.getSource() == passkeyLoginInsteadButton) {
                openPasskeyLoginPanel();
            }
            if (e.getSource() == deleteReservationButton) {
                try {
                    client.sendMessage(user.getUsername() + ",getReservationsForUser");
                    Reservation[] reservations = (Reservation[]) client.readObject();
                    Reservation rToDelete = reservations[reservationList.getSelectedIndex()];

                    int answer = JOptionPane.showOptionDialog(frame, "Are you sure you would like to delete this event?",
                            "Delete Event",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null, null, null);
                    if (answer == JOptionPane.YES_OPTION) {
                        Reservation.removeFromFile(rToDelete);
                        JOptionPane.showMessageDialog(frame, "Event deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        openReservationPanel();
                    }
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

            }

            if (e.getSource() == confirmReservationButton) {
                SeatsPanel.getSeatsSelected();
                if (seatsSelected == null || seatsSelected.isEmpty()) {
                    showError("Please select a seat!");

                } else {
                    try {
                        LocalDate selectedDate = LocalDate.parse(yearField.getSelectedItem() + "-" + map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem());

                        if (selectedDate.isAfter(LocalDate.now().plusMonths(3))) {
                            showError("Selected date is farther than 3 months!");
                        } else if (selectedDate.compareTo(LocalDate.now()) < 0) {
                            showError("Cannot book previous dates");
                        } else {
                            openConfirmReservationPanel();
                        }
                    } catch (DateTimeParseException ex) {
                        showError("Invalid date format");
                    }
                }
            }
            if  (e.getSource() == createReservationButton) {
                String username = user.getUsername();
                int partySize = seatsSelected.size();
                double newPrice = 10.00;
                synchronized (LOCK) {
                    client.sendMessage(dateTime + ",getSeatsTaken");
                    try {
                        seatsTaken = (ArrayList<String>) client.readObject();
                    } catch (IOException ex) {
                        System.out.println(ex.getMessage());

                    }

                    String[] seats = seatsSelected.toArray(new String[seatsSelected.size()]);
                    for (String seat : seats) {
                        if (seatsTaken.contains(seat)) {
                            showError("One or more seats is already taken during this date/time!");
                            openReservationBookPanel();
                            seatsSelected.clear();
                            return;
                        }

                    }
                    client.sendMessage(username + "," + partySize + "," + newPrice + "," + dateTime + ",[" + String.join(",", seats) + "],WriteReservationToFile");

                    SeatsPanel.updateSeatsTaken(dateTime);
                    JOptionPane.showMessageDialog(frame, "Reservation Created!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    openReservationPanel();
                }
            }
            if (e.getSource() == logoutButton) {
                logout();
            }
        }

    };


    static void openLoginPanel() {
        currentPage = "login";
        cardLayout.show(mainPanel, "login");
    }
    static void openPasskeyLoginPanel() {
        currentPage = "passkeyLogin";
        cardLayout.show(mainPanel, "passkeyLogin");
    }
    static void openRegisterPanel() {
        currentPage = "register";
        cardLayout.show(mainPanel, "register");
    }

    static void openReservationPanel() {
        currentPage = "reservation";
        cardLayout.show(mainPanel, "reservation");
        welcomeMessage.setText("Welcome, " + user.getUsername() + "!");
    }
    static void openLastPage() {
        HashMap<String, String> newMap = new HashMap<>();
        map.put("reservationsView", "reservation");
        map.put("reservationBook", "reservation");
        map.put("confirmReservation", "reservationBook");
        map.put("login", "welcome");
        map.put("register", "welcome");
        map.put("passkeyLogin", "login");
        if (newMap.get(currentPage) != null) {
            cardLayout.show(mainPanel, newMap.get(currentPage));
            currentPage = newMap.get(currentPage);
        }
    }

    static void logout() {
        if (!(currentPage.equals("login") ||  currentPage.equals("register") || currentPage.equals("welcome"))) {
            int choice = JOptionPane.showOptionDialog(frame, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);
            if (choice == JOptionPane.YES_OPTION) {
                cardLayout.show(mainPanel, "welcome");
                currentPage = "welcome";
            }
        }

    }

    static void openReservationsViewPanel() throws IOException {
        reservationViewPanel.removeAll();
        client.sendMessage(user.getUsername() + ",getReservationsForUser");
        Reservation[] reservations = (Reservation[]) client.readObject();

        String[] reservationNames = new String[reservations.length];
        for (int i = 0; i < reservations.length; i++) {
            reservationNames[i] = reservations[i].getDateTime() + " " + Arrays.toString(reservations[i].getSeats());
        }
        reservationList = new JList<>(reservationNames);
        reservationList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        reservationList.addListSelectionListener(e -> {
            if (reservationList.getSelectedIndex() == -1) {
                deleteReservationButton.setEnabled(false);
            } else {
                deleteReservationButton.setEnabled(true);
            }
        });
        reservationViewPanel.add(reservationList);
        deleteReservationButton = new JButton("Delete");
        deleteReservationButton.setEnabled(false);
        deleteReservationButton.addActionListener(actionListener);
        reservationViewPanel.add(deleteReservationButton);

        currentPage = "reservationsView";
        cardLayout.show(mainPanel, "reservationsView");

    }

    static void openReservationBookPanel() {
        currentPage = "reservationBook";
        yearField.setSelectedIndex(-1);
        monthField.setSelectedIndex(-1);
        dayField.setSelectedIndex(-1);
        timeField.setSelectedIndex(-1);
        SeatsPanel.disableButtons();
        price = 0.0;
        cardLayout.show(mainPanel, "reservationBook");
    }

    static void openConfirmReservationPanel() {
        finalUsername.setText("Username: " + user.getUsername());
        finalPartySize.setText("Party size: " + seatsSelected.size());
        finalDate.setText("Date: " + yearField.getSelectedItem() + "-" + map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem().toString());
        finalTime.setText("Time: " + timeField.getSelectedItem().toString());
        finalSeats.setText("Seats: " + seatsSelected);
        currentPage = "confirmReservation";
        cardLayout.show(mainPanel, "confirmReservation");
    }

    static class SeatsPanel extends JPanel {
        public SeatsPanel() throws FileNotFoundException {
            seatButtons = new ArrayList<>();
            this.setLayout(new GridLayout(4, 10));
            this.setPreferredSize(new Dimension(500, 300));
            this.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            for (int i = 1; i < 41; i++) {
                String buttonText = "";
                if (i < 11) {
                    buttonText = i + "A";
                } else if (i < 21) {
                    buttonText = (i - 10) + "B";
                } else if (i < 31) {
                    buttonText = (i - 20) + "C";
                } else {
                    buttonText = (i - 30) + "D";
                }

                JToggleButton button = new JToggleButton(buttonText);
                button.setEnabled(false);
                seatButtons.add(button);
                this.add(button);

            }

        }
        static void updateSeatsTaken(LocalDateTime dateTime) {
            client.sendMessage(dateTime + ",getSeatsTaken");
            try {
                seatsTaken = (ArrayList<String>) client.readObject();
            } catch (IOException e) {
                System.out.println(e.getMessage());
                seatsTaken = new ArrayList<>();
            }
            price = Math.round((19 + Math.pow(10, ((double) seatsTaken.size() / 28))) * 100.0 / 100.0);
            priceLabel.setText("Price per seat: " + price);
            for (JToggleButton b : seatButtons) {
                if (seatsTaken.contains(b.getText())) {
                    b.setEnabled(false);
                } else  {
                    b.setEnabled(true);
                }
                if (b.isSelected()) {
                    b.setSelected(false);
                }
            }
        }
        static void getSeatsSelected() {
            seatsSelected = new ArrayList<>();
            for (JToggleButton b : seatButtons) {
                if (b.isSelected()) {
                    seatsSelected.add(b.getText());
                }
            }
        }
        static void disableButtons() {
            for (JToggleButton b : seatButtons) {
                b.setEnabled(false);
            }
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                guiDriver();
            }
        });
    }

    /**
     * run method calls this method to drive the operation.
     */

    public static void guiDriver() {

        new Thread(new Runnable() {
            @Override
            public void run() {
                client = new Client("localhost", 4242);
                try {
                    client.connect();
                } catch (IOException e) {
                    // update GUI from EDT
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            JOptionPane.showMessageDialog(frame, "Cannot connect to server");
                        }
                    });
                }
            }
        }).start();


        makeMap();
        frame = new JFrame();
        frame.setLayout(new BorderLayout());
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);



        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        welcomePanel = new JPanel();
        loginButton = new JButton("Login");
        registerButton = new JButton("Register");
        loginButton.addActionListener(actionListener);
        registerButton.addActionListener(actionListener);
        welcomePanel.add(loginButton, "login");
        welcomePanel.add(registerButton, "register");

        loginPanel = new JPanel(new FlowLayout());
        usernameLoginField = new JTextField();
        usernameLoginField.setPreferredSize(new Dimension(100, 30));
        passwordLoginField = new JPasswordField();
        passwordLoginField.setPreferredSize(new Dimension(100, 30));
        passkeyField =  new JTextField();
        passkeyField.setPreferredSize(new Dimension(100, 30));
        confirmLoginButton = new JButton("Login");
        confirmLoginButton.addActionListener(actionListener);
        passkeyLoginInsteadButton = new JButton("Login with passkey instead");
        passkeyLoginInsteadButton.addActionListener(actionListener);
        loginPanel.add(usernameLoginField);
        loginPanel.add(passwordLoginField);
        loginPanel.add(confirmLoginButton);
        loginPanel.add(passkeyLoginInsteadButton);


        loginWithPasskeyPanel = new JPanel();
        loginWithPasskeyPanel.setLayout(new FlowLayout());
        loginWithPasskeyButton = new JButton("Login");
        passkeyField.setPreferredSize(new Dimension(250, 30));
        loginWithPasskeyButton.addActionListener(actionListener);
        loginWithPasskeyPanel.add(passkeyField);
        loginWithPasskeyPanel.add(loginWithPasskeyButton);

        registerPanel = new JPanel(new FlowLayout());
        usernameRegisterField = new JTextField();
        usernameRegisterField.setPreferredSize(new Dimension(100, 30));
        passwordRegisterField = new JTextField();
        passwordRegisterField.setPreferredSize(new Dimension(100, 30));
        confirmRegisterButton = new JButton("Register");
        confirmRegisterButton.addActionListener(actionListener);
        registerPanel.add(usernameRegisterField);
        registerPanel.add(passwordRegisterField);
        registerPanel.add(confirmRegisterButton);


        reservationPanel = new JPanel(new FlowLayout());
        welcomeMessage = new JLabel("");
        bookReservationButton = new JButton("Book Reservation");
        viewReservationsButton = new JButton("View Reservations");
        logoutButton = new JButton("Logout");
        bookReservationButton.addActionListener(actionListener);
        viewReservationsButton.addActionListener(actionListener);
        logoutButton.addActionListener(actionListener);

        reservationPanel.add(welcomeMessage);
        reservationPanel.add(bookReservationButton);
        reservationPanel.add(viewReservationsButton);
        reservationPanel.add(logoutButton);

        reservationViewPanel = new JPanel(new FlowLayout());


        reservationBookPanel = new JPanel(new FlowLayout());



        String[] days = new String[31];
        for (int i = 1; i < 32; i++) {
            if (i < 10) {
                days[i - 1] = "0" + i;
            } else {
                days[i - 1] = String.valueOf(i);
            }
        }
        dayField = new JComboBox<>(days);
        dayField.setPreferredSize(new Dimension(100, 30));
        Set<String> keys = map.keySet();
        monthField = new JComboBox<>(keys.toArray());
        monthField.setEditable(false);
        String[] years = new String[3];
        years[0] = String.valueOf(LocalDate.now().minusYears(1).getYear());
        years[1] = String.valueOf(LocalDate.now().getYear());
        years[2] = String.valueOf(LocalDate.now().plusYears(1).getYear());
        yearField = new JComboBox<>(years);
        yearField.setPreferredSize(new Dimension(100, 30));
        timeField = new JComboBox<>(TIMES);
        timeField.setPreferredSize(new Dimension(100, 30));
        yearField.addItemListener(itemListener);
        monthField.addItemListener(itemListener);
        dayField.addItemListener(itemListener);
        timeField.addItemListener(itemListener);
        priceLabel = new JLabel();
        priceLabel.setPreferredSize(new Dimension(200, 30));

        SeatsPanel seatsPanel = null;
        try {
            seatsPanel = new SeatsPanel();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        reservationBookPanel.add(yearField);
        reservationBookPanel.add(monthField);
        reservationBookPanel.add(dayField);
        reservationBookPanel.add(timeField);
        reservationBookPanel.add(seatsPanel);
        reservationBookPanel.add(priceLabel);

        confirmReservationButton = new JButton("Confirm selection");
        confirmReservationButton.addActionListener(actionListener);
        reservationBookPanel.add(confirmReservationButton);

        confirmReservationPanel = new JPanel(new FlowLayout());

        confirmationTitle = new JLabel("Details");
        confirmationTitle.setFont(new Font(confirmationTitle.getFont().getFontName(), Font.BOLD, 30));
        finalUsername = new JLabel();
        finalPartySize = new JLabel();
        finalDate = new JLabel();
        finalTime = new JLabel();
        finalSeats = new JLabel();
        createReservationButton = new JButton("Create Reservation");
        createReservationButton.addActionListener(actionListener);
        confirmReservationPanel.add(confirmationTitle);
        confirmReservationPanel.add(finalUsername);
        confirmReservationPanel.add(finalPartySize);
        confirmReservationPanel.add(finalDate);
        confirmReservationPanel.add(finalTime);
        confirmReservationPanel.add(finalSeats);
        confirmReservationPanel.add(createReservationButton);


        mainPanel.add(welcomePanel, "welcome");
        mainPanel.add(loginWithPasskeyPanel, "passkeyLogin");
        mainPanel.add(registerPanel, "register");
        mainPanel.add(loginPanel, "login");
        mainPanel.add(reservationPanel, "reservation");
        mainPanel.add(reservationViewPanel, "reservationsView");
        mainPanel.add(reservationBookPanel, "reservationBook");
        mainPanel.add(confirmReservationPanel, "confirmReservation");
        backButton = new JButton("Back");
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(backButton);
        backButton.addActionListener(actionListener);
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}

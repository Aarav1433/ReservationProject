import javax.swing.*;
import javax.swing.border.Border;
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
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;


public class ReservationGUI implements Runnable{
    private static JFrame frame;
    private static final String[] times = {"12:00","02:00","04:00","06:00","08:00","10:00"};
    private static User user;

    private static String currentPage;
    private static LocalDateTime dateTime;
    private static ArrayList<String> seatsSelected;
    private static HashMap<String,String> map;
    private static JPanel mainPanel;
    private static JPanel welcomePanel;
    private static JPanel loginPanel;
    private static JPanel registerPanel;
    private static JPanel reservationPanel;
    private static JPanel reservationViewPanel;
    private static JPanel reservationDeletePanel;
    private static JPanel reservationBookPanel;
    private static JPanel confirmReservationPanel;

    private static CardLayout cardLayout;

    private static JLabel welcomeMessage;
    private static JLabel confirmationTitle;

    private static JTextField usernameLoginField;
    private static JTextField passwordLoginField;
    private static JTextField passwordRegisterField;
    private static JTextField usernameRegisterField;
    private static JTextField passkeyField;
    private static JTextField partySizeField;
    private static JTextField yearField;
    private static JComboBox monthField;
    private static JComboBox dayField;
    private static JComboBox timeField;

    private static JButton backButton;
    private static JButton loginButton;
    private static JButton registerButton;
    private static JButton confirmRegisterButton;
    private static JButton confirmLoginButton;
    private static JButton deleteReservationButton;
    private static JButton bookReservationButton;
    private static JButton viewReservationsButton;
    private static JButton confirmReservationButton;
    private static JButton createReservationButton;

    private static JLabel finalUsername;
    private static JLabel finalPartySize;
    private static JLabel finalDate;
    private static JLabel finalTime;
    private static JLabel finalSeats;

    public static void makeMap() {
        map = new LinkedHashMap<>();
        map.put("January","01");
        map.put("February","02");
        map.put("March","03");
        map.put("April","04");
        map.put("May","05");
        map.put("June","06");
        map.put("July","07");
        map.put("August","08");
        map.put("September","09");
        map.put("October","10");
        map.put("November","11");
        map.put("December","12");
    }
    public static void showError(String message) {
        JOptionPane.showMessageDialog(frame, "Error: "+message, "Error", JOptionPane.ERROR_MESSAGE);
    }



    ItemListener itemListener = new ItemListener() {

        @Override
        public void itemStateChanged(ItemEvent e) {
            if (!yearField.getText().isEmpty()) {
                try {
                    SeatsPanel.updateSeatsTaken(LocalDateTime.parse(yearField.getText() + "-" +
                            map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem() + "T" +
                            timeField.getSelectedItem().toString()));
                } catch (FileNotFoundException ex) {
                   showError("Reservation file not found");
                } catch (DateTimeParseException ex) {
                    showError("Invalid date format");
                } catch (DateTimeException ex) {
                    showError("Invalid date");
                }
            }
        }
    };

    ActionListener actionListener = new ActionListener() {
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
                    user = User.login(usernameLoginField.getText(), passwordLoginField.getText());
                    System.out.println(user.toString());
                    if (user == null) {
                        JOptionPane.showMessageDialog(frame, "Invalid username or password!", "Error", JOptionPane.ERROR_MESSAGE);
                        usernameLoginField.setText("");
                        passwordLoginField.setText("");
                    }
                    else {
                        JOptionPane.showMessageDialog(frame, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        openReservationPanel();
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if  (e.getSource() == confirmRegisterButton) {
                try {
                    user = User.addUser(usernameRegisterField.getText(), passwordRegisterField.getText());
                    if (user == null) {
                        showError("Invalid username or password!");
                    }
                    else {
                        JOptionPane.showMessageDialog(frame, "Registration Successful!\n Remember your passkey: "+user.getUniquePasskey(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        openReservationPanel();
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
            if (e.getSource() == bookReservationButton) {
                openReservationBookPanel();
            }
            if (e.getSource() == viewReservationsButton) {
                try {
                    openReservationsViewPanel();
                } catch (FileNotFoundException ex) {
                    showError("Reservation file not found!");
                }
            }
            if (e.getSource() == backButton) {
                openLastPage();
            }
            if (e.getSource() == deleteReservationButton) {

            }

            if (e.getSource() == confirmReservationButton) {
                SeatsPanel.getSeatsSelected();
                if (seatsSelected == null || seatsSelected.isEmpty()) {
                    showError("Please select a seat!");

                } else {
                    try {
                        LocalDate selectedDate = LocalDate.parse(yearField.getText()+ "-" + map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem());

                        if (selectedDate.isAfter(LocalDate.now().plusDays(30))) {
                            showError("Selected date is farther than 30 days");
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
                double price = 10.00;
                LocalDateTime dateTime = LocalDateTime.parse(yearField.getText() + "-" + map.get(monthField.getSelectedItem()) + "-" +
                        dayField.getSelectedItem() + "T" + timeField.getSelectedItem().toString());
                String[] seats = seatsSelected.toArray(new String[seatsSelected.size()]);
                Reservation reservation = new Reservation(username, partySize, price, dateTime, seats);
                reservation.writeToFile();
                JOptionPane.showMessageDialog(frame, "Reservation Created!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel,"reservation");
            }
        }

    };

    void openLoginPanel() {
        currentPage = "login";
        cardLayout.show(mainPanel, "login");
    }
    void openRegisterPanel() {
        currentPage = "register";
        cardLayout.show(mainPanel, "register");
    }

    void openReservationPanel() {
        currentPage = "reservation";
        cardLayout.show(mainPanel, "reservation");
        welcomeMessage.setText("Welcome, " + user.getUsername() + "!");
    }
    void openLastPage() {
        HashMap<String, String> map = new HashMap<>();
        map.put("reservationsView", "reservation");
        map.put("reservationBook", "reservation");
        map.put("confirmReservation", "reservationBook");
        map.put("reservation", "login");
        map.put("login","welcome");
        if (map.get(currentPage) != null) {
            cardLayout.show(mainPanel, map.get(currentPage));
            currentPage = map.get(currentPage);
        }
    }

    void openReservationsViewPanel() throws FileNotFoundException {
        reservationViewPanel.removeAll();
        Reservation[] reservations = Reservation.getReservationsForUser(user.getUsername());
        for (Reservation r : reservations) {
            reservationViewPanel.add(new JLabel(r.toString()));
        }
        currentPage = "reservationsView";
        cardLayout.show(mainPanel, "reservationsView");

    }

    void openReservationBookPanel() {
        currentPage = "reservationBook";
        cardLayout.show(mainPanel, "reservationBook");
    }

    void openConfirmReservationPanel() {
        finalUsername.setText("Username: "+user.getUsername());
        finalPartySize.setText("Party size: "+ seatsSelected.size());
        finalDate.setText("Date: "+ yearField.getText() + "-" + map.get(monthField.getSelectedItem())+"-"+dayField.getSelectedItem().toString());
        finalTime.setText("Time: "+ timeField.getSelectedItem().toString());
        finalSeats.setText("Seats: "+seatsSelected);
        currentPage = "confirmReservation";
        cardLayout.show(mainPanel, "confirmReservation");
    }




    static class SeatsPanel extends JPanel {
        static ArrayList<JToggleButton> buttons = new  ArrayList<>();
        public SeatsPanel() throws FileNotFoundException {
            this.setLayout(new GridLayout(4, 10));
            this.setPreferredSize(new Dimension(500, 300));
            this.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            for (int i = 1; i < 41; i++) {
                String buttonText = "";
                if (i < 11) {
                    buttonText = i+"A";
                } else if (i < 21) {
                    buttonText = (i-10)+"B";
                } else if (i < 31) {
                    buttonText = (i-20)+"C";
                } else {
                    buttonText = (i-30)+"D";
                }

                JToggleButton button = new JToggleButton(buttonText);
                button.setEnabled(false);
                buttons.add(button);
                this.add(button);

            }

        }
        static void updateSeatsTaken(LocalDateTime dateTime) throws FileNotFoundException {
            ArrayList<String> seatsTaken = Reservation.getSeatsTaken(dateTime);

            for (JToggleButton b : buttons) {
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
            for (JToggleButton b : buttons) {
                if (b.isSelected()) {
                    seatsSelected.add(b.getText());
                }
            }
        }
    }


    public static void main(String[] args) {
        ReservationGUI gui = new ReservationGUI();
        gui.run();
    }

    /**
     * Runs this operation.
     */
    @Override
    public void run() {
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
        passwordLoginField = new JTextField();
        passwordLoginField.setPreferredSize(new Dimension(100, 30));
        confirmLoginButton = new JButton("Login");
        confirmLoginButton.addActionListener(actionListener);
        loginPanel.add(usernameLoginField);
        loginPanel.add(passwordLoginField);
        loginPanel.add(confirmLoginButton);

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
        deleteReservationButton = new JButton("Cancel Reservation");
        bookReservationButton = new JButton("Book Reservation");
        viewReservationsButton = new JButton("View Reservations");
        deleteReservationButton.addActionListener(actionListener);
        bookReservationButton.addActionListener(actionListener);
        viewReservationsButton.addActionListener(actionListener);

        reservationPanel.add(welcomeMessage);
        reservationPanel.add(bookReservationButton);
        reservationPanel.add(deleteReservationButton);
        reservationPanel.add(viewReservationsButton);

        reservationViewPanel = new JPanel(new FlowLayout());


        reservationBookPanel = new JPanel(new FlowLayout());



        String[] days = new String[31];
        for (int i = 1; i < 32; i++) {
            if (i < 10) {
                days[i-1] = "0" + i;
            } else {
                days[i-1] = String.valueOf(i);
            }
        }
        dayField = new JComboBox(days);
        dayField.setPreferredSize(new Dimension(100, 30));
        Set<String> keys = map.keySet();
        monthField = new JComboBox<>(keys.toArray());
        monthField.setEditable(false);

        yearField = new JTextField();
        yearField.setPreferredSize(new Dimension(100, 30));
        timeField = new JComboBox<>(times);
        timeField.setPreferredSize(new Dimension(100, 30));
        LocalDateTime.now().getYear();
        monthField.addItemListener(itemListener);
        dayField.addItemListener(itemListener);
        timeField.addItemListener(itemListener);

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
        mainPanel.add(registerPanel, "register");
        mainPanel.add(loginPanel,"login");
        mainPanel.add(reservationPanel, "reservation");
        mainPanel.add(reservationViewPanel, "reservationsView");
        mainPanel.add(reservationBookPanel, "reservationBook");
        mainPanel.add(confirmReservationPanel,"confirmReservation");
        backButton = new JButton("Back");
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(backButton);
        backButton.addActionListener(actionListener);
        frame.add(mainPanel,BorderLayout.CENTER);
        frame.add(buttonPanel,BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}

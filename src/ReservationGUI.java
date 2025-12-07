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
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;


public class ReservationGUI extends Thread implements Runnable, ReservationGUIInterface{
    private static JFrame frame;
    private static Client client;
    private static final String[] times = {"12:00","02:00","04:00","06:00","08:00","10:00"};
    private static User user;
    private static String currentPage;
    private static LocalDateTime dateTime;
    private static double price;
    private static ArrayList<String> seatsSelected;
    private static ArrayList<String> seatsTaken;
    private static ArrayList<JToggleButton> seatButtons;
    private static HashMap<String,String> map;
    private static final Object lock = new Object();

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
    private static JPanel buttonPanel;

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
    private static JLabel finalPrice;

    public ReservationGUI() throws FileNotFoundException {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel("Reservation System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        loginButton = new JButton("Login");
        registerButton = new JButton("Register");
        loginButton.setPreferredSize(new Dimension(120, 35));
        registerButton.setPreferredSize(new Dimension(120, 35));
        loginButton.addActionListener(actionListener);
        registerButton.addActionListener(actionListener);
        buttonContainer.add(loginButton);
        buttonContainer.add(registerButton);
        welcomePanel.add(Box.createVerticalGlue());
        welcomePanel.add(titleLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 30)));
        welcomePanel.add(buttonContainer);
        welcomePanel.add(Box.createVerticalGlue());

        loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        JLabel loginTitle = new JLabel("Login");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 20));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel loginFields = new JPanel(new GridLayout(2, 2, 10, 10));
        loginFields.add(new JLabel("Username:"));
        usernameLoginField = new JTextField();
        loginFields.add(usernameLoginField);
        loginFields.add(new JLabel("Password:"));
        passwordLoginField = new JPasswordField();
        loginFields.add(passwordLoginField);
        loginFields.setMaximumSize(new Dimension(400, 80));
        JPanel loginButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        confirmLoginButton = new JButton("Login");
        confirmLoginButton.setPreferredSize(new Dimension(100, 30));
        confirmLoginButton.addActionListener(actionListener);
        loginButtonPanel.add(confirmLoginButton);
        passkeyLoginInsteadButton = new JButton("Login with passkey instead");
        passkeyLoginInsteadButton.addActionListener(actionListener);
        loginPanel.add(Box.createVerticalGlue());
        loginPanel.add(loginTitle);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginPanel.add(loginFields);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        loginPanel.add(loginButtonPanel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        loginPanel.add(passkeyLoginInsteadButton);
        passkeyLoginInsteadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginPanel.add(Box.createVerticalGlue());


        loginWithPasskeyPanel = new JPanel();
        loginWithPasskeyPanel.setLayout(new BoxLayout(loginWithPasskeyPanel, BoxLayout.Y_AXIS));
        JLabel passkeyTitle = new JLabel("Login with Passkey");
        passkeyTitle.setFont(new Font("Arial", Font.BOLD, 20));
        passkeyTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginWithPasskeyButton = new JButton("Login");
        loginWithPasskeyButton.setPreferredSize(new Dimension(100, 30));
        passkeyField =  new JTextField();
        passkeyField.setMaximumSize(new Dimension(300, 30));
        loginWithPasskeyButton.addActionListener(actionListener);
        JPanel passkeyButtonPanel = new JPanel();
        passkeyButtonPanel.add(loginWithPasskeyButton);
        loginWithPasskeyPanel.add(Box.createVerticalGlue());
        loginWithPasskeyPanel.add(passkeyTitle);
        loginWithPasskeyPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginWithPasskeyPanel.add(passkeyField);
        passkeyField.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginWithPasskeyPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        loginWithPasskeyPanel.add(passkeyButtonPanel);
        loginWithPasskeyPanel.add(Box.createVerticalGlue());

        registerPanel = new JPanel();
        registerPanel.setLayout(new BoxLayout(registerPanel, BoxLayout.Y_AXIS));
        JLabel registerTitle = new JLabel("Register");
        registerTitle.setFont(new Font("Arial", Font.BOLD, 20));
        registerTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel registerFields = new JPanel(new GridLayout(2, 2, 10, 10));
        registerFields.add(new JLabel("Username:"));
        usernameRegisterField = new JTextField();
        registerFields.add(usernameRegisterField);
        registerFields.add(new JLabel("Password:"));
        passwordRegisterField = new JTextField();
        registerFields.add(passwordRegisterField);
        registerFields.setMaximumSize(new Dimension(400, 80));
        confirmRegisterButton = new JButton("Register");
        confirmRegisterButton.setPreferredSize(new Dimension(100, 30));
        confirmRegisterButton.addActionListener(actionListener);
        JPanel registerButtonPanel = new JPanel();
        registerButtonPanel.add(confirmRegisterButton);
        registerPanel.add(Box.createVerticalGlue());
        registerPanel.add(registerTitle);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        registerPanel.add(registerFields);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        registerPanel.add(registerButtonPanel);
        registerPanel.add(Box.createVerticalGlue());


        reservationPanel = new JPanel();
        reservationPanel.setLayout(new BoxLayout(reservationPanel, BoxLayout.Y_AXIS));
        welcomeMessage = new JLabel("");
        welcomeMessage.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        bookReservationButton = new JButton("Book Reservation");
        viewReservationsButton = new JButton("View Reservations");
        logoutButton = new JButton("Logout");
        bookReservationButton.setPreferredSize(new Dimension(180, 35));
        viewReservationsButton.setPreferredSize(new Dimension(180, 35));
        logoutButton.setPreferredSize(new Dimension(180, 35));
        bookReservationButton.addActionListener(actionListener);
        viewReservationsButton.addActionListener(actionListener);
        logoutButton.addActionListener(actionListener);
        JPanel resButtonPanel = new JPanel();
        resButtonPanel.setLayout(new BoxLayout(resButtonPanel, BoxLayout.Y_AXIS));
        resButtonPanel.add(bookReservationButton);
        bookReservationButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        resButtonPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        resButtonPanel.add(viewReservationsButton);
        viewReservationsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        resButtonPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        resButtonPanel.add(logoutButton);
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        reservationPanel.add(Box.createVerticalGlue());
        reservationPanel.add(welcomeMessage);
        reservationPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        reservationPanel.add(resButtonPanel);
        reservationPanel.add(Box.createVerticalGlue());

        reservationViewPanel = new JPanel(new FlowLayout());


        reservationBookPanel = new JPanel();
        reservationBookPanel.setLayout(new BoxLayout(reservationBookPanel, BoxLayout.Y_AXIS));

        String[] days = new String[31];
        for (int i = 1; i < 32; i++) {
            if (i < 10) {
                days[i-1] = "0" + i;
            } else {
                days[i-1] = String.valueOf(i);
            }
        }

        makeMap();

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
        timeField = new JComboBox<>(times);
        timeField.setPreferredSize(new Dimension(100, 30));
        yearField.addItemListener(itemListener);
        monthField.addItemListener(itemListener);
        dayField.addItemListener(itemListener);
        timeField.addItemListener(itemListener);
        priceLabel = new JLabel();
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        priceLabel.setPreferredSize(new Dimension(200, 30));

        JPanel dateTimePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        dateTimePanel.add(new JLabel("Year:"));
        dateTimePanel.add(yearField);
        dateTimePanel.add(new JLabel("Month:"));
        dateTimePanel.add(monthField);
        dateTimePanel.add(new JLabel("Day:"));
        dateTimePanel.add(dayField);
        dateTimePanel.add(new JLabel("Time:"));
        dateTimePanel.add(timeField);
        dateTimePanel.setMaximumSize(new Dimension(900, 50));

        SeatsPanel seatsPanel = null;
        try {
            seatsPanel = new SeatsPanel();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        seatsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel priceLabelPanel = new JPanel();
        priceLabelPanel.add(priceLabel);
        priceLabelPanel.setMaximumSize(new Dimension(900, 40));

        confirmReservationButton = new JButton("Confirm selection");
        confirmReservationButton.setPreferredSize(new Dimension(150, 30));
        confirmReservationButton.addActionListener(actionListener);
        JPanel confirmButtonPanel = new JPanel();
        confirmButtonPanel.add(confirmReservationButton);
        confirmButtonPanel.setMaximumSize(new Dimension(900, 50));

        reservationBookPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        reservationBookPanel.add(dateTimePanel);
        reservationBookPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        reservationBookPanel.add(seatsPanel);
        reservationBookPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        reservationBookPanel.add(priceLabelPanel);
        reservationBookPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        reservationBookPanel.add(confirmButtonPanel);
        reservationBookPanel.add(Box.createVerticalGlue());

        confirmReservationPanel = new JPanel();
        confirmReservationPanel.setLayout(new BoxLayout(confirmReservationPanel, BoxLayout.Y_AXIS));

        confirmationTitle = new JLabel("Reservation Details");
        confirmationTitle.setFont(new Font("Arial", Font.BOLD, 24));
        confirmationTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalUsername = new JLabel();
        finalUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        finalUsername.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPartySize = new JLabel();
        finalPartySize.setFont(new Font("Arial", Font.PLAIN, 14));
        finalPartySize.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalDate = new JLabel();
        finalDate.setFont(new Font("Arial", Font.PLAIN, 14));
        finalDate.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalTime = new JLabel();
        finalTime.setFont(new Font("Arial", Font.PLAIN, 14));
        finalTime.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalSeats = new JLabel();
        finalSeats.setFont(new Font("Arial", Font.PLAIN, 14));
        finalSeats.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPrice = new JLabel();
        finalPrice.setFont(new Font("Arial", Font.PLAIN, 14));
        finalPrice.setAlignmentX(Component.CENTER_ALIGNMENT);
        createReservationButton = new JButton("Create Reservation");
        createReservationButton.setPreferredSize(new Dimension(180, 35));
        createReservationButton.addActionListener(actionListener);
        JPanel createButtonPanel = new JPanel();
        createButtonPanel.add(createReservationButton);
        confirmReservationPanel.add(Box.createVerticalGlue());
        confirmReservationPanel.add(confirmationTitle);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        confirmReservationPanel.add(finalUsername);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        confirmReservationPanel.add(finalPartySize);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        confirmReservationPanel.add(finalDate);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        confirmReservationPanel.add(finalTime);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        confirmReservationPanel.add(finalSeats);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        confirmReservationPanel.add(finalPrice);
        confirmReservationPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        confirmReservationPanel.add(createButtonPanel);
        confirmReservationPanel.add(Box.createVerticalGlue());


        mainPanel.add(welcomePanel, "welcome");
        mainPanel.add(loginWithPasskeyPanel, "passkeyLogin");
        mainPanel.add(registerPanel, "register");
        mainPanel.add(loginPanel,"login");
        mainPanel.add(reservationPanel, "reservation");
        mainPanel.add(reservationViewPanel, "reservationsView");
        mainPanel.add(reservationBookPanel, "reservationBook");
        mainPanel.add(confirmReservationPanel,"confirmReservation");
        backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(80, 30));
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(backButton);
        backButton.addActionListener(actionListener);
    }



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
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                int errorResponse = JOptionPane.showConfirmDialog(frame, "Error: "+ message, "Error", JOptionPane.DEFAULT_OPTION,
                        JOptionPane.ERROR_MESSAGE);

                if (errorResponse == JOptionPane.OK_OPTION || errorResponse == JOptionPane.CLOSED_OPTION) {
                    frame.dispose();
                }
            }
        });
    }


    ItemListener itemListener = new ItemListener() {

        @Override
        public void itemStateChanged(ItemEvent e) {
            if (yearField.getSelectedIndex() == -1 || monthField.getSelectedIndex() == -1 ||
                    dayField.getSelectedIndex() == -1 || timeField.getSelectedIndex() == -1) {
                return;
            }
            try {
                dateTime = LocalDateTime.parse(yearField.getSelectedItem() + "-" +
                        map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem() + "T" +
                        timeField.getSelectedItem().toString());
                SeatsPanel.updateSeatsTaken(dateTime);
            } catch (DateTimeParseException ex) {
                showError("Invalid date format");
            } catch (DateTimeException ex) {
                showError("Invalid date");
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
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            client.sendMessage(usernameLoginField.getText() + "," + passwordLoginField.getText()+",LOGIN");
                            user = (User) client.readObject();

                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    if (user == null) {
                                        JOptionPane.showMessageDialog(frame, "Invalid username or password!", "Error", JOptionPane.ERROR_MESSAGE);
                                        usernameLoginField.setText("");
                                        passwordLoginField.setText("");
                                    }
                                    else {
                                        JOptionPane.showMessageDialog(frame, "Login Successful!",
                                                "Success", JOptionPane.INFORMATION_MESSAGE);
                                        usernameLoginField.setText("");
                                        passwordLoginField.setText("");
                                        openReservationPanel();
                                    }
                                }
                            });
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }).start();
            }

            if (e.getSource() == confirmRegisterButton) {
                final String username = usernameRegisterField.getText();
                final String password = passwordRegisterField.getText();

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            client.sendMessage(username + "," + password + ",MAKEUSER");
                            user = (User) client.readObject();
                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    JOptionPane.showMessageDialog(frame, "Registration Successful!\n Remember your passkey: " + user.getUniquePasskey(), "Success", JOptionPane.INFORMATION_MESSAGE);
                                    openReservationPanel();
                                }
                            });
                        } catch (IOException ex) {
                            showError("IO Exception.");
                        } catch (InvalidUserException ex) {
                            showError(ex.getMessage());
                        }
                    }
                }).start();
            }
            if (e.getSource() == loginWithPasskeyButton) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            client.sendMessage(passkeyField.getText()+",PASSKEY");
                            user = (User) client.readObject();

                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    if (user == null) {
                                        JOptionPane.showMessageDialog(frame, "Invalid passkey!", "Error", JOptionPane.ERROR_MESSAGE);
                                        passkeyField.setText("");
                                    }
                                    else {
                                        JOptionPane.showMessageDialog(frame, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                        passkeyField.setText("");
                                        openReservationPanel();
                                    }
                                }
                            });
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }).start();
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
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            client.sendMessage(user.getUsername() + ",getReservationsForUser");
                            Reservation[] reservations = (Reservation[]) client.readObject();
                            Reservation rToDelete = reservations[reservationList.getSelectedIndex()];

                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    int answer = JOptionPane.showOptionDialog(frame, "Are you sure you would like to delete this event?",
                                            "Delete Event",
                                            JOptionPane.YES_NO_OPTION,
                                            JOptionPane.QUESTION_MESSAGE,
                                            null, null, null);
                                    if (answer == JOptionPane.YES_OPTION) {
                                        try {
                                            Reservation.removeFromFile(rToDelete);
                                        } catch (FileNotFoundException ex) {
                                            throw new RuntimeException(ex);
                                        }
                                        JOptionPane.showMessageDialog(frame, "Event deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                        openReservationPanel();
                                    }
                                }
                            });
                        } catch (FileNotFoundException ex) {
                            throw new RuntimeException(ex);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }

                    }
                }).start();
            }

            if (e.getSource() == confirmReservationButton) {
                SeatsPanel.getSeatsSelected();
                if (seatsSelected == null || seatsSelected.isEmpty()) {
                    showError("Please select a seat!");

                } else {
                    try {
                        LocalDate selectedDate = LocalDate.parse(yearField.getSelectedItem()+ "-" + map.get(monthField.getSelectedItem()) + "-" + dayField.getSelectedItem());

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
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        String username = user.getUsername();
                        int partySize = seatsSelected.size();
                        synchronized (lock) {
                            client.sendMessage(dateTime+",getSeatsTaken");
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
                            client.sendMessage(username + "," + partySize + "," + price + "," + dateTime + ",[" + String.join(",", seats) + "],WriteReservationToFile");

                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    SeatsPanel.updateSeatsTaken(dateTime);
                                    JOptionPane.showMessageDialog(frame, "Reservation Created!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                    openReservationPanel();
                                }
                            });
                        }
                    }
                }).start();
            }
            if (e.getSource() == logoutButton) {
                logout();
            }
        }

    };

    public void openLoginPanel() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                currentPage = "login";
                cardLayout.show(mainPanel, "login");
            }
        });
    }
    public void openPasskeyLoginPanel() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                currentPage = "passkeyLogin";
                cardLayout.show(mainPanel, "passkeyLogin");
            }
        });
    }
    public void openRegisterPanel() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                currentPage = "register";
                cardLayout.show(mainPanel, "register");
            }
        });
    }

    public void openReservationPanel() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                currentPage = "reservation";
                cardLayout.show(mainPanel, "reservation");
                welcomeMessage.setText("Welcome, " + user.getUsername() + "!");
            }
        });
    }
    public void openLastPage() {
        HashMap<String, String> map = new HashMap<>();
        map.put("reservationsView", "reservation");
        map.put("reservationBook", "reservation");
        map.put("confirmReservation", "reservationBook");
        map.put("login", "welcome");
        map.put("register","welcome");
        map.put("passkeyLogin", "login");

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                if (map.get(currentPage) != null) {
                    cardLayout.show(mainPanel, map.get(currentPage));
                    currentPage = map.get(currentPage);
                }
            }
        });
    }

    public void logout() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                if (!(currentPage.equals("login") ||  currentPage.equals("register") || currentPage.equals("welcome"))) {
                    int choice = JOptionPane.showOptionDialog(frame, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,null,null);
                    if (choice == JOptionPane.YES_OPTION) {
                        cardLayout.show(mainPanel, "welcome");
                        currentPage = "welcome";
                    }
                }
            }
        });
    }

    public void openReservationsViewPanel() throws IOException {
        new Thread(new Runnable() {
            @Override
            public void run() {
                reservationViewPanel.removeAll();
                client.sendMessage(user.getUsername()+",getReservationsForUser");
                Reservation[] reservations = null;
                try {
                    reservations = (Reservation[]) client.readObject();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                String[] reservationNames = new String[reservations.length];
                for (int i = 0; i < reservations.length; i++) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d',' yyyy 'at' HH:mm");
                    String formattedDateTime = reservations[i].getDateTime().format(formatter);
                    String totalPrice =  String.format("Price: $%.2f",(reservations[i].getPrice() * reservations[i].getSeats().length));
                    reservationNames[i] = formattedDateTime + "      " +
                            totalPrice + " " + Arrays.toString(reservations[i].getSeats());
                }
                if (reservationNames.length == 0) {
                    showError("No reservations found!");
                    return;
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

                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JScrollPane scrollPane = new JScrollPane(reservationList);
                        scrollPane.setPreferredSize(new Dimension(600, 300));
                        reservationViewPanel.add(scrollPane);
                        deleteReservationButton = new JButton("Delete");
                        deleteReservationButton.setEnabled(false);
                        deleteReservationButton.addActionListener(actionListener);
                        reservationViewPanel.add(deleteReservationButton);

                        currentPage = "reservationsView";
                        cardLayout.show(mainPanel, "reservationsView");
                    }
                });
            }
        }).start();
    }

    public void openReservationBookPanel() {
        currentPage = "reservationBook";
        yearField.setSelectedIndex(-1);
        monthField.setSelectedIndex(-1);
        dayField.setSelectedIndex(-1);
        timeField.setSelectedIndex(-1);
        SeatsPanel.disableButtons();
        price = 0.0;
        priceLabel.setText("Price per seat: $");
        cardLayout.show(mainPanel, "reservationBook");
    }

    public void openConfirmReservationPanel() {
        finalUsername.setText("Username: "+user.getUsername());
        finalPartySize.setText("Party size: "+ seatsSelected.size());
        finalDate.setText("Date: "+ yearField.getSelectedItem() + "-" + map.get(monthField.getSelectedItem())+"-"+dayField.getSelectedItem().toString());
        finalTime.setText("Time: "+ timeField.getSelectedItem().toString());
        finalSeats.setText("Seats: "+seatsSelected);
        finalPrice.setText(String.format("Total: $%.2f",(price*seatsSelected.size())));
        currentPage = "confirmReservation";
        cardLayout.show(mainPanel, "confirmReservation");
    }




    static class SeatsPanel extends JPanel {
        public SeatsPanel() throws FileNotFoundException {
            seatButtons = new ArrayList<>();
            this.setLayout(new GridLayout(4, 10, 5, 5));
            this.setPreferredSize(new Dimension(550, 300));
            this.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10),
                    BorderFactory.createLineBorder(new Color(180, 180, 180), 1)
            ));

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
                button.setFont(new Font("Arial", Font.PLAIN, 11));
                seatButtons.add(button);
                this.add(button);

            }

        }
        static void updateSeatsTaken(LocalDateTime dateTime) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    client.sendMessage(dateTime+",getSeatsTaken");
                    try {
                        seatsTaken = (ArrayList<String>) client.readObject();
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                        seatsTaken = new ArrayList<>();
                    }
                    price = Math.round((19 + Math.pow(10, ((double) (seatsTaken.size()) / 28))));

                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            priceLabel.setText("Price per seat: $" + String.format("%.2f", price));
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
                    });
                }
            }).start();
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
                try {
                    ReservationGUI gui = new ReservationGUI();  // Initialize GUI
                    gui.start();  // Start network thread

                    frame = new JFrame("Reservation System");
                    frame.setLayout(new BorderLayout());
                    frame.setSize(1000, 600);
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.add(mainPanel, BorderLayout.CENTER);
                    frame.add(buttonPanel, BorderLayout.SOUTH);
                    frame.setVisible(true);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Runs this operation.
     */
    @Override
    public void run() {

        client = new Client("localhost",8080);
        try {
            client.connect();
        } catch (IOException e) {
            showError("Could not connect to server!");
        }
    }
}

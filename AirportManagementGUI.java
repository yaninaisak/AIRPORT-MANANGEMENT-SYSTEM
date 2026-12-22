import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class AirportManagementGUI extends JFrame {
    // connect the airport system
    AirportSystem airport = new AirportSystem();
    CardLayout cardLayout;
    JPanel mainPanel;
    JLabel passengerCountLabel;
    JLabel queueCountLabel;
    JLabel recordCountLabel;
    DefaultTableModel passengerModel;
    DefaultTableModel queueModel;
    DefaultTableModel recordModel;
    JTextField idField;
    JTextField nameField;
    JTextField flightField;
    JTextField groupField;
    JComboBox<String> classBox;
    JTextField searchField;
    JTextField requestIdField;
    JTextField requestFlightField;
    public AirportManagementGUI() {
        setTitle("Airport Management System");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        // create the sidebar
        JPanel sidebar = new JPanel(new GridLayout(8, 1, 5, 10));
        sidebar.setBackground(new Color(25, 35, 55));
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel title = new JLabel("AIRPORT SYSTEM", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 19));
        sidebar.add(title);
        // create the main pages
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(new Color(240, 243, 248));
        mainPanel.add(createDashboardPanel(), "Dashboard");
        mainPanel.add(createPassengersPanel(), "Passengers");
        mainPanel.add(createQueuePanel(), "Boarding Queue");
        mainPanel.add(createRecordsPanel(), "Boarding Records");
        mainPanel.add(createSortingPanel(), "Sorting");
        // create navigation buttons
        String[] pages = {
                "Dashboard",
                "Passengers",
                "Boarding Queue",
                "Boarding Records",
                "Sorting"
        };
        for (String page : pages) {
            JButton button = createMenuButton(page);
            button.addActionListener(e -> {
                refreshAllTables();
                cardLayout.show(mainPanel, page);
            });
            sidebar.add(button);
        }
        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
        refreshAllTables();
        cardLayout.show(mainPanel, "Dashboard");
        setVisible(true);
    }
    // create a menu button
    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(40, 55, 80));
        button.setFocusPainted(false);
        return button;
    }
    // create a page title
    private JLabel createTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 26));
        label.setForeground(new Color(25, 35, 55));
        return label;
    }
    // create the dashboard
    private JPanel createDashboardPanel() {
        JPanel panel = createPagePanel();
        JLabel title = createTitle("Welcome to Airport Management System");
        JLabel subtitle = new JLabel("Manage passengers and boarding operations");
        subtitle.setForeground(Color.GRAY);
        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        panel.add(heading, BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);
        passengerCountLabel = new JLabel("0", SwingConstants.CENTER);
        queueCountLabel = new JLabel("0", SwingConstants.CENTER);
        recordCountLabel = new JLabel("0", SwingConstants.CENTER);
        cards.add(createStatCard("Total Passengers", passengerCountLabel));
        cards.add(createStatCard("Waiting Requests", queueCountLabel));
        cards.add(createStatCard("Boarding Records", recordCountLabel));
        JPanel actions = new JPanel(new GridLayout(2, 2, 15, 15));
        actions.setOpaque(false);
        String[] actionNames = {
                "View Passengers",
                "View Boarding Queue",
                "View Boarding Records",
                "Sort Passengers"
        };
        String[] pageNames = {
                "Passengers",
                "Boarding Queue",
                "Boarding Records",
                "Sorting"
        };
        for (int i = 0; i < actionNames.length; i++) {
            String page = pageNames[i];
            JButton button = new JButton(actionNames[i]);
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setBackground(Color.WHITE);
            button.setForeground(new Color(25, 35, 55));
            button.addActionListener(e -> {
                refreshAllTables();
                cardLayout.show(mainPanel, page);
            });
            actions.add(button);
        }
        JPanel center = new JPanel(new BorderLayout(20, 30));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(actions, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);
        return panel;
    }
    // create a statistics card
    private JPanel createStatCard(String title, JLabel value) {
        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        JLabel name = new JLabel(title, SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.BOLD, 15));
        name.setForeground(Color.GRAY);
        value.setFont(new Font("Arial", Font.BOLD, 32));
        value.setForeground(new Color(40, 90, 150));
        card.add(name);
        card.add(value);
        return card;
    }
    // create the passenger page
    private JPanel createPassengersPanel() {
        JPanel panel = createPagePanel();
        panel.add(createTitle("Passenger Management"), BorderLayout.NORTH);
        String[] columns = {
                "ID", "Name", "Flight", "Ticket Class", "Boarding Group"
        };
        passengerModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(passengerModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setOpaque(false);
        JPanel form = new JPanel(new GridLayout(2, 5, 8, 8));
        form.setOpaque(false);
        idField = new JTextField();
        nameField = new JTextField();
        flightField = new JTextField();
        classBox = new JComboBox<>(new String[]{
                "Economy", "Business", "First"
        });
        groupField = new JTextField();
        form.add(new JLabel("Passenger ID"));
        form.add(new JLabel("Name"));
        form.add(new JLabel("Flight Number"));
        form.add(new JLabel("Ticket Class"));
        form.add(new JLabel("Boarding Group"));
        form.add(idField);
        form.add(nameField);
        form.add(flightField);
        form.add(classBox);
        form.add(groupField);
        JButton addButton = new JButton("Add Passenger");
        addButton.addActionListener(e -> addPassengerFromForm());
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setOpaque(false);
        searchField = new JTextField(12);
        JButton searchButton = new JButton("Search by ID");
        JButton showAllButton = new JButton("Show All");
        searchButton.addActionListener(e -> searchPassenger());
        showAllButton.addActionListener(e -> refreshPassengerTable());
        searchPanel.add(new JLabel("Search passenger:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(addButton, BorderLayout.EAST);
        bottom.add(searchPanel, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }
    // add a passenger
    private void addPassengerFromForm() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String flight = flightField.getText().trim();
            String ticketClass = (String) classBox.getSelectedItem();
            int group = Integer.parseInt(groupField.getText().trim());
            if (name.isEmpty() || flight.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all passenger fields.");
                return;
            }
            if (airport.passengerList.findPassenger(id) != null) {
                JOptionPane.showMessageDialog(this,
                        "This passenger ID already exists.");
                return;
            }
            airport.addPassenger(
                    new Passenger(id, name, flight, ticketClass, group)
            );
            clearPassengerFields();
            refreshAllTables();

            JOptionPane.showMessageDialog(this,
                    "Passenger added successfully.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Passenger ID and boarding group must be numbers.");
        }
    }
    // clear passenger form
    private void clearPassengerFields() {
        idField.setText("");
        nameField.setText("");
        flightField.setText("");
        groupField.setText("");
        classBox.setSelectedIndex(0);
    }
    // search for a passenger
    private void searchPassenger() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            Passenger passenger = airport.passengerList.findPassenger(id);
            passengerModel.setRowCount(0);
            if (passenger != null) {
                addPassengerRow(passenger);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Passenger not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid passenger ID.");
        }
    }
    // create the boarding queue page
    private JPanel createQueuePanel() {
        JPanel panel = createPagePanel();
        panel.add(createTitle("Boarding Queue"), BorderLayout.NORTH);
        String[] columns = {"Passenger ID", "Flight Number", "Request Time"};
        queueModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(queueModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));
        bottom.setOpaque(false);
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.setOpaque(false);
        requestIdField = new JTextField(10);
        requestFlightField = new JTextField(10);
        JButton addButton = new JButton("Add Request");
        JButton processButton = new JButton("Process Next Request");
        addButton.addActionListener(e -> addBoardingRequest());
        processButton.addActionListener(e -> processBoardingRequest());
        form.add(new JLabel("Passenger ID:"));
        form.add(requestIdField);
        form.add(new JLabel("Flight:"));
        form.add(requestFlightField);
        form.add(addButton);
        form.add(processButton);
        bottom.add(form);
        JLabel info = new JLabel(
                "FIFO: The first request added is the first request processed."
        );
        info.setForeground(Color.GRAY);
        bottom.add(info);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }
    // add a boarding request
    private void addBoardingRequest() {
        try {
            int id = Integer.parseInt(requestIdField.getText().trim());
            String flight = requestFlightField.getText().trim();
            Passenger passenger = airport.passengerList.findPassenger(id);
            if (passenger == null) {
                JOptionPane.showMessageDialog(this,
                        "Passenger not found.");
                return;
            }
            if (!passenger.flightNumber.equalsIgnoreCase(flight)) {
                JOptionPane.showMessageDialog(this,
                        "Flight number does not match the passenger.");
                return;
            }
            BoardingRequest request = new BoardingRequest(
                    id, flight, System.currentTimeMillis()
            );
            airport.addBoardingRequest(request);
            requestIdField.setText("");
            requestFlightField.setText("");
            refreshAllTables();
            JOptionPane.showMessageDialog(this,
                    "Boarding request added successfully.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid passenger ID.");
        }
    }
    // process the first boarding request
    private void processBoardingRequest() {
        if (airport.boardingQueue.size() == 0) {
            JOptionPane.showMessageDialog(this,
                    "The boarding queue is empty.");
            return;
        }
        airport.processBoardingRequest();
        refreshAllTables();
        JOptionPane.showMessageDialog(this,
                "Boarding request processed successfully.");
    }
    // create the boarding records page
    private JPanel createRecordsPanel() {
        JPanel panel = createPagePanel();
        panel.add(createTitle("Boarding Records"), BorderLayout.NORTH);
        String[] columns = {"Passenger ID", "Flight Number", "Request Time"};
        recordModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(recordModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JLabel info = new JLabel(
                "LIFO: The latest boarding record is shown first."
        );
        info.setForeground(Color.GRAY);
        panel.add(info, BorderLayout.SOUTH);
        return panel;
    }
    // create the sorting page
    private JPanel createSortingPanel() {
        JPanel panel = createPagePanel();
        panel.add(createTitle("Sort Passengers"), BorderLayout.NORTH);
        String[] columns = {
                "ID", "Name", "Flight", "Ticket Class", "Boarding Group"
        };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        JButton sortButton = new JButton("Sort by Ticket Class");
        JButton refreshButton = new JButton("Show Current List");
        sortButton.addActionListener(e -> {
            airport.sortPassengerByTicketClass();
            fillPassengerModel(model);
            refreshDashboard();
            JOptionPane.showMessageDialog(this,
                    "Passengers sorted successfully.");
        });
        refreshButton.addActionListener(e ->
                fillPassengerModel(model));
        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(sortButton);
        buttons.add(refreshButton);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        fillPassengerModel(model);
        return panel;
    }
    // create a page layout
    private JPanel createPagePanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(new Color(240, 243, 248));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        return panel;
    }
    // add a passenger to the table
    private void addPassengerRow(Passenger passenger) {
        passengerModel.addRow(new Object[]{
                passenger.passengerId,
                passenger.name,
                passenger.flightNumber,
                passenger.ticketClass,
                passenger.boardingGroup
        });
    }
    // fill the passenger table
    private void fillPassengerModel(DefaultTableModel model) {
        model.setRowCount(0);
        PassengerList.Node current = airport.passengerList.head;
        while (current != null) {
            Passenger p = current.passenger;
            model.addRow(new Object[]{
                    p.passengerId,
                    p.name,
                    p.flightNumber,
                    p.ticketClass,
                    p.boardingGroup
            });
            current = current.next;
        }
    }
    // refresh the passenger table
    private void refreshPassengerTable() {
        passengerModel.setRowCount(0);
        PassengerList.Node current = airport.passengerList.head;
        while (current != null) {
            addPassengerRow(current.passenger);
            current = current.next;
        }
    }
    // refresh the boarding queue table
    private void refreshQueueTable() {
        queueModel.setRowCount(0);
        BoardingQueue.Node current = airport.boardingQueue.front;
        while (current != null) {
            BoardingRequest request = current.request;
            queueModel.addRow(new Object[]{
                    request.passengerId,
                    request.flightNumber,
                    request.requestTime
            });
            current = current.next;
        }
    }
    // refresh the boarding records table
    private void refreshRecordTable() {
        recordModel.setRowCount(0);
        BoardingStack.Node current = airport.boardingStack.top;
        while (current != null) {
            BoardingRecord record = current.record;
            recordModel.addRow(new Object[]{
                    record.passengerId,
                    record.flightNumber,
                    record.requestTime
            });
            current = current.next;
        }
    }
    // refresh all tables and dashboard
    private void refreshAllTables() {
        refreshPassengerTable();
        refreshQueueTable();
        refreshRecordTable();
        refreshDashboard();
    }
    // update dashboard numbers
    private void refreshDashboard() {
        if (passengerCountLabel != null) {
            passengerCountLabel.setText(
                    String.valueOf(countPassengers()));
        }
        if (queueCountLabel != null) {
            queueCountLabel.setText(
                    String.valueOf(airport.boardingQueue.size()));
        }
        if (recordCountLabel != null) {
            recordCountLabel.setText(
                    String.valueOf(countRecords()));
        }
    }
    // count all passengers
    private int countPassengers() {
        int count = 0;
        PassengerList.Node current = airport.passengerList.head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    // count all boarding records
    private int countRecords() {
        int count = 0;
        BoardingStack.Node current = airport.boardingStack.top;

        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new AirportManagementGUI());
    }
}

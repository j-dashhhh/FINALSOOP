
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class HospitalManagementGUI extends JFrame {

    private final Color NAVY = new Color(19, 45, 76);
    private final Color BLUE = new Color(37, 117, 210);
    private final Color BG = new Color(243, 246, 250);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(43, 55, 70);
    private final Color MUTED = new Color(120, 135, 153);

    private final ArrayList<String[]> patients = new ArrayList<>();
    private final ArrayList<String[]> doctors = new ArrayList<>();
    private final ArrayList<String[]> appointments = new ArrayList<>();

    private final DefaultTableModel patientModel =
            createModel("ID", "Name", "Age", "Illness");

    private final DefaultTableModel doctorModel =
            createModel("ID", "Name", "Specialization");

    private final DefaultTableModel appointmentModel =
            createModel("ID", "Patient", "Doctor", "Date");

    private JLabel patientCount;
    private JLabel doctorCount;
    private JLabel appointmentCount;

    private JPanel contentPanel;

    private int nextPatientId = 1;
    private int nextDoctorId = 1;
    private int nextAppointmentId = 1;

    public HospitalManagementGUI() {

        setTitle("MediCare | Hospital Management System");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadDatabase();

        getContentPane().setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        add(createSidebar(), BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        main.add(createTopBar(), BorderLayout.NORTH);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BG);
        contentPanel.setBorder(
                new EmptyBorder(24, 28, 24, 28)
        );

        main.add(contentPanel, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        showPage("Dashboard");
    }

    private DefaultTableModel createModel(String... columns) {

        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    // LOAD DATABASE
    private void loadDatabase() {

        try {

            patients.addAll(Database.getPatients());
            doctors.addAll(Database.getDoctors());
            appointments.addAll(Database.getAppointments());

            for (String[] p : patients) {
                nextPatientId = Math.max(
                        nextPatientId,
                        Integer.parseInt(p[0].substring(1)) + 1
                );
            }

            for (String[] d : doctors) {
                nextDoctorId = Math.max(
                        nextDoctorId,
                        Integer.parseInt(d[0].substring(1)) + 1
                );
            }

            for (String[] a : appointments) {
                nextAppointmentId = Math.max(
                        nextAppointmentId,
                        Integer.parseInt(a[0].substring(1)) + 1
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load records: " + e.getMessage()
            );
        }
    }

    // SIDEBAR
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setLayout(new BoxLayout(
                sidebar, BoxLayout.Y_AXIS
        ));

        sidebar.setBorder(
                new EmptyBorder(25, 15, 20, 15)
        );

        JLabel logo = new JLabel("  +  MediCare");

        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "     HOSPITAL MANAGEMENT"
        );

        subtitle.setForeground(new Color(164, 188, 215));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 9));
        subtitle.setBorder(
                new EmptyBorder(5, 0, 35, 0)
        );

        sidebar.add(logo);
        sidebar.add(subtitle);

        JLabel menuTitle = new JLabel("  MAIN MENU");

        menuTitle.setForeground(new Color(146, 169, 195));
        menuTitle.setFont(new Font("Arial", Font.BOLD, 10));
        menuTitle.setBorder(
                new EmptyBorder(0, 0, 12, 0)
        );

        sidebar.add(menuTitle);

        addMenuButton(sidebar, "Dashboard", "▦");
        addMenuButton(sidebar, "Patients", "♙");
        addMenuButton(sidebar, "Doctors", "+");
        addMenuButton(sidebar, "Appointments", "▣");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
                "<html><font color='#A4BCD7'>MediCare System<br>Version 2.0</font></html>"
        );

        footer.setBorder(
                new EmptyBorder(10, 5, 0, 0)
        );

        sidebar.add(footer);

        return sidebar;
    }

    private void addMenuButton(
            JPanel sidebar,
            String name,
            String symbol) {

        JButton button = new JButton(
                symbol + "     " + name
        );

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(new Color(17, 83, 155));
        button.setBackground(NAVY);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(
                new EmptyBorder(14, 15, 14, 10)
        );

        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(210, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> showPage(name));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    // TOP BAR
    private JPanel createTopBar() {

        JPanel bar = new JPanel(new BorderLayout());

        bar.setBackground(WHITE);

        bar.setBorder(new CompoundBorder(
                new MatteBorder(
                        0, 0, 1, 0,
                        new Color(225, 231, 238)
                ),
                new EmptyBorder(18, 28, 18, 28)
        ));

        JLabel title = new JLabel(
                "Hospital Management System"
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        title.setForeground(TEXT);

        JLabel admin = new JLabel(
                "Administrator  ●"
        );

        admin.setForeground(BLUE);
        admin.setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        bar.add(title, BorderLayout.WEST);
        bar.add(admin, BorderLayout.EAST);

        return bar;
    }

    // NAVIGATION
    private void showPage(String page) {

        contentPanel.removeAll();

        switch (page) {

            case "Dashboard":
                contentPanel.add(
                        createDashboard(),
                        BorderLayout.CENTER
                );
                break;

            case "Patients":
                contentPanel.add(
                        createPatientPanel(),
                        BorderLayout.CENTER
                );
                break;

            case "Doctors":
                contentPanel.add(
                        createDoctorPanel(),
                        BorderLayout.CENTER
                );
                break;

            case "Appointments":
                contentPanel.add(
                        createAppointmentPanel(),
                        BorderLayout.CENTER
                );
                break;
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // PAGE TITLE
    private JLabel createTitle(String title, String subtitle) {

        JLabel label = new JLabel(
                "<html><div style='font-size:23px;font-weight:bold;color:#26374A;'>"
                        + title +
                        "</div><div style='font-size:12px;color:#8492A3;margin-top:6px;'>"
                        + subtitle +
                        "</div></html>"
        );

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        label.setBorder(
                new EmptyBorder(0, 0, 22, 0)
        );

        return label;
    }

    // DASHBOARD
    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(0, 22));
        panel.setBackground(BG);

        // DASHBOARD TITLE - FORCE LEFT ALIGNMENT
        JLabel heading = createTitle(
                "Dashboard",
                "Welcome to your Hospital Management System."
        );

        heading.setHorizontalAlignment(SwingConstants.LEFT);

        panel.add(heading, BorderLayout.NORTH);

        // STATISTICS CARDS
        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 0));
        cards.setBackground(BG);

        patientCount = new JLabel();
        doctorCount = new JLabel();
        appointmentCount = new JLabel();

        cards.add(createStatCard(
                "TOTAL PATIENTS",
                patientCount,
                "P",
                new Color(232, 242, 255),
                BLUE
        ));

        cards.add(createStatCard(
                "TOTAL DOCTORS",
                doctorCount,
                "D",
                new Color(228, 247, 239),
                new Color(29, 153, 105)
        ));

        cards.add(createStatCard(
                "APPOINTMENTS",
                appointmentCount,
                "A",
                new Color(243, 235, 255),
                new Color(135, 83, 197)
        ));

        // RECENT PATIENTS
        JPanel recent = createWhitePanel();

        JLabel recentTitle = new JLabel("Recent Patients");
        recentTitle.setFont(new Font("Arial", Font.BOLD, 17));
        recentTitle.setForeground(TEXT);

        JTable table = createTable(createRecentPatientModel());

        recent.add(recentTitle, BorderLayout.NORTH);
        recent.add(new JScrollPane(table), BorderLayout.CENTER);

        // CENTER CONTENT
        JPanel center = new JPanel(new BorderLayout(0, 28));
        center.setBackground(BG);

        center.add(cards, BorderLayout.NORTH);
        center.add(recent, BorderLayout.CENTER);

        panel.add(center, BorderLayout.CENTER);

        updateDashboard();

        return panel;
    }

    // STATISTICS CARD
    private JPanel createStatCard(
            String title,
            JLabel value,
            String symbol,
            Color iconBg,
            Color iconColor) {

        JPanel card = new JPanel(
                new BorderLayout(10, 10)
        );

        card.setBackground(WHITE);

        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(229, 235, 242)),
                new EmptyBorder(17, 17, 17, 17)
        ));

        JLabel heading = new JLabel(title);

        heading.setFont(
                new Font("Arial", Font.BOLD, 11)
        );

        heading.setForeground(MUTED);

        value.setText("0");

        value.setFont(
                new Font("Arial", Font.BOLD, 30)
        );

        value.setForeground(TEXT);

        JLabel icon = new JLabel(
                symbol,
                SwingConstants.CENTER
        );

        icon.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        icon.setForeground(iconColor);
        icon.setOpaque(true);
        icon.setBackground(iconBg);
        icon.setPreferredSize(
                new Dimension(52, 52)
        );

        JPanel left = new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(left, BoxLayout.Y_AXIS)
        );

        left.add(heading);
        left.add(Box.createVerticalStrut(13));
        left.add(value);

        card.add(left, BorderLayout.CENTER);
        card.add(icon, BorderLayout.EAST);

        return card;
    }

    // RECENT PATIENTS
    private DefaultTableModel createRecentPatientModel() {

        DefaultTableModel model = createModel(
                "Patient ID",
                "Name",
                "Age",
                "Illness"
        );

        int start = Math.max(
                0,
                patients.size() - 5
        );

        for (int i = patients.size() - 1;
             i >= start; i--) {

            model.addRow(patients.get(i));
        }

        return model;
    }

    // WHITE PANEL
    private JPanel createWhitePanel() {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setBackground(WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(229, 235, 242)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        return panel;
    }

    // TABLE DESIGN
    private JTable createTable(
            DefaultTableModel model) {

        JTable table = new JTable(model);

        table.setRowHeight(38);

        table.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        table.setForeground(TEXT);
        table.setBackground(WHITE);

        table.setGridColor(
                new Color(235, 239, 244)
        );

        table.setSelectionBackground(
                new Color(222, 237, 255)
        );

        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.getTableHeader().setBackground(
                new Color(240, 244, 249)
        );

        table.getTableHeader().setForeground(TEXT);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40)
        );

        return table;
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.setForeground(Color.WHITE);
        button.setBackground(NAVY);

        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.setBorder(
                new EmptyBorder(11, 17, 11, 17)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // TEXT FIELD DESIGN
    private JTextField createField(int columns) {

        JTextField field = new JTextField(columns);

        field.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(215, 224, 234)),
                new EmptyBorder(8, 9, 8, 9)
        ));

        return field;
    }

    // PATIENT PANEL
    private JPanel createPatientPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(15, 15)
        );

        panel.setBackground(BG);

        JPanel top = new JPanel(
                new BorderLayout()
        );

        top.setBackground(BG);

        top.add(createTitle(
                "Patient Management",
                "Register, search and manage patient information."
        ), BorderLayout.WEST);

        JTextField search = createField(16);

        JButton searchBtn = createButton(
                "Search", BLUE
        );

        JButton showAll = createButton(
                "Show All",
                new Color(100, 116, 139)
        );

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        searchPanel.setBackground(BG);

        searchPanel.add(search);
        searchPanel.add(searchBtn);
        searchPanel.add(showAll);

        top.add(searchPanel, BorderLayout.EAST);

        JPanel body = createWhitePanel();

        JPanel form = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        form.setBackground(WHITE);

        JTextField name = createField(12);
        JTextField age = createField(5);
        JTextField illness = createField(12);

        form.add(new JLabel("Name:"));
        form.add(name);

        form.add(new JLabel("Age:"));
        form.add(age);

        form.add(new JLabel("Illness:"));
        form.add(illness);

        JButton add = createButton(
                "+ Add Patient", BLUE
        );

        JButton delete = createButton(
                "Delete Selected",
                new Color(214, 72, 72)
        );

        form.add(add);
        form.add(delete);

        JTable table = createTable(patientModel);

        // SEARCH
        searchBtn.addActionListener(e -> {

            String q = search.getText()
                    .trim().toLowerCase();

            patientModel.setRowCount(0);

            for (String[] p : patients) {

                if (p[0].toLowerCase().contains(q)
                        || p[1].toLowerCase().contains(q)) {

                    patientModel.addRow(p);
                }
            }
        });

        // SHOW ALL
        showAll.addActionListener(
                e -> refreshPatients()
        );

        // ADD PATIENT
        add.addActionListener(e -> {

            String n = name.getText().trim();
            String a = age.getText().trim();
            String ill = illness.getText().trim();

            if (n.isEmpty() || a.isEmpty() || ill.isEmpty()) {

                message("Please complete all patient fields.");
                return;
            }

            try {

                int ageValue = Integer.parseInt(a);

                if (ageValue < 0 || ageValue > 130) {

                    message("Enter a valid age.");
                    return;
                }

                String[] p = {
                        "P" + nextPatientId,
                        n,
                        a,
                        ill
                };

                Database.addPatient(p);

                patients.add(p);
                nextPatientId++;

                name.setText("");
                age.setText("");
                illness.setText("");

                refreshPatients();
                updateDashboard();

                message("Patient added successfully!");

            } catch (NumberFormatException ex) {

                message("Age must be a whole number.");

            } catch (Exception ex) {

                message("Error: " + ex.getMessage());
            }
        });

        // DELETE PATIENT
        delete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                message("Please select a patient.");
                return;
            }

            row = table.convertRowIndexToModel(row);

            String id = (String)
                    patientModel.getValueAt(row, 0);

            boolean hasAppointment = appointments.stream()
                    .anyMatch(a -> a[1].equalsIgnoreCase(id));

            if (hasAppointment) {

                message(
                        "Cannot delete patient with existing appointments."
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete patient " + id + "?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                try {

                    Database.deletePatient(id);

                    patients.removeIf(
                            p -> p[0].equals(id)
                    );

                    refreshPatients();
                    updateDashboard();

                    message("Patient deleted successfully!");

                } catch (Exception ex) {

                    message("Error: " + ex.getMessage());
                }
            }
        });

        body.add(form, BorderLayout.NORTH);

        body.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        panel.add(top, BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);

        return panel;
    }


    // DOCTOR PANEL
    private JPanel createDoctorPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(15, 15)
        );

        panel.setBackground(BG);

        // TOP SECTION - TITLE AND SEARCH
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);

        top.add(createTitle(
                "Doctor Management",
                "Manage hospital doctors and their specializations."
        ), BorderLayout.WEST);

        JTextField search = createField(16);

        JButton searchBtn = createButton(
                "Search", BLUE
        );

        JButton showAll = createButton(
                "Show All",
                new Color(100, 116, 139)
        );

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        searchPanel.setBackground(BG);

        searchPanel.add(search);
        searchPanel.add(searchBtn);
        searchPanel.add(showAll);

        top.add(searchPanel, BorderLayout.EAST);

        // BODY
        JPanel body = createWhitePanel();

        JPanel form = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        form.setBackground(WHITE);

        JTextField name = createField(15);
        JTextField specialization = createField(15);

        form.add(new JLabel("Doctor Name:"));
        form.add(name);

        form.add(new JLabel("Specialization:"));
        form.add(specialization);

        JButton add = createButton(
                "+ Add Doctor", BLUE
        );

        form.add(add);

        JTable table = createTable(doctorModel);

        // ADD DOCTOR
        add.addActionListener(e -> {

            String n = name.getText().trim();
            String s = specialization.getText().trim();

            if (n.isEmpty() || s.isEmpty()) {
                message("Please complete all doctor fields.");
                return;
            }

            String[] d = {
                    "D" + nextDoctorId,
                    n,
                    s
            };

            try {

                Database.addDoctor(d);

                doctors.add(d);
                nextDoctorId++;

                name.setText("");
                specialization.setText("");

                refreshDoctors();
                updateDashboard();

                message("Doctor added successfully!");

            } catch (Exception ex) {
                message("Error: " + ex.getMessage());
            }
        });

        // SEARCH DOCTOR
        searchBtn.addActionListener(e -> {

            String q = search.getText()
                    .trim().toLowerCase();

            doctorModel.setRowCount(0);

            for (String[] d : doctors) {

                if (d[0].toLowerCase().contains(q)
                        || d[1].toLowerCase().contains(q)
                        || d[2].toLowerCase().contains(q)) {

                    doctorModel.addRow(d);
                }
            }
        });

        // SHOW ALL DOCTORS
        showAll.addActionListener(e -> {
            refreshDoctors();
            search.setText("");
        });

        body.add(form, BorderLayout.NORTH);

        body.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        panel.add(top, BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);

        refreshDoctors();

        return panel;
    }

    // REFRESH DOCTOR TABLE
    private void refreshDoctors() {

        doctorModel.setRowCount(0);

        for (String[] d : doctors) {
            doctorModel.addRow(d);
        }
    }


    // APPOINTMENT PANEL
    private JPanel createAppointmentPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(15, 15)
        );

        panel.setBackground(BG);

        panel.add(createTitle(
                "Appointment Management",
                "Schedule and view hospital appointments."
        ), BorderLayout.NORTH);

        JPanel body = createWhitePanel();

        JPanel form = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        form.setBackground(WHITE);

        JTextField patientId = createField(8);
        JTextField doctorId = createField(8);
        JTextField date = createField(10);
        JTextField search = createField(10);

        form.add(new JLabel("Patient ID:"));
        form.add(patientId);

        form.add(new JLabel("Doctor ID:"));
        form.add(doctorId);

        form.add(new JLabel("Date:"));
        form.add(date);

        JButton add = createButton(
                "+ Schedule", BLUE
        );

        JButton searchBtn = createButton(
                "Search", BLUE
        );

        JButton showAll = createButton(
                "Show All",
                new Color(100, 116, 139)
        );

        form.add(add);
        form.add(search);
        form.add(searchBtn);
        form.add(showAll);

        JTable table = createTable(appointmentModel);

        // ADD APPOINTMENT
        add.addActionListener(e -> {

            String p = patientId.getText().trim();
            String d = doctorId.getText().trim();
            String dt = date.getText().trim();

            boolean patientExists = patients.stream()
                    .anyMatch(x -> x[0].equalsIgnoreCase(p));

            boolean doctorExists = doctors.stream()
                    .anyMatch(x -> x[0].equalsIgnoreCase(d));

            if (!patientExists || !doctorExists) {

                message("Enter valid patient and doctor IDs.");
                return;
            }

            try {

                LocalDate parsed = LocalDate.parse(dt);

                String[] a = {
                        "A" + nextAppointmentId,
                        p,
                        d,
                        parsed.toString()
                };

                Database.addAppointment(a);

                appointments.add(a);
                appointmentModel.addRow(a);

                nextAppointmentId++;

                patientId.setText("");
                doctorId.setText("");
                date.setText("");

                updateDashboard();

                message("Appointment scheduled successfully!");

            } catch (DateTimeParseException ex) {

                message("Enter date in YYYY-MM-DD format.");

            } catch (Exception ex) {

                message("Error: " + ex.getMessage());
            }
        });

        // SEARCH APPOINTMENT
        searchBtn.addActionListener(e -> {

            String q = search.getText()
                    .trim().toLowerCase();

            appointmentModel.setRowCount(0);

            for (String[] a : appointments) {

                if (a[0].toLowerCase().contains(q)
                        || a[1].toLowerCase().contains(q)
                        || a[2].toLowerCase().contains(q)
                        || a[3].contains(q)) {

                    appointmentModel.addRow(a);
                }
            }
        });

        // SHOW ALL APPOINTMENTS
        showAll.addActionListener(e -> {

            appointmentModel.setRowCount(0);

            for (String[] a : appointments) {
                appointmentModel.addRow(a);
            }
        });

        body.add(form, BorderLayout.NORTH);

        body.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        panel.add(body, BorderLayout.CENTER);

        return panel;
    }

    // REFRESH PATIENT TABLE
    private void refreshPatients() {

        patientModel.setRowCount(0);

        for (String[] p : patients) {
            patientModel.addRow(p);
        }
    }

    // UPDATE DASHBOARD
    private void updateDashboard() {

        if (patientCount != null) {
            patientCount.setText(
                    String.valueOf(patients.size())
            );
        }

        if (doctorCount != null) {
            doctorCount.setText(
                    String.valueOf(doctors.size())
            );
        }

        if (appointmentCount != null) {
            appointmentCount.setText(
                    String.valueOf(appointments.size())
            );
        }
    }

    // MESSAGE
    private void message(String text) {

        JOptionPane.showMessageDialog(this, text);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception ignored) {
            }

            HospitalManagementGUI app =
                    new HospitalManagementGUI();

            app.setVisible(true);
        });
    }
}

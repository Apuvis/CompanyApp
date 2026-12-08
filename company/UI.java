package company;

import Classes.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class UI extends JFrame {

    private Employee[] employees;
    private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private JLabel lblTime = new JLabel("", SwingConstants.CENTER);
    private JTextField txtId = new JTextField(10);
    private JButton btnSearch = new JButton("Ara");
    private JTextArea txtResult = new JTextArea(5, 35);

    public UI(Employee[] employees) {
        this.employees = employees;

        setTitle("Şirket Çalışan Sistemi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.add(new JLabel("Çalışan No:"));
        searchPanel.add(txtId);
        searchPanel.add(btnSearch);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        lblTime.setFont(lblTime.getFont().deriveFont(Font.BOLD, 16f));
        topPanel.add(lblTime);
        topPanel.add(searchPanel);

        txtResult.setEditable(false);
        txtResult.setLineWrap(true);
        txtResult.setWrapStyleWord(true);

        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(txtResult), BorderLayout.CENTER);

        btnSearch.addActionListener(e -> search());
        txtId.addActionListener(e -> search());

        lblTime.setText(LocalDateTime.now().format(fmt));
        new Timer(1000, e -> lblTime.setText(LocalDateTime.now().format(fmt))).start();

        pack();
        setLocationRelativeTo(null);
    }

    private void search() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());

            for (Employee e : employees) {
                if (e != null && e.getId() == id) {
                    txtResult.setText(e.toString());
                    return;
                }
            }
            txtResult.setText("Bu numarada çalışan yok.");

        } catch (NumberFormatException ex) {
            txtResult.setText("Lütfen geçerli bir numara gir.");
        }
    }
}
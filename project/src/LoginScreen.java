package project.src;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class LoginScreen extends JFrame {

    private JLabel titleLabel, userLabel, passWordLabel;
    private JTextField userTextField;
    private JPasswordField passWordField;
    private JPanel userPanel, southPanel;
    private JButton loginButton, clearButton;

    public LoginScreen() {

        super("نظام تتبع قراءة الكتب - تسجيل الدخول");

        setLayout(new BorderLayout(15, 15));

        // Colors
        Color bg = new Color(222, 235, 244);
        Color blue = new Color(176, 205, 225);
        Color textColor = new Color(45, 75, 105);

        getContentPane().setBackground(bg);

        // Title
        titleLabel = new JLabel(
            "مرحباً بك! سجل الدخول للمتابعة",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 23));
        titleLabel.setForeground(textColor);
        titleLabel.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );

        add(titleLabel, BorderLayout.NORTH);

        // Username
        userLabel = new JLabel("اسم المستخدم");
        userTextField = new JTextField(18);

        // Password
        passWordLabel = new JLabel("كلمة المرور");
        passWordField = new JPasswordField(18);

        // Form Panel
        userPanel = new JPanel(new GridLayout(2, 2, 10, 15));

        userPanel.setBackground(bg);
       

        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passWordLabel.setFont(new Font("Arial", Font.BOLD, 16));

        userLabel.setForeground(textColor);
        passWordLabel.setForeground(textColor);

        userTextField.setFont(new Font("Arial", Font.PLAIN, 17));
        passWordField.setFont(new Font("Arial", Font.PLAIN, 17));

        userTextField.setHorizontalAlignment(JTextField.RIGHT);
        passWordField.setHorizontalAlignment(JTextField.RIGHT);

        userPanel.add(userLabel);
        userPanel.add(userTextField);

        userPanel.add(passWordLabel);
        userPanel.add(passWordField);

        add(userPanel, BorderLayout.CENTER);

        // Buttons
        loginButton = new JButton("تسجيل الدخول");
        clearButton = new JButton("مسح الحقول");

        Font buttonFont = new Font("Arial", Font.BOLD, 15);

        loginButton.setFont(buttonFont);
        clearButton.setFont(buttonFont);

        loginButton.setBackground(blue);
        clearButton.setBackground(blue);

        loginButton.setForeground(textColor);
        clearButton.setForeground(textColor);

        southPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 15)
        );

        southPanel.setBackground(bg);

        southPanel.add(loginButton);
        southPanel.add(clearButton);

        add(southPanel, BorderLayout.SOUTH);

        // Button Listener
        ActionListener buttonListener = new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == clearButton) {

                    userTextField.setText("");
                    passWordField.setText("");

                } else if (e.getSource() == loginButton) {

                  String username = userTextField.getText();
String password = new String(passWordField.getPassword());

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, username);
    ps.setString(2, password);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        HomeFrame home = new HomeFrame(username);

        home.setSize(700, 550);

        home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        home.setVisible(true);

        dispose();

    } else {

        JOptionPane.showMessageDialog(
            LoginScreen.this,
            "اسم المستخدم أو كلمة المرور غير صحيحة"
        );
    }

    rs.close();
    ps.close();
    con.close();

} catch (SQLException ex) {

    ex.printStackTrace();

    JOptionPane.showMessageDialog(
        LoginScreen.this,
        "خطأ SQL: " + ex.getMessage()
    );
}
                }
            }
        };

        clearButton.addActionListener(buttonListener);
        loginButton.addActionListener(buttonListener);

        setSize(500, 350);
        setLocationRelativeTo(null);
    }

    public static void main(String args[]) {

        LoginScreen frame = new LoginScreen();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}

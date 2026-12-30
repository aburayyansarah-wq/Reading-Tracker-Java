package project.src;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;

import java.sql.*;

public class HomeFrame extends JFrame{
	String username;

	public int getTotalBooks() {

    int total = 0;

    try {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        String sql ="SELECT COUNT(*) FROM books WHERE user_id = " +
                    "(SELECT user_id FROM users WHERE username = '" +
					 username + "')";
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            total = rs.getInt(1);
        }

        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return total;
}

public int getCurrentlyReading() {

    int total = 0;

    try {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        String sql = "SELECT COUNT(*) FROM books " +
                     "WHERE read_pages > 0 AND read_pages < total_pages " +
                     "AND user_id = (SELECT user_id FROM users " +
                     "WHERE username = '" + username + "')";

        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            total = rs.getInt(1);
        }

        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return total;
}

public int getCompletedBooks() {

    int total = 0;

    try {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

       String sql = "SELECT COUNT(*) FROM books " +
                    "WHERE read_pages = total_pages " +
                    "AND user_id = (SELECT user_id FROM users " +
                    "WHERE username = '" + username + "')";

        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            total = rs.getInt(1);
        }

        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return total;
}

	
	// components
	

	JLabel titleLabel;
	JLabel subtitleLabel = new JLabel("أهلاً بك في نظام تتبّع قراءة الكتب");
	

	JButton addButton = new JButton("       تحديث القراءة        ");
	JButton viewButton = new JButton("      عرض قائمة الكتب      ");

	JLabel titleLabel1 = new JLabel("إحصائيات المكتبة");
	JLabel titleLabel2 = new JLabel("إجمالي الكتب: " + getTotalBooks());
	JLabel titleLabel3 = new JLabel("كتب قيد القراءة: " + getCurrentlyReading());
	JLabel titleLabel4 = new JLabel("الكتب المكتملة: " + getCompletedBooks());

	JPanel topPanel = new JPanel();
	JPanel centerPanel = new JPanel();
	JPanel bottomPanel = new JPanel();
	JPanel contentPanel = new JPanel();

	
	HomeFrame(String username) {

		// ---------- 2) الـ Layouts ----------
		super("نظام إدارة");
		this.username = username;
		titleLabel = new JLabel("مرحباً، " + username + "!");
		setLayout(new BorderLayout());
		contentPanel.setLayout(new GridLayout(3, 1, 0, 20));
		topPanel.setLayout(new GridLayout(2, 1, 0, 2));
		bottomPanel.setLayout(new GridLayout(4, 1, 0, 10));
		centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

		// ---------- 3) توسيط النصوص ----------
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel2.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel3.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel4.setHorizontalAlignment(SwingConstants.CENTER);

		// ---------- 4) الخطوط ----------
		titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
		subtitleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel1.setFont(new Font("Arial", Font.BOLD, 30));
		titleLabel2.setFont(new Font("Arial", Font.BOLD, 15));
		titleLabel3.setFont(new Font("Arial", Font.BOLD, 15));
		titleLabel4.setFont(new Font("Arial", Font.BOLD, 15));
		addButton.setFont(new Font("Arial", Font.BOLD, 30));
		viewButton.setFont(new Font("Arial", Font.BOLD, 30));

		// ---------- 5) الألوان ----------
		// Top Panel
	topPanel.setBackground(new Color(176, 205, 225));
	titleLabel.setForeground(new Color(45, 75, 105));
	subtitleLabel.setForeground(new Color(65, 90, 115));

	

	addButton.setBackground(new Color(126, 169, 198));
	addButton.setForeground(Color.WHITE);

	viewButton.setBackground(new Color(126, 169, 198));
	viewButton.setForeground(Color.WHITE);

	// Bottom Panel
	bottomPanel.setBackground(new Color(222, 235, 244));
	titleLabel1.setForeground(new Color(65, 95, 125));

		
	addButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        AddBookFrame frame =
            new AddBookFrame(username, HomeFrame.this);

       frame.setSize(600, 450);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);

        
    }
});
viewButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

       BookListFrame frame = new BookListFrame(username);
		frame.setSize(600, 450);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);

    }
});


		topPanel.add(titleLabel);
		topPanel.add(subtitleLabel);

		centerPanel.add(addButton);
		centerPanel.add(viewButton);

		bottomPanel.add(titleLabel1);
		bottomPanel.add(titleLabel2);
		bottomPanel.add(titleLabel3);
		bottomPanel.add(titleLabel4);

		// ---------- 7) نضيف الصواني للنافذة ----------
		contentPanel.add(topPanel);
		contentPanel.add(centerPanel);
		contentPanel.add(bottomPanel);
		add(contentPanel, BorderLayout.CENTER);

		// ---------- 8) إعدادات النافذة (آخر شي) ----------
		
	}



	public static void main(String[] args) {
		
	}
}
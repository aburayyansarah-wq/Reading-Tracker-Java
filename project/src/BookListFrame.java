
package project.src;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class BookListFrame extends JFrame  {

    private JTable bookTable;
    private DefaultTableModel model;

    private JButton deleteBtn, editBtn, backBtn;

    private String username;

    public BookListFrame(String username) {

        super("إدارة المكتبة الرقمية - قائمة الكتب");

        this.username = username;

        setLayout(new BorderLayout());

        Color mainColor = new Color(176, 205, 225);
        Color backgroundColor = new Color(222, 235, 244);
        Color textColor = new Color(45, 75, 105);

        getContentPane().setBackground(backgroundColor);

        // عنوان الصفحة
        JLabel title = new JLabel("قائمة الكتب", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(textColor);

        add(title, BorderLayout.NORTH);

        // إنشاء جدول الكتب
        model = new DefaultTableModel(
            new Object[]{"Book ID", "رقم", "اسم الكتاب",
                        "إجمالي الصفحات", "الصفحات المقروءة"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = new JTable(model);
        bookTable.setFont(new Font("Arial", Font.BOLD, 16));
        bookTable.setRowHeight(30);
        bookTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        bookTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        // إخفاء Book ID الحقيقي لأنه رقم داخلي
        bookTable.getColumnModel().getColumn(0).setMinWidth(0);
        bookTable.getColumnModel().getColumn(0).setMaxWidth(0);
        bookTable.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scroll = new JScrollPane(bookTable);
        add(scroll, BorderLayout.CENTER);

        // الأزرار
        deleteBtn = new JButton("حذف الكتاب");
        editBtn = new JButton("تعديل الكتاب");
        backBtn = new JButton("رجوع");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        deleteBtn.setFont(buttonFont);
        editBtn.setFont(buttonFont);
        backBtn.setFont(buttonFont);

        deleteBtn.setBackground(mainColor);
        editBtn.setBackground(mainColor);
        backBtn.setBackground(mainColor);

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(backgroundColor);

        buttons.add(deleteBtn);
        buttons.add(editBtn);
        buttons.add(backBtn);

        add(buttons, BorderLayout.SOUTH);

        // جلب الكتب من قاعدة البيانات
        loadBooks();

        // أحداث الأزرار
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteBook();
            }
        });

        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editBook();
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    // تحميل كتب المستخدم
    public void loadBooks() {

        model.setRowCount(0);

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT books.book_id, books.book_name, " +
                         "books.total_pages, books.read_pages " +
                         "FROM books JOIN users " +
                         "ON books.user_id = users.user_id " +
                         "WHERE users.username = '" + username + "'";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            int bookNumber = 1;

            while (rs.next()) {

                model.addRow(new Object[] {
                    rs.getInt("book_id"),
                    bookNumber,
                    rs.getString("book_name"),
                    rs.getInt("total_pages"),
                    rs.getInt("read_pages")
                });

                bookNumber++;
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "حدث خطأ أثناء جلب الكتب من قاعدة البيانات"
            );
        }
    }

    // الحصول على رقم الكتاب الحقيقي من الصف المحدد
    public int selectedBookId() {

        int row = bookTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this,
                "اختاري كتابًا أولًا"
            );
            return -1;
        }

        return (int) model.getValueAt(row, 0);
    }

    // حذف الكتاب
    public void deleteBook() {

        int bookId = selectedBookId();

        if (bookId == -1) {
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
            this,
            "هل أنت متأكد من حذف الكتاب المحدد؟",
            "تأكيد الحذف",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM books WHERE book_id = " + bookId;

            Statement st = con.createStatement();
            st.executeUpdate(sql);

            st.close();
            con.close();

            JOptionPane.showMessageDialog(
                this,
                "تم حذف الكتاب بنجاح"
            );

            loadBooks();

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "حدث خطأ أثناء حذف الكتاب"
            );
        }
    }

    // فتح صفحة التعديل والكتاب المحدد
    public void editBook() {

        int bookId = selectedBookId();

        if (bookId == -1) {
            return;
        }
        AddBookFrame editFrame =
            new AddBookFrame(username, this, bookId);

        editFrame.setVisible(true);

        setVisible(false);
    }
}

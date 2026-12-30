package project.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class AddBookFrame extends JFrame{
    JLabel l1,l2,l3,l4,l5,l6;
    JTextField bookname,pagesno,Rpagesno,date;
    JComboBox chosebook;
    JButton newbook,updatebook,backbtn;
    JFrame prevframe;
    String username;//the username of the logged-in user (for display purposes)
    int userId; 
    int selectedBookId = -1;

    int[] ids = new int[1000]; // book ids for the combo box (assuming a maximum of 1000 books)
    int count = 0;             // the number of books loaded into the combo box

    Connection connection = null;
    Statement statement = null;

    public AddBookFrame(String username, JFrame prevframe) {
    this(username, prevframe, -1);
}

    public AddBookFrame(String username, JFrame prevframe, int bookId){
        super("إدارة الكتب - مكتبة جامعة آل البيت");
        this.prevframe = prevframe;
        this.username = username;
        this.selectedBookId = bookId;
        setLayout(new BorderLayout());

        l1 = new JLabel("إضافة وتحديث كتاب", SwingConstants.CENTER);
        l1.setFont(new Font("Arial", Font.BOLD, 24));
        l2 = new JLabel("اختيار الكتاب للتحديث:", SwingConstants.RIGHT);
        l3 = new JLabel("اسم الكتاب:", SwingConstants.RIGHT);
        l4 = new JLabel("إجمالي الصفحات:", SwingConstants.RIGHT);
        l5 = new JLabel("الصفحات المقروءة:", SwingConstants.RIGHT);
        l6 = new JLabel("تاريخ الإضافة:", SwingConstants.RIGHT);

        chosebook = new JComboBox();
        bookname = new JTextField(15);
        pagesno = new JTextField(15);
        Rpagesno = new JTextField(15);
        date = new JTextField(15);

        bookname.setHorizontalAlignment(JTextField.RIGHT);
        pagesno.setHorizontalAlignment(JTextField.RIGHT);
        Rpagesno.setHorizontalAlignment(JTextField.RIGHT);
        date.setHorizontalAlignment(JTextField.RIGHT);

        newbook = new JButton("إضافة كتاب جديد");
        updatebook = new JButton("تحديث تقدم القراءة");
        backbtn = new JButton("رجوع");

        updatebook.setEnabled(false);

        JPanel form = new JPanel(new GridLayout(5,2,8,8)); // 5 rows, 2 columns, 8px gaps
        form.add(chosebook); form.add(l2);
        form.add(bookname);  form.add(l3);
        form.add(pagesno);   form.add(l4);
        form.add(Rpagesno);  form.add(l5);
        form.add(date);      form.add(l6);

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(updatebook); buttons.add(newbook); buttons.add(backbtn);
        // ===== الخطوط (أكبر) =====
        Font labelFont = new Font("Arial", Font.BOLD, 16);
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);
        l2.setFont(labelFont); l3.setFont(labelFont); l4.setFont(labelFont);
        l5.setFont(labelFont); l6.setFont(labelFont);
        chosebook.setFont(fieldFont);
        bookname.setFont(fieldFont);
        pagesno.setFont(fieldFont);
        Rpagesno.setFont(fieldFont); 
        date.setFont(fieldFont);
        newbook.setFont(labelFont); 
        updatebook.setFont(labelFont);
        backbtn.setFont(labelFont);

        // ===== الألوان =====
        Color bg = new Color(238, 238, 238);   // خلفية رمادي فاتح
        Color blue = new Color(200, 215, 232); // أزرق فاتح للأزرار والقائمة
        getContentPane().setBackground(bg);
        form.setBackground(bg);
        buttons.setBackground(bg);
        chosebook.setBackground(blue);
        newbook.setBackground(blue);
        updatebook.setBackground(blue);
        backbtn.setBackground(blue);

        add(l1, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        add(new JLabel("               "), BorderLayout.EAST); // clear space on the right
        add(new JLabel("               "), BorderLayout.WEST); // clear space on the left

        chosebook.addItem("كتاب جديد / اختر من القائمة");
        if(loadUserId()){
        loadBooks();}

        ButtonHandler handler = new ButtonHandler();

        newbook.addActionListener(handler);
        updatebook.addActionListener(handler);
        backbtn.addActionListener(handler);
        chosebook.addActionListener(handler);

        if (selectedBookId != -1) {

    for (int i = 1; i <= count; i++) {

        if (ids[i] == selectedBookId) {

            chosebook.setSelectedIndex(i);
            fillFields();

            break;
        }
    }
}

        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // inner class to handle button clicks
    private class ButtonHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == newbook) addBook();
            if (e.getSource() == updatebook) updateProgress();
            if (e.getSource() == chosebook) fillFields();
            if (e.getSource() == backbtn) goBack();
        }
    }

    public boolean connect(){
        try {
            if (connection == null) {
                connection = DBConnection.getConnection();
                statement = connection.createStatement();
            }
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // load the user_id from the database based on the username
     public boolean loadUserId() {
        if (!connect()) {
            JOptionPane.showMessageDialog(this, "تعذر الاتصال بقاعدة البيانات");
            return false;
        }
        try {
            ResultSet rs = statement.executeQuery("SELECT user_id FROM users WHERE username = '" + username + "'");
            if (rs.next()) {
                userId = rs.getInt("user_id");
                rs.close();
                return true;
            }
            rs.close();
            JOptionPane.showMessageDialog(this, "المستخدم غير موجود");
            return false;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "تعذر قراءة بيانات المستخدم");
            return false;
        }
    }
    // load books from database into the combo box
    public void loadBooks() {
        if (!connect()) {
            JOptionPane.showMessageDialog(this, "تعذر الاتصال بقاعدة البيانات");
            return; // exit the method if connection fails
        }
        try {
            ResultSet rs = statement.executeQuery("SELECT book_id, book_name FROM books WHERE user_id = " + userId); // get book_id & book_name for this user
            while (rs.next()) // loop until no more rows
            {
                count++;
                ids[count] = rs.getInt("book_id");
                chosebook.addItem(rs.getString("book_name"));
            }
            rs.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "تعذر قراءة الكتب");
        }
    }

    // get the selected book id (نفس ترتيب العنصر المختار بالقائمة)
    public int selectedId() {
        return ids[chosebook.getSelectedIndex()];
    }

    public void clearFields() {
        bookname.setText("");
        pagesno.setText("");
        Rpagesno.setText("");
        date.setText("");

        bookname.setEditable(true);
        pagesno.setEditable(true);
        date.setEditable(true);
        newbook.setEnabled(true);
        updatebook.setEnabled(false);

        chosebook.setSelectedIndex(0); // return to the first item in the combo box
    }

    public void fillFields(){
        if (chosebook.getSelectedIndex() <= 0) {
            clearFields();
            return;
        }
        try {
            ResultSet rs = statement.executeQuery("SELECT * FROM books WHERE book_id=" + selectedId());
            if (rs.next()) {
                bookname.setText(rs.getString("book_name"));
                pagesno.setText(rs.getInt("total_pages") + "");
                Rpagesno.setText(rs.getInt("read_pages") + "");
                date.setText(rs.getString("date_added"));
            }
            rs.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "تعذر قراءة بيانات الكتاب");
        }
        bookname.setEditable(false);
        pagesno.setEditable(false);
        date.setEditable(false);
        newbook.setEnabled(false);
        updatebook.setEnabled(true);
    }
//وصلت هون 
    public void addBook(){
        try {
            String name = bookname.getText();
            int total = Integer.parseInt(pagesno.getText());
            int read = Rpagesno.getText().equals("") ? 0 : Integer.parseInt(Rpagesno.getText());

            if (name.equals("") || total <= 0 || read < 0 || read > total) {
                JOptionPane.showMessageDialog(this, "تأكد من صحة البيانات (المقروء لا يزيد عن الاجمالي)");
                return;
            }

            if (!connect()) {
                JOptionPane.showMessageDialog(this, "تعذر الاتصال بقاعدة البيانات");
                return; // exit the method if connection fails
            }


            String dateValue = date.getText().equals("") ? "CURDATE()" : "'" + date.getText() + "'";

            String query = "INSERT INTO books (user_id, book_name, total_pages, read_pages, date_added) VALUES ("
                    + userId + ", '" + name + "', " + total + ", " + read + ", " + dateValue + ")";
            statement.executeUpdate(query);

            // get the last inserted book_id for this user and add it to the combo box
            ResultSet rs = statement.executeQuery("SELECT MAX(book_id) FROM books WHERE user_id = " + userId);
            if (rs.next()) {
                count++;
                ids[count] = rs.getInt(1);
                chosebook.addItem(name);
            }
            rs.close();

            JOptionPane.showMessageDialog(this, "تمت إضافة الكتاب بنجاح");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "تعذر إضافة الكتاب.. حاول مرة أخرى");
        }catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "عدد الصفحات يجب أن يكون رقم");
        } 
    }

    public void updateProgress(){
        try {
            int total = Integer.parseInt(pagesno.getText());
            int read = Integer.parseInt(Rpagesno.getText());
            if (read < 0 || read > total) {
                JOptionPane.showMessageDialog(this, "الصفحات المقروءة يجب ان تكون بين 0 و" + total);
                return;
            }
            statement.executeUpdate("UPDATE books SET read_pages = " + read + " WHERE book_id = " + selectedId());
            JOptionPane.showMessageDialog(this, "تم تحديث تقدم القراءة");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "حدث خطأ، حاول مرة أخرى");
        }catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "عدد الصفحات يجب أن يكون رقم");
        } 
    }

    public void goBack(){
        if (prevframe != null) {
            prevframe.setVisible(true);
            setVisible(false);
        }
    }

   // public static void main(String[] args) {
       //AddBookFrame screen = new AddBookFrame( "mayar", null ); 
//  screen.setVisible(true);
   // }
}
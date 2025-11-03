package com.student.app;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class AddAdminPage extends JFrame {

    private JTextField txtId, txtName, txtEmail, txtPhone, txtDOB, txtDepartment;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole, cmbStatus, cmbGender;
    private RoundedButton btnSave, btnClear;

    public AddAdminPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored){}

        setTitle("➕ Add Admin");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(650, 650);
        setLocationRelativeTo(null);

        // ===== Root Panel =====
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Color.WHITE);

        // ===== Card Panel =====
        RoundedPanel card = new RoundedPanel(20, new Color(245, 245, 245));
        card.setLayout(new BorderLayout(15,15));
        card.setPreferredSize(new Dimension(560,600));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // ===== Header =====
        JLabel title = new JLabel("➕ Add Admin", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0,120,215));
        title.setBorder(BorderFactory.createEmptyBorder(10,10,20,10));
        card.add(title, BorderLayout.NORTH);

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Labels
        JLabel lblId = makeLabel("Admin ID (optional):");
        JLabel lblName = makeLabel("Full Name:");
        JLabel lblEmail = makeLabel("Email:");
        JLabel lblPassword = makeLabel("Password:");
        JLabel lblRole = makeLabel("Role:");
        JLabel lblStatus = makeLabel("Status:");
        JLabel lblPhone = makeLabel("Phone:");
        JLabel lblGender = makeLabel("Gender:");
        JLabel lblDOB = makeLabel("Date of Birth (yyyy-mm-dd):");
        JLabel lblDept = makeLabel("Department:");

        // Fields (slightly taller)
        txtId = makeTextField();
        txtName = makeTextField();
        txtEmail = makeTextField();
        txtPassword = makePasswordField();
        txtPhone = makeTextField();
        txtDOB = makeTextField();
        txtDepartment = makeTextField();

        cmbRole = new JComboBox<>(new String[]{"Super Admin","Faculty","Clerk","Principal"});
        cmbStatus = new JComboBox<>(new String[]{"Active","Inactive","Suspended"});
        cmbGender = new JComboBox<>(new String[]{"Male","Female","Other"});

        styleCombo(cmbRole);
        styleCombo(cmbStatus);
        styleCombo(cmbGender);

        // Add components
        int y=0;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblId,gbc); gbc.gridx=1; formPanel.add(txtId,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblName,gbc); gbc.gridx=1; formPanel.add(txtName,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblEmail,gbc); gbc.gridx=1; formPanel.add(txtEmail,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblPassword,gbc); gbc.gridx=1; formPanel.add(txtPassword,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblRole,gbc); gbc.gridx=1; formPanel.add(cmbRole,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblStatus,gbc); gbc.gridx=1; formPanel.add(cmbStatus,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblPhone,gbc); gbc.gridx=1; formPanel.add(txtPhone,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblGender,gbc); gbc.gridx=1; formPanel.add(cmbGender,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblDOB,gbc); gbc.gridx=1; formPanel.add(txtDOB,gbc); y++;
        gbc.gridx=0; gbc.gridy=y; formPanel.add(lblDept,gbc); gbc.gridx=1; formPanel.add(txtDepartment,gbc);

        card.add(formPanel, BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,15));
        btnPanel.setOpaque(false);
        btnSave = new RoundedButton("Save", new Color(0, 150, 70));
        btnClear = new RoundedButton("Clear", new Color(220, 53, 69));
        btnPanel.add(btnSave); btnPanel.add(btnClear);
        card.add(btnPanel, BorderLayout.SOUTH);

        root.add(card);
        add(root);
        setVisible(true);

        // ===== Actions =====
        btnSave.addActionListener(e -> saveAdmin());
        btnClear.addActionListener(e -> clearFields());
    }

    // ===== UI Helpers =====
    private JLabel makeLabel(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI",Font.BOLD,14));
        l.setForeground(Color.DARK_GRAY);
        return l;
    }

    private JTextField makeTextField(){
        JTextField tf = new JTextField(20);
        tf.setPreferredSize(new Dimension(200, 35)); // ⬅️ Increased height
        tf.setBackground(Color.WHITE);
        tf.setForeground(Color.BLACK);
        tf.setCaretColor(Color.BLACK);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return tf;
    }

    private JPasswordField makePasswordField(){
        JPasswordField pf = new JPasswordField(20);
        pf.setPreferredSize(new Dimension(200, 35)); // ⬅️ Increased height
        pf.setBackground(Color.WHITE);
        pf.setForeground(Color.BLACK);
        pf.setCaretColor(Color.BLACK);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return pf;
    }

    private void styleCombo(JComboBox<String> cb){
        cb.setPreferredSize(new Dimension(200, 35)); // ⬅️ Taller combo box
        cb.setBackground(Color.WHITE);
        cb.setForeground(Color.BLACK);
        cb.setFont(new Font("Segoe UI",Font.PLAIN,13));
        cb.setFocusable(false);
        cb.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
    }

    // ===== Save Logic =====
    private void saveAdmin(){
        try{
            String idText = txtId.getText().trim();
            Integer id=null; if(!idText.isEmpty()) id=Integer.parseInt(idText);

            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();
            String role = (String)cmbRole.getSelectedItem();
            String status = (String)cmbStatus.getSelectedItem();
            String phone = txtPhone.getText().trim();
            String gender = (String)cmbGender.getSelectedItem();
            String dob = txtDOB.getText().trim();
            String dept = txtDepartment.getText().trim();

            if(name.isEmpty() || email.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this,"⚠️ Name, Email, Password required!");
                return;
            }

            if(password.length()<6){
                JOptionPane.showMessageDialog(this,"⚠️ Password min 6 characters!");
                return;
            }

            if(!email.matches("^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")){
                JOptionPane.showMessageDialog(this,"❌ Invalid email format!");
                return;
            }

            if(!phone.isEmpty() && !phone.matches("\\d{10,15}")){
                JOptionPane.showMessageDialog(this,"⚠️ Phone must be digits (10-15)!");
                return;
            }

            if(!dob.isEmpty()){
                try{ LocalDate.parse(dob, DateTimeFormatter.ofPattern("yyyy-MM-dd")); }
                catch(Exception ex){ JOptionPane.showMessageDialog(this,"❌ DOB invalid format! Use yyyy-MM-dd"); return;}
            }

            AdminDAO dao = new AdminDAO();
            if(id==null) dao.addAdmin(name,email,password,role,status,phone,gender,dob,dept);
            else dao.addAdmin(id,name,email,password,role,status,phone,gender,dob,dept);

            JOptionPane.showMessageDialog(this,"✅ Admin Added Successfully!");
            clearFields();

        }catch(NumberFormatException nfe){ JOptionPane.showMessageDialog(this,"❌ ID must be a number!");}
        catch(Exception ex){ JOptionPane.showMessageDialog(this,"❌ Error: "+ex.getMessage()); ex.printStackTrace();}
    }

    private void clearFields(){
        txtId.setText(""); txtName.setText(""); txtEmail.setText(""); txtPassword.setText("");
        txtPhone.setText(""); txtDOB.setText(""); txtDepartment.setText("");
        cmbRole.setSelectedIndex(0); cmbStatus.setSelectedIndex(0); cmbGender.setSelectedIndex(0);
    }

    // ===== RoundedButton =====
    class RoundedButton extends JButton{
        private final Color baseColor; private boolean hover;
        public RoundedButton(String text, Color color){
            super(text); baseColor=color;
            setForeground(Color.WHITE); setFont(new Font("Segoe UI",Font.BOLD,16));
            setFocusPainted(false); setBorder(BorderFactory.createEmptyBorder(8,16,8,16));
            setContentAreaFilled(false); setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){ hover=true; repaint(); }
                public void mouseExited(MouseEvent e){ hover=false; repaint(); }
            });
        }
        @Override
        protected void paintComponent(Graphics g){
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hover?baseColor.brighter():baseColor);
            g2.fillRoundRect(0,0,getWidth(),getHeight(),25,25);
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x=(getWidth()-fm.stringWidth(getText()))/2;
            int y=(getHeight()+fm.getAscent())/2-2;
            g2.drawString(getText(),x,y);
            g2.dispose();
        }
    }

    // ===== RoundedPanel =====
    class RoundedPanel extends JPanel{
        private final int cornerRadius; private final Color backgroundColor;
        public RoundedPanel(int radius, Color bg){ super(); cornerRadius=radius; backgroundColor=bg; setOpaque(false);}
        @Override
        protected void paintComponent(Graphics g){
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor);
            g2.fillRoundRect(0,0,getWidth(),getHeight(),cornerRadius,cornerRadius);
            g2.dispose(); super.paintComponent(g);
        }
    }

    public static void main(String[] args){ SwingUtilities.invokeLater(AddAdminPage::new); }
}

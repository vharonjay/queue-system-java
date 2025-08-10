package queue;

import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import java.lang.*;

public class Capacity10 extends javax.swing.JFrame {
    
    int xMouse;
    int yMouse;

    public Capacity10() {
        initComponents();
        inputX.setText(""); 
        note3.setVisible(false);
        note4.setVisible(false);
        v1.setText(""); 
        v2.setText(""); 
        v3.setText(""); 
        v4.setText(""); 
        v5.setText(""); 
        v6.setText("");
        v7.setText("");
        v8.setText("");
        v9.setText("");
        v10.setText("");
        note3.setVisible(false);
        setLocationRelativeTo(this);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        title = new javax.swing.JPanel();
        Exit = new javax.swing.JLabel();
        Mini = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        jSeparator11 = new javax.swing.JSeparator();
        back = new javax.swing.JLabel();
        page = new javax.swing.JPanel();
        Front = new javax.swing.JPanel();
        TF4 = new javax.swing.JLabel();
        Front1 = new javax.swing.JPanel();
        TF8 = new javax.swing.JLabel();
        Dequeue = new javax.swing.JPanel();
        TF2 = new javax.swing.JLabel();
        v1 = new javax.swing.JTextField();
        v2 = new javax.swing.JTextField();
        v3 = new javax.swing.JTextField();
        note3 = new javax.swing.JLabel();
        isempty = new javax.swing.JPanel();
        TF7 = new javax.swing.JLabel();
        isfull = new javax.swing.JPanel();
        TF5 = new javax.swing.JLabel();
        isfull1 = new javax.swing.JPanel();
        TF6 = new javax.swing.JLabel();
        note = new javax.swing.JLabel();
        remarks = new java.awt.TextArea();
        Enqueue = new javax.swing.JPanel();
        TF1 = new javax.swing.JLabel();
        note4 = new javax.swing.JLabel();
        Rear = new javax.swing.JPanel();
        TF9 = new javax.swing.JLabel();
        Front3 = new javax.swing.JPanel();
        TF10 = new javax.swing.JLabel();
        jSeparator12 = new javax.swing.JSeparator();
        inputX = new javax.swing.JTextField();
        note1 = new javax.swing.JLabel();
        v4 = new javax.swing.JTextField();
        jSeparator8 = new javax.swing.JSeparator();
        v5 = new javax.swing.JTextField();
        jSeparator15 = new javax.swing.JSeparator();
        v6 = new javax.swing.JTextField();
        v7 = new javax.swing.JTextField();
        jSeparator16 = new javax.swing.JSeparator();
        jSeparator17 = new javax.swing.JSeparator();
        jSeparator18 = new javax.swing.JSeparator();
        jSeparator19 = new javax.swing.JSeparator();
        jSeparator20 = new javax.swing.JSeparator();
        jSeparator21 = new javax.swing.JSeparator();
        jSeparator22 = new javax.swing.JSeparator();
        v8 = new javax.swing.JTextField();
        jSeparator23 = new javax.swing.JSeparator();
        v9 = new javax.swing.JTextField();
        jSeparator24 = new javax.swing.JSeparator();
        v10 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        title.setBackground(new java.awt.Color(51, 51, 51));
        title.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                titleMouseDragged(evt);
            }
        });
        title.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                titleMousePressed(evt);
            }
        });
        title.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Exit.setFont(new java.awt.Font("Jokerman", 1, 24)); // NOI18N
        Exit.setForeground(new java.awt.Color(255, 255, 255));
        Exit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Exit.setText("X");
        Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExitMouseClicked(evt);
            }
        });
        title.add(Exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 0, 50, 50));

        Mini.setBackground(new java.awt.Color(122, 72, 221));
        Mini.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_Minimize_Window_25px_2.png"))); // NOI18N
        Mini.setBorder(null);
        Mini.setBorderPainted(false);
        Mini.setContentAreaFilled(false);
        Mini.setFocusPainted(false);
        Mini.setFocusable(false);
        Mini.setRequestFocusEnabled(false);
        Mini.setVerifyInputWhenFocusTarget(false);
        Mini.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MiniMouseClicked(evt);
            }
        });
        title.add(Mini, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 0, 50, 50));

        jLabel5.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("QUEUE");
        title.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 10, 200, 60));

        jLabel1.setFont(new java.awt.Font("GT Walsheim Pro Condensed Thin", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Capacity:10");
        title.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 70, 90, 30));
        title.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 60, -1, -1));
        title.add(jSeparator10, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, -1, -1));

        jSeparator11.setForeground(new java.awt.Color(255, 255, 255));
        jSeparator11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        title.add(jSeparator11, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 10, 220, 60));

        back.setBackground(new java.awt.Color(22, 42, 44));
        back.setFont(new java.awt.Font("Anton", 0, 48)); // NOI18N
        back.setForeground(new java.awt.Color(244, 239, 230));
        back.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
        });
        title.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jPanel2.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, -1));

        page.setBackground(new java.awt.Color(255, 255, 204));
        page.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 2, true));
        page.setLayout(null);

        Front.setBackground(new java.awt.Color(255, 255, 255));
        Front.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        Front.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FrontMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                FrontMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                FrontMouseExited(evt);
            }
        });
        Front.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF4.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF4.setForeground(new java.awt.Color(51, 51, 51));
        TF4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF4.setText("Front");
        Front.add(TF4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 40));

        Front1.setBackground(new java.awt.Color(255, 255, 255));
        Front1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        Front1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Front1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Front1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Front1MouseExited(evt);
            }
        });
        Front1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF8.setFont(new java.awt.Font("Javanese Text", 1, 24)); // NOI18N
        TF8.setForeground(new java.awt.Color(51, 51, 51));
        TF8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF8.setText("Front");
        Front1.add(TF8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 40));

        Front.add(Front1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 200, 60));

        page.add(Front);
        Front.setBounds(40, 210, 200, 50);

        Dequeue.setBackground(new java.awt.Color(255, 255, 255));
        Dequeue.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        Dequeue.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DequeueMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DequeueMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DequeueMouseExited(evt);
            }
        });
        Dequeue.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF2.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF2.setForeground(new java.awt.Color(51, 51, 51));
        TF2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF2.setText("Dequeue");
        Dequeue.add(TF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 110, 40));

        page.add(Dequeue);
        Dequeue.setBounds(40, 150, 200, 50);

        v1.setEditable(false);
        v1.setBackground(new java.awt.Color(255, 255, 204));
        v1.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v1.setForeground(new java.awt.Color(51, 51, 51));
        v1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v1.setText("var1");
        v1.setBorder(null);
        v1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v1ActionPerformed(evt);
            }
        });
        page.add(v1);
        v1.setBounds(260, 190, 60, 30);

        v2.setEditable(false);
        v2.setBackground(new java.awt.Color(255, 255, 204));
        v2.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v2.setForeground(new java.awt.Color(51, 51, 51));
        v2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v2.setText("var2");
        v2.setBorder(null);
        v2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v2ActionPerformed(evt);
            }
        });
        page.add(v2);
        v2.setBounds(340, 190, 60, 30);

        v3.setEditable(false);
        v3.setBackground(new java.awt.Color(255, 255, 204));
        v3.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v3.setForeground(new java.awt.Color(51, 51, 51));
        v3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v3.setText("var3");
        v3.setBorder(null);
        v3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v3ActionPerformed(evt);
            }
        });
        page.add(v3);
        v3.setBounds(420, 190, 60, 30);

        note3.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        note3.setForeground(new java.awt.Color(51, 51, 51));
        note3.setText("Queue Overflows");
        page.add(note3);
        note3.setBounds(840, 360, 150, 30);

        isempty.setBackground(new java.awt.Color(255, 255, 255));
        isempty.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        isempty.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isemptyMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                isemptyMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                isemptyMouseExited(evt);
            }
        });
        isempty.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF7.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF7.setForeground(new java.awt.Color(51, 51, 51));
        TF7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF7.setText("isEmpty?");
        isempty.add(TF7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 120, 40));

        page.add(isempty);
        isempty.setBounds(40, 390, 200, 50);

        isfull.setBackground(new java.awt.Color(255, 255, 255));
        isfull.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        isfull.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isfullMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                isfullMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                isfullMouseExited(evt);
            }
        });
        isfull.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF5.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF5.setForeground(new java.awt.Color(51, 51, 51));
        TF5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF5.setText("isFull?");
        isfull.add(TF5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 120, 40));

        isfull1.setBackground(new java.awt.Color(255, 255, 255));
        isfull1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(122, 71, 221)));
        isfull1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isfull1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                isfull1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                isfull1MouseExited(evt);
            }
        });
        isfull1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF6.setFont(new java.awt.Font("Kristen ITC", 1, 20)); // NOI18N
        TF6.setForeground(new java.awt.Color(204, 204, 204));
        TF6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF6.setText("isFull?");
        isfull1.add(TF6, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 10, 120, 40));

        isfull.add(isfull1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 320, 360, 60));

        page.add(isfull);
        isfull.setBounds(40, 330, 200, 50);

        note.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        note.setForeground(new java.awt.Color(51, 51, 51));
        note.setText("Queue Status");
        page.add(note);
        note.setBounds(830, 300, 180, 40);

        remarks.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        remarks.setFont(new java.awt.Font("Javanese Text", 0, 14)); // NOI18N
        remarks.setForeground(new java.awt.Color(0, 0, 0));
        page.add(remarks);
        remarks.setBounds(330, 320, 410, 150);

        Enqueue.setBackground(new java.awt.Color(255, 255, 255));
        Enqueue.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 102, 102)));
        Enqueue.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EnqueueMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                EnqueueMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                EnqueueMouseExited(evt);
            }
        });
        Enqueue.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF1.setBackground(new java.awt.Color(255, 255, 255));
        TF1.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF1.setText("Enqueue");
        Enqueue.add(TF1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 110, 40));

        page.add(Enqueue);
        Enqueue.setBounds(40, 90, 150, 40);

        note4.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        note4.setForeground(new java.awt.Color(51, 51, 51));
        note4.setText("Queue Underflows");
        page.add(note4);
        note4.setBounds(840, 360, 150, 30);

        Rear.setBackground(new java.awt.Color(255, 255, 255));
        Rear.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        Rear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RearMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                RearMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                RearMouseExited(evt);
            }
        });
        Rear.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF9.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        TF9.setForeground(new java.awt.Color(51, 51, 51));
        TF9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF9.setText("Rear");
        Rear.add(TF9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 40));

        Front3.setBackground(new java.awt.Color(255, 255, 255));
        Front3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        Front3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Front3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Front3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Front3MouseExited(evt);
            }
        });
        Front3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TF10.setFont(new java.awt.Font("Javanese Text", 1, 24)); // NOI18N
        TF10.setForeground(new java.awt.Color(51, 51, 51));
        TF10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TF10.setText("Front");
        Front3.add(TF10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 40));

        Rear.add(Front3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 200, 60));

        page.add(Rear);
        Rear.setBounds(40, 270, 200, 50);

        jSeparator12.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator12.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator12.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator12.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator12.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator12);
        jSeparator12.setBounds(820, 350, 180, 50);

        inputX.setFont(new java.awt.Font("Javanese Text", 1, 24)); // NOI18N
        inputX.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        inputX.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 102), 1, true));
        inputX.setSelectionColor(new java.awt.Color(0, 102, 102));
        inputX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputXActionPerformed(evt);
            }
        });
        page.add(inputX);
        inputX.setBounds(210, 100, 110, 30);
        inputX.getAccessibleContext().setAccessibleName("Value"); // NOI18N

        note1.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        note1.setForeground(new java.awt.Color(51, 51, 51));
        note1.setText("Remarks :");
        page.add(note1);
        note1.setBounds(330, 270, 110, 50);

        v4.setEditable(false);
        v4.setBackground(new java.awt.Color(255, 255, 204));
        v4.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v4.setForeground(new java.awt.Color(51, 51, 51));
        v4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v4.setText("var4");
        v4.setBorder(null);
        v4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v4ActionPerformed(evt);
            }
        });
        page.add(v4);
        v4.setBounds(500, 190, 60, 30);

        jSeparator8.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator8.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        page.add(jSeparator8);
        jSeparator8.setBounds(280, 260, 740, 3);

        v5.setEditable(false);
        v5.setBackground(new java.awt.Color(255, 255, 204));
        v5.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v5.setForeground(new java.awt.Color(51, 51, 51));
        v5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v5.setText("var5");
        v5.setBorder(null);
        v5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v5ActionPerformed(evt);
            }
        });
        page.add(v5);
        v5.setBounds(580, 190, 60, 30);

        jSeparator15.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator15.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator15.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator15.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator15);
        jSeparator15.setBounds(570, 160, 80, 80);

        v6.setEditable(false);
        v6.setBackground(new java.awt.Color(255, 255, 204));
        v6.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v6.setForeground(new java.awt.Color(51, 51, 51));
        v6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v6.setText("var6");
        v6.setBorder(null);
        v6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v6ActionPerformed(evt);
            }
        });
        page.add(v6);
        v6.setBounds(660, 190, 60, 30);

        v7.setEditable(false);
        v7.setBackground(new java.awt.Color(255, 255, 204));
        v7.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v7.setForeground(new java.awt.Color(51, 51, 51));
        v7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v7.setText("var7");
        v7.setBorder(null);
        v7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v7ActionPerformed(evt);
            }
        });
        page.add(v7);
        v7.setBounds(740, 190, 60, 30);

        jSeparator16.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator16.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator16.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator16.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator16.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator16);
        jSeparator16.setBounds(250, 160, 80, 80);

        jSeparator17.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator17.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator17.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator17.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator17.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator17);
        jSeparator17.setBounds(330, 160, 80, 80);

        jSeparator18.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator18.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator18.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator18.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator18.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator18);
        jSeparator18.setBounds(410, 160, 80, 80);

        jSeparator19.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator19.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator19.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator19.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator19.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator19);
        jSeparator19.setBounds(970, 160, 80, 80);

        jSeparator20.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator20.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator20.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator20.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator20.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator20);
        jSeparator20.setBounds(490, 160, 80, 80);

        jSeparator21.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator21.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator21.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator21.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator21.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator21);
        jSeparator21.setBounds(650, 160, 80, 80);

        jSeparator22.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator22.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator22.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator22.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator22.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator22);
        jSeparator22.setBounds(730, 160, 80, 80);

        v8.setEditable(false);
        v8.setBackground(new java.awt.Color(255, 255, 204));
        v8.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v8.setForeground(new java.awt.Color(51, 51, 51));
        v8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v8.setText("var8");
        v8.setBorder(null);
        v8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v8ActionPerformed(evt);
            }
        });
        page.add(v8);
        v8.setBounds(820, 190, 60, 30);

        jSeparator23.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator23.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator23.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator23.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator23.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator23);
        jSeparator23.setBounds(810, 160, 80, 80);

        v9.setEditable(false);
        v9.setBackground(new java.awt.Color(255, 255, 204));
        v9.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v9.setForeground(new java.awt.Color(51, 51, 51));
        v9.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v9.setText("var9");
        v9.setBorder(null);
        v9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v9ActionPerformed(evt);
            }
        });
        page.add(v9);
        v9.setBounds(900, 190, 60, 30);

        jSeparator24.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator24.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator24.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jSeparator24.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator24.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        page.add(jSeparator24);
        jSeparator24.setBounds(890, 160, 80, 80);

        v10.setEditable(false);
        v10.setBackground(new java.awt.Color(255, 255, 204));
        v10.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        v10.setForeground(new java.awt.Color(51, 51, 51));
        v10.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        v10.setText("var10");
        v10.setBorder(null);
        v10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v10ActionPerformed(evt);
            }
        });
        page.add(v10);
        v10.setBounds(980, 190, 60, 30);

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\Renz Joshua Romano\\Documents\\NetBeansProjects\\FINAL_GUI_PROJECT\\src\\gui.png")); // NOI18N
        jLabel2.setText("jLabel2");
        page.add(jLabel2);
        jLabel2.setBounds(750, 10, 300, 230);

        jPanel2.add(page, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 1060, 510));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 610));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void doexit(){
        int confirm = JOptionPane.showConfirmDialog(null, 
                "Do you want to exit?", "    Exit GUI",
                JOptionPane.YES_NO_OPTION);    
        
        if (confirm == JOptionPane.YES_OPTION){
        System.exit(0);
        }
    }
    private void ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseClicked
        doexit();
    }//GEN-LAST:event_ExitMouseClicked

    private void MiniMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MiniMouseClicked
        this.setState(this.ICONIFIED);
    }//GEN-LAST:event_MiniMouseClicked

    private void titleMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_titleMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();

        this.setLocation(x - xMouse,y - yMouse);
    }//GEN-LAST:event_titleMouseDragged

    private void titleMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_titleMousePressed
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_titleMousePressed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        
    }//GEN-LAST:event_formWindowActivated

    private void EnqueueMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EnqueueMouseClicked
        String data = inputX.getText();
        String a = v10.getText(); 
        String b = v9.getText(); 
        String c = v8.getText(); 
        String d = v7.getText(); 
        String e = v6.getText(); 
        String f = v5.getText(); 
        String g = v4.getText(); 
        String h = v3.getText(); 
        String i = v2.getText(); 
        String j = v1.getText(); 
        
         if (data.equals("")){
       JOptionPane.showMessageDialog(null,"Input Valid Value");    
       
        }else {
             if (a.equals("")) {
        Thread th=new Thread(){
            @Override
            public void run (){
                try{
                    for(int a=0;a<=10;a++){
                        if (a==10){runE(); remarks.append(inputX.getText() + " is inserted\n");}
                        if (a==9){runD(); }
                        if (a==8){runC(); }
                        if (a==7){runB(); }
                        if (a==6){runA(); }
                        if (a==5){run5(); }
                        if (a==4){run4(); }
                        if (a==3){run3(); }
                        if (a==2){run2(); }
                        if (a==1){run1(); }
                        
                    }
                }catch (Exception ex){
                    System.out.println(ex);
                }
            }
        };th.start();
    }
         }
         if (!a.equals("")) {
            remarks.append("Queue Overflows\n");
            note3.setVisible(true);
         }
        
         
    }//GEN-LAST:event_EnqueueMouseClicked
    
    
    private void run1(){
        
        String Data = v10.getText();
        String input = inputX.getText();

       if (Data.equals("")){
           v10.setText(input);
       
        }
       
       
    }
    
    
    
    private void run2(){
        String data = v9.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v10.setText("");
       v9.setText(input);
       }   
    }private void run3(){
        String data = v8.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v9.setText("");
       v8.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }private void run4(){
        String data = v7.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v8.setText("");
       v7.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void run5(){
        String data = v6.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v7.setText("");
       v6.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void runA(){
        String data = v5.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v6.setText("");
       v5.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void runB(){
        String data = v4.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v5.setText("");
       v4.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void runC(){
        String data = v3.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v4.setText("");
       v3.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void runD(){
        String data = v2.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v3.setText("");
       v2.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    private void runE(){
        String data = v1.getText();
        String input = inputX.getText(); 
        
       if (data.equals("")){
       v2.setText("");
       v1.setText(input);
       
       note3.setVisible(false);
       note4.setVisible(false);
       } 
    }
    
    
    public void check7() {
        Thread th = new Thread() {

            @Override
            public void run() {
                try {
                    for (int a = 0; a <= 10; a++) {
                        if (a == 1) {
                            run7();
                        }
                        if (a == 2) {
                            run8();
                        }
                        if (a == 3) {
                            run9();
                        }
                        if (a == 4) {
                            run10();
                        }
                        if (a == 5) {
                            run11();
                        }
                        if (a == 6) {
                            run12();
                        }
                        if (a == 7) {
                            run13();
                        }
                        if (a == 8) {
                            run14();
                        }
                        if (a == 9) {
                            run15();
                        }
                        
                    }
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }
        };
        th.start();

    }

    private void run7() {

        String var2 = v2.getText();
        String var1 = v1.getText();
        if (var1.equals("") && !(v2.equals(""))) {
            v1.setText(var2);
            v2.setText("");
        }
    }

    private void run8() {
        String var2 = v2.getText();
        String var3 = v3.getText();
        if (var2.equals("") && !(var3.equals(""))) {
            v2.setText(var3);
            v3.setText("");
        }
    }

    private void run9() {
        String var3 = v3.getText();
        String var4 = v4.getText();
        if (var3.equals("") && !(var4.equals(""))) {
            v3.setText(var4);
            v4.setText("");
        }
    }
    private void run10() {
        String var4 = v4.getText();
        String var5 = v5.getText();
        if (var4.equals("") && !(var5.equals(""))) {
            v4.setText(var5);
            v5.setText("");
        }
    }
    private void run11() {
        String var5 = v5.getText();
        String var6 = v6.getText();
        if (var5.equals("") && !(var6.equals(""))) {
            v5.setText(var6);
            v6.setText("");
        }
    }
    private void run12() {
        String var6 = v6.getText();
        String var7 = v7.getText();
        if (var6.equals("") && !(var7.equals(""))) {
            v6.setText(var7);
            v7.setText("");
        }
    }
    private void run13() {
        String var7 = v7.getText();
        String var8 = v8.getText();
        if (var7.equals("") && !(var8.equals(""))) {
            v7.setText(var8);
            v8.setText("");
        }
    }
    private void run14() {
        String var8 = v8.getText();
        String var9 = v9.getText();
        if (var8.equals("") && !(var9.equals(""))) {
            v8.setText(var9);
            v9.setText("");
        }
    }
    private void run15() {
        String var9= v9.getText();
        String var10 = v10.getText();
        if (var9.equals("") && !(var10.equals(""))) {
            v9.setText(var10);
            v10.setText("");
        }
    }
    private void run6() {
        Thread th = new Thread() {
            @Override
            public void run() {
                try {
                    for (int a = 0; a <= 7; a++) {
                        if (a == 1) {
                            run6a();
                            check7();
                        }
                    }
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }
        };
        th.start();

    }
    private void run6a() {

        v1.setText("");
    }
    private void isempty() {
        String a = v1.getText();
        if (!a.equals("")) {
            remarks.append("Queue is not empty\n");
        } else {
            remarks.append("Queue is empty\n");
        }
    }
    

    
    public void x1() {
        setColor(Enqueue);
        setColorTF(TF1);
        setBorder2(Enqueue);
    }public void y1() {
        resetColor(Enqueue);
        resetColorTF(TF1);
        
    }public void x2() {
        setBorder2(Dequeue);
        setColor(Dequeue);
        setColorTF(TF2);
    }public void y2() {
        resetColorTF(TF2);
        resetColor(Dequeue);
        
    }public void x3() {
        setColor(Front);
        setBorder2(Front);
        setColorTF(TF4);
    }public void y3() {
        resetColorTF(TF4);
        resetColor(Front);
        
    }public void x4() {
        setColor(isfull);
        setBorder2(isfull);
        setColorTF(TF5);
    }public void y4() {
        resetColorTF(TF5);
        resetColor(isfull);
        
    }public void y5() {
        resetColorTF(TF7);
        resetColor(isempty);
    }public void x5() {
        setColor(isempty);
        setBorder2(isempty);
        setColorTF(TF7);
        
    }public void x6() {
        setColor(Rear);
        setBorder2(Rear);
        setColorTF(TF9);
    }public void y6() {
        resetColorTF(TF9);
        resetColor(Rear);}
    private void EnqueueMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EnqueueMouseEntered
        x1();
    }//GEN-LAST:event_EnqueueMouseEntered
    
    private void EnqueueMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EnqueueMouseExited
        y1();
    }//GEN-LAST:event_EnqueueMouseExited

    private void DequeueMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DequeueMouseEntered
        x2();
    }//GEN-LAST:event_DequeueMouseEntered

    private void DequeueMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DequeueMouseExited
        y2();
    }//GEN-LAST:event_DequeueMouseExited

    private void DequeueMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DequeueMouseClicked
    if (v1.getText().equals("")) {
            remarks.append("Queue underflows\n");
            note4.setVisible(true);
        } else {
            String var1 = v1.getText();
            remarks.append(var1 + " is deleted\n");
            run6();
        }
        String a = v1.getText();
        String b = v2.getText();
        String c = v3.getText();
        String d = v4.getText();
        String e = v5.getText();
        String f = v6.getText();
        String g = v7.getText();
        String h = v8.getText();
        String i = v9.getText();
        String j = v10.getText();
        
        
        if(!a.equals("") && !(b.equals(""))){
            note3.setVisible(false);
            note4.setVisible(false);
        } else if(a.equals("") && !(b.equals(""))){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (b.equals("") && !c.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (c.equals("") && !d.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (d.equals("") && !e.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (e.equals("") && !f.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (f.equals("") && !g.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (g.equals("") && !h.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (h.equals("") && !i.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }else if (j.equals("") && !j.equals("")){
            note3.setVisible(false);
            note4.setVisible(false);
        }
    }//GEN-LAST:event_DequeueMouseClicked

    private void FrontMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FrontMouseClicked
        String a = v1.getText();
        String b = v2.getText();
        String c = v3.getText();
        String d = v4.getText();
        String e = v5.getText();
        String f = v6.getText();
        String g = v7.getText();
        String h = v8.getText();
        String i = v9.getText();
        String j = v10.getText();
        if (!a.equals("")){
            remarks.append("Front is "+ a+ "\n");
        }else if (!b.equals("")){
            remarks.append("Front is "+ b+"\n");
        }else if (!c.equals("")){
            remarks.append("Front is "+ c+ "\n");
        }else if (!d.equals("")){
            remarks.append("Front is "+ d+ "\n");
        }else if (!e.equals("")){
            remarks.append("Front is "+ e+ "\n");
        }else if (!f.equals("")){
            remarks.append("Front is "+ f+ "\n");
        }else if (!g.equals("")){
            remarks.append("Front is "+ g+ "\n");  
        }else if (!h.equals("")){
            remarks.append("Front is "+ h+ "\n");  
        }else if (!i.equals("")){
            remarks.append("Front is "+ i+ "\n");  
        }else if (!j.equals("")){
            remarks.append("Front is "+ j+ "\n");  
        }else{
            remarks.append("Queue is empty\n");
        }
    }//GEN-LAST:event_FrontMouseClicked

    private void FrontMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FrontMouseEntered
        x3();
    }//GEN-LAST:event_FrontMouseEntered

    private void FrontMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FrontMouseExited
        y3();
    }//GEN-LAST:event_FrontMouseExited

    private void isfullMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfullMouseClicked
        String j = v10.getText();
        
        if (j.equals("")){
            remarks.append("Queue is not full\n");
        }else{
            remarks.append("Queue is  full\n");
        }
    }//GEN-LAST:event_isfullMouseClicked

    private void isfullMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfullMouseEntered
        x4();
    }//GEN-LAST:event_isfullMouseEntered

    private void isfullMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfullMouseExited
        y4();
    }//GEN-LAST:event_isfullMouseExited

    private void isfull1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfull1MouseClicked
       
    }//GEN-LAST:event_isfull1MouseClicked

    private void isfull1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfull1MouseEntered
        
    }//GEN-LAST:event_isfull1MouseEntered

    private void isfull1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isfull1MouseExited
       
    }//GEN-LAST:event_isfull1MouseExited

    private void isemptyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isemptyMouseClicked
        String j = v10.getText();
        String i = v9.getText();
        String h = v8.getText();
        String g = v7.getText();
        String f = v6.getText();
        String e = v5.getText();
        String d = v4.getText();
        String c = v3.getText();
        String b = v2.getText();
        String a = v1.getText();
        
        if (a.equals("")){
            remarks.append("Queue is empty\n");
        }
        else if (b.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (c.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (d.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (e.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (f.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (g.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (h.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
        else if (i.equals(" ")) {
            remarks.append("Queue is not empty\n");
        }
     
        else{
            remarks.append("Queue is not empty\n");
        }
    }//GEN-LAST:event_isemptyMouseClicked

    private void isemptyMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isemptyMouseEntered
        x5();
    }//GEN-LAST:event_isemptyMouseEntered

    private void isemptyMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isemptyMouseExited
        y5();
    }//GEN-LAST:event_isemptyMouseExited

    private void v1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v1ActionPerformed
    }//GEN-LAST:event_v1ActionPerformed

    private void Front1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front1MouseClicked
    }//GEN-LAST:event_Front1MouseClicked

    private void Front1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front1MouseEntered
    }//GEN-LAST:event_Front1MouseEntered

    private void Front1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front1MouseExited
    }//GEN-LAST:event_Front1MouseExited

    private void Front3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front3MouseClicked
    }//GEN-LAST:event_Front3MouseClicked

    private void Front3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front3MouseEntered
    }//GEN-LAST:event_Front3MouseEntered

    private void Front3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Front3MouseExited
    }//GEN-LAST:event_Front3MouseExited

    private void RearMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RearMouseClicked
         String a = v1.getText();
         String b = v2.getText();
         String c = v3.getText();
         String d = v4.getText();
         String e = v5.getText();
         String f = v6.getText();
         String g = v7.getText();
         String h = v8.getText();
         String i = v9.getText();
         String j = v10.getText();
        if (!j.equals("")){
            remarks.append("Rear is "+ j+ "\n");
        }else if (!i.equals("")){
            remarks.append("Rear is "+ i+ "\n");
        }else if (!h.equals("")){
            remarks.append("Rear is "+ h+ "\n");
        }else if (!g.equals("")){
            remarks.append("Rear is "+ g+ "\n");
        }else if (!f.equals("")){
            remarks.append("Rear is "+ f+ "\n");
        }else if (!e.equals("")){
            remarks.append("Rear is "+ e+ "\n");
        }else if (!d.equals("")){
            remarks.append("Rear is "+ d+ "\n");
        }else if (!c.equals("")){
            remarks.append("Rear is "+ c+"\n");
        }else if (!b.equals("")){
            remarks.append("Rear is "+ b+ "\n");
        }else if (!a.equals("")){
            remarks.append("Rear is "+ a+ "\n");
        }else{
            remarks.append("Queue is empty\n");
        }                                  
    }//GEN-LAST:event_RearMouseClicked

    private void RearMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RearMouseEntered
        x6();
    }//GEN-LAST:event_RearMouseEntered

    private void RearMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RearMouseExited
        y6();
    }//GEN-LAST:event_RearMouseExited

    private void inputXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputXActionPerformed
    }//GEN-LAST:event_inputXActionPerformed

    private void v3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v3ActionPerformed
    }//GEN-LAST:event_v3ActionPerformed

    private void v4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v4ActionPerformed
    }//GEN-LAST:event_v4ActionPerformed

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
    }//GEN-LAST:event_backMouseClicked

    private void v5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v5ActionPerformed

    private void v2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v2ActionPerformed

    private void v6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v6ActionPerformed

    private void v7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v7ActionPerformed

    private void v8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v8ActionPerformed

    private void v9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v9ActionPerformed

    private void v10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v10ActionPerformed
public void resetColor(JPanel panel)
        
    {panel.setBackground(new java.awt.Color(255, 255, 255));}

public void setColor(JPanel panel)
        
    {panel.setBackground(new java.awt.Color(102,102,102));}



public void setBorder2(JPanel panel)
        
    {panel.setBorder(new LineBorder(new java.awt.Color(102,102,102)));}    
    
public void resetBorder(JPanel panel)
        
    {panel.setBorder(BorderFactory.createLineBorder(new java.awt.Color(51,51,51)));}



public void setColorTF(JLabel label)
        
    {label.setForeground(new java.awt.Color(255,255,225));}

public void resetColorTF(JLabel label)
        
    {label.setForeground(new java.awt.Color(51,51,51));}



public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Capacity10().setVisible(true);
            }
        });
    }
    private javax.swing.JLabel T11;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Dequeue;
    private javax.swing.JPanel Enqueue;
    private javax.swing.JLabel Exit;
    private javax.swing.JPanel Front;
    private javax.swing.JPanel Front1;
    private javax.swing.JPanel Front3;
    private javax.swing.JButton Mini;
    private javax.swing.JPanel Rear;
    private javax.swing.JLabel TF1;
    private javax.swing.JLabel TF10;
    private javax.swing.JLabel TF2;
    private javax.swing.JLabel TF4;
    private javax.swing.JLabel TF5;
    private javax.swing.JLabel TF6;
    private javax.swing.JLabel TF7;
    private javax.swing.JLabel TF8;
    private javax.swing.JLabel TF9;
    private javax.swing.JLabel back;
    private javax.swing.JTextField inputX;
    private javax.swing.JPanel isempty;
    private javax.swing.JPanel isfull;
    private javax.swing.JPanel isfull1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator16;
    private javax.swing.JSeparator jSeparator17;
    private javax.swing.JSeparator jSeparator18;
    private javax.swing.JSeparator jSeparator19;
    private javax.swing.JSeparator jSeparator20;
    private javax.swing.JSeparator jSeparator21;
    private javax.swing.JSeparator jSeparator22;
    private javax.swing.JSeparator jSeparator23;
    private javax.swing.JSeparator jSeparator24;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JLabel note;
    private javax.swing.JLabel note1;
    private javax.swing.JLabel note3;
    private javax.swing.JLabel note4;
    private javax.swing.JPanel page;
    private java.awt.TextArea remarks;
    private javax.swing.JPanel title;
    private javax.swing.JTextField v1;
    private javax.swing.JTextField v10;
    private javax.swing.JTextField v2;
    private javax.swing.JTextField v3;
    private javax.swing.JTextField v4;
    private javax.swing.JTextField v5;
    private javax.swing.JTextField v6;
    private javax.swing.JTextField v7;
    private javax.swing.JTextField v8;
    private javax.swing.JTextField v9;
    // End of variables declaration//GEN-END:variables
}
package queue;

import javax.swing.JOptionPane;

public class Frontpage extends javax.swing.JFrame {
    
        int xMouse;
        int yMouse;

    public Frontpage() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        title = new javax.swing.JPanel();
        Exit = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        Mini1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        open = new javax.swing.JButton();
        capacity = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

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
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 610));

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
        title.setLayout(null);

        Exit.setFont(new java.awt.Font("Jokerman", 1, 24)); // NOI18N
        Exit.setForeground(new java.awt.Color(255, 255, 255));
        Exit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Exit.setText("X");
        Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExitMouseClicked(evt);
            }
        });
        title.add(Exit);
        Exit.setBounds(1170, 0, 50, 50);

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Imprint MT Shadow", 1, 80)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("QUEUE");
        title.add(jLabel7);
        jLabel7.setBounds(30, 240, 380, 80);

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 1, 80)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(242, 242, 242));
        jLabel1.setText("Data Structure");
        title.add(jLabel1);
        jLabel1.setBounds(560, 90, 550, 80);

        jLabel2.setFont(new java.awt.Font("Imprint MT Shadow", 1, 80)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(242, 242, 242));
        jLabel2.setText("and");
        title.add(jLabel2);
        jLabel2.setBounds(780, 170, 140, 60);

        jLabel3.setFont(new java.awt.Font("Imprint MT Shadow", 1, 80)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(242, 242, 242));
        jLabel3.setText("Algorithms");
        title.add(jLabel3);
        jLabel3.setBounds(630, 230, 440, 100);

        jLabel10.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Varhon Jay Romano");
        title.add(jLabel10);
        jLabel10.setBounds(730, 360, 224, 27);

        jLabel11.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Dorine Bunagan");
        title.add(jLabel11);
        jLabel11.setBounds(750, 390, 183, 30);
        title.add(jSeparator1);
        jSeparator1.setBounds(400, 233, 0, 30);

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(242, 242, 242), 3));
        title.add(jSeparator4);
        jSeparator4.setBounds(580, 330, 500, 3);

        Mini1.setBackground(new java.awt.Color(122, 72, 221));
        Mini1.setBorder(null);
        Mini1.setBorderPainted(false);
        Mini1.setContentAreaFilled(false);
        Mini1.setFocusPainted(false);
        Mini1.setFocusable(false);
        Mini1.setRequestFocusEnabled(false);
        Mini1.setVerifyInputWhenFocusTarget(false);
        Mini1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Mini1MouseClicked(evt);
            }
        });
        Mini1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mini1ActionPerformed(evt);
            }
        });
        title.add(Mini1);
        Mini1.setBounds(920, 0, 50, 50);

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        open.setBackground(new java.awt.Color(238, 235, 235));
        open.setFont(new java.awt.Font("Algerian", 1, 14)); // NOI18N
        open.setForeground(new java.awt.Color(51, 51, 51));
        open.setLabel("START");
        open.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                openActionPerformed(evt);
            }
        });
        jPanel1.add(open, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, 180, 40));

        capacity.setEditable(true);
        capacity.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        capacity.setForeground(new java.awt.Color(102, 102, 102));
        capacity.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "3", "4", "5", "6", "7", "8", "9", "10" }));
        capacity.setToolTipText("");
        capacity.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                capacityMouseClicked(evt);
            }
        });
        capacity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                capacityActionPerformed(evt);
            }
        });
        jPanel1.add(capacity, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 380, 130, 30));

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Algerian", 1, 18)); // NOI18N
        jLabel4.setText("Select Capacity");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 330, 170, 50));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(232, 223, 223), 5));
        jSeparator2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jSeparator2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jPanel1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 235, 390, 90));
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 70, -1, 270));

        jLabel8.setIcon(new javax.swing.ImageIcon("C:\\Users\\Renz Joshua Romano\\Documents\\NetBeansProjects\\FINAL_GUI_PROJECT\\src\\gui.png")); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 370, 270));

        title.add(jPanel1);
        jPanel1.setBounds(0, 0, 460, 590);
        title.add(jLabel5);
        jLabel5.setBounds(1130, 0, 30, 50);

        getContentPane().add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 1240, 590));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        
    }//GEN-LAST:event_formWindowActivated

    private void ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseClicked
       doexit();
    }//GEN-LAST:event_ExitMouseClicked
        public void doexit()
    {
        int confirm = JOptionPane.showConfirmDialog(null, 
                "Do you want to exit?", "Exit",
                JOptionPane.YES_NO_OPTION);    
        if (confirm == JOptionPane.YES_OPTION){
        System.exit(0);
       }
    }
    private void Mini1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Mini1MouseClicked
        this.setState(this.ICONIFIED);
    }//GEN-LAST:event_Mini1MouseClicked

    private void Mini1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mini1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Mini1ActionPerformed

    private void openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openActionPerformed
         String cap = (String) capacity.getSelectedItem();
         
        Capacity3 jf1 =new Capacity3();
        Capacity4 jf2 =new Capacity4();
        Capacity5 jf3 =new Capacity5();
        Capacity6 jf4 =new Capacity6();
        Capacity7 jf5 =new Capacity7();
        Capacity8 jf6 =new Capacity8();
        Capacity9 jf7 =new Capacity9();
        Capacity10 jf8 =new Capacity10();
        
        

        if (cap == "3"){
            jf1.setVisible(true);
            this.dispose();}
        if (cap == "4"){
            jf2.setVisible(true);
            this.dispose();}
        if (cap == "5"){
            jf3.setVisible(true);
            this.dispose();}
        if (cap == "6"){
            jf4.setVisible(true);
            this.dispose();}
        if (cap == "7"){
            jf5.setVisible(true);
            this.dispose();}
        if (cap == "8"){
            jf6.setVisible(true);
            this.dispose();}
        if (cap == "9"){
            jf7.setVisible(true);
            this.dispose();}
        if (cap == "10"){
            jf8.setVisible(true);
            this.dispose();}
    }//GEN-LAST:event_openActionPerformed

    private void capacityMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_capacityMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_capacityMouseClicked

    private void capacityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_capacityActionPerformed

    }//GEN-LAST:event_capacityActionPerformed

    private void titleMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_titleMouseDragged
      int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();

        this.setLocation(x - xMouse,y - yMouse);
    }//GEN-LAST:event_titleMouseDragged

    private void titleMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_titleMousePressed
       xMouse = evt.getX();
       yMouse = evt.getY();
    }//GEN-LAST:event_titleMousePressed
   
      public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Frontpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frontpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frontpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frontpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Frontpage().setVisible(true);
            }
        });
    }
    private javax.swing.JLabel T11;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Exit;
    private javax.swing.JButton Mini1;
    private javax.swing.JComboBox<String> capacity;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JButton open;
    private javax.swing.JPanel title;
    // End of variables declaration//GEN-END:variables
}
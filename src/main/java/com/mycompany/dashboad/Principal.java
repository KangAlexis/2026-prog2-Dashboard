/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.dashboad;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.CardLayout;

/**
 *
 * @author alexisdanielkang
 */
public class Principal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Principal.class.getName());

    private CardLayout card;
    
    
    public Principal() {
        initComponents();
        setLocationRelativeTo(this); //Centralizar janela
        setResizable(false);// Impedir maximizar a janela
        
        card = new CardLayout();
        
        panDireita.setLayout(card);
        
        panDireita.add(new ItemMoeda(), "Moeda");
        panDireita.add(new ItemTemperatura(), "Temperatura");
        
        card.show(panDireita, "Moeda");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSplitPane1 = new javax.swing.JSplitPane();
        panDireita = new javax.swing.JPanel();
        panEsquerda = new javax.swing.JPanel();
        btnMoeda = new javax.swing.JButton();
        btnTemperatura = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemSair = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panDireita.setBackground(new java.awt.Color(255, 255, 255));
        panDireita.setLayout(new java.awt.CardLayout());
        jSplitPane1.setRightComponent(panDireita);

        panEsquerda.setBackground(new java.awt.Color(153, 153, 153));

        btnMoeda.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        btnMoeda.setIcon(new javax.swing.ImageIcon("/Users/alexisdanielkang/NetBeansProjects/Dashboad/src/main/resources/dinheiro.png")); // NOI18N
        btnMoeda.setText("Moeda");
        btnMoeda.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMoeda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMoedaActionPerformed(evt);
            }
        });

        btnTemperatura.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        btnTemperatura.setIcon(new javax.swing.ImageIcon("/Users/alexisdanielkang/NetBeansProjects/Dashboad/src/main/resources/temperatura.png")); // NOI18N
        btnTemperatura.setText("Temperatura");
        btnTemperatura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTemperaturaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panEsquerdaLayout = new javax.swing.GroupLayout(panEsquerda);
        panEsquerda.setLayout(panEsquerdaLayout);
        panEsquerdaLayout.setHorizontalGroup(
            panEsquerdaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panEsquerdaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panEsquerdaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnTemperatura, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnMoeda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panEsquerdaLayout.setVerticalGroup(
            panEsquerdaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panEsquerdaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnMoeda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTemperatura)
                .addContainerGap(403, Short.MAX_VALUE))
        );

        jSplitPane1.setLeftComponent(panEsquerda);

        jMenu1.setText("File");

        itemSair.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_BACK_SPACE, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemSair.setText("Sair");
        itemSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemSairActionPerformed(evt);
            }
        });
        jMenu1.add(itemSair);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jSplitPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSairActionPerformed
       //this.dispose(); -> Ele fecha a view atual
       System.exit(0); // Ele fecha a aplicação
    }//GEN-LAST:event_itemSairActionPerformed

    private void btnMoedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMoedaActionPerformed
       card.show(panDireita, "Moeda");
    }//GEN-LAST:event_btnMoedaActionPerformed

    private void btnTemperaturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTemperaturaActionPerformed
       card.show(panDireita, "Temperatura");
    }//GEN-LAST:event_btnTemperaturaActionPerformed

    public static void main(String args[]) {
        
        FlatLightLaf.setup();
        
        java.awt.EventQueue.invokeLater(() -> new Principal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMoeda;
    private javax.swing.JButton btnTemperatura;
    private javax.swing.JMenuItem itemSair;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JPanel panDireita;
    private javax.swing.JPanel panEsquerda;
    // End of variables declaration//GEN-END:variables
}

package id.ac.uniska.pbo2.sirental.view;

/** JFrame Form utama yang menampung PanelKendaraan. */
public class JendelaUtama extends javax.swing.JFrame {
    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    public PanelKendaraan getKendaraanPanel() {
        return kendaraanPanel;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kendaraanPanel = new id.ac.uniska.pbo2.sirental.view.PanelKendaraan();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().add(kendaraanPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private id.ac.uniska.pbo2.sirental.view.PanelKendaraan kendaraanPanel;
    // End of variables declaration//GEN-END:variables
}

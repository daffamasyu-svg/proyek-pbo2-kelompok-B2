package id.ac.uniska.pbo2.sirental;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.sirental.controller.KendaraanController;
import id.ac.uniska.pbo2.sirental.dao.KendaraanDao;
import id.ac.uniska.pbo2.sirental.dao.memori.KendaraanDaoMemori;
import id.ac.uniska.pbo2.sirental.view.JendelaUtama;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit DAO, view, dan controller. */
public class AplikasiSiRental {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            KendaraanDao dao = KendaraanDaoMemori.denganContoh();
            JendelaUtama jendela = new JendelaUtama("SiRental - Data Kendaraan");
            new KendaraanController(dao, jendela.getKendaraanPanel());
            jendela.setVisible(true);
        });
    }
}

package petcare.view;

import javax.swing.table.DefaultTableModel;

/** Model tabel hanya baca untuk semua tab CRUD. */
public class TabelModel extends DefaultTableModel {

    public TabelModel(String[] kolom) {
        super(kolom, 0);
    }

    @Override
    public boolean isCellEditable(int baris, int kolom) {
        return false;
    }
}

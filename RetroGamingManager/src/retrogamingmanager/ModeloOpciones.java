package retrogamingmanager;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

class ModeloOpciones extends DefaultComboBoxModel<String> {

    public ModeloOpciones(JComboBox<String> combo, String opcion) {
        int indice = combo.getSelectedIndex();
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(opcion)) {
                indice = i;
                break;
            }
        }

        if (indice >= 0) {
            // El primer elemento agregado queda seleccionado.
            addElement(combo.getItemAt(indice));
        }
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (i != indice) {
                insertElementAt(combo.getItemAt(i), i);
            }
        }
    }
}

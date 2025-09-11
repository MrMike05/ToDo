import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class ToDoVuoto {
    private JPanel PanelTodovuoto;
    private JFormattedTextField Descrizione;
    private JTextField TitoloToDo;
    private JComboBox Colore;
    private JTextField Link;
    private JButton scegliFile;
    private JButton creaToDoButton;
    private JCheckBox attivaConivisione;
    public class primoToDo (){
                primoToDo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String Titolo = TitoloToDo.getText();
                String Descrizione = new String(Descrizione.getText());




            }
        });

    }
}

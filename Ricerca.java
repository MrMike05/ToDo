import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
public class Ricerca {
    private JPanel  panel;
    private JTextField Cerca;
    private JLabel Null;
    private JButton Invio;
    private JLabel ContentToDo;
    private JPanel Content;
    private JCheckBox AttivaData;
    private JSpinner SelezioneData;
    String Array[]= {"dio", "piante", "esame", "lavoro"};
    public Ricerca(){
        JFrame frame = new JFrame("Ricerca");
        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        Null.setVisible(false);
        SelezioneData.setVisible(false);
        ContentToDo.setVisible(false);
        Date oggi = new Date();
        SpinnerDateModel model = new SpinnerDateModel(
                oggi,
                null,
                null,
                Calendar.DAY_OF_MONTH // incremento di un giorno
        );
        SelezioneData.setModel(model);
        SelezioneData.setEditor(new JSpinner.DateEditor(SelezioneData, "dd/MM/yyyy"));
        AttivaData.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(AttivaData.isSelected()){
                    SelezioneData.setVisible(true);
                }
                else{
                    SelezioneData.setVisible(false);
                }
            }
        });
        Invio.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (AttivaData.isSelected() && Cerca.getText().isEmpty()) {
                        //CERCA SOLO PER DATA
                        Date dataScelta = (Date) SelezioneData.getValue();

                    }
                    if (!Cerca.getText().isEmpty()) {
                        //CERCA PER TITOLO
                        boolean ris=false;
                        for (String s : Array){
                            if(Cerca.getText().equals(s)){
                                ContentToDo.setText("ToDo Trovato: "+ Cerca.getText());
                                ContentToDo.setVisible(true);
                                Null.setVisible(false);
                                ris=true;
                                //CONTENUTI DEL TODO
                            }
                        }
                        if(ris==false){
                            ContentToDo.setVisible(false);
                            Null.setVisible(true);
                        }
                        else{
                            Null.setVisible(true);
                        }
                    }
                }
            });

        }
    public static void main(String[] args) {
        new Ricerca();
    }
}


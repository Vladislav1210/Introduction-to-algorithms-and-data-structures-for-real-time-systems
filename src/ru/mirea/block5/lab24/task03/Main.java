package ru.mirea.block5.lab24.task03;

import javax.swing.*;
import java.nio.file.Path;
import java.io.IOException;
public class Main {
    static class Editor extends JFrame {
        private final ICreateDocument factory;
        private IDocument document;
        private final JTextArea text = new JTextArea(20,50);
        private Path path;
        Editor(ICreateDocument factory) {
            super("Редактор документов");
            this.factory=factory; document=factory.createNew();
            add(new JScrollPane(text));
            JMenuBar bar=new JMenuBar(); JMenu file=new JMenu("File"); bar.add(file); setJMenuBar(bar);
            item(file,"New",()-> {document=factory.createNew(); path=null; text.setText("");});
            item(file,"Open",()-> {
                JFileChooser chooser=new JFileChooser();
                if(chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
                    Path selected=chooser.getSelectedFile().toPath();
                    document=factory.createOpen(selected); path=selected; text.setText(document.getContent());
                }
            });
            item(file,"Save",()-> {
                if(path==null) {
                    JFileChooser chooser=new JFileChooser();
                    if(chooser.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) return;
                    path=chooser.getSelectedFile().toPath();
                }
                document.setContent(text.getText()); document.save(path);
            });
            item(file,"Exit",this::dispose);
            setDefaultCloseOperation(EXIT_ON_CLOSE); pack(); setLocationRelativeTo(null);
        }
        interface Action { void run() throws IOException; }
        private void item(JMenu menu,String name,Action action) {
            JMenuItem item = new JMenuItem(name); menu.add(item);
            item.addActionListener(e-> {try {action.run();} catch(IOException ex){JOptionPane.showMessageDialog(this,ex.getMessage());}});
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->new Editor(new CreateTextDocument()).setVisible(true));
    }
}

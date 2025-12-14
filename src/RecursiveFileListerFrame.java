import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class RecursiveFileListerFrame extends JFrame{
    JPanel filePnl;
    JPanel btnPnl;
    JPanel mainPnl;

    JTextArea fileTA;

    JButton quitBtn;
    JButton addBtn;

    public RecursiveFileListerFrame(){
        mainPnl = new JPanel(new BorderLayout(10, 10));
        filePnl = new JPanel(new BorderLayout());
        btnPnl = new JPanel();


        fileTA = new JTextArea();
        fileTA.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(fileTA);

        filePnl.add(scrollPane);

        addBtn = new JButton("Search File");
        addBtn.addActionListener(e -> addButton());

        quitBtn = new JButton("Quit");
        quitBtn.addActionListener((ActionEvent ae) -> System.exit(0));

        btnPnl.add(addBtn);
        btnPnl.add(quitBtn);

        mainPnl.add(filePnl, BorderLayout.CENTER);
        mainPnl.add(btnPnl, BorderLayout.SOUTH);

        add(mainPnl);

        setTitle("Recursive File Lister");
        setSize(700,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addButton(){
        JFileChooser chooser = new JFileChooser();
        File chosenFile;
        String rec = "";

        File workingDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(workingDirectory);
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION){
            chosenFile = chooser.getSelectedFile();
            search(chosenFile);
        }
    }

    private void search(File toSearch){
        File[] files = toSearch.listFiles();
        if (toSearch.isDirectory()){
            for (File file : files){
                if (file.isDirectory()){
                    fileTA.append((" \ndirectory: " + file.toPath()));
                    search(file);
                } else{
                    fileTA.append("\n     file: " + file.toPath());
                }
            }
        } else{
            fileTA.append("\n     file: " + toSearch.toPath());
        }
    }
}

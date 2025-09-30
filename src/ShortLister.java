import javax.swing.*;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
    public class ShortLister {

        public void main(String[] args) {
            JFileChooser chooser = new JFileChooser();
            int fileSelection = chooser.showOpenDialog(null);
            File file = chooser.getSelectedFile();
            Filter filter = new ShowWordFilter();

        }
    }


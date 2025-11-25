import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        JFrame frame = new JFrame("Genshin");

        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        action hd = new action();
        frame.add(hd);
        
        frame.pack(); 
        
        frame.setVisible(true);

        hd.requestFocusInWindow(); 
    }
}
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class SmashButton {

    private int duration; // Duration to count spacebar presses in milliseconds
    private AtomicInteger count = new AtomicInteger(0);
    private AtomicBoolean spacePressed = new AtomicBoolean(false);

    public SmashButton() {}

    //================== PUBLIC METHODS ====================//

    public void SetDuration(int duration){
        this.duration = duration;
    }

    public int countSpacebarPresses() {

        JFrame frame = new JFrame("SmashButton");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setFocusable(true);

        JLabel label = new JLabel("Press the spacebar!", SwingConstants.CENTER);
        frame.add(label);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && !spacePressed.get()) {
                    count.incrementAndGet();
                    spacePressed.set(true);
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    spacePressed.set(false);
                }
            }
        });

        frame.setVisible(true);

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        frame.dispose();
        return count.get();
    }
}
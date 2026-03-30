package afiichage;

import object.obstacle.Obstacle;
import object.target.TargetPoint;

import javax.swing.*;
import java.awt.*;

public class FrameOrg extends JFrame {
    public FrameOrg (Obstacle [] obs, TargetPoint [] tag) {
        this.setSize(640, 640);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        PanelOrg panel = new PanelOrg(this.getSize(), obs, tag);
        this.add(panel);

        this.setVisible(true);

    }
}

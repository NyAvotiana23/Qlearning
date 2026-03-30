package afiichage;

import javax.swing.*;
import object.agent.Agent;
import object.obstacle.Obstacle;
import object.target.TargetPoint;

import java.awt.*;


public class PanelOrg extends JPanel {
    int nbrAgent = 3;
    Agent [] agentTrain = new Agent[nbrAgent];
    Obstacle [] listOfObst;
    TargetPoint [] targetPoint;
    int nbrGrille;
    int gridSize;
    double epsilonExploration = 0.9;

    double [][][] Qtable;

    int iteration = 0;
    long wait = 0;
    public PanelOrg (Dimension d, Obstacle [] obstacles, TargetPoint [] tagpoint) {
        this.gridSize = 40;
        this.setSize(d);
        this.nbrGrille = this.getHeight() / this.gridSize;
        this.listOfObst = obstacles;
        this.targetPoint = tagpoint;

        this.agentTrain[0] = new Agent(1 * 40, 13 * 40, 1* 40, 1 * 40, 40, nbrGrille);
        this.agentTrain[1] = new Agent(1 * 40, 13 * 40, 1* 40, 1 * 40, 40, nbrGrille);
        this.agentTrain[2] = new Agent(1 * 40, 13 * 40, 1* 40, 1 * 40, 40, nbrGrille);


        setTargetsAgent(this.targetPoint);

        this.Qtable = this.setQ_Table(this.nbrGrille);
        setEpsilon(this.epsilonExploration);

    }
    public void setTargetsAgent (TargetPoint [] target) {
        for (Agent agent : this.agentTrain) {
            agent.setTargets(target);
        }
    }
    public void setEpsilon (double epsilon) {
        for (Agent agent : this.agentTrain) {
            agent.setEpsilon(epsilon);
        }
    }
    public double [][][] setQ_Table(int nbrGrid) {
        /*
        [x][y][action]
         */
        double [][][] results = new double[nbrGrid + 3][nbrGrid + 3][4];
        for (int i = 0; i < nbrGrid + 1; i++) {
            for (int j = 0; j < nbrGrid + 1; j++) {
                for (int k = 0; k < 4; k++) {
                    results[i][j][k] = 0;
                }
            }
        }
        return results;
    }
    public void paintGrid (Graphics g) {
        for (int i = 0; i < this.getHeight(); i += this.gridSize) {
            g.drawLine(0, i, this.getWidth(), i);
            g.drawLine(i, 0, i, this.getHeight());
        }
    }
    public void paintObstacle (Graphics g) {
        for (Obstacle obstacle : this.listOfObst) {
            g.setColor(Color.BLUE);
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }
    }
    public void paintTarget (Graphics g) {
        for (TargetPoint p : this.targetPoint) {
            g.setColor(Color.yellow);
            g.fillRect(p.x, p.y, p.width, p.height);
        }
    }
    public void paintAgent (Graphics g) {
        g.setColor(Color.black);
        for (Agent agent : this.agentTrain) {
            g.fillRect(agent.x, agent.y, agent.width, agent.height);
            agent.updateQtable(this.listOfObst, this.Qtable, this.getWidth(), this.getHeight());
        }
    }
    public void checkMission () {
        for (Agent agent : this.agentTrain) {
            if (agent.isTargetFound() && agent.getEpsilon() > -0.9) {
                setEpsilon(this.epsilonExploration - (this.iteration * 0.1));
                this.iteration += 1;
                System.out.println(agent.getEpsilon());
                agent.setTargetFound(false);
            }
        }
    }

    public void paint (Graphics g) {
        super.paint(g);

        paintGrid(g);
        paintObstacle(g);
        paintTarget(g);
        paintAgent(g);
        checkMission();
        

        try {
            if (agentTrain[0].getEpsilon() < 0) {
                 this.wait = 60;
            }
            Thread.sleep(this.wait);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        repaint();
    }
    public void printQ (double [][][] theQtable) {
        String [] theActions =  { "haut", " bas", "gauche",  "droite"};
        for (int i = 0; i < theQtable.length; i++) {
            for (int j = 0; j < theQtable[i].length; j++) {
                System.out.print("x = " + i + " y = " + j);
                for (int k = 0; k < theQtable[i][j].length; k++) {
                    System.out.print( " \t Action :  " + theActions[k] + " Value : " + theQtable[i][j][k] + "\t");
                }
                System.out.println();
            }
        }
    }
}

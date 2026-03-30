package object.agent;

import object.obstacle.Obstacle;
import object.target.TargetPoint;

import java.awt.*;
import java.util.Random;

public class Agent extends Rectangle {
    int implementation;
    int[][] actions = new int[4][2];
    int gridTotal;
    double reward = 0;
    double epsilon;
    boolean targetFound = false;
    int listTargetFound = 0;
    TargetPoint[] targets;

    public Agent(int x, int y, int width, int height, int _implementation, int nbrGrid) {
        super(x, y, width, height);
        this.implementation = _implementation;
        this.gridTotal = nbrGrid * nbrGrid;
        this.actions = setActions();
    }

    public TargetPoint[] getTargets() {
        return targets;
    }

    public void setTargets(TargetPoint[] targets) {
        this.targets = new TargetPoint[targets.length];
        for (int i = 0; i < targets.length; i++) {
            this.targets[i] = new TargetPoint(targets[i].x, targets[i].y, targets[i].width, targets[i].height);
        }
    }

    public boolean isTargetFound() {
        return targetFound;
    }

    public void setTargetFound(boolean targetFound) {
        this.targetFound = targetFound;
    }

    public double getEpsilon() {
        return epsilon;
    }

    public void setEpsilon(double epsilon) {
        this.epsilon = epsilon;
    }

    public int[][] getActions() {
        return actions;
    }

    public int[] getSpecifiedActions(int index) {
        return this.actions[index];
    }

    public void moveAgent(int[] action) {
        this.x += action[0] * this.implementation;
        this.y += action[1] * this.implementation;
    }

    public int[] stateMove() {
        int axeX = this.x / this.implementation;
        int axeY = this.y / this.implementation;

        return new int[]{axeX, axeY};
    }

    public int[] stateAfterMove(int[] action) {
        int xAfterMove = this.x / this.implementation + action[0];
        int yAfterMove = this.y / this.implementation + action[1];


        return new int[]{Math.max(xAfterMove, 0), Math.max(yAfterMove, 0)};

    }

    public int getIndexMaxValue(double[] table) {
        double maxValue = table[0];
        int index = 0;
        for (int i = 0; i < table.length; i++) {
            if (table[i] >= maxValue) {
                maxValue = table[i];
                index = i;
            }
        }
        return index;
    }

    public int greedyAction(int[] state, double[][][] Qtable, double epsilon) {
        double randomNumber = Math.random();
        Random randomNum = new Random();

        int indAction;
        if (randomNumber < epsilon) {
            indAction = randomNum.nextInt(4);
        } else {
            indAction = getIndexMaxValue(Qtable[state[0]][state[1]]);
        }
        return indAction;
    }

    public int[][] setActions() {
        int[][] actions = new int[4][2];
        /*
         * action haut = 0
         * action bas = 1
         * action gauche = 2
         * action droite = 3
         *
         * ind 0 axe x
         * ind 1 axe y
         * */

        actions[0][0] = 0;
        actions[0][1] = 1;

        actions[1][0] = 0;
        actions[1][1] = -1;

        actions[2][0] = -1;
        actions[2][1] = 0;

        actions[3][0] = 1;
        actions[3][1] = 0;

        return actions;
    }

    public void setListTargetFound(TargetPoint[] target, boolean state) {
        for (TargetPoint p : target) {
            p.setFound(state);
        }
    }

    public double getReward(Obstacle[] listObstacle, int widthTerrain, int heightTerrain) {
        double reward = 0;

        for (Obstacle obstacle : listObstacle) {
            if (obstacle.contains(this) || this.x > widthTerrain || this.y > heightTerrain || this.x < 0 || this.y < 0) {
                this.listTargetFound = 0;
                setListTargetFound(this.targets, false);
                this.setLocation(1 * 40, 6 * 40);
                return -5;
            }
        }
        for (TargetPoint p : this.targets) {
            if (p.contains(this) && !p.isFound()) {
                this.listTargetFound++;
                p.setFound(true);
                reward += 10;
            }
        }
        if (this.listTargetFound == this.targets.length) {
            this.setTargetFound(true);
            setListTargetFound(this.targets, false);
            this.listTargetFound = 0;
            this.setLocation(1 * 40, 6 * 40);
            reward = 50;
        }
        return reward;
    }

    public void updateQtable(Obstacle[] listObstacle, double[][][] _Qtable, int widthTerrain, int heightTerrain) {
        int[] initState = stateMove();

        int actionT_0 = greedyAction(initState, _Qtable, this.epsilon);

        int[] stateAfterMove = stateAfterMove(this.actions[actionT_0]);

        this.moveAgent(getSpecifiedActions(actionT_0));

        double rewardAfterMove = getReward(listObstacle, widthTerrain, heightTerrain);

        int actionT_1 = greedyAction(stateAfterMove, _Qtable, 0);

        _Qtable[initState[0]][initState[1]][actionT_0] = _Qtable[initState[0]][initState[1]][actionT_0] + 0.1 * (rewardAfterMove + 0.9 * _Qtable[stateAfterMove[0]][stateAfterMove[1]][actionT_1] - _Qtable[initState[0]][initState[1]][actionT_0]);

    }
}

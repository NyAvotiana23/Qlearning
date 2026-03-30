import afiichage.FrameOrg;
import object.agent.Agent;
import object.obstacle.Obstacle;
import object.target.TargetPoint;

public class Main {
    public static void main(String[] args) {
        Obstacle [] obstacles = new Obstacle[5];
        obstacles[0] = new Obstacle (1 * 40, 2 * 40, 2 * 40, 1 * 40);
        obstacles[1] = new Obstacle (7 * 40, 10 * 40, 2 * 40,  40);
        obstacles[2] = new Obstacle (3 * 40, 12 * 40, 2 * 40, 4* 40);
        obstacles[3] = new Obstacle (10 * 40, 9 * 40, 3 * 40, 2* 40);
        obstacles[4] = new Obstacle (6 * 40, 2 * 40, 3 * 40, 2 * 40);

        int nbrTarget = 1;

        TargetPoint tagPoint = new TargetPoint(12 * 40, 5 * 40, 1 * 40,  1 * 40);

        TargetPoint [] targetPoints = new TargetPoint[nbrTarget];

        targetPoints[0] = tagPoint;


        FrameOrg theFrame = new FrameOrg(obstacles, targetPoints);
    }
}
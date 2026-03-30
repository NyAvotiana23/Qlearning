package object.target;

import java.awt.*;

public class TargetPoint extends Rectangle {
    public boolean isFound() {
        return isFound;
    }

    public void setFound(boolean found) {
        isFound = found;
    }

    boolean isFound = false;
    public int getRewardOnTarget() {
        return rewardOnTarget;
    }
    public void setRewardOnTarget(int rewardOnTarget) {
        this.rewardOnTarget = rewardOnTarget;
    }

    int rewardOnTarget = 0;
    public TargetPoint (int x, int y, int width, int height) {
        super(x, y, width, height);
    }
}

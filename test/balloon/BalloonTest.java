package balloon;

import util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.CellType;
import util.Position;
import java.util.ArrayList;
import java.util.List;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BalloonTest {

    private Balloon balloonMode1;
    private Balloon balloonMode2;
    private Position startPos;
    private List<Position> path;

    @BeforeEach
    public void before() {
        startPos = new Position(0, 0);
        
        path = new ArrayList<>();
        path.add(new Position(0, 0));
        path.add(new Position(1, 0));
        path.add(new Position(1, 1));
        path.add(new Position(2, 1));
    }
}

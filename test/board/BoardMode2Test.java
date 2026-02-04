package board;

import org.junit.jupiter.api.BeforeEach;

public class BoardMode2Test {
    private BoardMode2 board;
    private final int width = 10;
    private final int height = 10;

    @BeforeEach
    void setUp() {
        board = new BoardMode2(width, height);
    }

}

package org.SnakesLadder;

import java.util.*;

public class GameService {
    private final List<Player> playerDetails;
    private GameBoard gameBoard;

    private List<GameDie> dices;

    private final static int DEFAULT_NUM_DICE = 1;
    private boolean shouldMutipleRollsOnDiceForSizAllowed = false;
    private boolean shouldGameContinueTillLastPlayer = false;

    // if the player finishes his play on reaching the end they are removed from the order
    private Queue<Player> playersOrder;

    public GameService(List<Player> playerDetails, int numCells,
                       final Map<Integer, CategoryEntity> positionWiseCategory, int numDice) {
        this.playerDetails = playerDetails;
        this.gameBoard = numCells <= 0 ? new GameBoard(positionWiseCategory) : new GameBoard(numCells, positionWiseCategory);
        this.initializeDices(numDice);
        // add ordering to the players
        this.createPlayerQueueOrder();
    }

    public GameService(List<Player> playerDetails, final Map<Integer, CategoryEntity> positionWiseCategory) {
        this(playerDetails, 0,positionWiseCategory, DEFAULT_NUM_DICE);
    }

    private void createPlayerQueueOrder () {
        this.playersOrder = new LinkedList<>();
        this.playersOrder.addAll(this.playerDetails);
    }

    public void setNumDice (int numDice) {
        this.initializeDices(numDice);
    }

    /**
     * initialize dices based on number selected
     * */
    private void initializeDices (int numDices) {
        int i = 0;
        this.dices = new ArrayList<>();
        while (++i <= numDices) {
            this.dices.add(new GameDie(6));
        }
    }

    private int getDiceAfterRoll () {
        int sum = 0;
        for (GameDie die : dices) sum += die.rollDie();
        return sum;
    }

    private int goThroughSnakesAndLadder (int position) {
        int prevPosition;
        do {
            prevPosition = position;
            CategoryEntity cell = this.gameBoard.getPositionWiseCategory().getOrDefault(position, null);

            if (cell != null && (Category.SNAKE.equals(cell.getCategory()))) {
                position = cell.getEnd();
            }
            if (cell != null && Category.LADDER.equals(cell.getCategory())) {
                position = cell.getEnd();
            }
        } while (prevPosition != position);

        return position;
    }

    private void movePlayer (Player player, int dieValue) {
        int newPosition = player.getPosition() + dieValue;
        if (newPosition <= gameBoard.getNumCells()) {
            newPosition = this.goThroughSnakesAndLadder(dieValue);
            player.setPosition(newPosition);
        }
    }

    private boolean hasPlayerWon (Player player) {
        int winningPosition = this.gameBoard.getNumCells();
        return player.getPosition() == winningPosition;
    }

    public void start () {
        while (!isGameCompleted()) {
            int totalDiceValue = getDiceAfterRoll();
            Player currPlayer = this.playersOrder.poll();
            System.out.println("-----" + currPlayer.getName() + " is playing and die roll is " + totalDiceValue);
            movePlayer(currPlayer, totalDiceValue);

            if (hasPlayerWon(currPlayer)) {
                System.out.println(currPlayer.getName() + " has won this round");
                // removing the player once he/she has won the round
                this.playersOrder.remove(currPlayer);
            }
            else {
                this.playersOrder.add(currPlayer);
            }
        }
    }

    /**
     * Any change in logic for game completion can be easily integrated
     * */
    public boolean isGameCompleted () {
        int playersCount = this.playerDetails.size();
        return this.playersOrder.size() < playersCount;
    }

    public void setShouldMutipleRollsOnDiceForSizAllowed(boolean shouldMutipleRollsOnDiceForSizAllowed) {
        this.shouldMutipleRollsOnDiceForSizAllowed = shouldMutipleRollsOnDiceForSizAllowed;
    }

    public void setShouldGameContinueTillLastPlayer (boolean shouldGameContinueTillLastPlayer) {
        this.shouldGameContinueTillLastPlayer = shouldGameContinueTillLastPlayer;
    }
}

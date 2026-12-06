package blocky;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

// A square block in the Blocky game.
public class Block
{
    public final static Color PACIFIC_POINT = new Color(1, 128, 181);
    public final static Color OLD_OLIVE = new Color(138, 151, 71);
    public final static Color REAL_RED = new Color(199, 44, 58);
    public final static Color DAFFODIL_DELIGHT = new Color(255, 211, 92);
    public final static Color[] COLORS = {DAFFODIL_DELIGHT, OLD_OLIVE, REAL_RED, PACIFIC_POINT};
    
    public final static Color MELON_MAMBO = new Color(234, 62, 112);
    public final static Color HIGHLIGHT_COLOR = new Color(75, 196, 213); //TEMPTING_TURQUOISE
    
    private int xCoordinate; // upper left x coord of Block
    private int yCoordinate; // upper left y coord of Block
    // (0,0) is the top left corner of the whole board
   
    private int size; // height/width; only need 1 size since height & width are equal
    
    private Color color; // color of block, if block isn't subdivided (can be null)
    
    private int level; // 0 for outermost block, 1 for second-most layer, etc.
    //  sort of an inverted root where the base layer is on the outer edge
    
    public static int MAX_DEPTH = 5; // maximum number of levels for full board
    
    public final static int MAX_SIZE = 640; // size of the biggest Block / game board
    // since each subsection of the board is a Block nested in another Block, the
    //      game board itself is a Block
    // does not have to be a perfect multiple of 4, but must be even all the way down
    //      640 / 2 = 320, 320 / 2 = 160, 160 / 2 = 80, 80 / 2 = 40, 40 / 2 = 20
    
    private boolean highlighted; // if user has selected this block to smash or rotate, flips to True
    
    List<Block> children; // child blocks, in order of upper-left, upper-right, lower-left, and lower-right
    
    Block parent; // direct parent of the target block

    /*
    === Notes ===
    - a Block can have either 0 children or 4 children
    - If this Block has children,
        - their max_depth is the same as that of this Block,
        - their size is half that of this Block,
        - their level is one greater than that of this Block,
        - their position is determined by the position and size of this Block
    - level <= max_depth
    */

    public Block()
    {
        this(Color.WHITE, 0, MAX_SIZE, null);
    }
    
    public Block(Color inColor, int inLevel, int inSize, Block inParent)
    {
        xCoordinate = 0;
        yCoordinate = 0;
        size = inSize;
        color = inColor;
        level = inLevel;
        highlighted = false;
        children = new ArrayList<>();
        parent = inParent;
    }

    public int getXCoordinate()
    {
        return xCoordinate;
    }

    public int getYCoordinate()
    {
        return yCoordinate;
    }

    public int getSize()
    {
        return size;
    }

    public Color getColor()
    {
        return color;
    }

    public int getLevel()
    {
        return level;
    }

    public boolean isHighlighted()
    {
        return highlighted;
    }

    public List<Block> getChildren()
    {
        return children;
    }

    public Block getParent()
    {
        return parent;
    }

    public void setXCoordinate(int xCoordinate)
    {
        this.xCoordinate = xCoordinate;
    }

    public void setYCoordinate(int yCoordinate)
    {
        this.yCoordinate = yCoordinate;
    }

    public void setSize(int size)
    {
        this.size = size;
    }

    public void setColor(Color color)
    {
        this.color = color;
    }

    public void setLevel(int level)
    {
        this.level = level;
    }

    public void setHighlighted(boolean highlighted)
    {
        this.highlighted = highlighted;
    }

    public void setChildren(List<Block> children)
    {
        this.children = children;
    }

    public void setParent(Block parent)
    {
        this.parent = parent;
    }
    
    // activated when player presses space on a highlighted block above max depth
    public void smash(){
        if (this.getLevel() != this.MAX_DEPTH && this.getLevel() != 0){
            this.children.clear();
            Game game = new Game(); // I wasn't expecting this to work!
                // maybe it will come back to bite me later or some such
            game.createRandomChildren(this);
        }
    }
    
    public void red(){
        if (this.getLevel() != this.MAX_DEPTH && this.getLevel() != 0){
            this.children.clear();
        }
        Game game = new Game(); // I wasn't expecting this to work!
        this.color = Block.REAL_RED;
    }
    
    public void yellow(){
        if (this.getLevel() != this.MAX_DEPTH && this.getLevel() != 0){
            this.children.clear();
        }
        Game game = new Game(); // I wasn't expecting this to work!
        this.color = Block.DAFFODIL_DELIGHT;
    }
    
    public void green(){
        if (this.getLevel() != this.MAX_DEPTH && this.getLevel() != 0){
            this.children.clear();
        }
        Game game = new Game(); // I wasn't expecting this to work!
        this.color = Block.OLD_OLIVE;
    }
    
    public void blue(){
        if (this.getLevel() != this.MAX_DEPTH && this.getLevel() != 0){
            this.children.clear();
        }
        Game game = new Game(); // I wasn't expecting this to work!
        this.color = Block.PACIFIC_POINT;
    }
    
    // need this for GameRenderer.java
    public void swap(Boolean horizontal){
        List<Block> children = this.getChildren();
        if (!children.isEmpty()){ // if it has children
            Block upperLeft = children.get(0);
            Block upperRight = children.get(1);
            Block lowerLeft = children.get(2);
            Block lowerRight = children.get(3);
            
            // Deep copy
            Block childZero = upperLeft;
            Block childOne = upperRight;
            Block childTwo = lowerLeft;
            Block childThree = lowerRight;

            List<Block> tempChildren = new ArrayList();

            tempChildren.add(childZero);
            tempChildren.add(childOne);
            tempChildren.add(childTwo);
            tempChildren.add(childThree);
        
            // 0 1
            // 2 3    
            if (horizontal == true){// uppers switch, and lowers switch
               children.set(0, tempChildren.get(1));
               children.set(1, tempChildren.get(0));
               
               children.set(2, tempChildren.get(3));
               children.set(3, tempChildren.get(2));
            }
            else{// lefts switch, and rights switch
               children.set(0, tempChildren.get(2));
               children.set(2, tempChildren.get(0));
               
               children.set(1, tempChildren.get(3));
               children.set(3, tempChildren.get(1));
            }
            this.setChildren(children);
        }
    }
    
    // activated when users presses right or left arrow key while block (group) is highlighted
    // can rotate at any level, but can only smash at level 1 or deeper
    public void rotate(Boolean clockwise){ // this should be similar to swap
        List<Block> children = this.getChildren();
        if (!children.isEmpty()){ // if it has children
            Block upperLeft = children.get(0);
            Block upperRight = children.get(1);
            Block lowerLeft = children.get(2);
            Block lowerRight = children.get(3);

            Block childZero = upperLeft;
            Block childOne = upperRight;
            Block childTwo = lowerLeft;
            Block childThree = lowerRight;

            List<Block> tempChildren = new ArrayList();

            // gotta be separate lines
            tempChildren.add(childZero);
            tempChildren.add(childOne);
            tempChildren.add(childTwo);
            tempChildren.add(childThree);

            // 0 1
            // 2 3
            if (clockwise == true){// 0 moves to 1, 1 moves to 3, 3 moves to 2, 2 moves to 0
               children.set(1, tempChildren.get(0));
               children.set(3, tempChildren.get(1));
               children.set(2, tempChildren.get(3));
               children.set(0, tempChildren.get(2));
            }
            else{// 0 moves to 2, 2 moves to 3, 3 moves to 1, 1 moves to 0
               children.set(2, tempChildren.get(0));
               children.set(3, tempChildren.get(2));
               children.set(1, tempChildren.get(3));
               children.set(0, tempChildren.get(1));
            }
            this.setChildren(children);
        }
    }
}
package blocky;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Game
{
    private Block root; // game board / outermost Block
    
    private Block highlightedBlock; // Block currently selected by user, with outline highlighted in unique color
    
    // When booting up game, create random children from outermost layer all the way to max depth
    public Game()
    {
        root = new Block();
        createRandomChildren(root);
        highlightedBlock = null;
    }
    
    // on smash, create random Blocks, up to max depth
    public void createRandomChildren(Block parent)
    {
        List<Block> blocks = new ArrayList<>();
        
        for(int index = 0; index < 4; index++){
            Block child = new Block();
            child.setLevel(parent.getLevel() + 1);
            child.setSize(parent.getSize() / 2);
            child.setParent(parent);
            int randomNum = ThreadLocalRandom.current().nextInt(1, 4 + 1);
            switch (randomNum) {
                case 1 -> child.setColor(Block.DAFFODIL_DELIGHT);
                case 2 -> child.setColor(Block.PACIFIC_POINT);
                case 3 -> child.setColor(Block.OLD_OLIVE);
                case 4 -> child.setColor(Block.REAL_RED);
                default -> {child.setColor(Block.MELON_MAMBO);}
            }
            blocks.add(child);
        }
        parent.setChildren(blocks);
        
        for(int outdex = 0; outdex < blocks.size(); outdex++){
            Block child = blocks.get(outdex);
            if (child.getLevel() != Block.MAX_DEPTH){ // if there's room
                if (Math.random() < Math.exp(-0.25 * child.getLevel())){ // and if random number generates nicely
                    for(int index = 0; index < 4; index++){
                        createRandomChildren(child); // 4 children it is! Everyone gets quadruplets
                    }
                }
            }
        }
    }

    public Block getRoot()
    {
        return root;
    }

    public Block getHighlightedBlock()
    {
        return highlightedBlock;
    }

    public void setRoot(Block root)
    {
        this.root = root;
    }

    public void setHighlightedBlock(Block highlightedBlock)
    {
        this.highlightedBlock = highlightedBlock;
    }
}

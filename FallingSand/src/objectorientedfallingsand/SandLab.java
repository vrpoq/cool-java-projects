package objectorientedfallingsand;

import java.awt.*;
import java.util.*;

public class SandLab
{
    //do not add any more fields
    private Particle[][] grid;
    private SandDisplay display;
    public static final int ROWS = 120;
    public static final int COLUMNS = 80;

    public static void main(String[] args)
    {
        SandLab lab = new SandLab(ROWS, COLUMNS);
        lab.run();
    }

    public SandLab(int numRows, int numCols)
    {
        // make sure to update array length as number of particles changes
        Particle[] particles = new Particle[13];
        grid = new Particle[numRows][numCols];
        
        Movement left = new Movement(0,-1);
        Movement right = new Movement(0,1);
        Movement down = new Movement(1,0);
        Movement up = new Movement(-1,0);
        Movement nowhere = new Movement(0,0);
        // could have diagonals too with (1,1) or (-1,-1) etc.
        
        Particle empty = new Particle();
        empty.setName("Empty");
        empty.setColor(new Color (0,0,0));
        
        Particle metal = new Particle();
        metal.setName("Metal");
        metal.setColor(new Color (95, 93, 99));
        
        Particle rust = new Particle();
        rust.setName("Rust"); // like metal, but can degrade
        rust.setColor(new Color (199, 95, 6));
        
        Particle wood = new Particle();
        wood.setName("Wood"); // keeps burning if lit on fire; might degrade to ash after a while (TODO add timer to burn)
        wood.setColor(new Color (148, 97, 34)); // lighter brown
        
        Particle heartwood = new Particle();
        heartwood.setName("Heartwood"); // this might help fire stop tunneling through wood
        heartwood.setColor(new Color (148, 97, 34)); // lighter brown
        
        Particle sand = new Particle();
        sand.setName("Sand");
        sand.setColor(new Color (255,255,128));
        sand.addMovement(down);
        
        Particle water = new Particle();
        water.setName("Water");
        water.setColor(new Color (25,178,255));
        water.addMovement(left);
        water.addMovement(right);
        water.addMovement(down);
        
        Particle dirt = new Particle();
        dirt.setName("Dirt");
        dirt.setColor(new Color (161,83,55));
        dirt.addMovement(down);
        for (int i = 0; i < 2; i++){dirt.addMovement(nowhere);}
        // slow down falling rate; make it feel just a bit clumpier
        
        Particle mud = new Particle();
        mud.setName("Mud");
        mud.setColor(new Color (77,13,0));
        mud.addMovement(down);
        for (int i = 0; i < 5; i++){mud.addMovement(nowhere);}// slow down falling rate; make it feel clumpier
        
        Particle blueConfetti = new Particle();
        blueConfetti.setName("Confetti");
        blueConfetti.setColor(new Color (0,0,255));
        blueConfetti.addMovement(left);
        blueConfetti.addMovement(right);
        blueConfetti.addMovement(up);
        for (int i = 0; i < 2; i++){blueConfetti.addMovement(nowhere);} // more fluttery
        
        Particle yellowConfetti = new Particle();
        yellowConfetti.setName("Yellow Confetti");
        yellowConfetti.setColor(new Color (255,255,0));
        yellowConfetti.addMovement(left);
        yellowConfetti.addMovement(right);
        yellowConfetti.addMovement(down);
        for (int i = 0; i < 2; i++){yellowConfetti.addMovement(nowhere);} // more fluttery
        
        Particle seed = new Particle();
        seed.setName("Seed");
        seed.setColor(new Color (105,63,27)); // brown
        seed.addMovement(down);
        for (int i = 0; i < 40; i++){seed.addMovement(nowhere);}// stunt falling rate with nowhere movements
        
        // nowhere movement rates ordinarily 100
        Particle plant = new Particle();
        plant.setName("Plant");
        plant.setColor(new Color (4,202,4)); // lime green
        plant.addMovement(left);
        plant.addMovement(right);
        for (int i = 0; i < 3; i++){plant.addMovement(up);}// adjust rate of growing upwards
        for (int i = 0; i < 200; i++){plant.addMovement(nowhere);}// stunt growing rate with nowhere movements
        plant.setHasInfiniteMovement(false);
        plant.setMaxNumMovements(30); // doesn't seem to cap growth correctly
        
        Particle stem = new Particle();
        stem.setName("Stem");
        stem.setColor(new Color (65, 141, 35));
        // darker green - 65, 141, 35
        // bright red for testing - 255, 0, 0
        stem.addMovement(up);
        for (int i = 0; i < 150; i++){stem.addMovement(nowhere);}// stunt growing rate with nowhere movements
        stem.setHasInfiniteMovement(false);
        stem.setMaxNumMovements(30); // doesn't seem to cap growth correctly
        
        // special!
            // this doesn't mean much now
        SpecialParticle branch = new SpecialParticle();
        branch.setName("Branch");
        branch.setColor(new Color (65, 141, 35));
        // darker green - 65, 141, 35 - same as stem
        // bright orange for testing - 255, 160, 0
        branch.addMovement(left); // would like it to choose left OR right and stick with it but this may have to do
        branch.addMovement(right);
        for (int i = 0; i < 150; i++){branch.addMovement(nowhere);}// stunt growing rate with nowhere movements
        branch.setHasInfiniteMovement(false);
        branch.setMaxNumMovements(125); // see if this is too much or not enough
        //  <= 127 is pretty stubble-y, 128 stretches to edges of window
        
        SpecialParticle grownTip = new SpecialParticle();
        grownTip.setName("Tip");
        grownTip.setColor(new Color (65, 141, 35));
        // bright yellow for testing - 255, 255, 0
        // darker green - 65, 141, 35 - same as stem
        // no movement; meant to stop growth
        
        // if I can figure out sticking with one direction for either branch or wind I should be able to figure it out for the other
        Particle wind = new Particle(); 
        wind.setName("Wind");
        wind.setColor(new Color (38, 39, 39)); // very dark gray
        wind.addMovement(left); // would like it to choose left OR right and stick with it but this may have to do
        wind.addMovement(up);
        wind.addMovement(down);
        
        Particle fire = new Particle();
        fire.setName("Fire");
        fire.setColor(new Color(255, 122, 0));
        fire.addMovement(left);
        fire.addMovement(right);
        fire.addMovement(down);
        
        Particle ash = new Particle();
        ash.setName("Ash");
        ash.setColor(new Color (134, 131, 123));
        ash.addMovement(down);
        for (int i = 0; i < 2; i++){branch.addMovement(nowhere);} // falls a little clumpy
        
        Particle steam = new Particle();
        steam.setName("Steam");
        steam.setColor(new Color (240, 241, 252));
        steam.addMovement(left);
        steam.addMovement(right);
        steam.addMovement(up);
        
        Particle clay = new Particle();
        clay.setName("Clay");
        clay.setColor(new Color (113, 107, 89)); // darker than ash
        clay.addMovement(down);
        for (int i = 0; i < 5; i++){branch.addMovement(nowhere);} // clumpy like mud
        
        // future plans:
            // coal, smoke, rain cloud, storm cloud (lightning + rain), 
            // lightning, glass (lightning + sand = glass)
        // remember to update array size when adding new particles
        particles[0] = empty;
        particles[1] = metal;
        //particles[2] = rust;
        //particles[3] = wood; // can place wood, but not heartwood
        particles[2] = sand;
        particles[3] = water;
        particles[4] = dirt;
        particles[5] = mud;
        particles[6] = blueConfetti; // don't include yellow confetti; user can only toss up the blue version
        particles[7] = seed; // can plant seeds but not directly place plant, stem, or branch
        particles[8] = wind;
        particles[9] = fire;
        particles[10] = ash;
        particles[11] = clay;
        particles[12] = steam;
        
        // update array length accordingly if you'd like to test
        /*
        particles[15] = plant;
        particles[16] = stem;
        particles[17] = branch;
        */
        
        Arrays.sort(particles);
        
        // relationships; have to set up after particles
        //      Particle currentParticle, Particle neighborParticle, Particle resultParticle

        // no relationship; simply sits
            // empty, metal
            // empty, rust
            // empty, wood
        // sand
        Relationship sandWithEmpty = new Relationship(sand, empty, empty); // falls down
        sand.addRelationship(sandWithEmpty);
        Relationship sandWithWater = new Relationship(sand, water, water); // swaps
        sand.addRelationship(sandWithWater);
        
        // water
        Relationship waterWithEmpty = new Relationship(water, empty, empty); // sprays down
        water.addRelationship(waterWithEmpty);
        Relationship waterWithDirt = new Relationship(mud, dirt, mud); // irrigates the first layer or two of dirt
        water.addRelationship(waterWithDirt);
        Relationship waterWithAsh = new Relationship(water, ash, clay); // turns ash into clay
        water.addRelationship(waterWithAsh);
        
        // dirt
        Relationship dirtWithEmpty = new Relationship(dirt, empty, empty); // falls down
        dirt.addRelationship(dirtWithEmpty);
        Relationship dirtWithWater = new Relationship(dirt, water, water); // falls down
        dirt.addRelationship(dirtWithWater);
        
        // mud
        Relationship mudWithEmpty = new Relationship(mud, empty, empty); // falls down
        mud.addRelationship(mudWithEmpty);
        Relationship mudWithWater = new Relationship(mud, water, water);// sinks through water
        mud.addRelationship(mudWithWater);
        
        // wood
        Relationship woodWithWood = new Relationship(wood, wood, heartwood); // creates unburnable core
        wood.addRelationship(woodWithWood);
        
        // heartwood
        Relationship heartwoodWithEmpty = new Relationship(heartwood, empty, wood); // turns back into burnable wood if exposed to air
        heartwood.addRelationship(heartwoodWithEmpty);
        
        // confetti
        // blue
        Relationship blueConfettiWithEmpty = new Relationship(blueConfetti, empty, empty); // sprays up
        blueConfetti.addRelationship(blueConfettiWithEmpty);
        // turns into yellow when it crashes into itself
        Relationship blueConfettiWithBlueConfetti = new Relationship(blueConfetti, blueConfetti, yellowConfetti);
        blueConfetti.addRelationship(blueConfettiWithBlueConfetti);
        // yellow
        Relationship yellowConfettiWithEmpty = new Relationship(yellowConfetti, empty, empty); // sprays down
        yellowConfetti.addRelationship(yellowConfettiWithEmpty);
        // turns into empty when it crashes into itself
        Relationship yellowConfettiWithYellowConfetti = new Relationship(yellowConfetti, yellowConfetti, empty);
        yellowConfetti.addRelationship(yellowConfettiWithYellowConfetti);
        
        // fire 
        // can only spread to burnable things
            // fire turns plants into ash (after spreading if it can) (later, fire also turns coal into ash, but more slowly); this produces smoke
        Relationship fireWithEmpty = new Relationship(fire, empty, empty); // falls down
        fire.addRelationship(fireWithEmpty);
            // but sticks to burnable particles
        Relationship fireWithWood = new Relationship(fire, wood, fire); // keeps burning when meets wood
        fire.addRelationship(fireWithWood);
        // if it has nothing to burn it will extinguish
        Relationship fireWithFire = new Relationship(fire, fire, empty); // turns fire into empty
        fire.addRelationship(fireWithFire);
        // water will also extinguish fire
        Relationship fireWithWater = new Relationship(fire, water, steam); // turns water into steam
        fire.addRelationship(fireWithWater);
        // fire with plant elements
        Relationship fireWithPlant = new Relationship(fire, plant, grownTip); // turns plant into grownTip
        fire.addRelationship(fireWithPlant);
        Relationship fireWithTip = new Relationship(fire, grownTip, ash); // turns grownTip into ash
        fire.addRelationship(fireWithTip);
        Relationship fireWithStem = new Relationship(fire, stem, ash);
        fire.addRelationship(fireWithStem);
        // these two together should help slow down burning a plant
            // could I add dummy relationships to slow it down like I do with movements?
        Relationship fireWithBranch = new Relationship(fire, branch, ash); // turns branch into ash
        fire.addRelationship(fireWithBranch);
        Relationship fireWithSeed = new Relationship(fire, seed, ash); // turns seed into ash
        fire.addRelationship(fireWithSeed);
      
        // Fire doesn't disappear if it's on its own, which means that a single fire particle
        //  will turn infinitely many water particles into steam - TODO fix
        
        // ash
        Relationship ashWithEmpty = new Relationship(ash, empty, empty); // falls down
        ash.addRelationship(ashWithEmpty);
        
        // wind
        Relationship windWithEmpty = new Relationship(wind, empty, empty); // blows left
        wind.addRelationship(windWithEmpty);
        Relationship windWithWind = new Relationship(wind, wind, empty); // vanishes
        wind.addRelationship(windWithWind);
        Relationship windWithAsh = new Relationship(wind, ash, wind); // blows ash away
        wind.addRelationship(windWithAsh);
        Relationship windWithSteam = new Relationship(wind, steam, wind); // blows steam away if you have good timing
        wind.addRelationship(windWithSteam);
        
        // steam
        Relationship steamWithEmpty = new Relationship(steam, empty, empty); // sprays up
        steam.addRelationship(steamWithEmpty);
        Relationship steamWithSteam = new Relationship(steam, steam, empty); // vanishes
        steam.addRelationship(steamWithSteam);
        
        // clay
        Relationship clayWithEmpty = new Relationship(clay, empty, empty); // falls down
        clay.addRelationship(clayWithEmpty);
        Relationship clayWithWater = new Relationship(clay, water, water);// sinks through water
        clay.addRelationship(clayWithWater);
        
        // seed
        Relationship seedWithEmpty = new Relationship(seed, empty, empty); // falls down
        seed.addRelationship(seedWithEmpty);
        Relationship seedWithWater = new Relationship(seed, water, water); // falls down
        seed.addRelationship(seedWithWater);
        Relationship seedWithMud = new Relationship(seed, mud, plant); // seed turns into plant when it hits mud
        seed.addRelationship(seedWithMud); // this also means that it tunnels through the mud? TODO fix
        
        // plant
        //Relationship plantWithEmpty = new Relationship(empty, plant, stem); 
            // coats plant on up, left, right sides with stem (curious!)
        // allow plant to grow through self to fix getting stuck growing in one direction        
        Relationship plantWithPlant = new Relationship(plant, plant, plant); // grows in all specified directions
        plant.addRelationship(plantWithPlant);
        Relationship plantWithEmpty = new Relationship(plant, empty, stem); // grows in all specified directions
        plant.addRelationship(plantWithEmpty);
        Relationship plantWithSeed = new Relationship(plant, seed, stem); // grows in all specified directions
        plant.addRelationship(plantWithSeed); // grows through seed too because it's hard to only plant one seed at a time
        
        // stem
        // stem should not grow itself (no stem, empty, stem)
        Relationship stemWithEmpty = new Relationship(branch, empty, stem);
        stem.addRelationship(stemWithEmpty);
        
        //branch
        Relationship branchWithEmpty = new Relationship(branch, empty, branch);
        branch.addRelationship(branchWithEmpty);
        
        // if this worked it could help branches to stop growing
        //SpecialRelationship branchToTip = new SpecialRelationship(branch, grownTip);
        //branch.addSpecialRelationship(branchToTip);
                    
        // set background to empty
        for (int i = 0; i < COLUMNS; i++){
            for (int j = 0; j < ROWS; j++){
                grid[j][i] = new Particle();
                grid[j][i].setName("Empty");
                grid[j][i].setColor(new Color (0,0,0));
            }
        }
        
        // keep this at the bottom
        display = new SandDisplay("Falling Sand", numRows, numCols, particles);
    }

    // called when the user clicks on a location using the given tool
    private void locationClicked(int row, int col, Particle tool)
    {
        grid[row][col] = tool.cloneParticle();
    }

    //copies each element of grid into the display
    public void updateDisplay()
    {
        Particle particle;
        
        for (int row = 0; row < ROWS; row++)
        {
            for (int column = 0; column < COLUMNS; column++)
            {
                particle = grid[row][column];
                display.setColor(row, column, particle.getColor());
            }
        }
    }
    
    //called repeatedly.
    //  causes one random particle to maybe do something
    public void step()
    {
        int randRow = (int) (Math.random() * ROWS);
        int randColumn = (int) (Math.random() * COLUMNS);
        Particle particle = grid[randRow][randColumn];
        Particle newParticle;
        //SpecialParticle newSpecial;

        if (particle.isMoveable() == true){
            Movement direction = particle.getRandomMovement();
            int newRow = randRow + direction.getRowChange();
            int newColumn = randColumn + direction.getColumnChange();

            //Determine if the new location described by the Movement object is on the grid.
            if (0 <= newRow && newRow < ROWS && 0 <= newColumn && newColumn < COLUMNS){
                newParticle = grid[newRow][newColumn];
                if (particle.hasRelationshipWith(newParticle) == true){
                    Relationship betweenParticles = particle.getRelationshipWith(newParticle);
                    Particle newFirst = betweenParticles.getNewFirstParticle();
                    Particle newSecond = betweenParticles.getNewSecondParticle();
                    grid[randRow][randColumn] = newFirst;
                    grid[newRow][newColumn] = newSecond;
                }
            }
        }
    }

    //do not modify - critical component for rendering each frame
    public void run()
    {
        while (true)
        {
            for (int i = 0; i < display.getSpeed(); i++)
            {
                step();
            }

            updateDisplay();
            display.repaint();
            display.pause(1);  //wait for redrawing and for mouse
            int[] mouseLoc = display.getMouseLocation();

            if (mouseLoc != null)  //test if mouse clicked
            {
                locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
            }
        }
    }
}
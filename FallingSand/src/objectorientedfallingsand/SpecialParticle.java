package objectorientedfallingsand;
import java.util.ArrayList;
import java.lang.Math;

public class SpecialParticle extends Particle{
    
    // Under-utlized class
    // Idea here is to create a more complex version of the base particle
    //      branch turns into special growing tip
    //      cloud that turns into water after X ticks
    //      rust that degrades after X ticks
    
    private int maxChance; 
    private int randomChance; //1 in x chance of something happening
    //private boolean special;
    // maybe special particles Do Not Move
    private ArrayList<SpecialRelationship> specialRelationships;
    
    public SpecialParticle(){
        maxChance = 10; // say, 1 in 10 chance
        randomChance = (int)(Math.random() * maxChance);
        //special = true;
    }
    
    public void setMaxChance(int inMaxChance){maxChance = inMaxChance;}
    public int getMaxChance(){return maxChance;}
    
    public void addSpecialRelationship(SpecialRelationship specialRelationship)
    {specialRelationships.add(specialRelationship);}
    
    public SpecialParticle cloneSpecial(){
        SpecialParticle clonedSpecial = new SpecialParticle();
        clonedSpecial.setName(name);
        clonedSpecial.setColor(color);
        clonedSpecial.setMaxChance(maxChance);
        clonedSpecial.specialRelationships = specialRelationships;
        return clonedSpecial;
    }
    
    // ex: if branch has relationship with grownTip
    public boolean hasSpecialRelationship(SpecialParticle newSecondSpecial){
        for (int i = 0; i < specialRelationships.size(); i++){ // looking through array list
            SpecialRelationship specialholder = specialRelationships.get(i);
            if (specialholder.getNewSecondSpecial().equals(newSecondSpecial)){ 
                // specialRelationship has no otherParticle
                return true;
            }
        }
        return false;
    }
    
    public SpecialRelationship getSpecialRelationship(SpecialParticle newSecondSpecial) {
        for (int i = 0; i < specialRelationships.size(); i++){ // looking through array list
            SpecialRelationship specialholder = specialRelationships.get(i);
            if (specialholder.getNewSecondSpecial().equals(newSecondSpecial)){ 
                return specialholder;
            }
        }
        return null;
    }
}

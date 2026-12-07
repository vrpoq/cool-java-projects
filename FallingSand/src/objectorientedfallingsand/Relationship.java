package objectorientedfallingsand;

public class Relationship {
    Particle otherParticle;
    Particle newFirstParticle;
    Particle newSecondParticle;
    
    public Relationship(Particle currentParticle, Particle neighborParticle, Particle resultParticle){
        otherParticle = neighborParticle;
        newFirstParticle = resultParticle;
        newSecondParticle = currentParticle;
    }
    
    public Particle getOtherParticle(){return otherParticle;}
    public Particle getNewFirstParticle(){return newFirstParticle.cloneParticle();}
    public Particle getNewSecondParticle(){return newSecondParticle.cloneParticle();}
}
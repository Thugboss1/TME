// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research.theorycraft;

import thecodex6824.thaumicaugmentation.api.TABlocks;
import thaumcraft.api.research.theorycraft.TheorycraftCard;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;

public class ResearchAidRiftJar implements ITheorycraftAid
{
    protected static final Class<TheorycraftCard>[] CARDS;
    
    public Object getAidObject() {
        return TABlocks.RIFT_JAR;
    }
    
    public Class<TheorycraftCard>[] getCards() {
        return ResearchAidRiftJar.CARDS;
    }
    
    static {
        CARDS = new Class[] { ResearchCardRiftJar.class };
    }
}

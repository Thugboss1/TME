// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.research.theorycraft;

import thaumcraft.api.research.theorycraft.TheorycraftCard;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;

public class AidMadnessEngine implements ITheorycraftAid
{
    public Object getAidObject() {
        return BlocksTW.MADNESS_ENGINE;
    }
    
    public Class<TheorycraftCard>[] getCards() {
        return new Class[] { CardInducedMadness.class, CardInducedMadness.class, CardInducedMadness.class };
    }
}

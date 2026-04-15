// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.research.theorycraft;

import thaumcraft.api.research.theorycraft.TheorycraftCard;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;

public class AidInspirationEngine implements ITheorycraftAid
{
    public Object getAidObject() {
        return BlocksTW.INSPIRATION_ENGINE;
    }
    
    public Class<TheorycraftCard>[] getCards() {
        return new Class[] { CardInducedInspiration.class, CardInducedInspiration.class, CardInducedInspiration.class };
    }
}

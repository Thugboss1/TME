// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.vampire;

import java.util.List;

public interface IVampireVisionRegistry
{
    List<IVampireVision> getVisions();
    
     <T extends IVampireVision> T registerVision(final String p0, final T p1);
}

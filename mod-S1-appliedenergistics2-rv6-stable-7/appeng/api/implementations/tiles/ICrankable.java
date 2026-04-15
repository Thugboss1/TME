// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.tiles;

import net.minecraft.util.EnumFacing;

public interface ICrankable
{
    boolean canTurn();
    
    void applyTurn();
    
    boolean canCrankAttach(final EnumFacing p0);
}

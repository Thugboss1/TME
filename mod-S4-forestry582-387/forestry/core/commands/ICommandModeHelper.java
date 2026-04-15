// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import net.minecraft.world.World;

public interface ICommandModeHelper
{
    String[] getModeNames();
    
    String getModeName(final World p0);
    
    boolean setMode(final World p0, final String p1);
    
    Iterable<String> getDescription(final String p0);
}

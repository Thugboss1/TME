// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker;

import crafttweaker.api.item.IItemDefinition;
import crafttweaker.api.chat.IChatMessage;

public interface IPlatformFunctions
{
    IChatMessage getMessage(final String p0);
    
    IItemDefinition getItemDefinition(final int p0);
}

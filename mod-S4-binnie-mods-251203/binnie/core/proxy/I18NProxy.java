// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraft.util.ResourceLocation;
import binnie.core.ModId;

public interface I18NProxy
{
    String localiseOrBlank(final String p0);
    
    String localise(final String p0);
    
    String localise(final ModId p0, final String p1, final Object... p2);
    
    String localise(final ResourceLocation p0);
    
    boolean canLocalise(final String p0);
    
    String localise(final String p0, final Object... p1);
    
    String localise(final ResourceLocation p0, final Object... p1);
}

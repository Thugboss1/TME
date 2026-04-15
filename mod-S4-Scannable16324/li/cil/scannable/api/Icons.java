// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.api;

import net.minecraft.util.ResourceLocation;

public final class Icons
{
    public static final ResourceLocation INFO;
    public static final ResourceLocation WARNING;
    
    private Icons() {
    }
    
    static {
        INFO = new ResourceLocation("scannable", "textures/gui/overlay/info.png");
        WARNING = new ResourceLocation("scannable", "textures/gui/overlay/warning.png");
    }
}

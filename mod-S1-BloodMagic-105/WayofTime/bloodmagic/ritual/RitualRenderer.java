// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public abstract class RitualRenderer
{
    public abstract void renderAt(final IMasterRitualStone p0, final double p1, final double p2, final double p3);
    
    protected void bindTexture(final ResourceLocation resourceLocation) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resourceLocation);
    }
}

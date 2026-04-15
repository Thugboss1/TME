// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.ResourceLocation;

public interface ILeafSpriteProvider
{
    ResourceLocation getSprite(final boolean p0, final boolean p1);
    
    int getColor(final boolean p0);
}

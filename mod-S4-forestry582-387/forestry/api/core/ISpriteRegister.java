// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface ISpriteRegister
{
    @SideOnly(Side.CLIENT)
    void registerSprites(final ITextureManager p0);
}

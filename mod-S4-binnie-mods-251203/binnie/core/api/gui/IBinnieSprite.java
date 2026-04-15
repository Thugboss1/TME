// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface IBinnieSprite
{
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite();
}

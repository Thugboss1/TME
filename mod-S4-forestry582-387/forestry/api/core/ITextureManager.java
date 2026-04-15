// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface ITextureManager
{
    ResourceLocation getGuiTextureMap();
    
    TextureAtlasSprite getDefault(final String p0);
    
    TextureAtlasSprite registerGuiSprite(final ResourceLocation p0);
}

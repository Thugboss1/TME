// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.ITextureManager;
import net.minecraft.item.Item;

@Deprecated
public interface IWoodProvider
{
    @SideOnly(Side.CLIENT)
    void registerSprites(final Item p0, final ITextureManager p1);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite(final boolean p0);
    
    ItemStack getWoodStack();
}

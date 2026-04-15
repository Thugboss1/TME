// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public interface IItemBlockTextureProvider
{
    TextureAtlasSprite getTexture(final EnumFacing p0, final ItemStack p1);
}

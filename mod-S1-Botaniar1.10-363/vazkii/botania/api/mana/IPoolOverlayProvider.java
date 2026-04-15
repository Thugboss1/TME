// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IPoolOverlayProvider
{
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getIcon(final World p0, final BlockPos p1);
}

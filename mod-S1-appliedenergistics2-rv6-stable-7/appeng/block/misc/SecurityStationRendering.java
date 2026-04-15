// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;
import appeng.client.render.StaticItemColor;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.color.IBlockColor;
import appeng.client.render.ColorableTileBlockColor;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class SecurityStationRendering extends BlockRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.blockColor((IBlockColor)ColorableTileBlockColor.INSTANCE);
        itemRendering.color((IItemColor)new StaticItemColor(AEColor.TRANSPARENT));
    }
}

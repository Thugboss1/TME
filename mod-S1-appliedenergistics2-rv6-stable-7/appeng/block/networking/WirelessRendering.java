// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import appeng.client.render.StaticBlockColor;
import appeng.api.util.AEColor;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class WirelessRendering extends BlockRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.blockColor((IBlockColor)new StaticBlockColor(AEColor.TRANSPARENT));
    }
}

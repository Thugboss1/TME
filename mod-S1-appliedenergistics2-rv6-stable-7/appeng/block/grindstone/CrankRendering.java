// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.grindstone;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.client.render.tesr.CrankTESR;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class CrankRendering extends BlockRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.tesr(new CrankTESR());
    }
}

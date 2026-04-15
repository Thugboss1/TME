// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class BlockRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    public abstract void customize(final IBlockRendering p0, final IItemRendering p1);
}

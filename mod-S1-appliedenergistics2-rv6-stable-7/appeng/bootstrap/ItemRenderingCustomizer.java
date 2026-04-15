// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class ItemRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    public abstract void customize(final IItemRendering p0);
}

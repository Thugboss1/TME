// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.tooltips;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;

public interface IToolTipProvider
{
    @Nullable
    @SideOnly(Side.CLIENT)
    ToolTip getToolTip(final int p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    boolean isToolTipVisible();
    
    @SideOnly(Side.CLIENT)
    boolean isMouseOver(final int p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    default boolean isRelativeToGui() {
        return true;
    }
}

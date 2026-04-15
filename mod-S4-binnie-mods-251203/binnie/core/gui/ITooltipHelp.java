// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;

public interface ITooltipHelp
{
    @SideOnly(Side.CLIENT)
    void getHelpTooltip(final Tooltip p0, final ITooltipFlag p1);
}

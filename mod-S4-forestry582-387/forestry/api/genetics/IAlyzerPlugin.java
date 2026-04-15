// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiScreen;

public interface IAlyzerPlugin
{
    @SideOnly(Side.CLIENT)
    void drawAnalyticsPage1(final GuiScreen p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    void drawAnalyticsPage2(final GuiScreen p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    void drawAnalyticsPage3(final GuiScreen p0, final ItemStack p1);
    
    List<String> getHints();
    
    Map<String, ItemStack> getIconStacks();
}

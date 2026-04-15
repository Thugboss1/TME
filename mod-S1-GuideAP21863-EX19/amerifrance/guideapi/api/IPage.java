// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;

public interface IPage
{
    @SideOnly(Side.CLIENT)
    void draw(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final FontRenderer p8);
    
    @SideOnly(Side.CLIENT)
    void drawExtras(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final FontRenderer p8);
    
    boolean canSee(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final EntityPlayer p3, final ItemStack p4, final GuiEntry p5);
    
    @SideOnly(Side.CLIENT)
    void onLeftClicked(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final EntityPlayer p5, final GuiEntry p6);
    
    @SideOnly(Side.CLIENT)
    void onRightClicked(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final EntityPlayer p5, final GuiEntry p6);
    
    @SideOnly(Side.CLIENT)
    void onInit(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final EntityPlayer p3, final ItemStack p4, final GuiEntry p5);
}

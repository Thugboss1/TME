// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl;

import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.IPage;

public class Page implements IPage
{
    protected boolean unicode;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
    }
    
    @Override
    public boolean canSee(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onLeftClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRightClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onInit(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
    }
    
    public void setUnicodeFlag(final boolean flag) {
        this.unicode = flag;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass());
    }
}

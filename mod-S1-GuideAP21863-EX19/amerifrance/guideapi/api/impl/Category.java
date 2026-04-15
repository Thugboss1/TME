// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl;

import amerifrance.guideapi.gui.GuiHome;
import net.minecraft.client.gui.GuiScreen;
import amerifrance.guideapi.gui.GuiCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderItem;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;

public class Category extends CategoryAbstract
{
    public Category(final Map<ResourceLocation, EntryAbstract> entryList, final String name) {
        super(entryList, name);
    }
    
    public Category(final String name) {
        super(name);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final int categoryX, final int categoryY, final int categoryWidth, final int categoryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final boolean drawOnLeft, final RenderItem renderItem) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final int categoryX, final int categoryY, final int categoryWidth, final int categoryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final boolean drawOnLeft, final RenderItem renderItem) {
    }
    
    @Override
    public boolean canSee(final EntityPlayer player, final ItemStack bookStack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onLeftClicked(final Book book, final int mouseX, final int mouseY, final EntityPlayer player, final ItemStack bookStack) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiCategory(book, this, player, bookStack, null));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRightClicked(final Book book, final int mouseX, final int mouseY, final EntityPlayer player, final ItemStack bookStack) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onInit(final Book book, final GuiHome guiHome, final EntityPlayer player, final ItemStack bookStack) {
    }
}

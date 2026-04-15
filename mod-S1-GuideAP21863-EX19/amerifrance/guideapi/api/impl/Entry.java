// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl;

import net.minecraft.client.gui.GuiScreen;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiCategory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collections;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Color;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.IPage;
import java.util.List;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;

public class Entry extends EntryAbstract
{
    public Entry(final List<IPage> pageList, final String name, final boolean unicode) {
        super(pageList, name, unicode);
    }
    
    public Entry(final List<IPage> pageList, final String name) {
        super(pageList, name, false);
    }
    
    public Entry(final String name, final boolean unicode) {
        super(name, unicode);
    }
    
    public Entry(final String name) {
        super(name);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final boolean startFlag = fontRendererObj.func_82883_a();
        if (this.unicode) {
            fontRendererObj.func_78264_a(true);
        }
        String entryName = this.getLocalizedName();
        final int strWidth = fontRendererObj.func_78256_a(entryName);
        final int ellipsisWidth = fontRendererObj.func_78256_a("...");
        if (strWidth > guiBase.xSize - 80 && strWidth > ellipsisWidth) {
            entryName = fontRendererObj.func_78269_a(entryName, guiBase.xSize - 80 - ellipsisWidth).trim() + "...";
        }
        if (GuiHelper.isMouseBetween(mouseX, mouseY, entryX, entryY, entryWidth, entryHeight)) {
            fontRendererObj.func_78276_b(entryName, entryX + 12, entryY + 1, new Color(206, 206, 206).getRGB());
            fontRendererObj.func_78276_b(entryName, entryX + 12, entryY, 4341436);
        }
        else {
            fontRendererObj.func_78276_b(entryName, entryX + 12, entryY, 0);
        }
        if (this.unicode && !startFlag) {
            fontRendererObj.func_78264_a(false);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final boolean startFlag = fontRendererObj.func_82883_a();
        fontRendererObj.func_78264_a(false);
        final int strWidth = fontRendererObj.func_78256_a(this.getLocalizedName());
        boolean cutString = false;
        if (strWidth > guiBase.xSize - 80 && strWidth > fontRendererObj.func_78256_a("...")) {
            cutString = true;
        }
        if (GuiHelper.isMouseBetween(mouseX, mouseY, entryX, entryY, entryWidth, entryHeight) && cutString) {
            guiBase.func_146283_a(Collections.singletonList(this.getLocalizedName()), entryX, entryY + 12);
            fontRendererObj.func_78264_a(this.unicode);
        }
        fontRendererObj.func_78264_a(startFlag);
    }
    
    @Override
    public boolean canSee(final EntityPlayer player, final ItemStack bookStack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onLeftClicked(final Book book, final CategoryAbstract category, final int mouseX, final int mouseY, final EntityPlayer player, final GuiCategory guiCategory) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiEntry(book, category, this, player, guiCategory.bookStack));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRightClicked(final Book book, final CategoryAbstract category, final int mouseX, final int mouseY, final EntityPlayer player, final GuiCategory guiCategory) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onInit(final Book book, final CategoryAbstract category, final GuiCategory guiCategory, final EntityPlayer player, final ItemStack bookStack) {
    }
}

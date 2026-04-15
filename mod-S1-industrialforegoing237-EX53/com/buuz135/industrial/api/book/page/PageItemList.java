// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.page;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.FontRenderer;
import com.buuz135.industrial.api.book.gui.GUIBookBase;
import com.buuz135.industrial.api.book.CategoryEntry;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.buuz135.industrial.api.book.IPage;

public class PageItemList implements IPage
{
    private final List<ItemStack> itemStacks;
    private final String display;
    
    public PageItemList(final List<ItemStack> itemStacks, final String display) {
        this.itemStacks = itemStacks;
        this.display = display;
    }
    
    public static List<PageItemList> generatePagesFromItemStacks(List<ItemStack> stacks, final String display) {
        final List<PageItemList> pages = new ArrayList<PageItemList>();
        while (stacks.size() > 49) {
            pages.add(new PageItemList(stacks.subList(0, 49), display));
            stacks = stacks.subList(49, stacks.size());
        }
        pages.add(new PageItemList(stacks, display));
        return pages;
    }
    
    @Override
    public void drawScreenPre(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
        renderer.func_78276_b(TextFormatting.DARK_GRAY + this.display, base.getGuiLeft() + 15, base.getGuiTop() + 24, 16777215);
        RenderHelper.func_74520_c();
        final int itemsRow = (base.getGuiXSize() - 40) / 18;
        for (int pos = 0; pos < this.itemStacks.size(); ++pos) {
            base.field_146297_k.func_175599_af().func_175042_a((ItemStack)this.itemStacks.get(pos), base.getGuiLeft() + 15 + pos % itemsRow * 20, base.getGuiTop() + 35 + pos / itemsRow * 20);
        }
    }
    
    @Override
    public void drawScreen(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
    }
    
    @Override
    public void drawScreenPost(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
        for (int pos = 0; pos < this.itemStacks.size(); ++pos) {
            final int itemsRow = (base.getGuiXSize() - 40) / 18;
            if (mouseX >= base.getGuiLeft() + 15 + pos % itemsRow * 20 && mouseX <= base.getGuiLeft() + 15 + pos % itemsRow * 20 + 16 && mouseY >= base.getGuiTop() + 35 + pos / itemsRow * 20 && mouseY <= base.getGuiTop() + 35 + pos / itemsRow * 20 + 16) {
                base.func_146283_a(this.itemStacks.get(pos).func_82840_a((EntityPlayer)null, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL), mouseX, mouseY);
                break;
            }
        }
    }
}

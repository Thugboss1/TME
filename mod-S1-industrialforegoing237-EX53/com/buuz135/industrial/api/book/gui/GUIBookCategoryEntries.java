// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.gui;

import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.client.gui.GuiButton;
import com.buuz135.industrial.api.book.button.CategoryEntryButton;
import com.buuz135.industrial.api.book.CategoryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;
import com.buuz135.industrial.api.book.IBookCategory;

public class GUIBookCategoryEntries extends GUIBookBase
{
    public static final int SPACE;
    private IBookCategory category;
    
    public GUIBookCategoryEntries(final GuiScreen prevScreen, final GUIBookBase prevBase, final IBookCategory category) {
        super(prevScreen, prevBase);
        this.category = category;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        int entryPos = 0;
        for (final ResourceLocation location : this.category.getEntries().keySet()) {
            this.func_189646_b((GuiButton)new CategoryEntryButton(-315 - entryPos, this.getGuiLeft() + 16, this.getGuiTop() + 16 + GUIBookCategoryEntries.SPACE * entryPos, this.getGuiXSize() - 32, GUIBookCategoryEntries.SPACE, this.category.getEntries().get(location).getName(), this.category.getEntries().get(location)));
            ++entryPos;
        }
    }
    
    @Override
    public boolean hasBackButton() {
        return true;
    }
    
    static {
        SPACE = Minecraft.func_71410_x().field_71466_p.field_78288_b + 8;
    }
}

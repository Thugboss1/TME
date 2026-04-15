// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.manual;

import com.buuz135.industrial.api.book.gui.GUIBookBase;
import net.minecraft.client.gui.GuiScreen;
import com.buuz135.industrial.api.book.gui.GUIBookPage;
import java.util.Arrays;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import com.buuz135.industrial.api.book.IPage;
import com.buuz135.industrial.book.GUIBookMain;
import com.buuz135.industrial.api.book.page.PageText;
import com.buuz135.industrial.api.book.CategoryEntry;
import com.buuz135.industrial.api.book.button.TextureButton;
import mezz.jei.api.recipe.IRecipeWrapper;

public class ManualWrapper implements IRecipeWrapper
{
    private final TextureButton button;
    private final CategoryEntry entry;
    private PageText text;
    private int extraLines;
    
    @SideOnly(Side.CLIENT)
    public ManualWrapper(final CategoryEntry entry) {
        this.button = new TextureButton(-135, 0, 105, 18, 18, GUIBookMain.BOOK_EXTRAS, 1, 38, "Open Manual Entry");
        this.entry = entry;
        this.extraLines = 0;
        int index = 0;
        for (final IPage page : entry.getPages()) {
            if (page instanceof PageText) {
                this.text = (PageText)page;
                break;
            }
        }
        while (index != -1) {
            index = this.text.getText().indexOf("\n", index);
            if (index != -1) {
                ++this.extraLines;
                index += "\n".length();
            }
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.entry.getDisplay());
        ingredients.setOutput((Class)ItemStack.class, (Object)this.entry.getDisplay());
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.button.func_191745_a(minecraft, mouseX, mouseY, 0.0f);
        final int y = 20;
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_AQUA + this.entry.getName(), 0, y, 16777215);
        minecraft.field_71466_p.func_78279_b((TextFormatting.DARK_GRAY + this.text.getText().substring(0, Math.min(200 - this.extraLines * 10, this.text.getText().length())) + ((this.text.getText().length() > 200 - this.extraLines * 10) ? "..." : "")).replaceAll(TextFormatting.GOLD.toString(), TextFormatting.DARK_AQUA.toString()), 0, y + minecraft.field_71466_p.field_78288_b + 4, 160, 16777215);
    }
    
    @SideOnly(Side.CLIENT)
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (this.button.func_146115_a()) {
            return Arrays.asList(this.button.field_146126_j);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        if (this.button.func_146116_c(minecraft, mouseX, mouseY)) {
            this.button.func_146113_a(minecraft.func_147118_V());
            minecraft.func_147108_a((GuiScreen)new GUIBookPage(null, null, this.entry));
            return true;
        }
        return false;
    }
    
    public CategoryEntry getEntry() {
        return this.entry;
    }
}

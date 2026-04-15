// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.book;

import java.io.IOException;
import com.buuz135.industrial.api.book.gui.GUIBookCategoryEntries;
import com.buuz135.industrial.api.book.button.TextureButton;
import com.buuz135.industrial.api.book.gui.GUIBookPage;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import com.buuz135.industrial.api.book.CategoryEntry;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.util.LinkedHashMap;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import com.buuz135.industrial.api.book.IBookCategory;
import com.buuz135.industrial.api.book.button.ItemStackButton;
import java.util.HashMap;
import com.buuz135.industrial.api.book.gui.GUIBookBase;

public class GUIBookMain extends GUIBookBase
{
    private HashMap<ItemStackButton, IBookCategory> categoriesButtons;
    private GuiButton searchButton;
    private Block block;
    
    public GUIBookMain(final World world, final int x, final int y, final int z) {
        super(null, null);
        this.categoriesButtons = new LinkedHashMap<ItemStackButton, IBookCategory>();
        final BlockPos pos = new BlockPos(x, y, z);
        if (world.func_180495_p(pos).func_177230_c().getRegistryName().func_110624_b().equals("industrialforegoing")) {
            this.block = world.func_180495_p(pos).func_177230_c();
        }
    }
    
    public static ItemStack getCategoryItemStack(final IBookCategory category) {
        if (category.getEntries().isEmpty()) {
            return new ItemStack(Blocks.field_180401_cv);
        }
        if (!category.getDisplay().func_190926_b()) {
            category.getDisplay();
        }
        for (final CategoryEntry entry : category.getEntries().values()) {
            if (!entry.getDisplay().func_190926_b()) {
                return entry.getDisplay();
            }
        }
        return new ItemStack(Blocks.field_180401_cv);
    }
    
    @Override
    public boolean hasPageLeft() {
        return false;
    }
    
    @Override
    public boolean hasPageRight() {
        return false;
    }
    
    @Override
    public boolean hasBackButton() {
        return false;
    }
    
    @Override
    public boolean hasSearchBar() {
        return false;
    }
    
    @Override
    public void drawScreenFront(final int mouseX, final int mouseY, final float partialTicks) {
        super.drawScreenFront(mouseX, mouseY, partialTicks);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.block != null) {
            for (final IBookCategory bookCategory : BookCategory.values()) {
                for (final ResourceLocation entry : bookCategory.getEntries().keySet()) {
                    final CategoryEntry categoryEntry = bookCategory.getEntries().get(entry);
                    if (categoryEntry.getDisplay().func_77969_a(new ItemStack(this.block))) {
                        this.field_146297_k.func_147108_a((GuiScreen)new GUIBookPage(this, this, categoryEntry));
                        return;
                    }
                }
            }
        }
        else {
            int i = 0;
            final int renderScale = (this.getGuiXSize() - 40) / 3;
            for (final BookCategory category : BookCategory.values()) {
                final ItemStackButton button = new ItemStackButton(-235 - i, 21 + this.getGuiLeft() + i % 3 * renderScale, 13 + this.getGuiTop() + i / 3 * (renderScale + 4), renderScale, renderScale, category.getName(), getCategoryItemStack(category));
                this.field_146292_n.add(button);
                this.categoriesButtons.put(button, category);
                ++i;
            }
            this.searchButton = new TextureButton(-135, this.getGuiLeft() - 5, this.getGuiTop() + 2, 18, 10, GUIBookMain.BOOK_EXTRAS, 1, 27, "Search");
            this.field_146292_n.add(this.searchButton);
        }
    }
    
    @Override
    public void onBackButton() {
        this.field_146297_k.func_147108_a((GuiScreen)new GUIBookBase(this, this) {
            @Override
            public boolean hasSearchBar() {
                return true;
            }
            
            @Override
            public boolean hasPageRight() {
                return true;
            }
            
            @Override
            public void onRightButton() {
                this.onBackButton();
            }
        });
    }
    
    @Override
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (this.categoriesButtons.containsKey(button)) {
            if (this.categoriesButtons.get(button).getEntries().isEmpty()) {
                return;
            }
            this.field_146297_k.func_147108_a((GuiScreen)new GUIBookCategoryEntries(this, this, this.categoriesButtons.get(button)));
        }
        else if (button == this.searchButton) {
            this.onBackButton();
        }
        else {
            super.func_146284_a(button);
        }
    }
}

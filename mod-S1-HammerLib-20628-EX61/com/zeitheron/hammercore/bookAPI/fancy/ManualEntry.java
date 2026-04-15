// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.item.crafting.Ingredient;
import java.util.List;
import com.zeitheron.hammercore.utils.web.URLLocation;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class ManualEntry
{
    public final String key;
    public final String category;
    public int color;
    public String[] parents;
    public String[] siblings;
    public final int displayColumn;
    public final int displayRow;
    public final Object icon_item;
    public final ResourceLocation icon_resource;
    private boolean isSpecial;
    private EnumEntryShape shape;
    private ManualPage[] pages;
    
    public ManualEntry(final String key, final String category) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_resource = null;
        this.icon_item = null;
        this.displayColumn = 0;
        this.displayRow = 0;
        final Random r = new Random((key + category).hashCode());
        final float red = 0.25f + r.nextFloat() * 0.75f;
        final float green = 0.25f + r.nextFloat() * 0.75f;
        final float blue = 0.25f + r.nextFloat() * 0.75f;
        this.setColor(ColorHelper.packRGB(red, green, blue));
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final ResourceLocation icon) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_resource = icon;
        this.icon_item = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final ItemStack icon) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = icon;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final URLLocation icon) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = icon;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final ItemStack... icons) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = icons;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final List<ItemStack> icons) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = icons;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final Ingredient icon) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = icon;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry(final String key, final String category, final int col, final int row, final String iconOreDict) {
        this.color = 16777215;
        this.parents = null;
        this.siblings = null;
        this.shape = EnumEntryShape.SQUARE;
        this.pages = null;
        this.key = key;
        this.category = category;
        this.icon_item = iconOreDict;
        this.icon_resource = null;
        this.displayColumn = col;
        this.displayRow = row;
    }
    
    public ManualEntry setSpecial() {
        this.isSpecial = true;
        return this;
    }
    
    public ManualEntry setParents(final String... par) {
        this.parents = par;
        return this;
    }
    
    public ManualEntry setPages(final ManualPage... par) {
        this.pages = par;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public ManualPage[] getPagesWrapped(final HCFontRenderer font, final int maxWidth, final int maxHeight) {
        final List<ManualPage> pages = new ArrayList<ManualPage>();
        for (final ManualPage page : this.getPagesRaw()) {
            page.addPage(font, maxWidth, maxHeight, pages);
        }
        return pages.toArray(new ManualPage[pages.size()]);
    }
    
    public boolean isVisibleTo(final EntityPlayer player) {
        return true;
    }
    
    public ManualPage[] getPagesRaw() {
        return this.pages;
    }
    
    public ManualEntry registerEntry() {
        ManualCategories.addEntry(this);
        return this;
    }
    
    public String getName() {
        return I18n.func_135052_a("hc.manual_name." + this.key, new Object[0]);
    }
    
    public String getText() {
        return I18n.func_135052_a("hc.manual_text." + this.key, new Object[0]);
    }
    
    public boolean isSpecial() {
        return this.isSpecial;
    }
    
    @Deprecated
    public eEntryShape getShape() {
        return eEntryShape.values()[this.shape.ordinal()];
    }
    
    @Deprecated
    public ManualEntry setShape(final eEntryShape shape) {
        return this.setShape(EnumEntryShape.values()[shape.ordinal()]);
    }
    
    public ManualEntry setShape(final EnumEntryShape shape) {
        this.shape = shape;
        return this;
    }
    
    public EnumEntryShape getEntryShape() {
        return this.shape;
    }
    
    public int getColor() {
        return this.color;
    }
    
    public ManualEntry setColor(final int color) {
        this.color = color;
        return this;
    }
    
    @Deprecated
    public enum eEntryShape
    {
        SQUARE, 
        ROUND, 
        HEX;
    }
    
    public enum EnumEntryShape
    {
        SQUARE, 
        ROUND, 
        HEX;
    }
}

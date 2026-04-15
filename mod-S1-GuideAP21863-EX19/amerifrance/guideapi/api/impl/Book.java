// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl;

import com.google.common.base.Joiner;
import org.apache.commons.lang3.builder.ToStringBuilder;
import amerifrance.guideapi.api.util.TextHelper;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.creativetab.CreativeTabs;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import java.util.List;

public class Book
{
    private static final String GUITEXLOC = "guideapi:textures/gui/";
    private List<CategoryAbstract> categories;
    private String title;
    private String header;
    private String itemName;
    private String author;
    private ResourceLocation pageTexture;
    private ResourceLocation outlineTexture;
    private boolean customModel;
    private Color color;
    private boolean spawnWithBook;
    private ResourceLocation registryName;
    private CreativeTabs creativeTab;
    
    @Deprecated
    public Book(final List<CategoryAbstract> categoryList, final String title, final String header, final String displayName, final String author, final ResourceLocation pageTexture, final ResourceLocation outlineTexture, final boolean customModel, final Color color, final boolean spawnWithBook, final ResourceLocation registryName, final CreativeTabs creativeTab) {
        this.categories = Lists.newArrayList();
        this.title = "item.GuideBook.name";
        this.header = this.title;
        this.itemName = this.title;
        this.pageTexture = new ResourceLocation("guideapi:textures/gui/book_colored.png");
        this.outlineTexture = new ResourceLocation("guideapi:textures/gui/book_greyscale.png");
        this.color = new Color(171, 70, 30);
        this.creativeTab = CreativeTabs.field_78026_f;
        this.categories = categoryList;
        this.title = title;
        this.header = header;
        this.itemName = displayName;
        this.author = author;
        this.pageTexture = pageTexture;
        this.outlineTexture = outlineTexture;
        this.customModel = customModel;
        this.color = color;
        this.spawnWithBook = spawnWithBook;
        this.registryName = registryName;
        this.creativeTab = creativeTab;
    }
    
    @Deprecated
    public Book() {
        this.categories = Lists.newArrayList();
        this.title = "item.GuideBook.name";
        this.header = this.title;
        this.itemName = this.title;
        this.pageTexture = new ResourceLocation("guideapi:textures/gui/book_colored.png");
        this.outlineTexture = new ResourceLocation("guideapi:textures/gui/book_greyscale.png");
        this.color = new Color(171, 70, 30);
        this.creativeTab = CreativeTabs.field_78026_f;
    }
    
    public List<CategoryAbstract> getCategoryList() {
        return this.categories;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getItemName() {
        return this.itemName;
    }
    
    public String getHeader() {
        return this.header;
    }
    
    public String getAuthor() {
        return this.author;
    }
    
    public ResourceLocation getPageTexture() {
        return this.pageTexture;
    }
    
    public ResourceLocation getOutlineTexture() {
        return this.outlineTexture;
    }
    
    public boolean hasCustomModel() {
        return this.customModel;
    }
    
    public Color getColor() {
        return this.color;
    }
    
    public boolean shouldSpawnWithBook() {
        return this.spawnWithBook;
    }
    
    public ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    public CreativeTabs getCreativeTab() {
        return this.creativeTab;
    }
    
    @Deprecated
    public String getDisplayName() {
        return this.itemName;
    }
    
    @Deprecated
    public String getWelcomeMessage() {
        return this.header;
    }
    
    @Deprecated
    public boolean isCustomModel() {
        return this.customModel;
    }
    
    @Deprecated
    public boolean isSpawnWithBook() {
        return this.spawnWithBook;
    }
    
    @Deprecated
    public void setCategoryList(final List<CategoryAbstract> categoryList) {
        this.categories = categoryList;
    }
    
    @Deprecated
    public void setTitle(final String title) {
        this.title = title;
    }
    
    @Deprecated
    public void setWelcomeMessage(final String header) {
        this.header = header;
    }
    
    @Deprecated
    public void setDisplayName(final String displayName) {
        this.itemName = displayName;
    }
    
    @Deprecated
    public void setAuthor(final String author) {
        this.author = author;
    }
    
    @Deprecated
    public void setSpawnWithBook(final boolean spawnWithBook) {
        this.spawnWithBook = spawnWithBook;
    }
    
    @Deprecated
    public void setPageTexture(final ResourceLocation pageTexture) {
        this.pageTexture = pageTexture;
    }
    
    @Deprecated
    public void setOutlineTexture(final ResourceLocation outlineTexture) {
        this.outlineTexture = outlineTexture;
    }
    
    @Deprecated
    public void setCustomModel(final boolean customModel) {
        this.customModel = customModel;
    }
    
    @Deprecated
    public void setColor(final Color color) {
        this.color = color;
    }
    
    @Deprecated
    public void setRegistryName(final ResourceLocation registryName) {
        this.registryName = registryName;
    }
    
    @Deprecated
    public void setCreativeTab(final CreativeTabs creativeTab) {
        this.creativeTab = creativeTab;
    }
    
    @Deprecated
    public void addCategory(final CategoryAbstract category) {
        this.categories.add(category);
    }
    
    @Deprecated
    public void removeCategory(final CategoryAbstract category) {
        this.categories.remove(category);
    }
    
    @Deprecated
    public void addCategoryList(final List<CategoryAbstract> categories) {
        this.categories.addAll(categories);
    }
    
    @Deprecated
    public void removeCategoryList(final List<CategoryAbstract> categories) {
        this.categories.removeAll(categories);
    }
    
    @Deprecated
    public String getLocalizedBookTitle() {
        return TextHelper.localizeEffect(this.getTitle(), new Object[0]);
    }
    
    @Deprecated
    public String getLocalizedWelcomeMessage() {
        return TextHelper.localizeEffect(this.getHeader(), new Object[0]);
    }
    
    @Deprecated
    public String getLocalizedDisplayName() {
        return TextHelper.localize(this.getDisplayName(), new Object[0]);
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder((Object)this).append("categoryList", (Object)Joiner.on(", ").join((Iterable)this.categories)).append("title", (Object)this.title).append("header", (Object)this.header).append("itemName", (Object)this.itemName).append("author", (Object)this.author).append("pageTexture", (Object)this.pageTexture).append("outlineTexture", (Object)this.outlineTexture).append("customModel", this.customModel).append("color", (Object)this.color).append("spawnWithBook", this.spawnWithBook).append("registryName", (Object)this.registryName).append("creativeTab", (Object)this.creativeTab).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Book book = (Book)o;
        return this.getRegistryName().equals((Object)book.getRegistryName());
    }
    
    @Override
    public int hashCode() {
        return this.getRegistryName().hashCode();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import net.minecraft.creativetab.CreativeTabs;
import java.awt.Color;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class BookBinder
{
    private final ResourceLocation registryName;
    private final List<CategoryAbstract> categories;
    private String guideTitle;
    private String header;
    private String itemName;
    private String author;
    private ResourceLocation pageTexture;
    private ResourceLocation outlineTexture;
    private boolean hasCustomModel;
    private Color color;
    private boolean spawnWithBook;
    private CreativeTabs creativeTab;
    
    public BookBinder(final ResourceLocation registryName) {
        this.categories = Lists.newArrayList();
        this.guideTitle = "item.guideapi.book.name";
        this.pageTexture = new ResourceLocation("guideapi", "textures/gui/book_colored.png");
        this.outlineTexture = new ResourceLocation("guideapi", "textures/gui/book_greyscale.png");
        this.color = new Color(171, 70, 30);
        this.creativeTab = CreativeTabs.field_78026_f;
        this.registryName = registryName;
    }
    
    public BookBinder addCategory(final CategoryAbstract category) {
        this.categories.add(category);
        return this;
    }
    
    public BookBinder setGuideTitle(final String guideTitle) {
        this.guideTitle = guideTitle;
        return this;
    }
    
    public BookBinder setHeader(final String header) {
        this.header = header;
        return this;
    }
    
    public BookBinder setItemName(final String itemName) {
        this.itemName = itemName;
        return this;
    }
    
    public BookBinder setAuthor(final String author) {
        this.author = author;
        return this;
    }
    
    public BookBinder setPageTexture(final ResourceLocation pageTexture) {
        this.pageTexture = pageTexture;
        return this;
    }
    
    public BookBinder setOutlineTexture(final ResourceLocation outlineTexture) {
        this.outlineTexture = outlineTexture;
        return this;
    }
    
    public BookBinder setHasCustomModel() {
        this.hasCustomModel = true;
        return this;
    }
    
    public BookBinder setColor(final Color color) {
        this.color = color;
        return this;
    }
    
    public BookBinder setColor(final int color) {
        return this.setColor(new Color(color));
    }
    
    public BookBinder setSpawnWithBook() {
        this.spawnWithBook = true;
        return this;
    }
    
    public BookBinder setCreativeTab(final CreativeTabs creativeTab) {
        this.creativeTab = creativeTab;
        return this;
    }
    
    public Book build() {
        if (Strings.isNullOrEmpty(this.author)) {
            this.author = Loader.instance().getIndexedModList().getOrDefault(this.registryName.func_110624_b(), Loader.instance().getMinecraftModContainer()).getName();
        }
        if (this.header == null) {
            this.header = this.guideTitle;
        }
        if (this.itemName == null) {
            this.itemName = this.guideTitle.substring(5);
        }
        return new Book(this.categories, this.guideTitle, this.header, this.itemName, this.author, this.pageTexture, this.outlineTexture, this.hasCustomModel, this.color, this.spawnWithBook, this.registryName, this.creativeTab);
    }
}

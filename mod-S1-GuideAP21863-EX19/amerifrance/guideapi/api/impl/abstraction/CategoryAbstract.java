// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl.abstraction;

import amerifrance.guideapi.gui.GuiHome;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderItem;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.Book;
import com.google.common.collect.Lists;
import amerifrance.guideapi.api.util.TextHelper;
import java.util.Iterator;
import java.util.List;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public abstract class CategoryAbstract
{
    public final Map<ResourceLocation, EntryAbstract> entries;
    public final String name;
    private String keyBase;
    
    public CategoryAbstract(final Map<ResourceLocation, EntryAbstract> entries, final String name) {
        this.entries = entries;
        this.name = name;
    }
    
    public CategoryAbstract(final String name) {
        this(Maps.newLinkedHashMap(), name);
    }
    
    public void addEntry(final ResourceLocation key, final EntryAbstract entry) {
        this.entries.put(key, entry);
    }
    
    public void addEntry(final String key, final EntryAbstract entry) {
        if (Strings.isNullOrEmpty(this.keyBase)) {
            throw new RuntimeException("keyBase in category with name '" + this.name + "' must be set.");
        }
        this.addEntry(new ResourceLocation(this.keyBase, key), entry);
    }
    
    public void removeEntry(final ResourceLocation key) {
        this.entries.remove(key);
    }
    
    public void addEntries(final Map<ResourceLocation, EntryAbstract> entries) {
        this.entries.putAll(entries);
    }
    
    public void removeEntries(final List<ResourceLocation> keys) {
        for (final ResourceLocation key : keys) {
            if (this.entries.containsKey(key)) {
                this.entries.remove(key);
            }
        }
    }
    
    public EntryAbstract getEntry(final ResourceLocation key) {
        return this.entries.get(key);
    }
    
    public EntryAbstract getEntry(final String key) {
        if (Strings.isNullOrEmpty(this.keyBase)) {
            throw new RuntimeException("keyBase in category with name '" + this.name + "' must be set.");
        }
        return this.getEntry(new ResourceLocation(this.keyBase, key));
    }
    
    public CategoryAbstract withKeyBase(final String keyBase) {
        this.keyBase = keyBase;
        return this;
    }
    
    public String getLocalizedName() {
        return TextHelper.localizeEffect(this.name, new Object[0]);
    }
    
    public List<String> getTooltip() {
        return Lists.newArrayList((Object[])new String[] { this.getLocalizedName() });
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void draw(final Book p0, final int p1, final int p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final boolean p8, final RenderItem p9);
    
    @SideOnly(Side.CLIENT)
    public abstract void drawExtras(final Book p0, final int p1, final int p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final boolean p8, final RenderItem p9);
    
    public abstract boolean canSee(final EntityPlayer p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    public abstract void onLeftClicked(final Book p0, final int p1, final int p2, final EntityPlayer p3, final ItemStack p4);
    
    @SideOnly(Side.CLIENT)
    public abstract void onRightClicked(final Book p0, final int p1, final int p2, final EntityPlayer p3, final ItemStack p4);
    
    @SideOnly(Side.CLIENT)
    public abstract void onInit(final Book p0, final GuiHome p1, final EntityPlayer p2, final ItemStack p3);
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CategoryAbstract that = (CategoryAbstract)o;
        Label_0064: {
            if (this.entries != null) {
                if (this.entries.equals(that.entries)) {
                    break Label_0064;
                }
            }
            else if (that.entries == null) {
                break Label_0064;
            }
            return false;
        }
        if (this.name != null) {
            if (this.name.equals(that.name)) {
                return true;
            }
        }
        else if (that.name == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.entries != null) ? this.entries.hashCode() : 0;
        result = 31 * result + ((this.name != null) ? this.name.hashCode() : 0);
        return result;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class LexiconCategory implements Comparable<LexiconCategory>
{
    private static int count;
    public final String unlocalizedName;
    public final List<LexiconEntry> entries;
    private final int sortingId;
    private ResourceLocation icon;
    private int priority;
    
    public LexiconCategory(final String unlocalizedName) {
        this.entries = new ArrayList<LexiconEntry>();
        this.priority = 5;
        this.unlocalizedName = unlocalizedName;
        this.sortingId = LexiconCategory.count;
        ++LexiconCategory.count;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public LexiconCategory setPriority(final int priority) {
        this.priority = priority;
        return this;
    }
    
    public int getSortingPriority() {
        return this.priority;
    }
    
    public final int getSortingId() {
        return this.sortingId;
    }
    
    public LexiconCategory setIcon(final ResourceLocation icon) {
        this.icon = icon;
        return this;
    }
    
    public ResourceLocation getIcon() {
        return this.icon;
    }
    
    @Override
    public int compareTo(@Nonnull final LexiconCategory category) {
        return (this.priority == category.priority) ? (this.sortingId - category.sortingId) : (category.priority - this.priority);
    }
    
    public boolean isVisible(final ItemStack stack) {
        return true;
    }
    
    static {
        LexiconCategory.count = 0;
    }
}

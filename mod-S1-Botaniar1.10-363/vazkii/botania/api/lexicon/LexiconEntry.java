// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.util.text.translation.I18n;
import java.util.Collection;
import java.util.Arrays;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import java.util.List;

public class LexiconEntry implements Comparable<LexiconEntry>
{
    public final String unlocalizedName;
    public final LexiconCategory category;
    private KnowledgeType type;
    public final List<LexiconPage> pages;
    private boolean priority;
    private ItemStack icon;
    private final List<ItemStack> extraDisplayedRecipes;
    
    public LexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        this.type = BotaniaAPI.basicKnowledge;
        this.pages = new ArrayList<LexiconPage>();
        this.priority = false;
        this.icon = ItemStack.field_190927_a;
        this.extraDisplayedRecipes = new ArrayList<ItemStack>();
        this.unlocalizedName = unlocalizedName;
        this.category = category;
    }
    
    public LexiconEntry setPriority() {
        this.priority = true;
        return this;
    }
    
    public LexiconEntry setKnowledgeType(final KnowledgeType type) {
        this.type = type;
        return this;
    }
    
    public KnowledgeType getKnowledgeType() {
        return this.type;
    }
    
    public void setIcon(final ItemStack stack) {
        this.icon = stack;
    }
    
    public ItemStack getIcon() {
        return this.icon;
    }
    
    public boolean isPriority() {
        return this.priority;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public String getTagline() {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isVisible() {
        return true;
    }
    
    public LexiconEntry setLexiconPages(final LexiconPage... pages) {
        this.pages.addAll(Arrays.asList(pages));
        for (int i = 0; i < this.pages.size(); ++i) {
            final LexiconPage page = this.pages.get(i);
            if (!page.skipRegistry) {
                page.onPageAdded(this, i);
            }
        }
        return this;
    }
    
    public String getWebLink() {
        return null;
    }
    
    public void addPage(final LexiconPage page) {
        this.pages.add(page);
    }
    
    public final String getNameForSorting() {
        return (this.priority ? 0 : 1) + I18n.func_74838_a(this.getUnlocalizedName());
    }
    
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        for (final LexiconPage page : this.pages) {
            final ArrayList<ItemStack> itemsAddedThisPage = new ArrayList<ItemStack>();
        Label_0057:
            for (final ItemStack s : page.getDisplayedRecipes()) {
            Label_0196:
                while (true) {
                    for (final ItemStack s2 : itemsAddedThisPage) {
                        if (s2.func_77973_b() == s.func_77973_b()) {
                            continue Label_0057;
                        }
                    }
                    for (final ItemStack s2 : list) {
                        if (s2.func_77969_a(s) && ItemStack.func_77970_a(s2, s)) {
                            continue Label_0196;
                        }
                    }
                    itemsAddedThisPage.add(s);
                    list.add(s);
                    continue Label_0196;
                }
            }
        }
        list.addAll(this.extraDisplayedRecipes);
        return list;
    }
    
    public void addExtraDisplayedRecipe(final ItemStack stack) {
        this.extraDisplayedRecipes.add(stack);
    }
    
    @Override
    public int compareTo(@Nonnull final LexiconEntry o) {
        return this.getNameForSorting().compareTo(o.getNameForSorting());
    }
}

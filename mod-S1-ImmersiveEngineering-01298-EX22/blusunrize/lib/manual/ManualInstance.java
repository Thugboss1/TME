// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import blusunrize.lib.manual.gui.GuiManual;
import com.google.common.collect.Maps;
import java.util.HashMap;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.client.gui.FontRenderer;

public abstract class ManualInstance
{
    public FontRenderer fontRenderer;
    public String texture;
    public ArrayListMultimap<String, ManualEntry> manualContents;
    public HashMap<Integer, ManualLink> itemLinks;
    
    public ManualInstance(final FontRenderer fontRenderer, final String texture) {
        this.manualContents = (ArrayListMultimap<String, ManualEntry>)ArrayListMultimap.create();
        this.itemLinks = Maps.newHashMap();
        this.fontRenderer = fontRenderer;
        this.texture = texture;
    }
    
    public abstract String getManualName();
    
    public abstract String[] getSortedCategoryList();
    
    public abstract String formatCategoryName(final String p0);
    
    public abstract String formatEntryName(final String p0);
    
    public abstract String formatEntrySubtext(final String p0);
    
    public abstract String formatLink(final ManualLink p0);
    
    public abstract String formatText(final String p0);
    
    public abstract boolean showCategoryInList(final String p0);
    
    public abstract boolean showEntryInList(final ManualEntry p0);
    
    public abstract int getTitleColour();
    
    public abstract int getSubTitleColour();
    
    public abstract int getTextColour();
    
    public abstract int getHighlightColour();
    
    public abstract int getPagenumberColour();
    
    public abstract boolean allowGuiRescale();
    
    public abstract boolean improveReadability();
    
    public void openManual() {
    }
    
    public void closeManual() {
    }
    
    public void openEntry(final String entry) {
    }
    
    public void titleRenderPre() {
    }
    
    public void titleRenderPost() {
    }
    
    public void entryRenderPre() {
    }
    
    public void entryRenderPost() {
    }
    
    public void tooltipRenderPre() {
    }
    
    public void tooltipRenderPost() {
    }
    
    public GuiManual getGui() {
        if (GuiManual.activeManual != null && GuiManual.activeManual.getManual() == this) {
            return GuiManual.activeManual;
        }
        return new GuiManual(this, this.texture);
    }
    
    public void addEntry(final String name, final String category, final IManualPage... pages) {
        this.manualContents.put((Object)category, (Object)new ManualEntry(name, category, pages));
    }
    
    public ManualEntry getEntry(final String name) {
        for (final ManualEntry e : this.manualContents.values()) {
            if (e.name.equalsIgnoreCase(name)) {
                return e;
            }
        }
        return null;
    }
    
    public void indexRecipes() {
        this.itemLinks.clear();
        for (final ManualEntry entry : this.manualContents.values()) {
            int iP = 0;
            for (final IManualPage p : entry.getPages()) {
                p.recalculateCraftingRecipes();
                for (final ItemStack s : p.getProvidedRecipes()) {
                    this.itemLinks.put(this.getItemHash(s), new ManualLink(entry.getName(), iP));
                }
                ++iP;
            }
        }
    }
    
    public ManualLink getManualLink(final ItemStack stack) {
        final int hash = this.getItemHash(stack);
        return this.itemLinks.get(hash);
    }
    
    int getItemHash(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        int ret = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)stack.func_77973_b()).hashCode();
        if (stack.func_77981_g()) {
            ret = ret * 31 + stack.func_77960_j();
        }
        if (stack.func_77942_o()) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (!nbt.func_82582_d()) {
                ret = ret * 31 + nbt.hashCode();
            }
        }
        return ret;
    }
    
    public static class ManualEntry
    {
        String name;
        String category;
        IManualPage[] pages;
        
        public ManualEntry(final String name, final String category, final IManualPage... pages) {
            this.name = name;
            this.category = category;
            this.pages = pages;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getCategory() {
            return this.category;
        }
        
        public IManualPage[] getPages() {
            return this.pages;
        }
        
        public void setPages(final IManualPage[] pages) {
            this.pages = pages;
        }
    }
    
    public static class ManualLink
    {
        private final String key;
        private final int page;
        
        public ManualLink(final String key, final int page) {
            this.key = key;
            this.page = page;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public int getPage() {
            return this.page;
        }
        
        public void changePage(final GuiManual guiManual) {
            guiManual.previousSelectedEntry.push(guiManual.getSelectedEntry());
            guiManual.setSelectedEntry(this.key);
            guiManual.page = this.page;
            guiManual.func_73866_w_();
        }
    }
}

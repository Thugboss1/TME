// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import javax.annotation.Nonnull;
import appeng.integration.Integrations;
import java.util.Iterator;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import appeng.api.config.SortOrder;
import appeng.util.ItemSorters;
import appeng.api.config.SortDir;
import appeng.util.Platform;
import java.util.regex.Pattern;
import appeng.api.config.YesNo;
import appeng.api.config.SearchBoxMode;
import appeng.api.config.ViewItems;
import appeng.api.config.Settings;
import appeng.core.AEConfig;
import appeng.items.storage.ItemViewCell;
import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.util.prioritylist.IPartitionList;
import appeng.client.gui.widgets.ISortSource;
import appeng.client.gui.widgets.IScrollSource;
import java.util.ArrayList;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;

public class ItemRepo
{
    private final IItemList<IAEItemStack> list;
    private final ArrayList<IAEItemStack> view;
    private final IScrollSource src;
    private final ISortSource sortSrc;
    private int rowSize;
    private String searchString;
    private IPartitionList<IAEItemStack> myPartitionList;
    private String innerSearch;
    private boolean hasPower;
    
    public ItemRepo(final IScrollSource src, final ISortSource sortSrc) {
        this.list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.view = new ArrayList<IAEItemStack>();
        this.rowSize = 9;
        this.searchString = "";
        this.innerSearch = "";
        this.src = src;
        this.sortSrc = sortSrc;
    }
    
    public IAEItemStack getReferenceItem(int idx) {
        idx += this.src.getCurrentScroll() * this.rowSize;
        if (idx >= this.view.size()) {
            return null;
        }
        return this.view.get(idx);
    }
    
    void setSearch(final String search) {
        this.searchString = ((search == null) ? "" : search);
    }
    
    public void postUpdate(final IAEItemStack is) {
        final IAEItemStack st = this.list.findPrecise(is);
        if (st != null) {
            st.reset();
            st.add(is);
        }
        else {
            this.list.add(is);
        }
    }
    
    public void setViewCell(final ItemStack[] list) {
        this.myPartitionList = ItemViewCell.createFilter(list);
        this.updateView();
    }
    
    public void updateView() {
        this.view.clear();
        this.view.ensureCapacity(this.list.size());
        final Enum viewMode = this.sortSrc.getSortDisplay();
        final Enum searchMode = AEConfig.instance().getConfigManager().getSetting(Settings.SEARCH_MODE);
        final boolean needsZeroCopy = viewMode == ViewItems.CRAFTABLE;
        if (searchMode == SearchBoxMode.JEI_AUTOSEARCH || searchMode == SearchBoxMode.JEI_MANUAL_SEARCH || searchMode == SearchBoxMode.JEI_AUTOSEARCH_KEEP || searchMode == SearchBoxMode.JEI_MANUAL_SEARCH_KEEP) {
            this.updateJEI(this.searchString);
        }
        this.innerSearch = this.searchString;
        final boolean terminalSearchToolTips = AEConfig.instance().getConfigManager().getSetting(Settings.SEARCH_TOOLTIPS) != YesNo.NO;
        boolean searchMod = false;
        if (this.innerSearch.startsWith("@")) {
            searchMod = true;
            this.innerSearch = this.innerSearch.substring(1);
        }
        Pattern m = null;
        try {
            m = Pattern.compile(this.innerSearch.toLowerCase(), 2);
        }
        catch (final Throwable ignore) {
            try {
                m = Pattern.compile(Pattern.quote(this.innerSearch.toLowerCase()), 2);
            }
            catch (final Throwable __) {
                return;
            }
        }
        boolean notDone = false;
        for (IAEItemStack is : this.list) {
            if (this.myPartitionList != null && !this.myPartitionList.isListed(is)) {
                continue;
            }
            if (viewMode == ViewItems.CRAFTABLE && !is.isCraftable()) {
                continue;
            }
            if (viewMode == ViewItems.STORED && is.getStackSize() == 0L) {
                continue;
            }
            final String dspName = searchMod ? Platform.getModId(is) : Platform.getItemDisplayName(is);
            boolean foundMatchingItemStack = false;
            notDone = true;
            if (m.matcher(dspName.toLowerCase()).find()) {
                notDone = false;
                foundMatchingItemStack = true;
            }
            if (terminalSearchToolTips && notDone && !searchMod) {
                final List<String> tooltip = Platform.getTooltip(is);
                for (final String line : tooltip) {
                    if (m.matcher(line).find()) {
                        foundMatchingItemStack = true;
                        notDone = false;
                        break;
                    }
                }
            }
            if (!foundMatchingItemStack) {
                continue;
            }
            if (needsZeroCopy) {
                is = is.copy();
                is.setStackSize(0L);
            }
            this.view.add(is);
        }
        final Enum SortBy = this.sortSrc.getSortBy();
        final Enum SortDir = this.sortSrc.getSortDir();
        ItemSorters.setDirection((SortDir)SortDir);
        ItemSorters.init();
        if (SortBy == SortOrder.MOD) {
            Collections.sort(this.view, ItemSorters.CONFIG_BASED_SORT_BY_MOD);
        }
        else if (SortBy == SortOrder.AMOUNT) {
            Collections.sort(this.view, ItemSorters.CONFIG_BASED_SORT_BY_SIZE);
        }
        else if (SortBy == SortOrder.INVTWEAKS) {
            Collections.sort(this.view, ItemSorters.CONFIG_BASED_SORT_BY_INV_TWEAKS);
        }
        else {
            Collections.sort(this.view, ItemSorters.CONFIG_BASED_SORT_BY_NAME);
        }
    }
    
    private void updateJEI(final String filter) {
        Integrations.jei().setSearchText(filter);
    }
    
    public int size() {
        return this.view.size();
    }
    
    public void clear() {
        this.list.resetStatus();
    }
    
    public boolean hasPower() {
        return this.hasPower;
    }
    
    public void setPower(final boolean hasPower) {
        this.hasPower = hasPower;
    }
    
    public int getRowSize() {
        return this.rowSize;
    }
    
    public void setRowSize(final int rowSize) {
        this.rowSize = rowSize;
    }
    
    public String getSearchString() {
        return this.searchString;
    }
    
    public void setSearchString(@Nonnull final String searchString) {
        this.searchString = searchString;
    }
}

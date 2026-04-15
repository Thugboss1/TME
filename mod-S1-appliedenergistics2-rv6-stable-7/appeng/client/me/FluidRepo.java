// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import appeng.api.config.SortOrder;
import appeng.fluids.util.FluidSorters;
import appeng.api.config.SortDir;
import appeng.util.Platform;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import appeng.core.AEConfig;
import appeng.api.config.ViewItems;
import java.util.regex.Pattern;
import appeng.api.AEApi;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.util.prioritylist.IPartitionList;
import appeng.client.gui.widgets.ISortSource;
import appeng.client.gui.widgets.IScrollSource;
import java.util.ArrayList;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.data.IItemList;

public class FluidRepo
{
    private final IItemList<IAEFluidStack> list;
    private final ArrayList<IAEFluidStack> view;
    private final IScrollSource src;
    private final ISortSource sortSrc;
    private int rowSize;
    private String searchString;
    private IPartitionList<IAEFluidStack> myPartitionList;
    private boolean hasPower;
    
    public FluidRepo(final IScrollSource src, final ISortSource sortSrc) {
        this.list = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
        this.view = new ArrayList<IAEFluidStack>();
        this.rowSize = 9;
        this.searchString = "";
        this.src = src;
        this.sortSrc = sortSrc;
    }
    
    public void updateView() {
        this.view.clear();
        this.view.ensureCapacity(this.list.size());
        String innerSearch = this.searchString;
        boolean searchMod = false;
        if (innerSearch.startsWith("@")) {
            searchMod = true;
            innerSearch = innerSearch.substring(1);
        }
        Pattern m;
        try {
            m = Pattern.compile(innerSearch.toLowerCase(), 2);
        }
        catch (final Exception ignore1) {
            try {
                m = Pattern.compile(Pattern.quote(innerSearch.toLowerCase()), 2);
            }
            catch (final Exception ignore2) {
                return;
            }
        }
        final Enum viewMode = this.sortSrc.getSortDisplay();
        final boolean needsZeroCopy = viewMode == ViewItems.CRAFTABLE;
        final boolean terminalSearchToolTips = AEConfig.instance().getConfigManager().getSetting(Settings.SEARCH_TOOLTIPS) != YesNo.NO;
        boolean notDone = false;
        for (IAEFluidStack fs : this.list) {
            if (this.myPartitionList != null && !this.myPartitionList.isListed(fs)) {
                continue;
            }
            if (viewMode == ViewItems.CRAFTABLE && !fs.isCraftable()) {
                continue;
            }
            if (viewMode == ViewItems.STORED && fs.getStackSize() == 0L) {
                continue;
            }
            final String dspName = searchMod ? Platform.getModId(fs) : Platform.getFluidDisplayName(fs);
            boolean foundMatchingFluidStack = false;
            notDone = true;
            if (m.matcher(dspName.toLowerCase()).find()) {
                notDone = false;
                foundMatchingFluidStack = true;
            }
            if (terminalSearchToolTips && notDone && !searchMod) {
                final List<String> tooltip = Platform.getTooltip(fs);
                for (final String line : tooltip) {
                    if (m.matcher(line).find()) {
                        foundMatchingFluidStack = true;
                        break;
                    }
                }
            }
            if (!foundMatchingFluidStack) {
                continue;
            }
            if (needsZeroCopy) {
                fs = fs.copy();
                fs.setStackSize(0L);
            }
            this.view.add(fs);
        }
        final Enum sortBy = this.sortSrc.getSortBy();
        final Enum sortDir = this.sortSrc.getSortDir();
        FluidSorters.setDirection((SortDir)sortDir);
        if (sortBy == SortOrder.MOD) {
            Collections.sort(this.view, FluidSorters.CONFIG_BASED_SORT_BY_MOD);
        }
        else if (sortBy == SortOrder.AMOUNT) {
            Collections.sort(this.view, FluidSorters.CONFIG_BASED_SORT_BY_SIZE);
        }
        else {
            Collections.sort(this.view, FluidSorters.CONFIG_BASED_SORT_BY_NAME);
        }
    }
    
    public void postUpdate(final IAEFluidStack is) {
        final IAEFluidStack st = this.list.findPrecise(is);
        if (st != null) {
            st.reset();
            st.add(is);
        }
        else {
            this.list.add(is);
        }
    }
    
    public IAEFluidStack getReferenceFluid(int idx) {
        idx += this.src.getCurrentScroll() * this.rowSize;
        if (idx >= this.view.size()) {
            return null;
        }
        return this.view.get(idx);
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

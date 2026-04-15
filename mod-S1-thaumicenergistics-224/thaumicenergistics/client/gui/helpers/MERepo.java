// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.helpers;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumicenergistics.util.TCUtil;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.data.IAEItemStack;
import java.util.Iterator;
import java.util.List;
import appeng.util.Platform;
import java.util.stream.Stream;
import thaumicenergistics.api.config.PrefixSetting;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.regex.PatternSyntaxException;
import java.util.regex.Pattern;
import thaumicenergistics.api.ThEApi;
import thaumicenergistics.util.AEUtil;
import appeng.api.storage.IStorageChannel;
import appeng.api.config.SortOrder;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import java.util.ArrayList;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEStack;

public class MERepo<T extends IAEStack<T>>
{
    private IItemList<T> list;
    private ArrayList<T> view;
    private String searchString;
    private ViewItems viewMode;
    private SortDir sortDir;
    private SortOrder sortOrder;
    private GuiScrollBar scrollBar;
    private int rowSize;
    
    public MERepo(final Class<? extends IStorageChannel<T>> clazz) {
        this.view = new ArrayList<T>();
        this.searchString = "";
        this.rowSize = 9;
        this.list = AEUtil.getList(clazz);
        this.viewMode = ViewItems.ALL;
        this.sortDir = SortDir.ASCENDING;
        this.sortOrder = SortOrder.NAME;
    }
    
    public void updateView() {
        this.view.clear();
        this.view.ensureCapacity(this.list.size());
        String search = this.searchString;
        boolean sbm = false;
        boolean sba = false;
        boolean searchSpecific = false;
        final PrefixSetting modSearchSetting = ThEApi.instance().config().modSearchSetting();
        final PrefixSetting aspectSearchSetting = ThEApi.instance().config().aspectSearchSetting();
        switch (modSearchSetting) {
            case ENABLED: {
                sbm = true;
            }
            case REQUIRE_PREFIX: {
                if (!search.startsWith(ThEApi.instance().config().modSearchPrefix())) {
                    break;
                }
                search = search.substring(ThEApi.instance().config().modSearchPrefix().length());
                searchSpecific = true;
                sbm = true;
                break;
            }
        }
        if (!searchSpecific) {
            switch (aspectSearchSetting) {
                case ENABLED: {
                    sba = true;
                }
                case REQUIRE_PREFIX: {
                    if (!search.startsWith(ThEApi.instance().config().aspectSearchPrefix())) {
                        break;
                    }
                    search = search.substring(ThEApi.instance().config().aspectSearchPrefix().length());
                    searchSpecific = true;
                    sba = true;
                    sbm = false;
                    break;
                }
            }
        }
        Pattern pattern;
        try {
            pattern = Pattern.compile(search, 2);
        }
        catch (final PatternSyntaxException ignored) {
            try {
                pattern = Pattern.compile(Pattern.quote(search), 2);
            }
            catch (final PatternSyntaxException ignored2) {
                return;
            }
        }
        final Pattern p = pattern;
        final boolean searchByMod = sbm;
        final boolean searchByAspect = sba;
        Stream<T> stream = StreamSupport.stream((Spliterator<T>)this.list.spliterator(), false);
        stream = stream.filter(t -> this.getViewMode() != ViewItems.CRAFTABLE || t.isCraftable() || this.getViewMode() != ViewItems.STORED || t.getStackSize() != 0L);
        if (searchSpecific) {
            if (searchByAspect) {
                stream = stream.filter(t -> this.searchAspects(t, p));
            }
            else if (searchByMod) {
                stream = stream.filter(t -> this.searchMod(t, p));
            }
        }
        else {
            stream = stream.filter(t -> {
                if (searchByAspect && this.searchAspects(t, p)) {
                    return true;
                }
                else if (searchByMod && this.searchMod(t, p)) {
                    return true;
                }
                else {
                    return this.searchName(t, p) || this.searchTooltip(t, p);
                }
            });
        }
        stream.forEach(t -> {
            final T stack = (T)t.copy();
            if (this.getViewMode().equals((Object)ViewItems.CRAFTABLE)) {
                if (!stack.isCraftable()) {
                    return;
                }
                else {
                    stack.setStackSize(0L);
                }
            }
            else if (this.getViewMode().equals((Object)ViewItems.STORED) && stack.getStackSize() < 1L) {
                return;
            }
            this.view.add(stack);
            return;
        });
        if (this.sortOrder == SortOrder.MOD) {
            this.sortByMod();
        }
        if (this.sortOrder == SortOrder.NAME) {
            this.sortByName();
        }
        if (this.sortOrder == SortOrder.AMOUNT) {
            this.sortByCount();
        }
        if (this.getScrollBar() != null) {
            if (this.view.size() <= this.getRowSize() * 6) {
                this.getScrollBar().setRows(6);
                this.getScrollBar().click(this.scrollBar.getY());
            }
            else {
                this.getScrollBar().setRows((int)Math.ceil(this.view.size() * this.getRowSize()));
            }
        }
    }
    
    public void postUpdate(final T stack) {
        final T existing = (T)this.list.findPrecise((IAEStack)stack);
        if (existing != null) {
            existing.reset();
            existing.add((IAEStack)stack);
        }
        else {
            this.list.add((IAEStack)stack);
        }
    }
    
    public T getReferenceStack(int i) {
        final int scroll = (int)Math.max(Math.min(this.scrollBar.getCurrentPosition(), Math.ceil(this.view.size() / (double)this.rowSize)), 0.0);
        i += scroll * this.rowSize;
        if (i < this.view.size()) {
            return this.view.get(i);
        }
        return null;
    }
    
    public int size() {
        return this.view.size();
    }
    
    public void clear() {
        this.list.resetStatus();
    }
    
    public void setScrollBar(final GuiScrollBar scrollBar) {
        this.scrollBar = scrollBar;
    }
    
    public GuiScrollBar getScrollBar() {
        return this.scrollBar;
    }
    
    public void setRowSize(final int rowSize) {
        this.rowSize = rowSize;
    }
    
    public int getRowSize() {
        return this.rowSize;
    }
    
    public void setSearchString(final String searchString) {
        this.searchString = searchString;
    }
    
    public String getSearchString() {
        return this.searchString;
    }
    
    public void setViewMode(final ViewItems view) {
        this.viewMode = view;
    }
    
    public ViewItems getViewMode() {
        return this.viewMode;
    }
    
    public SortDir getSortDir() {
        return this.sortDir;
    }
    
    public void setSortDir(final SortDir sortDir) {
        this.sortDir = sortDir;
    }
    
    public SortOrder getSortOrder() {
        return this.sortOrder;
    }
    
    public void setSortOrder(final SortOrder sortOrder) {
        this.sortOrder = sortOrder;
    }
    
    private boolean searchName(final T stack, final Pattern p) {
        return p.matcher(Platform.getItemDisplayName((Object)stack)).find();
    }
    
    private boolean searchTooltip(final T stack, final Pattern p) {
        final List<String> tooltip = Platform.getTooltip((Object)stack);
        for (final String line : tooltip) {
            if (p.matcher(line).find()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean searchMod(final T stack, final Pattern p) {
        if (stack instanceof IAEItemStack) {
            return p.matcher(Platform.getModId((IAEItemStack)stack)).find();
        }
        return !(stack instanceof IAEFluidStack) || p.matcher(Platform.getModId((IAEFluidStack)stack)).find();
    }
    
    private boolean searchAspects(final T stack, final Pattern p) {
        final AspectList aspects = TCUtil.getItemAspects(stack.asItemStackRepresentation());
        if (aspects == null || aspects.size() < 1) {
            return false;
        }
        final Pattern pf = p;
        final Stream<Aspect> stream = aspects.aspects.keySet().stream();
        return stream.anyMatch(aspect -> pf.matcher(aspect.getName()).find());
    }
    
    private int checkSortDir(final int i) {
        return (this.getSortDir() == SortDir.ASCENDING) ? i : (-i);
    }
    
    private void sortByName() {
        this.view.sort((o1, o2) -> this.checkSortDir(AEUtil.getDisplayName(o1).compareToIgnoreCase(AEUtil.getDisplayName(o2))));
    }
    
    private void sortByMod() {
        this.view.sort((o1, o2) -> {
            int i = AEUtil.getModID(o1).compareToIgnoreCase(AEUtil.getModID(o2));
            if (i == 0) {
                i = AEUtil.getDisplayName(o1).compareToIgnoreCase(AEUtil.getDisplayName(o2));
            }
            return this.checkSortDir(i);
        });
    }
    
    private void sortByCount() {
        this.view.sort((o1, o2) -> this.checkSortDir(Long.compare(AEUtil.getStackSize(o2), AEUtil.getStackSize(o1))));
    }
}

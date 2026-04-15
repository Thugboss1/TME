// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.util.Map;
import codechicken.nei.util.ItemInfo;
import codechicken.nei.util.helper.GuiHelper;
import codechicken.nei.jei.EnumItemBrowser;
import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.lib.gui.GuiScrollSlot;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import java.util.Collections;
import java.util.TreeMap;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.regex.Pattern;
import codechicken.lib.item.filtering.IItemFilter;
import codechicken.nei.util.NEIClientUtils;
import java.awt.Point;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.LayoutManager;
import codechicken.nei.api.API;
import net.minecraft.nbt.NBTBase;
import java.util.List;
import codechicken.nei.util.LogHelper;
import codechicken.nei.NEIClientConfig;
import java.util.LinkedList;
import java.util.Iterator;
import codechicken.lib.thread.RestartableTask;
import net.minecraft.nbt.NBTTagList;
import java.util.concurrent.atomic.AtomicReference;
import codechicken.nei.util.ItemStackSet;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.Rectangle4i;
import codechicken.nei.util.ItemList;
import codechicken.lib.item.filtering.IItemFilterProvider;

public class SubsetWidget extends Button implements IItemFilterProvider, ItemList.ItemsLoadedCallback, SearchField.ISearchProvider
{
    protected static final SubsetTag root;
    public static Rectangle4i area;
    public static ItemStack hoverStack;
    private static HashMap<String, SubsetState> subsetState;
    private static final ItemStackSet hiddenItems;
    private static final AtomicReference<NBTTagList> dirtyHiddenItems;
    private static final RestartableTask prepareDirtyHiddenItems;
    private static final UpdateStateTask updateState;
    private long lastclicktime;
    
    public static SubsetState getState(final SubsetTag tag) {
        final SubsetState state = SubsetWidget.subsetState.get(tag.fullname);
        return (state == null) ? new SubsetState() : state;
    }
    
    public static void addTag(final SubsetTag tag) {
        SubsetWidget.updateState.stop();
        synchronized (SubsetWidget.root) {
            SubsetWidget.root.addTag(tag);
            SubsetWidget.updateState.reallocate();
        }
    }
    
    public static SubsetTag getTag(final String name) {
        return (name == null) ? SubsetWidget.root : SubsetWidget.root.getTag(name);
    }
    
    public static boolean isHidden(final ItemStack item) {
        synchronized (SubsetWidget.hiddenItems) {
            return SubsetWidget.hiddenItems.contains(item);
        }
    }
    
    private static void _setHidden(final SubsetTag tag, final boolean hidden) {
        for (final ItemStack item : getState(tag).items) {
            _setHidden(item, hidden);
        }
        for (final SubsetTag child : tag.sorted) {
            _setHidden(child, hidden);
        }
    }
    
    private static void _setHidden(final ItemStack item, final boolean hidden) {
        if (hidden) {
            SubsetWidget.hiddenItems.add(item);
        }
        else {
            SubsetWidget.hiddenItems.remove(item);
        }
    }
    
    public static void showOnly(final SubsetTag tag) {
        synchronized (SubsetWidget.hiddenItems) {
            for (final ItemStack item : ItemList.items) {
                _setHidden(item, true);
            }
            setHidden(tag, false);
        }
    }
    
    public static void setHidden(final SubsetTag tag, final boolean hidden) {
        synchronized (SubsetWidget.hiddenItems) {
            _setHidden(tag, hidden);
            updateHiddenItems();
        }
    }
    
    public static void setHidden(final ItemStack item, final boolean hidden) {
        synchronized (SubsetWidget.hiddenItems) {
            _setHidden(item, hidden);
            updateHiddenItems();
        }
    }
    
    public static void unhideAll() {
        synchronized (SubsetWidget.hiddenItems) {
            SubsetWidget.hiddenItems.clear();
            updateHiddenItems();
        }
    }
    
    private static void updateHiddenItems() {
        SubsetWidget.prepareDirtyHiddenItems.restart();
        SubsetWidget.updateState.restart();
    }
    
    public static void loadHidden() {
        synchronized (SubsetWidget.hiddenItems) {
            SubsetWidget.hiddenItems.clear();
        }
        final List<ItemStack> itemList = new LinkedList<ItemStack>();
        try {
            final NBTTagList list = NEIClientConfig.world.nbt.func_150295_c("hiddenItems", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                itemList.add(new ItemStack(list.func_150305_b(i)));
            }
        }
        catch (final Exception e) {
            LogHelper.errorError("Error loading hiddenItems", e);
            return;
        }
        synchronized (SubsetWidget.hiddenItems) {
            for (final ItemStack item : itemList) {
                SubsetWidget.hiddenItems.add(item);
            }
        }
        SubsetWidget.updateState.restart();
    }
    
    private static void saveHidden() {
        final NBTTagList list = SubsetWidget.dirtyHiddenItems.getAndSet(null);
        if (list != null) {
            NEIClientConfig.world.nbt.func_74782_a("hiddenItems", (NBTBase)list);
            NEIClientConfig.world.saveNBT();
        }
    }
    
    public SubsetWidget() {
        super("NEI Subsets");
        API.addItemFilter((IItemFilterProvider)this);
        API.addSearchProvider(this);
        ItemList.registerLoadCallback(this);
    }
    
    @Override
    public void draw(final int mx, final int my) {
        super.draw(mx, my);
        SubsetWidget.area.set(this.x, this.y + this.h, this.w, LayoutManager.searchField.y - this.h - this.y);
        SubsetWidget.hoverStack = ItemStack.field_190927_a;
        if (SubsetWidget.root.isVisible()) {
            SubsetWidget.root.resize(SubsetWidget.area.x, 0, SubsetWidget.area.y);
            SubsetWidget.root.cacheState();
            SubsetWidget.root.draw(mx, my);
        }
    }
    
    public void update() {
        final Point mouse = GuiDraw.getMousePosition();
        this.updateVisiblity(mouse.x, mouse.y);
        saveHidden();
    }
    
    private void updateVisiblity(final int mx, final int my) {
        if (!SubsetWidget.root.isVisible() || SubsetWidget.root.isScrolling()) {
            return;
        }
        SubsetWidget.root.updateVisiblity(mx, my);
        if (!SubsetWidget.root.isVisible() && this.bounds().contains(mx, my)) {
            SubsetWidget.root.setVisible();
        }
    }
    
    public boolean contains(final int px, final int py) {
        return super.contains(px, py) || (SubsetWidget.root.isVisible() && SubsetWidget.root.contains(px, py));
    }
    
    @Override
    public boolean handleClick(final int mx, final int my, final int button) {
        if (SubsetWidget.root.isVisible() && SubsetWidget.root.contains(mx, my)) {
            SubsetWidget.root.mouseClicked(mx, my, button);
            return true;
        }
        if (button == 0) {
            if (System.currentTimeMillis() - this.lastclicktime < 500L) {
                unhideAll();
            }
            else {
                SubsetWidget.root.setVisible();
            }
            NEIClientUtils.playClickSound();
            this.lastclicktime = System.currentTimeMillis();
        }
        return true;
    }
    
    @Override
    public boolean onButtonPress(final boolean rightclick) {
        return false;
    }
    
    public void mouseDragged(final int mx, final int my, final int button, final long heldTime) {
        if (SubsetWidget.root.isVisible()) {
            SubsetWidget.root.mouseDragged(mx, my, button, heldTime);
        }
    }
    
    public void mouseUp(final int mx, final int my, final int button) {
        if (SubsetWidget.root.isVisible()) {
            SubsetWidget.root.mouseUp(mx, my, button);
        }
    }
    
    public boolean onMouseWheel(final int i, final int mx, final int my) {
        return SubsetWidget.root.isVisible() && SubsetWidget.root.mouseScrolled(mx, my, -i);
    }
    
    public void onGuiClick(final int mx, final int my) {
        if (!this.contains(mx, my)) {
            SubsetWidget.root.setHidden();
        }
    }
    
    public ItemStack getStackMouseOver(final int mx, final int my) {
        return SubsetWidget.hoverStack;
    }
    
    public IItemFilter getFilter() {
        return item -> {
            synchronized (SubsetWidget.hiddenItems) {
                return !SubsetWidget.hiddenItems.matches(item);
            }
        };
    }
    
    public boolean isPrimary() {
        return true;
    }
    
    public IItemFilter getFilter(String searchText) {
        if (!searchText.startsWith("@")) {
            return null;
        }
        searchText = searchText.substring(1);
        final ItemList.AnyMultiItemFilter filter = new ItemList.AnyMultiItemFilter();
        final SubsetTag tag = getTag(searchText);
        if (tag != null) {
            tag.addFilters(filter.filters);
        }
        else {
            final Pattern p = SearchField.getPattern(searchText);
            if (p == null) {
                return null;
            }
            final List<SubsetTag> matching = new LinkedList<SubsetTag>();
            SubsetWidget.root.search(matching, p);
            if (matching.isEmpty()) {
                return null;
            }
            for (final SubsetTag tag2 : matching) {
                tag2.addFilters(filter.filters);
            }
        }
        return (IItemFilter)filter;
    }
    
    public void itemsLoaded() {
        SubsetWidget.updateState.reallocate();
    }
    
    static {
        root = new SubsetTag(null);
        SubsetWidget.area = new Rectangle4i();
        SubsetWidget.hoverStack = ItemStack.field_190927_a;
        SubsetWidget.subsetState = new HashMap<String, SubsetState>();
        hiddenItems = new ItemStackSet();
        dirtyHiddenItems = new AtomicReference<NBTTagList>();
        prepareDirtyHiddenItems = new RestartableTask("NEI Subset Save Thread") {
            private List<ItemStack> getList() {
                synchronized (SubsetWidget.hiddenItems) {
                    return SubsetWidget.hiddenItems.values();
                }
            }
            
            public void execute() {
                final NBTTagList list = new NBTTagList();
                for (final ItemStack item : this.getList()) {
                    if (this.interrupted()) {
                        return;
                    }
                    final NBTTagCompound tag = new NBTTagCompound();
                    item.func_77955_b(tag);
                    list.func_74742_a((NBTBase)tag);
                }
                SubsetWidget.dirtyHiddenItems.set(list);
            }
        };
        updateState = new UpdateStateTask();
    }
    
    public static class SubsetState
    {
        int state;
        ArrayList<ItemStack> items;
        
        public SubsetState() {
            this.state = 2;
            this.items = new ArrayList<ItemStack>();
        }
    }
    
    public static class SubsetTag
    {
        public final String fullname;
        public final IItemFilter filter;
        public TreeMap<String, SubsetTag> children;
        public List<SubsetTag> sorted;
        private int childwidth;
        protected String displayName;
        protected SubsetState state;
        protected final SubsetSlot slot;
        private SubsetTag selectedChild;
        private int visible;
        
        public SubsetTag(final String fullname) {
            this(fullname, (IItemFilter)new ItemList.NothingItemFilter());
        }
        
        public SubsetTag(final String fullname, final IItemFilter filter) {
            this.children = new TreeMap<String, SubsetTag>();
            this.sorted = Collections.emptyList();
            this.state = new SubsetState();
            this.slot = new SubsetSlot();
            assert filter != null : "Filter cannot be null";
            this.fullname = TextFormatting.func_110646_a(fullname);
            this.filter = filter;
            if (fullname != null) {
                final int idx = fullname.lastIndexOf(46);
                this.displayName = ((idx < 0) ? fullname : fullname.substring(idx + 1));
            }
        }
        
        public String displayName() {
            return this.displayName;
        }
        
        public String name() {
            final int idx = this.fullname.indexOf(46);
            return (idx < 0) ? this.fullname : this.fullname.substring(idx + 1);
        }
        
        public String parent() {
            final int idx = this.fullname.lastIndexOf(46);
            return (idx < 0) ? null : this.fullname.substring(0, idx);
        }
        
        private SubsetTag getTag(final String name) {
            final int idx = name.indexOf(46);
            final String childname = (idx > 0) ? name.substring(0, idx) : name;
            final SubsetTag child = this.children.get(childname.toLowerCase());
            if (child == null) {
                return null;
            }
            return (idx > 0) ? child.getTag(name.substring(idx + 1)) : child;
        }
        
        private void recacheChildren() {
            this.sorted = new ArrayList<SubsetTag>(this.children.values());
            this.childwidth = 0;
            for (final SubsetTag tag : this.sorted) {
                this.childwidth = Math.max(this.childwidth, tag.nameWidth() + 2);
            }
        }
        
        private void addTag(final SubsetTag tag) {
            final String name = (this.fullname == null) ? tag.fullname : tag.fullname.substring(this.fullname.length() + 1);
            final int idx = name.indexOf(46);
            if (idx < 0) {
                final SubsetTag prev = this.children.put(name.toLowerCase(), tag);
                if (prev != null) {
                    tag.children = prev.children;
                    tag.sorted = prev.sorted;
                }
                this.recacheChildren();
            }
            else {
                final String childname = name.substring(0, idx);
                final SubsetTag child = this.children.computeIfAbsent(childname.toLowerCase(), k -> {
                    new(codechicken.nei.widget.SubsetWidget.SubsetTag.class)();
                    String string;
                    if (this.fullname == null) {
                        string = childname;
                    }
                    else {
                        string = this.fullname + '.' + childname;
                    }
                    new SubsetTag(string);
                    return;
                });
                this.recacheChildren();
                child.addTag(tag);
            }
        }
        
        protected void cacheState() {
            this.state = SubsetWidget.getState(this);
            for (final SubsetTag tag : this.sorted) {
                tag.cacheState();
            }
        }
        
        public void addFilters(final List<IItemFilter> filters) {
            if (this.filter != null) {
                filters.add(this.filter);
            }
            for (final SubsetTag child : this.sorted) {
                child.addFilters(filters);
            }
        }
        
        public void search(final List<SubsetTag> tags, final Pattern p) {
            if (this.fullname != null && p.matcher(this.fullname.toLowerCase()).find()) {
                tags.add(this);
            }
            else {
                for (final SubsetTag child : this.sorted) {
                    child.search(tags, p);
                }
            }
        }
        
        public void updateVisiblity(final int mx, final int my) {
            if (this.selectedChild != null) {
                this.selectedChild.updateVisiblity(mx, my);
                if (!this.selectedChild.isVisible()) {
                    this.selectedChild = null;
                }
            }
            if (this.slot.contains(mx, my) && (this.selectedChild == null || !this.selectedChild.contains(mx, my))) {
                final int mslot = this.slot.getClickedSlot(my);
                if (mslot >= 0 && mslot < this.sorted.size()) {
                    final SubsetTag mtag = this.sorted.get(mslot);
                    if (mtag != null) {
                        if (mtag != this.selectedChild && this.selectedChild != null) {
                            this.selectedChild.setHidden();
                        }
                        (this.selectedChild = mtag).setVisible();
                    }
                }
                this.setVisible();
            }
            if (this.selectedChild == null) {
                this.countdownVisible();
            }
        }
        
        public void setHidden() {
            this.visible = 0;
            this.slot.mouseReleased(0, 0, 0);
            if (this.selectedChild != null) {
                this.selectedChild.setHidden();
                this.selectedChild = null;
            }
        }
        
        public void setVisible() {
            this.visible = 10;
            this.cacheState();
        }
        
        private void countdownVisible() {
            if (this.visible > 0 && --this.visible == 0) {
                this.setHidden();
            }
        }
        
        public void resize(int x, int pwidth, int y) {
            final int mheight = SubsetWidget.area.h;
            final int dheight = SubsetWidget.area.y2() - y;
            int height;
            final int cheight = height = this.slot.contentHeight();
            if (cheight > mheight) {
                y = SubsetWidget.area.y;
                height = mheight;
            }
            else if (cheight > dheight) {
                y = SubsetWidget.area.y2() - cheight;
            }
            height = height / this.slot.getSlotHeight(0) * this.slot.getSlotHeight(0);
            int width = this.childwidth;
            if (!this.state.items.isEmpty()) {
                width = Math.max(this.childwidth, 18);
            }
            if (this.slot.contentHeight() > height) {
                width += this.slot.scrollbarDim().width;
            }
            final boolean fitLeft = x - width >= SubsetWidget.area.x1();
            final boolean fitRight = x + width + pwidth <= SubsetWidget.area.x2();
            Label_0216: {
                if (pwidth >= 0) {
                    if (fitRight || !fitLeft) {
                        break Label_0216;
                    }
                }
                else if (fitLeft) {
                    break Label_0216;
                }
                pwidth *= -1;
            }
            x += ((pwidth >= 0) ? pwidth : (-width));
            this.slot.setSize(x, y, width, height);
            this.slot.setMargins(this.slot.hasScrollbar() ? this.slot.scrollbarDim().width : 0, 0, 0, 0);
            if (this.selectedChild != null) {
                y = this.slot.getSlotY(this.sorted.indexOf(this.selectedChild)) - this.slot.scrolledPixels() + this.slot.y;
                this.selectedChild.resize(x, (pwidth >= 0) ? width : (-width), y);
            }
        }
        
        protected int nameWidth() {
            return Minecraft.func_71410_x().field_71466_p.func_78256_a(this.displayName());
        }
        
        public boolean isVisible() {
            return this.visible > 0;
        }
        
        public void draw(final int mx, final int my) {
            this.slot.draw(mx, my, 0.0f);
            if (this.selectedChild != null) {
                this.selectedChild.draw(mx, my);
            }
        }
        
        public boolean contains(final int px, final int py) {
            return this.slot.contains(px, py) || (this.selectedChild != null && this.selectedChild.contains(px, py));
        }
        
        public void mouseClicked(final int mx, final int my, final int button) {
            if (this.selectedChild != null && this.selectedChild.contains(mx, my)) {
                this.selectedChild.mouseClicked(mx, my, button);
            }
            else if (this.slot.contains(mx, my)) {
                this.slot.mouseClicked(mx, my, button);
            }
        }
        
        public void mouseDragged(final int mx, final int my, final int button, final long heldTime) {
            this.slot.mouseDragged(mx, my, button, heldTime);
            if (this.selectedChild != null) {
                this.selectedChild.mouseDragged(mx, my, button, heldTime);
            }
        }
        
        public void mouseUp(final int mx, final int my, final int button) {
            this.slot.mouseReleased(mx, my, button);
            if (this.selectedChild != null) {
                this.selectedChild.mouseUp(mx, my, button);
            }
        }
        
        public boolean mouseScrolled(final int mx, final int my, final int scroll) {
            if (this.slot.hasScrollbar() && this.slot.contains(mx, my)) {
                this.slot.scroll(scroll);
                return true;
            }
            if (this.selectedChild != null && this.selectedChild.mouseScrolled(mx, my, scroll)) {
                return true;
            }
            if (this.slot.hasScrollbar() && !this.contains(mx, my)) {
                this.slot.scroll(scroll);
                return true;
            }
            return false;
        }
        
        public boolean isScrolling() {
            return this.slot.isScrolling() || (this.selectedChild != null && this.selectedChild.isScrolling());
        }
        
        protected class SubsetSlot extends GuiScrollSlot
        {
            public SubsetSlot() {
                super(0, 0, 0, 0);
                this.setSmoothScroll(false);
            }
            
            public int getSlotHeight(final int slot) {
                return 18;
            }
            
            protected int getNumSlots() {
                return SubsetTag.this.children.size() + SubsetTag.this.state.items.size();
            }
            
            protected void slotClicked(final int slot, final int button, final int mx, final int my, final int count) {
                if (slot < SubsetTag.this.sorted.size()) {
                    final SubsetTag tag = SubsetTag.this.sorted.get(slot);
                    if (NEIClientUtils.shiftKey()) {
                        String searchTag = tag.fullname;
                        if (searchTag.startsWith("Mod.") && JEIIntegrationManager.itemPanelOwner == EnumItemBrowser.JEI) {
                            searchTag = searchTag.replace("Mod.", "").replace(" ", "");
                        }
                        LayoutManager.searchField.setText("@" + searchTag);
                    }
                    else if (button == 0 && count >= 2) {
                        SubsetWidget.showOnly(tag);
                    }
                    else {
                        SubsetWidget.setHidden(tag, button == 1);
                    }
                }
                else {
                    final ItemStack item = SubsetTag.this.state.items.get(slot - SubsetTag.this.sorted.size());
                    if (NEIClientUtils.controlKey()) {
                        NEIClientUtils.cheatItem(item, button, -1);
                    }
                    else {
                        SubsetWidget.setHidden(SubsetTag.this.state.items.get(slot - SubsetTag.this.sorted.size()), button == 1);
                    }
                }
            }
            
            protected void drawSlot(final int slot, final int x, final int y, final int mx, final int my, final float frame) {
                final int w = this.windowBounds().width;
                final Rectangle4i r = new Rectangle4i(x, y, w, this.getSlotHeight(slot));
                if (slot < SubsetTag.this.sorted.size()) {
                    final SubsetTag tag = SubsetTag.this.sorted.get(slot);
                    LayoutManager.getLayoutStyle().drawSubsetTag(tag.displayName(), x, y, r.w, r.h, tag.state.state, r.contains(mx, my));
                }
                else {
                    final ItemStack stack = SubsetTag.this.state.items.get(slot - SubsetTag.this.sorted.size());
                    final boolean hidden = SubsetWidget.isHidden(stack);
                    final int itemx = w / 2 - 8;
                    final int itemy = 1;
                    LayoutManager.getLayoutStyle().drawSubsetTag(null, x, y, r.w, r.h, hidden ? 0 : 2, false);
                    GuiHelper.drawItem(x + itemx, y + itemy, stack);
                    if (new Rectangle4i(itemx, itemy, 16, 16).contains(mx, my)) {
                        SubsetWidget.hoverStack = stack;
                    }
                }
            }
            
            public void drawOverlay(final float frame) {
            }
            
            public void drawBackground(final float frame) {
                func_73734_a(this.x, this.y, this.x + this.width, this.y + this.height, -14671840);
            }
            
            public int scrollbarAlignment() {
                return -1;
            }
            
            public void drawScrollbar(final float frame) {
                if (this.hasScrollbar()) {
                    super.drawScrollbar(frame);
                }
            }
            
            public int scrollbarGuideAlignment() {
                return 0;
            }
        }
    }
    
    private static class UpdateStateTask extends RestartableTask
    {
        private volatile boolean reallocate;
        
        public UpdateStateTask() {
            super("NEI Subset Item Allocation");
        }
        
        public void clearTasks() {
            super.clearTasks();
            this.reallocate = false;
        }
        
        public synchronized void reallocate() {
            this.reallocate = true;
            this.restart();
        }
        
        public void execute() {
            final HashMap<String, SubsetState> state = new HashMap<String, SubsetState>();
            final List<SubsetTag> tags = new LinkedList<SubsetTag>();
            synchronized (SubsetWidget.root) {
                this.cloneStates(SubsetWidget.root, tags, state);
                if (this.interrupted()) {
                    return;
                }
            }
            if (this.reallocate) {
                for (final ItemStack item : ItemList.items) {
                    if (this.interrupted()) {
                        return;
                    }
                    if (ItemInfo.isHidden(item)) {
                        continue;
                    }
                    for (final SubsetTag tag : tags) {
                        if (tag.filter.matches(item)) {
                            state.get(tag.fullname).items.add(item);
                        }
                    }
                }
            }
            synchronized (SubsetWidget.root) {
                this.calculateVisibility(SubsetWidget.root, state);
                if (this.interrupted()) {
                    return;
                }
            }
            SubsetWidget.subsetState = state;
            ItemList.updateFilter.restart();
        }
        
        private void cloneStates(final SubsetTag tag, final List<SubsetTag> tags, final HashMap<String, SubsetState> state) {
            for (final SubsetTag child : tag.sorted) {
                if (this.interrupted()) {
                    return;
                }
                this.cloneStates(child, tags, state);
            }
            tags.add(tag);
            final SubsetState sstate = new SubsetState();
            if (!this.reallocate) {
                sstate.items = SubsetWidget.getState(tag).items;
            }
            state.put(tag.fullname, sstate);
        }
        
        private void calculateVisibility(final SubsetTag tag, final Map<String, SubsetState> state) {
            final SubsetState sstate = state.get(tag.fullname);
            int hidden = 0;
            for (final SubsetTag child : tag.sorted) {
                if (this.interrupted()) {
                    return;
                }
                this.calculateVisibility(child, state);
                final int cstate = state.get(child.fullname).state;
                if (cstate == 1) {
                    sstate.state = 1;
                }
                else {
                    if (cstate != 0) {
                        continue;
                    }
                    ++hidden;
                }
            }
            if (sstate.state == 1) {
                return;
            }
            final List<ItemStack> items = sstate.items;
            for (final ItemStack item : items) {
                if (this.interrupted()) {
                    return;
                }
                if (!SubsetWidget.isHidden(item)) {
                    continue;
                }
                ++hidden;
            }
            if (hidden == tag.sorted.size() + items.size()) {
                sstate.state = 0;
            }
            else if (hidden > 0) {
                sstate.state = 1;
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import cofh.thermaldynamics.duct.attachments.servo.ServoItem;
import gnu.trove.list.array.TIntArrayList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import java.util.List;
import cofh.core.util.helpers.FluidHelper;
import cofh.api.item.ISpecialFilterFluid;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.util.helpers.ItemHelper;
import cofh.api.item.ISpecialFilterItem;
import java.util.Arrays;
import cofh.thermaldynamics.duct.Duct;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import java.util.HashSet;
import java.util.LinkedList;
import gnu.trove.set.hash.TIntHashSet;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import net.minecraft.item.ItemStack;

public class FilterLogic implements IFilterItems, IFilterFluid, IFilterConfig
{
    public static final int[] maxFilterItems;
    public static final int[] maxFilterItemWidth;
    private static final int flagBlackList = 0;
    private static final int flagIgnoreMetadata = 1;
    private static final int flagIgnoreNBT = 2;
    private static final int flagIgnoreOreDictionary = 3;
    private static final int flagIgnoreMod = 4;
    public static final String[] flagTypes;
    private final ItemStack[] items;
    public boolean recalc;
    public final ConnectionBase connection;
    public final int type;
    public static final boolean[] defaultflags;
    boolean[] flags;
    TIntHashSet oreIds;
    LinkedList<ItemStack> quickItems;
    HashSet<String> modNames;
    HashSet<Fluid> fluidsSimple;
    HashSet<FluidStack> fluidsNBT;
    LinkedList<CustomFilterItem> customFilterItems;
    LinkedList<CustomFilterFluid> customFilterFluids;
    public static int[] options;
    private final Duct.Type transferType;
    private int[] validFlags;
    public boolean levelsChanged;
    public static final Perm[] levelPerms;
    public static final int[][] minLevels;
    public static final int[][] maxLevels;
    public static final int[] defaultLevels;
    public int[] validLevels;
    public static final String[] levelNames;
    private final int[] levels;
    public static final int levelStackSize = 0;
    public static final int levelRouteMode = 1;
    public static final int levelConservativeMode = 2;
    public static final int levelRetainSize = 3;
    
    public FilterLogic(final int type, final Duct.Type transferType, final ConnectionBase connection) {
        this.recalc = true;
        this.flags = new boolean[] { true, false, false, true, true };
        this.levels = new int[FilterLogic.defaultLevels.length];
        this.type = type;
        this.transferType = transferType;
        Arrays.fill(this.items = new ItemStack[FilterLogic.maxFilterItems[type]], ItemStack.field_190927_a);
        if (transferType == Duct.Type.ITEM) {
            this.quickItems = new LinkedList<ItemStack>();
        }
        else if (transferType == Duct.Type.FLUID) {
            this.fluidsSimple = new HashSet<Fluid>();
            this.fluidsNBT = new HashSet<FluidStack>();
        }
        this.connection = connection;
        this.initLevels();
    }
    
    public int[] getValidLevels() {
        return this.validLevels;
    }
    
    public void calcItems() {
        synchronized (this.items) {
            this.recalc = false;
            if (this.isItem()) {
                this.quickItems.clear();
                if (!this.flags[3]) {
                    if (this.oreIds == null) {
                        this.oreIds = new TIntHashSet();
                    }
                    else {
                        this.oreIds.clear();
                    }
                }
                else {
                    this.oreIds = null;
                }
                if (!this.flags[4]) {
                    if (this.modNames == null) {
                        this.modNames = new HashSet<String>();
                    }
                    else {
                        this.modNames.clear();
                    }
                }
                else {
                    this.modNames = null;
                }
                this.customFilterItems = null;
            }
            else if (this.isFluid()) {
                this.fluidsSimple.clear();
                this.fluidsNBT.clear();
                this.customFilterFluids = null;
            }
            for (final ItemStack item : this.items) {
                Label_0566: {
                    if (!item.func_190926_b()) {
                        if (this.isItem()) {
                            if (item.func_77973_b() instanceof ISpecialFilterItem) {
                                if (this.customFilterItems == null) {
                                    this.customFilterItems = new LinkedList<CustomFilterItem>();
                                }
                                this.customFilterItems.add(new CustomFilterItem(item));
                            }
                            if (!this.flags[4]) {
                                this.modNames.add(item.func_77973_b().getRegistryName().func_110624_b());
                            }
                            if (!this.flags[3]) {
                                final List<Integer> allOreIDs = ItemHelper.oreProxy.getAllOreIDs(item);
                                if (allOreIDs != null) {
                                    for (final Integer oreID : allOreIDs) {
                                        if (!this.oreIds.contains((int)oreID)) {
                                            this.oreIds.add((int)oreID);
                                        }
                                    }
                                }
                            }
                            final ItemStack d = item.func_77946_l();
                            if (this.flags[1]) {
                                d.func_77964_b(0);
                            }
                            if (this.flags[2]) {
                                d.func_77982_d((NBTTagCompound)null);
                            }
                            for (final ItemStack i : this.quickItems) {
                                if (ItemHelper.itemsIdentical(d, i)) {
                                    break Label_0566;
                                }
                            }
                            this.quickItems.add(d);
                        }
                        else if (this.isFluid()) {
                            if (item.func_77973_b() instanceof ISpecialFilterFluid) {
                                if (this.customFilterFluids == null) {
                                    this.customFilterFluids = new LinkedList<CustomFilterFluid>();
                                }
                                this.customFilterFluids.add(new CustomFilterFluid(item));
                            }
                            FluidStack fluidStack = FluidHelper.getFluidForFilledItem(item);
                            if (fluidStack != null) {
                                fluidStack = fluidStack.copy();
                                fluidStack.amount = 1;
                                if (fluidStack.tag == null || this.flags[2]) {
                                    this.fluidsSimple.add(fluidStack.getFluid());
                                }
                                else {
                                    this.fluidsNBT.add(fluidStack);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public boolean isFluid() {
        return this.transferType == Duct.Type.FLUID;
    }
    
    public boolean isItem() {
        return this.transferType == Duct.Type.ITEM;
    }
    
    @Override
    public boolean matchesFilter(final ItemStack item) {
        if (this.recalc) {
            this.calcItems();
        }
        final boolean returnValue = !this.flags[0];
        if (this.customFilterItems != null) {
            for (final CustomFilterItem customFilterItem : this.customFilterItems) {
                if (customFilterItem.filter.matchesItem(customFilterItem.filterStack, item)) {
                    return returnValue;
                }
            }
        }
        if (!this.flags[4] && this.modNames.contains(item.func_77973_b().getRegistryName().func_110624_b())) {
            return returnValue;
        }
        if (!this.flags[3] && !this.oreIds.isEmpty()) {
            final List<Integer> allOreIDs = ItemHelper.oreProxy.getAllOreIDs(item);
            if (allOreIDs != null) {
                for (final Integer oreID : allOreIDs) {
                    if (this.oreIds.contains((int)oreID)) {
                        return returnValue;
                    }
                }
            }
        }
        for (final ItemStack filter : this.quickItems) {
            if (filter.func_77973_b() != item.func_77973_b()) {
                continue;
            }
            if (!this.flags[1] && filter.func_77952_i() != item.func_77952_i()) {
                continue;
            }
            if (!this.flags[2] && !ItemHelper.doNBTsMatch(item.func_77978_p(), filter.func_77978_p())) {
                continue;
            }
            return returnValue;
        }
        return !returnValue;
    }
    
    @Override
    public boolean shouldIncRouteItems() {
        return this.levels[2] == 1;
    }
    
    @Override
    public int getMaxStock() {
        return (this.levels[3] == 0) ? Integer.MAX_VALUE : this.levels[3];
    }
    
    @Override
    public ItemStack[] getFilterStacks() {
        return this.items;
    }
    
    @Override
    public void onChange() {
        this.recalc = true;
    }
    
    @Override
    public int filterStackGridWidth() {
        return FilterLogic.maxFilterItemWidth[this.type];
    }
    
    @Override
    public boolean getFlag(final int flagType) {
        return this.flags[flagType];
    }
    
    @Override
    public boolean setFlag(final int flagType, final boolean flag) {
        if (!canAlterFlag(this.transferType, this.type, flagType)) {
            return false;
        }
        if (this.connection.baseTile.world().field_72995_K) {
            this.connection.sendFilterConfigPacketFlag(flagType, flag);
        }
        else {
            this.connection.baseTile.markChunkDirty();
        }
        this.flags[flagType] = flag;
        return this.recalc = true;
    }
    
    @Override
    public String flagType(final int flagType) {
        return FilterLogic.flagTypes[flagType];
    }
    
    @Override
    public int numFlags() {
        return this.flags.length;
    }
    
    public int[] validFlags() {
        return this.validFlags;
    }
    
    @Override
    public boolean canAlterFlag(final int flagType) {
        return canAlterFlag(this.transferType, this.type, flagType);
    }
    
    public static boolean canAlterFlag(final Duct.Type transferType, final int type, final int flagType) {
        return (transferType == Duct.Type.ITEM && FilterLogic.options[type] >= flagType) || (transferType == Duct.Type.FLUID && (flagType == 0 || flagType == 2));
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        final NBTTagList list = tag.func_150295_c("Inventory", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbt = list.func_150305_b(i);
            final int slot = nbt.func_74762_e("Slot");
            if (slot >= 0 && slot < this.items.length) {
                this.items[slot] = new ItemStack(nbt);
            }
        }
        this.recalc = true;
        this.handleFlagByte(tag.func_74771_c("Flags"));
        final NBTTagCompound nbt2 = tag.func_74775_l("Levels");
        for (int j = 0; j < this.levels.length; ++j) {
            if (nbt2.func_74764_b("Level" + j)) {
                this.levels[j] = Math.max(FilterLogic.minLevels[this.type][j], Math.min(FilterLogic.maxLevels[this.type][j], nbt2.func_74762_e("Level" + j)));
            }
            else {
                this.levels[j] = FilterLogic.defaultLevels[j];
            }
        }
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.items.length; ++i) {
            if (!this.items[i].func_190926_b()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("Slot", i);
                this.items[i].func_77955_b(nbt);
                list.func_74742_a((NBTBase)nbt);
            }
        }
        tag.func_74782_a("Inventory", (NBTBase)list);
        tag.func_74774_a("Flags", (byte)this.getFlagByte());
        final NBTTagCompound nbt2 = new NBTTagCompound();
        for (int j = 0; j < this.levels.length; ++j) {
            nbt2.func_74768_a("Level" + j, this.levels[j]);
        }
        tag.func_74782_a("Levels", (NBTBase)nbt2);
    }
    
    @Override
    public boolean allowFluid(FluidStack fluid) {
        if (fluid == null) {
            return this.flags[0];
        }
        if (this.recalc) {
            this.calcItems();
        }
        if (this.customFilterFluids != null) {
            for (final CustomFilterFluid customFilterFluids : this.customFilterFluids) {
                if (customFilterFluids.filter.matchesFluid(customFilterFluids.filterStack, fluid)) {
                    return !this.flags[0];
                }
            }
        }
        if (fluid.tag == null || this.flags[2]) {
            return !this.flags[0] == this.fluidsSimple.contains(fluid.getFluid());
        }
        fluid = fluid.copy();
        fluid.amount = 1;
        return !this.flags[0] == this.fluidsNBT.contains(fluid);
    }
    
    public int getFlagByte() {
        int t = 0;
        for (int i = 0; i < this.flags.length; ++i) {
            if (this.flags[i]) {
                t |= 1 << i;
            }
        }
        return t;
    }
    
    public void handleFlagByte(final int t) {
        for (int i = 0; i < this.flags.length; ++i) {
            if (this.canAlterFlag(i)) {
                this.flags[i] = ((t & 1 << i) != 0x0);
            }
            else {
                this.flags[i] = FilterLogic.defaultflags[i];
            }
        }
    }
    
    private void initLevels() {
        final TIntArrayList vLevels = new TIntArrayList(this.levels.length);
        for (int i = 0; i < this.levels.length; ++i) {
            this.levels[i] = Math.max(Math.min(FilterLogic.defaultLevels[i], FilterLogic.maxLevels[this.type][i]), FilterLogic.minLevels[this.type][i]);
            if (i != 0 && i != 3 && FilterLogic.levelPerms[i].appliesTo(this) && FilterLogic.minLevels[this.type][i] < FilterLogic.maxLevels[this.type][i]) {
                vLevels.add(i);
            }
        }
        this.validLevels = vLevels.toArray();
        vLevels.clear();
        for (int i = 0; i < this.numFlags(); ++i) {
            if (this.canAlterFlag(i)) {
                vLevels.add(i);
            }
        }
        this.validFlags = vLevels.toArray();
    }
    
    public void incLevel(final int i) {
        this.incLevel(i, 1, true);
    }
    
    public void decLevel(final int i) {
        this.decLevel(i, 1, true);
    }
    
    public void incLevel(final int i, final int amount, final boolean wrap) {
        int l = this.getLevel(i) + amount;
        if (l > FilterLogic.maxLevels[this.type][i]) {
            if (wrap) {
                l = FilterLogic.minLevels[this.type][i];
            }
            else {
                l = FilterLogic.maxLevels[this.type][i];
            }
        }
        this.setLevel(i, l);
    }
    
    public void decLevel(final int i, final int amount, final boolean wrap) {
        int l = this.getLevel(i) - amount;
        if (l < FilterLogic.minLevels[this.type][i]) {
            if (wrap) {
                l = FilterLogic.maxLevels[this.type][i];
            }
            else {
                l = FilterLogic.minLevels[this.type][i];
            }
        }
        this.setLevel(i, l);
    }
    
    public void setLevel(final int i, final int level) {
        this.setLevel(i, level, true);
    }
    
    public void setLevel(final int i, int level, final boolean sendUpdate) {
        if (level < FilterLogic.minLevels[this.type][i]) {
            level = FilterLogic.minLevels[this.type][i];
        }
        if (level > FilterLogic.maxLevels[this.type][i]) {
            level = FilterLogic.maxLevels[this.type][i];
        }
        if (this.levels[i] == level) {
            return;
        }
        if (!FilterLogic.levelPerms[i].appliesTo(this)) {
            return;
        }
        if (this.connection.baseTile.world().field_72995_K && sendUpdate) {
            this.connection.sendFilterConfigPacketLevel(i, level);
        }
        else {
            this.connection.baseTile.markChunkDirty();
            this.levelsChanged = true;
        }
        this.levels[i] = level;
    }
    
    public int getLevel(final int i) {
        return this.levels[i];
    }
    
    static {
        maxFilterItems = new int[] { 3, 6, 9, 12, 15 };
        maxFilterItemWidth = new int[] { 3, 3, 3, 4, 5 };
        flagTypes = new String[] { "whiteList", "metadata", "nbt", "oreDict", "modSorting" };
        defaultflags = new boolean[] { true, false, false, true, true };
        FilterLogic.options = new int[] { 0, 1, 6, 6, 6 };
        levelPerms = new Perm[] { Perm.SERVO, Perm.SERVO, Perm.FILTER, Perm.ALL };
        minLevels = new int[][] { { 1, 0, 0, 0 }, { 1, 0, 0, 0 }, { 1, 0, 0, 0 }, { 1, 0, 0, 0 }, { 1, 0, 0, 0 } };
        maxLevels = new int[][] { { ServoItem.maxSize[0], 0, 1, 0 }, { ServoItem.maxSize[1], 0, 1, 0 }, { ServoItem.maxSize[2], 3, 1, 64 }, { ServoItem.maxSize[3], 3, 1, 128 }, { ServoItem.maxSize[4], 3, 1, 320 } };
        defaultLevels = new int[] { 64, 0, 1, 0 };
        levelNames = new String[] { "stacksize", "routeType", "antiSpam", "stockSize" };
    }
    
    public enum Perm
    {
        FILTER(true, false, Duct.Type.ITEM), 
        SERVO(false, true, Duct.Type.ITEM), 
        ALL(true, true, Duct.Type.ITEM);
        
        public final boolean filter;
        public final boolean servo;
        public final Duct.Type ductType;
        
        private Perm(final boolean filter, final boolean servo, final Duct.Type ductType) {
            this.filter = filter;
            this.servo = servo;
            this.ductType = ductType;
        }
        
        public boolean appliesTo(final FilterLogic base) {
            return base.transferType == this.ductType && ((base.connection.isFilter() && this.filter) || (base.connection.isServo() && this.servo));
        }
    }
    
    private static class CustomFilterItem
    {
        public ISpecialFilterItem filter;
        public ItemStack filterStack;
        
        public CustomFilterItem(final ItemStack filterStack) {
            this.filter = (ISpecialFilterItem)filterStack.func_77973_b();
            this.filterStack = filterStack;
        }
    }
    
    private static class CustomFilterFluid
    {
        public ISpecialFilterFluid filter;
        public ItemStack filterStack;
        
        public CustomFilterFluid(final ItemStack filterStack) {
            this.filter = (ISpecialFilterFluid)filterStack.func_77973_b();
            this.filterStack = filterStack;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import java.util.function.Predicate;
import net.minecraftforge.items.CapabilityItemHandler;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntitySorter extends TileEntityIEBase implements IEBlockInterfaces.IGuiTile
{
    public SorterInventory filter;
    public int[] sideFilter;
    public static final int filterSlotsPerSide = 8;
    private static Set<BlockPos> routed;
    IItemHandler[] insertionHandlers;
    
    public TileEntitySorter() {
        this.sideFilter = new int[] { 0, 0, 0, 0, 0, 0 };
        this.insertionHandlers = new IItemHandler[] { (IItemHandler)new SorterInventoryHandler(this, EnumFacing.DOWN), (IItemHandler)new SorterInventoryHandler(this, EnumFacing.UP), (IItemHandler)new SorterInventoryHandler(this, EnumFacing.NORTH), (IItemHandler)new SorterInventoryHandler(this, EnumFacing.SOUTH), (IItemHandler)new SorterInventoryHandler(this, EnumFacing.WEST), (IItemHandler)new SorterInventoryHandler(this, EnumFacing.EAST) };
        this.filter = new SorterInventory(this);
    }
    
    public ItemStack routeItem(final EnumFacing inputSide, ItemStack stack, final boolean simulate) {
        if (!this.field_145850_b.field_72995_K && this.canRoute()) {
            final boolean first = this.startRouting();
            final EnumFacing[][] validOutputs = this.getValidOutputs(inputSide, stack);
            stack = this.doInsert(stack, validOutputs[0], simulate);
            stack = this.doInsert(stack, validOutputs[1], simulate);
            if (first) {
                TileEntitySorter.routed = null;
            }
        }
        return stack;
    }
    
    private boolean canRoute() {
        return TileEntitySorter.routed == null || !TileEntitySorter.routed.contains(this.field_174879_c);
    }
    
    private boolean startRouting() {
        final boolean first = TileEntitySorter.routed == null;
        if (first) {
            TileEntitySorter.routed = new HashSet<BlockPos>();
        }
        TileEntitySorter.routed.add(this.field_174879_c);
        return first;
    }
    
    private ItemStack doInsert(ItemStack stack, final EnumFacing[] sides, final boolean simulate) {
        int rand;
        for (int lengthFiltered = sides.length; lengthFiltered > 0 && !stack.func_190926_b(); stack = this.outputItemToInv(stack, sides[rand], simulate), sides[rand] = sides[lengthFiltered - 1], --lengthFiltered) {
            rand = Utils.RAND.nextInt(lengthFiltered);
        }
        return stack;
    }
    
    public boolean doOredict(final int side) {
        return side >= 0 && side < this.sideFilter.length && (this.sideFilter[side] & 0x1) != 0x0;
    }
    
    public boolean doNBT(final int side) {
        return side >= 0 && side < this.sideFilter.length && (this.sideFilter[side] & 0x2) != 0x0;
    }
    
    public boolean doFuzzy(final int side) {
        return side >= 0 && side < this.sideFilter.length && (this.sideFilter[side] & 0x4) != 0x0;
    }
    
    @Override
    public boolean canOpenGui() {
        return true;
    }
    
    @Override
    public int getGuiID() {
        return 6;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return this;
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (message.func_74764_b("sideConfig")) {
            this.sideFilter = message.func_74759_k("sideConfig");
        }
    }
    
    public EnumFacing[][] getValidOutputs(final EnumFacing inputSide, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return new EnumFacing[][] { new EnumFacing[0], new EnumFacing[0], new EnumFacing[0], new EnumFacing[0] };
        }
        final List<EnumFacing> validFiltered = new ArrayList<EnumFacing>(6);
        final List<EnumFacing> validUnfiltered = new ArrayList<EnumFacing>(6);
        for (final EnumFacing side : EnumFacing.values()) {
            if (side != inputSide) {
                final EnumFilterResult result = this.checkStackAgainstFilter(stack, side);
                if (result == EnumFilterResult.VALID_FILTERED) {
                    validFiltered.add(side);
                }
                else if (result == EnumFilterResult.VALID_UNFILTERED) {
                    validUnfiltered.add(side);
                }
            }
        }
        return new EnumFacing[][] { validFiltered.toArray(new EnumFacing[0]), validUnfiltered.toArray(new EnumFacing[0]) };
    }
    
    public ItemStack pullItem(final EnumFacing outputSide, final int amount, final boolean simulate) {
        if (!this.field_145850_b.field_72995_K && this.canRoute()) {
            final boolean first = this.startRouting();
            for (final EnumFacing side : EnumFacing.values()) {
                if (side != outputSide) {
                    final TileEntity neighbourTile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(side));
                    if (neighbourTile != null && neighbourTile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side.func_176734_d())) {
                        Predicate<ItemStack> concatFilter = null;
                        final IItemHandler itemHandler = (IItemHandler)neighbourTile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side.func_176734_d());
                        for (int i = 0; i < itemHandler.getSlots(); ++i) {
                            final ItemStack extractItem = itemHandler.extractItem(i, amount, true);
                            if (!extractItem.func_190926_b()) {
                                if (concatFilter == null) {
                                    concatFilter = this.concatFilters(outputSide, side);
                                }
                                if (concatFilter.test(extractItem)) {
                                    if (first) {
                                        TileEntitySorter.routed = null;
                                    }
                                    if (!simulate) {
                                        itemHandler.extractItem(i, amount, false);
                                    }
                                    return extractItem;
                                }
                            }
                        }
                    }
                }
            }
            if (first) {
                TileEntitySorter.routed = null;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private boolean compareStackToFilterstack(final ItemStack stack, final ItemStack filterStack, final boolean fuzzy, final boolean oredict, final boolean nbt) {
        boolean b = OreDictionary.itemMatches(filterStack, stack, true);
        if (!b && fuzzy) {
            b = filterStack.func_77973_b().equals(stack.func_77973_b());
        }
        if (!b && oredict) {
            for (final String name : OreDictionary.getOreNames()) {
                if (Utils.compareToOreName(stack, name) && Utils.compareToOreName(filterStack, name)) {
                    b = true;
                    break;
                }
            }
        }
        if (nbt) {
            b &= Utils.compareItemNBT(filterStack, stack);
        }
        return b;
    }
    
    private EnumFilterResult checkStackAgainstFilter(final ItemStack stack, final EnumFacing side) {
        boolean unmapped = true;
        for (final ItemStack filterStack : this.filter.filters[side.ordinal()]) {
            if (!filterStack.func_190926_b()) {
                unmapped = false;
                if (this.compareStackToFilterstack(stack, filterStack, this.doFuzzy(side.ordinal()), this.doOredict(side.ordinal()), this.doNBT(side.ordinal()))) {
                    return EnumFilterResult.VALID_FILTERED;
                }
            }
        }
        if (unmapped) {
            return EnumFilterResult.VALID_UNFILTERED;
        }
        return EnumFilterResult.INVALID;
    }
    
    private Predicate<ItemStack> concatFilters(final EnumFacing side0, final EnumFacing side1) {
        final List<ItemStack> concat = new ArrayList<ItemStack>();
        for (final ItemStack filterStack : this.filter.filters[side0.ordinal()]) {
            if (!filterStack.func_190926_b()) {
                concat.add(filterStack);
            }
        }
        final Predicate<ItemStack> matchFilter = concat.isEmpty() ? (stack -> true) : new Predicate<ItemStack>() {
            final Set<ItemStack> filter = new HashSet<ItemStack>(concat);
            
            @Override
            public boolean test(final ItemStack stack) {
                for (final ItemStack filterStack : this.filter) {
                    if (TileEntitySorter.this.compareStackToFilterstack(stack, filterStack, TileEntitySorter.this.doFuzzy(side0.ordinal()), TileEntitySorter.this.doOredict(side0.ordinal()), TileEntitySorter.this.doNBT(side0.ordinal()))) {
                        return true;
                    }
                }
                return false;
            }
        };
        for (final ItemStack filterStack2 : this.filter.filters[side1.ordinal()]) {
            if (!filterStack2.func_190926_b() && matchFilter.test(filterStack2)) {
                concat.add(filterStack2);
            }
        }
        final boolean concatFuzzy = this.doFuzzy(side0.ordinal()) | this.doFuzzy(side1.ordinal());
        final boolean concatOredict = this.doOredict(side0.ordinal()) | this.doOredict(side1.ordinal());
        final boolean concatNBT = this.doNBT(side0.ordinal()) | this.doNBT(side1.ordinal());
        return concat.isEmpty() ? (stack -> true) : (stack -> {
            concat.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ItemStack filterStack3 = iterator.next();
                if (this.compareStackToFilterstack(stack, filterStack3, concatFuzzy, concatOredict, concatNBT)) {
                    return true;
                }
            }
            return false;
        });
    }
    
    public ItemStack outputItemToInv(final ItemStack stack, final EnumFacing side, final boolean simulate) {
        final TileEntity inventory = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
        return Utils.insertStackIntoInventory(inventory, stack, side.func_176734_d(), simulate);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sideFilter = nbt.func_74759_k("sideFilter");
        if (!descPacket) {
            final NBTTagList filterList = nbt.func_150295_c("filter", 10);
            (this.filter = new SorterInventory(this)).readFromNBT(filterList);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74783_a("sideFilter", this.sideFilter);
        if (!descPacket) {
            final NBTTagList filterList = new NBTTagList();
            this.filter.writeToNBT(filterList);
            nbt.func_74782_a("filter", (NBTBase)filterList);
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && facing != null) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && facing != null) {
            return (T)this.insertionHandlers[facing.ordinal()];
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        return id == 0;
    }
    
    static {
        TileEntitySorter.routed = null;
    }
    
    public static class SorterInventoryHandler implements IItemHandlerModifiable
    {
        TileEntitySorter sorter;
        EnumFacing side;
        
        public SorterInventoryHandler(final TileEntitySorter sorter, final EnumFacing side) {
            this.sorter = sorter;
            this.side = side;
        }
        
        public int getSlots() {
            return 1;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            return this.sorter.routeItem(this.side, stack, simulate);
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return this.sorter.pullItem(this.side, amount, simulate);
        }
        
        public int getSlotLimit(final int slot) {
            return 64;
        }
        
        public void setStackInSlot(final int slot, final ItemStack stack) {
        }
    }
    
    public static class SorterInventory implements IInventory
    {
        public ItemStack[][] filters;
        final TileEntitySorter tile;
        
        public SorterInventory(final TileEntitySorter tile) {
            this.filters = new ItemStack[6][8];
            this.tile = tile;
            this.func_174888_l();
        }
        
        public int func_70302_i_() {
            return 48;
        }
        
        public boolean func_191420_l() {
            for (int i = 0; i < 6; ++i) {
                for (int j = 0; j < 8; ++j) {
                    if (!this.filters[i][j].func_190926_b()) {
                        return false;
                    }
                }
            }
            return true;
        }
        
        public ItemStack func_70301_a(final int slot) {
            return this.filters[slot / 8][slot % 8];
        }
        
        public ItemStack func_70298_a(final int slot, final int amount) {
            ItemStack stack = this.func_70301_a(slot);
            if (!stack.func_190926_b()) {
                if (stack.func_190916_E() <= amount) {
                    this.func_70299_a(slot, null);
                }
                else {
                    stack = stack.func_77979_a(amount);
                    if (stack.func_190916_E() == 0) {
                        this.func_70299_a(slot, null);
                    }
                }
            }
            return stack;
        }
        
        public ItemStack func_70304_b(final int slot) {
            final ItemStack stack = this.func_70301_a(slot);
            if (!stack.func_190926_b()) {
                this.func_70299_a(slot, null);
            }
            return stack;
        }
        
        public void func_70299_a(final int slot, final ItemStack stack) {
            this.filters[slot / 8][slot % 8] = stack;
            if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
                stack.func_190920_e(this.func_70297_j_());
            }
        }
        
        public void func_174888_l() {
            for (int i = 0; i < this.filters.length; ++i) {
                for (int j = 0; j < this.filters[i].length; ++j) {
                    this.filters[i][j] = ItemStack.field_190927_a;
                }
            }
        }
        
        public String func_70005_c_() {
            return "IESorterLayout";
        }
        
        public boolean func_145818_k_() {
            return false;
        }
        
        public ITextComponent func_145748_c_() {
            return (ITextComponent)new TextComponentString(this.func_70005_c_());
        }
        
        public int func_70297_j_() {
            return 1;
        }
        
        public boolean func_70300_a(final EntityPlayer player) {
            return true;
        }
        
        public void func_174889_b(final EntityPlayer player) {
        }
        
        public void func_174886_c(final EntityPlayer player) {
        }
        
        public boolean func_94041_b(final int slot, final ItemStack stack) {
            return true;
        }
        
        public void func_70296_d() {
            this.tile.func_70296_d();
        }
        
        public void writeToNBT(final NBTTagList list) {
            for (int i = 0; i < this.filters.length; ++i) {
                for (int j = 0; j < this.filters[i].length; ++j) {
                    if (!this.filters[i][j].func_190926_b()) {
                        final NBTTagCompound itemTag = new NBTTagCompound();
                        itemTag.func_74774_a("Slot", (byte)(i * 8 + j));
                        this.filters[i][j].func_77955_b(itemTag);
                        list.func_74742_a((NBTBase)itemTag);
                    }
                }
            }
        }
        
        public void readFromNBT(final NBTTagList list) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound itemTag = list.func_150305_b(i);
                final int slot = itemTag.func_74771_c("Slot") & 0xFF;
                if (slot >= 0 && slot < this.func_70302_i_()) {
                    this.filters[slot / 8][slot % 8] = new ItemStack(itemTag);
                }
            }
        }
        
        public int func_174887_a_(final int id) {
            return 0;
        }
        
        public void func_174885_b(final int id, final int value) {
        }
        
        public int func_174890_g() {
            return 0;
        }
    }
    
    private enum EnumFilterResult
    {
        INVALID, 
        VALID_FILTERED, 
        VALID_UNFILTERED;
    }
}

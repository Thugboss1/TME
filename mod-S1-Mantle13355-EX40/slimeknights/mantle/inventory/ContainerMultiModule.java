// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.ObjectUtils;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import com.google.common.collect.Sets;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;
import net.minecraft.inventory.Container;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;

public class ContainerMultiModule<T extends TileEntity & IInventory> extends BaseContainer<T>
{
    public List<Container> subContainers;
    protected Map<Integer, Container> slotContainerMap;
    protected Map<Container, Pair<Integer, Integer>> subContainerSlotRanges;
    protected int subContainerSlotStart;
    protected Set<Container> shiftClickContainers;
    
    public ContainerMultiModule(final T tile) {
        super(tile);
        this.subContainers = Lists.newArrayList();
        this.slotContainerMap = Maps.newHashMap();
        this.subContainerSlotRanges = Maps.newHashMap();
        this.subContainerSlotStart = -1;
        this.shiftClickContainers = Sets.newHashSet();
    }
    
    public void addSubContainer(final Container subcontainer, final boolean preferForShiftClick) {
        if (this.subContainers.isEmpty()) {
            this.subContainerSlotStart = this.field_75151_b.size();
        }
        this.subContainers.add(subcontainer);
        if (preferForShiftClick) {
            this.shiftClickContainers.add(subcontainer);
        }
        final int begin = this.field_75151_b.size();
        for (final Object slot : subcontainer.field_75151_b) {
            final SlotWrapper wrapper = new SlotWrapper((Slot)slot);
            this.func_75146_a(wrapper);
            this.slotContainerMap.put(wrapper.field_75222_d, subcontainer);
        }
        final int end = this.field_75151_b.size();
        this.subContainerSlotRanges.put(subcontainer, (Pair<Integer, Integer>)Pair.of((Object)begin, (Object)end));
    }
    
    public <TC extends Container> TC getSubContainer(final Class<TC> clazz) {
        return this.getSubContainer(clazz, 0);
    }
    
    public <TC extends Container> TC getSubContainer(final Class<TC> clazz, int index) {
        for (final Container sub : this.subContainers) {
            if (clazz.isAssignableFrom(sub.getClass())) {
                --index;
            }
            if (index < 0) {
                return (TC)sub;
            }
        }
        return null;
    }
    
    public Container getSlotContainer(final int slotNumber) {
        if (this.slotContainerMap.containsKey(slotNumber)) {
            return this.slotContainerMap.get(slotNumber);
        }
        return this;
    }
    
    @Override
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        for (final Container sub : this.subContainers) {
            if (!sub.func_75145_c(playerIn)) {
                return false;
            }
        }
        return super.func_75145_c(playerIn);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        for (final Container sub : this.subContainers) {
            sub.func_75134_a(playerIn);
        }
        super.func_75134_a(playerIn);
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType type, final EntityPlayer player) {
        if (slotId == -999 && type == ClickType.QUICK_CRAFT) {
            for (final Container container : this.subContainers) {
                container.func_184996_a(slotId, dragType, type, player);
            }
        }
        return super.func_184996_a(slotId, dragType, type, player);
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        final Slot slot = this.field_75151_b.get(index);
        if (slot == null || !slot.func_75216_d()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack ret = slot.func_75211_c().func_77946_l();
        final ItemStack itemstack = slot.func_75211_c().func_77946_l();
        final Container container = this.getSlotContainer(index);
        boolean nothingDone = true;
        if (container != this) {
            nothingDone &= this.moveToTileInventory(itemstack);
            nothingDone &= this.moveToPlayerInventory(itemstack);
        }
        else if (index < this.subContainerSlotStart || (index < this.playerInventoryStart && this.subContainerSlotStart < 0)) {
            nothingDone &= this.refillAnyContainer(itemstack, this.subContainers);
            nothingDone &= this.moveToPlayerInventory(itemstack);
            nothingDone &= this.moveToAnyContainer(itemstack, this.subContainers);
        }
        else {
            if (index < this.playerInventoryStart || this.playerInventoryStart < 0) {
                return ItemStack.field_190927_a;
            }
            nothingDone &= this.moveToTileInventory(itemstack);
            nothingDone &= this.moveToAnyContainer(itemstack, this.subContainers);
        }
        if (nothingDone) {
            return ItemStack.field_190927_a;
        }
        return this.notifySlotAfterTransfer(playerIn, itemstack, ret, slot);
    }
    
    @Nonnull
    protected ItemStack notifySlotAfterTransfer(final EntityPlayer player, @Nonnull final ItemStack stack, @Nonnull final ItemStack original, final Slot slot) {
        slot.func_75220_a(stack, original);
        if (stack.func_190916_E() == original.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        slot.func_75215_d(stack);
        slot.func_190901_a(player, stack);
        if (slot.func_75216_d() && slot.func_75211_c().func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        }
        return original;
    }
    
    protected boolean moveToTileInventory(@Nonnull final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        int end = this.subContainerSlotStart;
        if (end < 0) {
            end = this.playerInventoryStart;
        }
        return !this.func_75135_a(itemstack, 0, end, false);
    }
    
    protected boolean moveToPlayerInventory(@Nonnull final ItemStack itemstack) {
        return !itemstack.func_190926_b() && this.playerInventoryStart > 0 && !this.func_75135_a(itemstack, this.playerInventoryStart, this.field_75151_b.size(), true);
    }
    
    protected boolean moveToAnyContainer(@Nonnull final ItemStack itemstack, final Collection<Container> containers) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        for (final Container submodule : containers) {
            if (this.moveToContainer(itemstack, submodule)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean moveToContainer(@Nonnull final ItemStack itemstack, final Container container) {
        final Pair<Integer, Integer> range = this.subContainerSlotRanges.get(container);
        return !this.func_75135_a(itemstack, (int)range.getLeft(), (int)range.getRight(), false);
    }
    
    protected boolean refillAnyContainer(@Nonnull final ItemStack itemstack, final Collection<Container> containers) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        for (final Container submodule : containers) {
            if (this.refillContainer(itemstack, submodule)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean refillContainer(@Nonnull final ItemStack itemstack, final Container container) {
        final Pair<Integer, Integer> range = this.subContainerSlotRanges.get(container);
        return !this.mergeItemStackRefill(itemstack, (int)range.getLeft(), (int)range.getRight(), false);
    }
    
    public <TE extends TileEntity> TE detectTE(final Class<TE> clazz) {
        return (TE)ObjectUtils.firstNonNull((Object[])new TileEntity[] { this.detectChest(this.pos.func_177978_c(), clazz), this.detectChest(this.pos.func_177974_f(), clazz), this.detectChest(this.pos.func_177968_d(), clazz), this.detectChest(this.pos.func_177976_e(), clazz) });
    }
    
    private <TE extends TileEntity> TE detectChest(final BlockPos pos, final Class<TE> clazz) {
        final TileEntity te = this.world.func_175625_s(pos);
        if (te != null && clazz.isAssignableFrom(te.getClass())) {
            return (TE)te;
        }
        return null;
    }
}

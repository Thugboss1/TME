// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.world.ILockableContainer;
import net.minecraft.inventory.InventoryLargeChest;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.base.Objects;
import codechicken.lib.util.ItemUtils;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.Capability;

public class InventoryUtils
{
    @CapabilityInject(IItemHandler.class)
    public static final Capability<IItemHandler> ITEM_HANDLER;
    
    @Deprecated
    public static boolean hasItemHandlerCap(final TileEntity tileEntity, final EnumFacing face) {
        return tileEntity != null && (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face) || tileEntity instanceof ISidedInventory || tileEntity instanceof IInventory);
    }
    
    @Deprecated
    public static IItemHandler getItemHandlerCap(final TileEntity tileEntity, final EnumFacing face) {
        if (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face)) {
            return (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face);
        }
        if (tileEntity instanceof ISidedInventory && face != null) {
            return (IItemHandler)new SidedInvWrapper((ISidedInventory)tileEntity, face);
        }
        if (tileEntity instanceof IInventory) {
            return (IItemHandler)new InvWrapper((IInventory)tileEntity);
        }
        return (IItemHandler)new EmptyHandler();
    }
    
    @Nonnull
    public static ItemStack newItemStack(final Item item, final int size, final int damage, final NBTTagCompound tag) {
        final ItemStack stack = new ItemStack(item, size, damage);
        stack.func_77982_d(tag);
        return stack;
    }
    
    public static int actualDamage(@Nonnull final ItemStack stack) {
        return Items.field_151045_i.getDamage(stack);
    }
    
    @Nonnull
    public static ItemStack decrStackSize(final IInventory inv, final int slot, final int size) {
        final ItemStack item = inv.func_70301_a(slot);
        if (item.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (item.func_190916_E() <= size) {
            inv.func_70299_a(slot, ItemStack.field_190927_a);
            inv.func_70296_d();
            return item;
        }
        final ItemStack itemstack1 = item.func_77979_a(size);
        if (item.func_190916_E() == 0) {
            inv.func_70299_a(slot, ItemStack.field_190927_a);
        }
        else {
            inv.func_70299_a(slot, item);
        }
        inv.func_70296_d();
        return itemstack1;
    }
    
    public static ItemStack removeStackFromSlot(final IInventory inv, final int slot) {
        final ItemStack stack = inv.func_70301_a(slot);
        inv.func_70299_a(slot, ItemStack.field_190927_a);
        return stack;
    }
    
    public static int incrStackSize(@Nonnull final ItemStack base, @Nonnull final ItemStack addition) {
        if (canStack(base, addition)) {
            return incrStackSize(base, addition.func_190916_E());
        }
        return 0;
    }
    
    public static int incrStackSize(@Nonnull final ItemStack base, final int addition) {
        final int totalSize = base.func_190916_E() + addition;
        if (totalSize <= base.func_77976_d()) {
            return addition;
        }
        if (base.func_190916_E() < base.func_77976_d()) {
            return base.func_77976_d() - base.func_190916_E();
        }
        return 0;
    }
    
    public static NBTTagList writeItemStacksToTag(final ItemStack[] items) {
        return writeItemStacksToTag(items, 64);
    }
    
    public static NBTTagList writeItemStacksToTag(final ItemStack[] items, final int maxQuantity) {
        final NBTTagList tagList = new NBTTagList();
        for (int i = 0; i < items.length; ++i) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74777_a("Slot", (short)i);
            items[i].func_77955_b(tag);
            if (maxQuantity > 32767) {
                tag.func_74768_a("Quantity", items[i].func_190916_E());
            }
            else if (maxQuantity > 127) {
                tag.func_74777_a("Quantity", (short)items[i].func_190916_E());
            }
            tagList.func_74742_a((NBTBase)tag);
        }
        return tagList;
    }
    
    public static void readItemStacksFromTag(final ItemStack[] items, final NBTTagList tagList) {
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound tag = tagList.func_150305_b(i);
            final int b = tag.func_74765_d("Slot");
            items[b] = new ItemStack(tag);
            if (tag.func_74764_b("Quantity")) {
                items[b].func_190920_e(((NBTPrimitive)tag.func_74781_a("Quantity")).func_150287_d());
            }
        }
    }
    
    public static int getInsertibleQuantity(final InventoryRange inv, @Nonnull ItemStack stack) {
        int quantity = 0;
        stack = ItemUtils.copyStack(stack, Integer.MAX_VALUE);
        for (final int slot : inv.slots) {
            quantity += fitStackInSlot(inv, slot, stack);
        }
        return quantity;
    }
    
    public static int getInsertibleQuantity(final IInventory inv, @Nonnull final ItemStack stack) {
        return getInsertibleQuantity(new InventoryRange(inv), stack);
    }
    
    public static int fitStackInSlot(final InventoryRange inv, final int slot, final ItemStack stack) {
        final ItemStack base = inv.inv.func_70301_a(slot);
        if (!canStack(base, stack) || !inv.canInsertItem(slot, stack)) {
            return 0;
        }
        final int fit = base.func_190926_b() ? inv.inv.func_70297_j_() : incrStackSize(base, inv.inv.func_70297_j_() - base.func_190916_E());
        return Math.min(fit, stack.func_190916_E());
    }
    
    public static int fitStackInSlot(final IInventory inv, final int slot, @Nonnull final ItemStack stack) {
        return fitStackInSlot(new InventoryRange(inv), slot, stack);
    }
    
    public static int insertItem(final InventoryRange inv, @Nonnull ItemStack stack, final boolean simulate) {
        stack = stack.func_77946_l();
        for (int pass = 0; pass < 2; ++pass) {
            for (final int slot : inv.slots) {
                final ItemStack base = inv.inv.func_70301_a(slot);
                if (pass == 0 != base.func_190926_b()) {
                    final int fit = fitStackInSlot(inv, slot, stack);
                    if (fit != 0) {
                        if (!base.func_190926_b()) {
                            stack.func_190918_g(fit);
                            if (!simulate) {
                                base.func_190917_f(fit);
                                inv.inv.func_70299_a(slot, base);
                            }
                        }
                        else {
                            if (!simulate) {
                                inv.inv.func_70299_a(slot, ItemUtils.copyStack(stack, fit));
                            }
                            stack.func_190918_g(fit);
                        }
                        if (stack.func_190916_E() == 0) {
                            return 0;
                        }
                    }
                }
            }
        }
        return stack.func_190916_E();
    }
    
    public static int insertItem(final IInventory inv, @Nonnull final ItemStack stack, final boolean simulate) {
        return insertItem(new InventoryRange(inv), stack, simulate);
    }
    
    public static ItemStack getExtractableStack(final InventoryRange inv, final int slot) {
        final ItemStack stack = inv.inv.func_70301_a(slot);
        if (stack.func_190926_b() || !inv.canExtractItem(slot, stack)) {
            return ItemStack.field_190927_a;
        }
        return stack;
    }
    
    public static ItemStack getExtractableStack(final IInventory inv, final int slot) {
        return getExtractableStack(new InventoryRange(inv), slot);
    }
    
    public static boolean areStacksIdentical(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        if (stack1.func_190926_b() || stack2.func_190926_b()) {
            return stack1 == stack2;
        }
        return stack1.func_77973_b() == stack2.func_77973_b() && stack1.func_77952_i() == stack2.func_77952_i() && stack1.func_190916_E() == stack2.func_190916_E() && Objects.equal((Object)stack1.func_77978_p(), (Object)stack2.func_77978_p());
    }
    
    public static IInventory getInventory(final World world, final BlockPos pos) {
        return getInventory(world.func_175625_s(pos));
    }
    
    public static IInventory getInventory(final TileEntity tile) {
        if (!(tile instanceof IInventory)) {
            return null;
        }
        if (tile instanceof TileEntityChest) {
            return getChest((TileEntityChest)tile);
        }
        return (IInventory)tile;
    }
    
    public static IInventory getChest(final TileEntityChest chest) {
        for (final EnumFacing fside : EnumFacing.Plane.HORIZONTAL) {
            if (chest.func_145831_w().func_180495_p(chest.func_174877_v().func_177972_a(fside)).func_177230_c() == chest.func_145838_q()) {
                return (IInventory)new InventoryLargeChest("container.chestDouble", (ILockableContainer)chest.func_145831_w().func_175625_s(chest.func_174877_v().func_177972_a(fside)), (ILockableContainer)chest);
            }
        }
        return (IInventory)chest;
    }
    
    public static boolean canStack(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        return stack1.func_190926_b() || stack2.func_190926_b() || (stack1.func_77973_b() == stack2.func_77973_b() && (!stack2.func_77981_g() || stack2.func_77952_i() == stack1.func_77952_i()) && ItemStack.func_77970_a(stack2, stack1) && stack1.func_77985_e());
    }
    
    public static void consumeItem(final IInventory inv, final int slot) {
        final ItemStack stack = inv.func_70301_a(slot);
        final Item item = stack.func_77973_b();
        if (item.hasContainerItem(stack)) {
            final ItemStack container = item.getContainerItem(stack);
            inv.func_70299_a(slot, container);
        }
        else {
            inv.func_70298_a(slot, 1);
        }
    }
    
    public static int stackSize(final IInventory inv, final int slot) {
        final ItemStack stack = inv.func_70301_a(slot);
        return stack.func_190926_b() ? 0 : stack.func_190916_E();
    }
    
    public static void dropOnClose(final EntityPlayer player, final IInventory inv) {
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70304_b(i);
            if (!stack.func_190926_b()) {
                player.func_71019_a(stack, false);
            }
        }
    }
    
    public static NBTTagCompound savePersistant(final ItemStack stack, final NBTTagCompound tag) {
        stack.func_77955_b(tag);
        tag.func_82580_o("id");
        tag.func_74778_a("name", stack.func_77973_b().getRegistryName().toString());
        return tag;
    }
    
    public static ItemStack loadPersistant(final NBTTagCompound tag) {
        final String name = tag.func_74779_i("name");
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(name));
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final int count = tag.func_74764_b("Count") ? tag.func_74771_c("Count") : 1;
        final int damage = tag.func_74764_b("Damage") ? tag.func_74765_d("Damage") : 0;
        final ItemStack stack = new ItemStack(item, count, damage);
        if (tag.func_150297_b("tag", 10)) {
            stack.func_77982_d(tag.func_74775_l("tag"));
        }
        return stack;
    }
    
    public static boolean canInsertStack(final IItemHandler handler, final int slot, final ItemStack stack) {
        return handler.insertItem(slot, stack, true) != stack;
    }
    
    public static boolean canExtractStack(final IItemHandler handler, final int slot) {
        final ItemStack stack = handler.getStackInSlot(slot);
        return !stack.func_190926_b() && !handler.extractItem(slot, stack.func_77976_d(), true).func_190926_b();
    }
    
    public static ItemStack insertItem(final IItemHandler handler, ItemStack insert, final boolean simulate) {
        insert = insert.func_77946_l();
        for (int pass = 0; pass < 2; ++pass) {
            for (int slot = 0; slot < handler.getSlots(); ++slot) {
                final ItemStack stack = handler.getStackInSlot(slot);
                if (pass != 0 || !stack.func_190926_b()) {
                    if (insert.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    insert = handler.insertItem(slot, insert, simulate);
                }
            }
        }
        return insert;
    }
    
    public static int countMatchingStacks(final IItemHandler handler, final ItemStack filter, final boolean insert) {
        int c = 0;
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            final ItemStack stack = handler.getStackInSlot(slot);
            if (!stack.func_190926_b() && ItemUtils.areStacksSameType(filter, stack)) {
                if (insert) {
                    if (!canInsertStack(handler, slot, stack)) {
                        continue;
                    }
                }
                else if (!canExtractStack(handler, slot)) {
                    continue;
                }
                c += stack.func_190916_E();
            }
        }
        return c;
    }
    
    public static int getInsertableQuantity(final IItemHandler handler, final ItemStack stack) {
        final ItemStack copy = ItemUtils.copyStack(stack, Integer.MAX_VALUE);
        int quantity = 0;
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            if (canInsertStack(handler, slot, copy)) {
                final ItemStack left = handler.insertItem(slot, copy, true);
                if (left.func_190926_b()) {
                    quantity += copy.func_190916_E();
                }
                else {
                    quantity += copy.func_190916_E() - left.func_190916_E();
                }
            }
        }
        return quantity;
    }
    
    public static boolean hasItemHandler_Raw(final TileEntity tile, final EnumFacing face) {
        return tile != null && tile.hasCapability((Capability)InventoryUtils.ITEM_HANDLER, face);
    }
    
    public static boolean hasItemHandler_Raw(final TileEntity tile, final int face) {
        return hasItemHandler_Raw(tile, EnumFacing.field_82609_l[face]);
    }
    
    public static boolean hasItemHandler_Raw(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return hasItemHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static boolean hasItemHandler_Raw(final IBlockAccess world, final BlockPos pos, final int face) {
        return hasItemHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static boolean hasItemHandler(final TileEntity tile, final EnumFacing face) {
        return hasItemHandler_Raw(tile, face) || tile instanceof IInventory || tile instanceof ISidedInventory;
    }
    
    public static boolean hasItemHandler(final TileEntity tile, final int face) {
        return hasItemHandler(tile, EnumFacing.field_82609_l[face]);
    }
    
    public static boolean hasItemHandler(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return hasItemHandler(world.func_175625_s(pos), face);
    }
    
    public static boolean hasItemHandler(final IBlockAccess world, final BlockPos pos, final int face) {
        return hasItemHandler(world.func_175625_s(pos), face);
    }
    
    public static IItemHandler getItemHandler_Raw(final TileEntity tile, final EnumFacing face) {
        if (!hasItemHandler(tile, face)) {
            return null;
        }
        if (hasItemHandler_Raw(tile, face)) {
            return (IItemHandler)tile.getCapability((Capability)InventoryUtils.ITEM_HANDLER, face);
        }
        if (tile instanceof ISidedInventory && face != null) {
            return (IItemHandler)new SidedInvWrapper((ISidedInventory)tile, face);
        }
        return (IItemHandler)new InvWrapper((IInventory)tile);
    }
    
    public static IItemHandler getItemHandler_Raw(final TileEntity tile, final int face) {
        return getItemHandler_Raw(tile, EnumFacing.field_82609_l[face]);
    }
    
    public static IItemHandler getItemHandler_Raw(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getItemHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static IItemHandler getItemHandler_Raw(final IBlockAccess world, final BlockPos pos, final int face) {
        return getItemHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static IItemHandler getItemHandlerOr(final TileEntity tile, final EnumFacing face, final IItemHandler _default) {
        final IItemHandler handler = hasItemHandler(tile, face) ? getItemHandler_Raw(tile, face) : null;
        return (handler != null) ? handler : _default;
    }
    
    public static IItemHandler getItemHandlerOr(final TileEntity tile, final int face, final IItemHandler _default) {
        return hasItemHandler(tile, face) ? getItemHandler_Raw(tile, face) : _default;
    }
    
    public static IItemHandler getItemHandlerOr(final IBlockAccess world, final BlockPos pos, final EnumFacing face, final IItemHandler _default) {
        return getItemHandlerOr(world.func_175625_s(pos), face, _default);
    }
    
    public static IItemHandler getItemHandlerOr(final IBlockAccess world, final BlockPos pos, final int face, final IItemHandler _default) {
        return getItemHandlerOr(world.func_175625_s(pos), face, _default);
    }
    
    public static IItemHandler getItemHandler(final TileEntity tile, final EnumFacing face) {
        return getItemHandlerOr(tile, face, null);
    }
    
    public static IItemHandler getItemHandler(final TileEntity tile, final int face) {
        return getItemHandlerOr(tile, face, null);
    }
    
    public static IItemHandler getItemHandler(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getItemHandlerOr(world, pos, face, null);
    }
    
    public static IItemHandler getItemHandler(final IBlockAccess world, final BlockPos pos, final int face) {
        return getItemHandlerOr(world, pos, face, null);
    }
    
    public static IItemHandler getItemHandlerOrEmpty(final TileEntity tile, final EnumFacing face) {
        return getItemHandlerOr(tile, face, EmptyHandler.INSTANCE);
    }
    
    public static IItemHandler getItemHandlerOrEmpty(final TileEntity tile, final int face) {
        return getItemHandlerOr(tile, face, EmptyHandler.INSTANCE);
    }
    
    public static IItemHandler getItemHandlerOrEmpty(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getItemHandlerOr(world.func_175625_s(pos), face, EmptyHandler.INSTANCE);
    }
    
    public static IItemHandler getItemHandlerOrEmpty(final IBlockAccess world, final BlockPos pos, final int face) {
        return getItemHandlerOr(world.func_175625_s(pos), face, EmptyHandler.INSTANCE);
    }
    
    static {
        ITEM_HANDLER = null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import slimeknights.mantle.util.SlimeknightException;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.IWorldNameable;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import com.google.common.collect.Lists;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;

public abstract class BaseContainer<T extends TileEntity> extends Container
{
    protected double maxDist;
    protected T tile;
    protected final Block originalBlock;
    protected final BlockPos pos;
    protected final World world;
    protected final IItemHandler itemHandler;
    public List<Container> subContainers;
    protected int playerInventoryStart;
    
    public BaseContainer(final T tile) {
        this(tile, null);
    }
    
    public BaseContainer(final T tile, final EnumFacing invDir) {
        this.maxDist = 64.0;
        this.subContainers = Lists.newArrayList();
        this.playerInventoryStart = -1;
        this.tile = tile;
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, invDir)) {
            this.itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, invDir);
        }
        else {
            this.itemHandler = (IItemHandler)new EmptyHandler();
        }
        this.world = tile.func_145831_w();
        this.pos = tile.func_174877_v();
        this.originalBlock = this.world.func_180495_p(this.pos).func_177230_c();
    }
    
    public void syncOnOpen(final EntityPlayerMP playerOpened) {
        final WorldServer server = playerOpened.func_71121_q();
        for (final EntityPlayer player : server.field_73010_i) {
            if (player == playerOpened) {
                continue;
            }
            if (player.field_71070_bA instanceof BaseContainer && this.sameGui((BaseContainer)player.field_71070_bA)) {
                this.syncWithOtherContainer((BaseContainer)player.field_71070_bA, playerOpened);
                return;
            }
        }
        this.syncNewContainer(playerOpened);
    }
    
    public T getTile() {
        return this.tile;
    }
    
    public IItemHandler getItemHandler() {
        return this.itemHandler;
    }
    
    protected void syncWithOtherContainer(final BaseContainer<T> otherContainer, final EntityPlayerMP player) {
    }
    
    protected void syncNewContainer(final EntityPlayerMP player) {
    }
    
    public boolean sameGui(final BaseContainer otherContainer) {
        return this.tile == otherContainer.tile;
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        final Block block = this.world.func_180495_p(this.pos).func_177230_c();
        return block != Blocks.field_150350_a && block == this.originalBlock && playerIn.func_70092_e(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177952_p() + 0.5) <= this.maxDist;
    }
    
    @Nonnull
    public NonNullList<ItemStack> func_75138_a() {
        return (NonNullList<ItemStack>)super.func_75138_a();
    }
    
    public String getInventoryDisplayName() {
        IWorldNameable nameable = null;
        if (this.itemHandler instanceof InvWrapper) {
            nameable = (IWorldNameable)((InvWrapper)this.itemHandler).getInv();
            if (nameable.func_145748_c_() == null) {
                nameable = null;
            }
        }
        if (nameable == null && this.tile instanceof IWorldNameable) {
            nameable = (IWorldNameable)this.tile;
        }
        if (nameable != null) {
            final ITextComponent textName = nameable.func_145748_c_();
            return (textName != null) ? textName.func_150254_d() : nameable.func_70005_c_();
        }
        return null;
    }
    
    protected void addPlayerInventory(final InventoryPlayer playerInventory, final int xCorner, final int yCorner) {
        int index = 9;
        final int start = this.field_75151_b.size();
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)playerInventory, index, xCorner + col * 18, yCorner + row * 18));
                ++index;
            }
        }
        index = 0;
        for (int col2 = 0; col2 < 9; ++col2) {
            this.func_75146_a(new Slot((IInventory)playerInventory, index, xCorner + col2 * 18, yCorner + 58));
            ++index;
        }
        this.playerInventoryStart = start;
    }
    
    @Nonnull
    protected Slot func_75146_a(final Slot slotIn) {
        if (this.playerInventoryStart >= 0) {
            throw new SlimeknightException("BaseContainer: Player inventory has to be last slots. Add all slots before adding the player inventory.");
        }
        return super.func_75146_a(slotIn);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        if (this.playerInventoryStart < 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            final int end = this.field_75151_b.size();
            if (index < this.playerInventoryStart) {
                if (!this.func_75135_a(itemstack2, this.playerInventoryStart, end, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, this.playerInventoryStart, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return itemstack;
    }
    
    protected boolean func_75135_a(@Nonnull final ItemStack stack, final int startIndex, final int endIndex, final boolean useEndIndex) {
        boolean ret = this.mergeItemStackRefill(stack, startIndex, endIndex, useEndIndex);
        if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
            ret |= this.mergeItemStackMove(stack, startIndex, endIndex, useEndIndex);
        }
        return ret;
    }
    
    protected boolean mergeItemStackRefill(@Nonnull final ItemStack stack, final int startIndex, final int endIndex, final boolean useEndIndex) {
        if (stack.func_190916_E() <= 0) {
            return false;
        }
        boolean flag1 = false;
        int k = startIndex;
        if (useEndIndex) {
            k = endIndex - 1;
        }
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0 && ((!useEndIndex && k < endIndex) || (useEndIndex && k >= startIndex))) {
                final Slot slot = this.field_75151_b.get(k);
                final ItemStack itemstack1 = slot.func_75211_c();
                if (!itemstack1.func_190926_b() && itemstack1.func_77973_b() == stack.func_77973_b() && (!stack.func_77981_g() || stack.func_77960_j() == itemstack1.func_77960_j()) && ItemStack.func_77970_a(stack, itemstack1) && this.func_94530_a(stack, slot)) {
                    final int l = itemstack1.func_190916_E() + stack.func_190916_E();
                    final int limit = Math.min(stack.func_77976_d(), slot.func_178170_b(stack));
                    if (l <= limit) {
                        stack.func_190920_e(0);
                        itemstack1.func_190920_e(l);
                        slot.func_75218_e();
                        flag1 = true;
                    }
                    else if (itemstack1.func_190916_E() < limit) {
                        stack.func_190918_g(limit - itemstack1.func_190916_E());
                        itemstack1.func_190920_e(limit);
                        slot.func_75218_e();
                        flag1 = true;
                    }
                }
                if (useEndIndex) {
                    --k;
                }
                else {
                    ++k;
                }
            }
        }
        return flag1;
    }
    
    protected boolean mergeItemStackMove(@Nonnull final ItemStack stack, final int startIndex, final int endIndex, final boolean useEndIndex) {
        if (stack.func_190916_E() <= 0) {
            return false;
        }
        boolean flag1 = false;
        int k;
        if (useEndIndex) {
            k = endIndex - 1;
        }
        else {
            k = startIndex;
        }
        while ((!useEndIndex && k < endIndex) || (useEndIndex && k >= startIndex)) {
            final Slot slot = this.field_75151_b.get(k);
            final ItemStack itemstack1 = slot.func_75211_c();
            if (itemstack1.func_190926_b() && slot.func_75214_a(stack) && this.func_94530_a(stack, slot)) {
                final int limit = slot.func_178170_b(stack);
                final ItemStack stack2 = stack.func_77946_l();
                if (stack2.func_190916_E() > limit) {
                    stack2.func_190920_e(limit);
                    stack.func_190918_g(limit);
                }
                else {
                    stack.func_190920_e(0);
                }
                slot.func_75215_d(stack2);
                slot.func_75218_e();
                flag1 = true;
                if (stack.func_190926_b()) {
                    break;
                }
            }
            if (useEndIndex) {
                --k;
            }
            else {
                ++k;
            }
        }
        return flag1;
    }
}

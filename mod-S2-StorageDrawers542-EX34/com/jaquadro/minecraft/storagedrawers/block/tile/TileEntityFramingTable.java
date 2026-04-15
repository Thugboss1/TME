// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockFramingTable;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrimCustom;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawersCustom;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;

public class TileEntityFramingTable extends TileEntity implements IInventory
{
    private ItemStack[] tableItemStacks;
    private String customName;
    private static final AxisAlignedBB ZERO_EXTENT_AABB;
    
    public TileEntityFramingTable() {
        this.tableItemStacks = new ItemStack[5];
        for (int i = 0; i < this.tableItemStacks.length; ++i) {
            this.tableItemStacks[i] = ItemStack.field_190927_a;
        }
    }
    
    public int func_70302_i_() {
        return this.tableItemStacks.length;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack item : this.tableItemStacks) {
            if (!item.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        return this.tableItemStacks[slot];
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int count) {
        if (this.tableItemStacks[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.tableItemStacks[slot].func_190916_E() <= count) {
            final ItemStack stack = this.tableItemStacks[slot];
            this.tableItemStacks[slot] = ItemStack.field_190927_a;
            this.func_70296_d();
            return stack;
        }
        final ItemStack stack = this.tableItemStacks[slot].func_77979_a(count);
        if (this.tableItemStacks[slot].func_190916_E() == 0) {
            this.tableItemStacks[slot] = ItemStack.field_190927_a;
        }
        this.func_70296_d();
        return stack;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int index) {
        if (!this.tableItemStacks[index].func_190926_b()) {
            final ItemStack stack = this.tableItemStacks[index];
            this.tableItemStacks[index] = ItemStack.field_190927_a;
            this.func_70296_d();
            return stack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack stack) {
        this.tableItemStacks[slot] = stack;
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : "storagedrawers.container.framingTable";
    }
    
    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    public void setCustomName(final String name) {
        this.customName = name;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.func_145831_w().func_175625_s(this.field_174879_c) == this && player.func_70092_e(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        if (slot == 0) {
            return isItemValidDrawer(stack);
        }
        return slot != 4 && (slot >= 1 && slot < 4) && isItemValidMaterial(stack);
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    public static boolean isItemValidDrawer(@Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        return block instanceof BlockDrawersCustom || block instanceof BlockTrimCustom;
    }
    
    public static boolean isItemValidMaterial(@Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (block == null) {
            return false;
        }
        final IBlockState state = block.func_176203_a(stack.func_77960_j());
        return state.func_185914_p();
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        final NBTTagList itemList = tag.func_150295_c("Items", 10);
        this.tableItemStacks = new ItemStack[this.func_70302_i_()];
        for (int i = 0; i < this.tableItemStacks.length; ++i) {
            this.tableItemStacks[i] = ItemStack.field_190927_a;
        }
        for (int i = 0; i < itemList.func_74745_c(); ++i) {
            final NBTTagCompound item = itemList.func_150305_b(i);
            final byte slot = item.func_74771_c("Slot");
            if (slot >= 0 && slot < this.tableItemStacks.length) {
                this.tableItemStacks[slot] = new ItemStack(item);
            }
        }
        if (tag.func_150297_b("CustomName", 8)) {
            this.customName = tag.func_74779_i("CustomName");
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        super.func_189515_b(tag);
        final NBTTagList itemList = new NBTTagList();
        for (int i = 0; i < this.tableItemStacks.length; ++i) {
            if (!this.tableItemStacks[i].func_190926_b()) {
                final NBTTagCompound item = new NBTTagCompound();
                item.func_74774_a("Slot", (byte)i);
                this.tableItemStacks[i].func_77955_b(item);
                itemList.func_74742_a((NBTBase)item);
            }
        }
        tag.func_74782_a("Items", (NBTBase)itemList);
        if (this.func_145818_k_()) {
            tag.func_74778_a("CustomName", this.customName);
        }
        return tag;
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        return tag;
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 5, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.func_145839_a(pkt.func_148857_g());
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockFramingTable) || !(boolean)state.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE)) {
            return TileEntityFramingTable.ZERO_EXTENT_AABB;
        }
        final int side = ((EnumFacing)state.func_177229_b((IProperty)BlockFramingTable.FACING)).func_176745_a();
        int xOff = 0;
        int zOff = 0;
        if (side == 2) {
            xOff = 1;
        }
        if (side == 3) {
            xOff = -1;
        }
        if (side == 4) {
            zOff = -1;
        }
        if (side == 5) {
            zOff = 1;
        }
        final int xMin = Math.min(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177958_n() + xOff);
        final int xMax = Math.max(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177958_n() + xOff) + 1;
        final int zMin = Math.min(this.field_174879_c.func_177952_p(), this.field_174879_c.func_177952_p() + zOff);
        final int zMax = Math.max(this.field_174879_c.func_177952_p(), this.field_174879_c.func_177952_p() + zOff) + 1;
        return new AxisAlignedBB((double)xMin, (double)(this.field_174879_c.func_177956_o() + 1), (double)zMin, (double)xMax, (double)(this.field_174879_c.func_177956_o() + 2), (double)zMax);
    }
    
    static {
        ZERO_EXTENT_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}

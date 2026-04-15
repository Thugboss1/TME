// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.golems.seals;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.common.golems.client.gui.SealBaseGUI;
import thaumcraft.common.golems.client.gui.SealBaseContainer;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import thaumcraft.api.golems.seals.ISealConfigFilter;
import thaumcraft.api.golems.seals.ISealGui;
import thaumcraft.api.golems.seals.ISeal;

public abstract class SealFiltered implements ISeal, ISealGui, ISealConfigFilter
{
    NonNullList<ItemStack> filter;
    NonNullList<Integer> filterSize;
    boolean blacklist;
    
    public SealFiltered() {
        this.filter = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getFilterSize(), (Object)ItemStack.field_190927_a);
        this.filterSize = (NonNullList<Integer>)NonNullList.func_191197_a(this.getFilterSize(), (Object)0);
        this.blacklist = true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt) {
        ItemStackHelper.func_191283_b(nbt, (NonNullList)(this.filter = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getFilterSize(), (Object)ItemStack.field_190927_a)));
        for (final ItemStack s : this.filter) {
            if (s.func_190916_E() > 1) {
                s.func_190920_e(1);
            }
        }
        this.blacklist = nbt.func_74767_n("bl");
        this.filterSize = (NonNullList<Integer>)NonNullList.func_191197_a(this.getFilterSize(), (Object)0);
        final NBTTagList nbttaglist = nbt.func_150295_c("Sizes", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = nbttaglist.func_150305_b(i);
            final int j = nbttagcompound.func_74771_c("Slot") & 0xFF;
            if (j >= 0 && j < this.filterSize.size()) {
                this.filterSize.set(j, (Object)nbttagcompound.func_74762_e("Size"));
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt) {
        ItemStackHelper.func_191282_a(nbt, (NonNullList)this.filter);
        nbt.func_74757_a("bl", this.blacklist);
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.filterSize.size(); ++i) {
            final int size = (int)this.filterSize.get(i);
            if (size != 0) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                nbttagcompound.func_74774_a("Slot", (byte)i);
                nbttagcompound.func_74768_a("Size", size);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound);
            }
        }
        nbt.func_74782_a("Sizes", (NBTBase)nbttaglist);
    }
    
    @Override
    public Object returnContainer(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing side, final ISealEntity seal) {
        return new SealBaseContainer(player.field_71071_by, world, seal);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Object returnGui(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing side, final ISealEntity seal) {
        return new SealBaseGUI(player.field_71071_by, world, seal);
    }
    
    @Override
    public int[] getGuiCategories() {
        return new int[] { 0 };
    }
    
    @Override
    public int getFilterSize() {
        return 1;
    }
    
    @Override
    public NonNullList<ItemStack> getInv() {
        return this.filter;
    }
    
    @Override
    public NonNullList<Integer> getSizes() {
        return this.filterSize;
    }
    
    @Override
    public ItemStack getFilterSlot(final int i) {
        return (ItemStack)this.filter.get(i);
    }
    
    @Override
    public int getFilterSlotSize(final int i) {
        return (int)this.filterSize.get(i);
    }
    
    @Override
    public void setFilterSlot(final int i, final ItemStack stack) {
        this.filter.set(i, (Object)stack.func_77946_l());
    }
    
    @Override
    public void setFilterSlotSize(final int i, final int size) {
        this.filterSize.set(i, (Object)size);
    }
    
    @Override
    public boolean isBlacklist() {
        return this.blacklist;
    }
    
    @Override
    public void setBlacklist(final boolean black) {
        this.blacklist = black;
    }
    
    @Override
    public boolean hasStacksizeLimiters() {
        return false;
    }
}

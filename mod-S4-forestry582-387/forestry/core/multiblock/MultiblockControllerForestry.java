// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import com.mojang.authlib.GameProfile;
import com.google.common.collect.Multiset;
import forestry.api.multiblock.IMultiblockComponent;
import com.google.common.collect.HashMultiset;
import forestry.core.owner.IOwnerHandler;
import forestry.api.core.ForestryAPI;
import net.minecraft.world.World;
import forestry.api.core.IErrorLogic;
import forestry.core.owner.OwnerHandler;
import forestry.api.core.ILocatable;
import forestry.api.core.IErrorLogicSource;
import forestry.core.owner.IOwnedTile;
import net.minecraft.inventory.ISidedInventory;

public abstract class MultiblockControllerForestry extends MultiblockControllerBase implements ISidedInventory, IOwnedTile, IErrorLogicSource, ILocatable
{
    private final OwnerHandler ownerHandler;
    private final IErrorLogic errorLogic;
    
    protected MultiblockControllerForestry(final World world) {
        super(world);
        this.ownerHandler = new OwnerHandler();
        this.errorLogic = ForestryAPI.errorStateRegistry.createErrorLogic();
    }
    
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    public IErrorLogic getErrorLogic() {
        return this.errorLogic;
    }
    
    public World getWorldObj() {
        return this.world;
    }
    
    @Override
    protected void onMachineAssembled() {
        super.onMachineAssembled();
        if (this.world.field_72995_K) {
            return;
        }
        final Multiset<GameProfile> owners = (Multiset<GameProfile>)HashMultiset.create();
        for (final IMultiblockComponent part : this.connectedParts) {
            final GameProfile owner = part.getOwner();
            if (owner != null) {
                owners.add((Object)owner);
            }
        }
        GameProfile owner2 = null;
        int max = 0;
        for (final Multiset.Entry<GameProfile> entry : owners.entrySet()) {
            final int count = entry.getCount();
            if (count > max) {
                max = count;
                owner2 = (GameProfile)entry.getElement();
            }
        }
        if (owner2 != null) {
            this.getOwnerHandler().setOwner(owner2);
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        this.ownerHandler.writeToNBT(data);
        return data;
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        this.ownerHandler.readFromNBT(data);
    }
    
    public IInventoryAdapter getInternalInventory() {
        return FakeInventoryAdapter.instance();
    }
    
    public void func_70296_d() {
        this.getInternalInventory().func_70296_d();
    }
    
    public final int func_70302_i_() {
        return this.getInternalInventory().func_70302_i_();
    }
    
    public final ItemStack func_70301_a(final int slotIndex) {
        return this.getInternalInventory().func_70301_a(slotIndex);
    }
    
    public final ItemStack func_70298_a(final int slotIndex, final int amount) {
        return this.getInternalInventory().func_70298_a(slotIndex, amount);
    }
    
    public ItemStack func_70304_b(final int slotIndex) {
        return this.getInternalInventory().func_70304_b(slotIndex);
    }
    
    public final void func_70299_a(final int slotIndex, final ItemStack itemstack) {
        this.getInternalInventory().func_70299_a(slotIndex, itemstack);
    }
    
    public final int func_70297_j_() {
        return this.getInternalInventory().func_70297_j_();
    }
    
    public final void func_174889_b(final EntityPlayer player) {
        this.getInternalInventory().func_174889_b(player);
    }
    
    public final void func_174886_c(final EntityPlayer player) {
        this.getInternalInventory().func_174886_c(player);
    }
    
    public String func_70005_c_() {
        return this.getInternalInventory().func_70005_c_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.getInternalInventory().func_145748_c_();
    }
    
    public final boolean func_70300_a(final EntityPlayer player) {
        return this.getInternalInventory().func_70300_a(player);
    }
    
    public boolean func_145818_k_() {
        return this.getInternalInventory().func_145818_k_();
    }
    
    public final boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return this.getInternalInventory().func_94041_b(slotIndex, itemStack);
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.getInternalInventory().func_180463_a(side);
    }
    
    public final boolean func_180462_a(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.getInternalInventory().func_180462_a(slotIndex, itemStack, side);
    }
    
    public final boolean func_180461_b(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.getInternalInventory().func_180461_b(slotIndex, itemStack, side);
    }
    
    public int func_174887_a_(final int id) {
        return this.getInternalInventory().func_174887_a_(id);
    }
    
    public int func_174890_g() {
        return this.getInternalInventory().func_174890_g();
    }
    
    public void func_174885_b(final int id, final int value) {
        this.getInternalInventory().func_174885_b(id, value);
    }
    
    public void func_174888_l() {
        this.getInternalInventory().func_174888_l();
    }
}

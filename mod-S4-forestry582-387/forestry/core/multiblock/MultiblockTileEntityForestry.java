// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraft.world.World;
import forestry.core.config.Constants;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import net.minecraft.nbt.NBTBase;
import forestry.core.utils.PlayerUtil;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.gui.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import forestry.core.gui.IGuiHandlerTile;
import forestry.api.core.ILocatable;
import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.ISidedInventory;
import forestry.api.multiblock.MultiblockTileEntityBase;
import forestry.api.multiblock.IMultiblockLogic;

public abstract class MultiblockTileEntityForestry<T extends IMultiblockLogic> extends MultiblockTileEntityBase<T> implements ISidedInventory, IFilterSlotDelegate, ILocatable, IGuiHandlerTile
{
    @Nullable
    private GameProfile owner;
    
    public MultiblockTileEntityForestry(final T multiblockLogic) {
        super(multiblockLogic);
    }
    
    public void openGui(final EntityPlayer player) {
        GuiHandler.openGui(player, this);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        if (data.func_74764_b("owner")) {
            final NBTTagCompound ownerNbt = data.func_74775_l("owner");
            this.owner = PlayerUtil.readGameProfileFromNBT(ownerNbt);
        }
        this.getInternalInventory().readFromNBT(data);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound data) {
        data = super.func_189515_b(data);
        if (this.owner != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            PlayerUtil.writeGameProfile(nbt, this.owner);
            data.func_74782_a("owner", (NBTBase)nbt);
        }
        this.getInternalInventory().writeToNBT(data);
        return data;
    }
    
    public IInventoryAdapter getInternalInventory() {
        return FakeInventoryAdapter.instance();
    }
    
    public boolean allowsAutomation() {
        return false;
    }
    
    public boolean func_191420_l() {
        return this.getInternalInventory().func_191420_l();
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
    
    public final String func_70005_c_() {
        return this.getInternalInventory().func_70005_c_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.getInternalInventory().func_145748_c_();
    }
    
    public final boolean func_70300_a(final EntityPlayer player) {
        return this.getInternalInventory().func_70300_a(player);
    }
    
    public final boolean func_145818_k_() {
        return this.getInternalInventory().func_145818_k_();
    }
    
    public final boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return this.getInternalInventory().func_94041_b(slotIndex, itemStack);
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        if (this.allowsAutomation()) {
            return this.getInternalInventory().func_180463_a(side);
        }
        return Constants.SLOTS_NONE;
    }
    
    public final boolean func_180462_a(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.allowsAutomation() && this.getInternalInventory().func_180462_a(slotIndex, itemStack, side);
    }
    
    public final boolean func_180461_b(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.allowsAutomation() && this.getInternalInventory().func_180461_b(slotIndex, itemStack, side);
    }
    
    public final boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return this.getInternalInventory().canSlotAccept(slotIndex, itemStack);
    }
    
    public final boolean isLocked(final int slotIndex) {
        return this.getInternalInventory().isLocked(slotIndex);
    }
    
    public final World getWorldObj() {
        return this.field_145850_b;
    }
    
    @Nullable
    public final GameProfile getOwner() {
        return this.owner;
    }
    
    public final void setOwner(final GameProfile owner) {
        this.owner = owner;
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

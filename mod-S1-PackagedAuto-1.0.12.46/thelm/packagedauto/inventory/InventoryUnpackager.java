// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import thelm.packagedauto.api.IRecipeInfo;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.nbt.NBTTagCompound;
import thelm.packagedauto.api.IPackageItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.item.ItemStack;
import java.util.stream.IntStream;
import thelm.packagedauto.tile.TileBase;
import thelm.packagedauto.tile.TileUnpackager;

public class InventoryUnpackager extends InventoryTileBase
{
    public final TileUnpackager tile;
    
    public InventoryUnpackager(final TileUnpackager tile) {
        super(tile, 11);
        this.tile = tile;
        this.slots = IntStream.rangeClosed(0, 8).toArray();
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        if (index == 9) {
            this.updateRecipeList();
        }
        else if (index != 10) {
            this.clearRejectedIndexes();
        }
    }
    
    @Override
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = super.func_70298_a(index, count);
        if (index == 9) {
            this.updateRecipeList();
        }
        else if (index != 10) {
            this.clearRejectedIndexes();
        }
        return stack;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        switch (index) {
            case 9: {
                return stack.func_77973_b() instanceof IRecipeListItem;
            }
            case 10: {
                return stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            }
            default: {
                return stack.func_77973_b() instanceof IPackageItem;
            }
        }
    }
    
    @Override
    public int func_174887_a_(final int id) {
        if (id < 10) {
            return this.tile.trackers[id].getSyncValue();
        }
        switch (id) {
            case 10: {
                return this.tile.blocking ? 1 : 0;
            }
            case 11: {
                return this.tile.getEnergyStorage().getEnergyStored();
            }
            default: {
                return 0;
            }
        }
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        if (id < 10) {
            this.tile.trackers[id].setSyncValue(value);
        }
        switch (id) {
            case 10: {
                this.tile.blocking = (value != 0);
                break;
            }
            case 11: {
                this.tile.getEnergyStorage().setEnergyStored(value);
                break;
            }
        }
    }
    
    @Override
    public int func_174890_g() {
        return 12;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.updateRecipeList();
    }
    
    @Override
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return index != 9 && index != 10;
    }
    
    @Override
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return index != 9 && index != 10 && direction == EnumFacing.UP && !Arrays.stream(this.tile.trackers).anyMatch(t -> t.isEmpty());
    }
    
    public void updateRecipeList() {
        this.tile.recipeList.clear();
        final ItemStack listStack = this.func_70301_a(9);
        if (listStack.func_77973_b() instanceof IRecipeListItem) {
            this.tile.recipeList.addAll(((IRecipeListItem)listStack.func_77973_b()).getRecipeList(listStack).getRecipeList());
        }
        if (this.tile.func_145831_w() != null && !this.tile.func_145831_w().field_72995_K && this.tile.hostHelper != null) {
            this.tile.hostHelper.postPatternChange();
        }
    }
    
    public void clearRejectedIndexes() {
        for (final TileUnpackager.PackageTracker tracker : this.tile.trackers) {
            tracker.clearRejectedIndexes();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.tileentity.TileEntity;
import thelm.packagedauto.tile.TilePackagerExtension;
import java.util.function.Function;
import com.google.common.collect.Streams;
import net.minecraft.util.math.BlockPos;
import thelm.packagedauto.api.MiscUtil;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import thelm.packagedauto.api.IPackageItem;
import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.item.ItemStack;
import java.util.stream.IntStream;
import thelm.packagedauto.tile.TileBase;
import thelm.packagedauto.tile.TilePackager;

public class InventoryPackager extends InventoryTileBase
{
    public final TilePackager tile;
    
    public InventoryPackager(final TilePackager tile) {
        super(tile, 12);
        this.tile = tile;
        this.slots = IntStream.rangeClosed(0, 9).toArray();
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack stack) {
        if (index < 9 && !this.tile.func_145831_w().field_72995_K && this.tile.isWorking && !this.func_70301_a(index).func_190926_b() && (stack.func_190926_b() || !stack.func_77969_a(this.func_70301_a(index)) || !this.tile.isInputValid())) {
            this.tile.endProcess();
        }
        super.func_70299_a(index, stack);
        if (index == 10) {
            this.updatePatternList();
        }
    }
    
    @Override
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = super.func_70298_a(index, count);
        if (index < 9 && !this.tile.func_145831_w().field_72995_K && this.tile.isWorking && !this.func_70301_a(index).func_190926_b() && !this.tile.isInputValid()) {
            this.tile.endProcess();
        }
        if (index == 10) {
            this.updatePatternList();
        }
        return stack;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        switch (index) {
            case 9: {
                return false;
            }
            case 10: {
                return stack.func_77973_b() instanceof IRecipeListItem || stack.func_77973_b() instanceof IPackageItem;
            }
            case 11: {
                return stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            }
            default: {
                return !this.tile.isWorking || !this.func_70301_a(index).func_190926_b();
            }
        }
    }
    
    @Override
    public int func_174887_a_(final int id) {
        switch (id) {
            case 0: {
                return this.tile.remainingProgress;
            }
            case 1: {
                return this.tile.isWorking ? 1 : 0;
            }
            case 2: {
                return this.tile.mode.ordinal();
            }
            case 3: {
                return this.tile.getEnergyStorage().getEnergyStored();
            }
            default: {
                return 0;
            }
        }
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        switch (id) {
            case 0: {
                this.tile.remainingProgress = value;
                break;
            }
            case 1: {
                this.tile.isWorking = (value != 0);
                break;
            }
            case 2: {
                this.tile.mode = TilePackager.Mode.values()[value];
                break;
            }
            case 3: {
                this.tile.getEnergyStorage().setEnergyStored(value);
                break;
            }
        }
    }
    
    @Override
    public int func_174890_g() {
        return 4;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.updatePatternList();
    }
    
    @Override
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return index < 9;
    }
    
    @Override
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return index == 9 || (direction == EnumFacing.UP && index != 10 && index != 11);
    }
    
    public void updatePatternList() {
        this.tile.patternList.clear();
        final ItemStack listStack = this.func_70301_a(10);
        if (listStack.func_77973_b() instanceof IRecipeListItem) {
            final IRecipeInfo recipe;
            ((IRecipeListItem)listStack.func_77973_b()).getRecipeList(listStack).getRecipeList().forEach(recipe -> recipe.getPatterns().forEach(this.tile.patternList::add));
        }
        else if (listStack.func_77973_b() instanceof IPackageItem) {
            final IPackageItem packageItem = (IPackageItem)listStack.func_77973_b();
            final IRecipeInfo recipe = packageItem.getRecipeInfo(listStack);
            final int index = packageItem.getIndex(listStack);
            if (recipe != null && recipe.validPatternIndex(index)) {
                this.tile.patternList.add(recipe.getPatterns().get(index));
            }
        }
        switch (this.tile.mode) {
            case EXACT: {
                this.tile.disjoint = false;
                break;
            }
            case DISJOINT: {
                this.tile.disjoint = MiscUtil.arePatternsDisjoint(this.tile.patternList);
                break;
            }
            case FIRST: {
                this.tile.disjoint = true;
                break;
            }
        }
        if (this.tile.func_145831_w() != null && !this.tile.func_145831_w().field_72995_K && this.tile.hostHelper != null) {
            this.tile.hostHelper.postPatternChange();
        }
        if (this.tile.func_145831_w() != null) {
            Streams.stream(BlockPos.func_177980_a(this.tile.func_174877_v().func_177982_a(-1, -1, -1), this.tile.func_174877_v().func_177982_a(1, 1, 1))).map(this.tile.func_145831_w()::func_175625_s).filter(t -> t instanceof TilePackagerExtension).map(t -> t).forEach(t -> t.updatePatternList());
        }
    }
}

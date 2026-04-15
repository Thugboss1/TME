// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.item.ItemStack;
import java.util.stream.IntStream;
import thelm.packagedauto.tile.TileBase;
import thelm.packagedauto.tile.TileCrafter;

public class InventoryCrafter extends InventoryTileBase
{
    public final TileCrafter tile;
    
    public InventoryCrafter(final TileCrafter tile) {
        super(tile, 11);
        this.tile = tile;
        this.slots = IntStream.rangeClosed(0, 9).toArray();
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return index == 10 && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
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
                this.tile.getEnergyStorage().setEnergyStored(value);
                break;
            }
        }
    }
    
    @Override
    public int func_174890_g() {
        return 3;
    }
    
    @Override
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return this.tile.isWorking ? (index == 9) : (index != 10);
    }
}

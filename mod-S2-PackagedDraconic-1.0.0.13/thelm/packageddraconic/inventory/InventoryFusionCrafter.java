// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.tile.TileBase;
import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packagedauto.inventory.InventoryTileBase;

public class InventoryFusionCrafter extends InventoryTileBase
{
    public final TileFusionCrafter tile;
    
    public InventoryFusionCrafter(final TileFusionCrafter tile) {
        super((TileBase)tile, 3);
        this.tile = tile;
        this.slots = new int[] { 0, 1 };
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return index == 2 && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
    }
    
    public int func_174887_a_(final int id) {
        switch (id) {
            case 0: {
                return this.tile.progress;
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
    
    public void func_174885_b(final int id, final int value) {
        switch (id) {
            case 0: {
                this.tile.progress = (short)value;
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
    
    public int func_174890_g() {
        return 3;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return this.tile.isWorking ? (index == 1) : (index != 2);
    }
}

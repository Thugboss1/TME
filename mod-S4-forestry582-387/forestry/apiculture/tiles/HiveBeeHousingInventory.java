// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import forestry.api.apiculture.IBee;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeHousingInventory;

class HiveBeeHousingInventory implements IBeeHousingInventory
{
    @Nullable
    private ItemStack queen;
    @Nullable
    private ItemStack drone;
    private final TileHive hive;
    
    public HiveBeeHousingInventory(final TileHive hive) {
        this.hive = hive;
    }
    
    @Override
    public ItemStack getQueen() {
        if (this.queen == null) {
            final IBee bee = this.hive.getContainedBee();
            this.queen = BeeManager.beeRoot.getMemberStack(bee, EnumBeeType.QUEEN);
        }
        return this.queen;
    }
    
    @Override
    public ItemStack getDrone() {
        if (this.drone == null) {
            final IBee bee = this.hive.getContainedBee();
            this.drone = BeeManager.beeRoot.getMemberStack(bee, EnumBeeType.DRONE);
        }
        return this.drone;
    }
    
    @Override
    public void setQueen(final ItemStack itemstack) {
        this.queen = itemstack;
    }
    
    @Override
    public void setDrone(final ItemStack itemstack) {
        this.drone = itemstack;
    }
    
    @Override
    public boolean addProduct(final ItemStack product, final boolean all) {
        return true;
    }
}

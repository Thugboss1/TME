// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import forestry.core.errors.EnumErrorCode;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.world.biome.Biome;
import java.util.Set;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.Item;
import forestry.apiculture.ModuleApiculture;
import forestry.apiculture.items.ItemHabitatLocator;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.apiculture.items.HabitatLocatorLogic;
import forestry.api.core.IErrorSource;
import forestry.core.inventory.ItemInventory;

public class ItemInventoryHabitatLocator extends ItemInventory implements IErrorSource
{
    private static final short SLOT_ENERGY = 2;
    private static final short SLOT_SPECIMEN = 0;
    private static final short SLOT_ANALYZED = 1;
    private final HabitatLocatorLogic locatorLogic;
    
    public ItemInventoryHabitatLocator(final EntityPlayer player, final ItemStack itemstack) {
        super(player, 3, itemstack);
        final ItemHabitatLocator habitatLocator = (ItemHabitatLocator)itemstack.func_77973_b();
        this.locatorLogic = habitatLocator.getLocatorLogic();
    }
    
    private static boolean isEnergy(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        final Item item = itemstack.func_77973_b();
        return ModuleApiculture.getItems().honeyDrop == item || ModuleApiculture.getItems().honeydew == item;
    }
    
    @Override
    public void onSlotClick(final int slotIndex, final EntityPlayer player) {
        if (!this.func_70301_a(1).func_190926_b()) {
            if (this.locatorLogic.isBiomeFound()) {
                return;
            }
        }
        else if (!this.func_70301_a(0).func_190926_b()) {
            if (!isEnergy(this.func_70301_a(2))) {
                return;
            }
            this.func_70298_a(2, 1);
            this.func_70299_a(1, this.func_70301_a(0));
            this.func_70299_a(0, ItemStack.field_190927_a);
        }
        final ItemStack analyzed = this.func_70301_a(1);
        final IBee bee = BeeManager.beeRoot.getMember(analyzed);
        if (bee != null) {
            this.locatorLogic.startBiomeSearch(bee, player);
        }
    }
    
    public Set<Biome> getBiomesToSearch() {
        return this.locatorLogic.getTargetBiomes();
    }
    
    @Override
    public ImmutableSet<IErrorState> getErrorStates() {
        if (!this.func_70301_a(1).func_190926_b()) {
            return (ImmutableSet<IErrorState>)ImmutableSet.of();
        }
        final ImmutableSet.Builder<IErrorState> errorStates = (ImmutableSet.Builder<IErrorState>)ImmutableSet.builder();
        final ItemStack specimen = this.func_70301_a(0);
        if (!BeeManager.beeRoot.isMember(specimen)) {
            errorStates.add((Object)EnumErrorCode.NO_SPECIMEN);
        }
        if (!isEnergy(this.func_70301_a(2))) {
            errorStates.add((Object)EnumErrorCode.NO_HONEY);
        }
        return (ImmutableSet<IErrorState>)errorStates.build();
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 2) {
            return isEnergy(itemStack);
        }
        return slotIndex == 0 && BeeManager.beeRoot.isMember(itemStack);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import forestry.core.errors.EnumErrorCode;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.item.Item;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.IErrorSource;

public class ItemInventoryAlyzer extends ItemInventory implements IErrorSource
{
    public static final int SLOT_ENERGY = 0;
    public static final int SLOT_SPECIMEN = 1;
    public static final int SLOT_ANALYZE_1 = 2;
    public static final int SLOT_ANALYZE_2 = 3;
    public static final int SLOT_ANALYZE_3 = 4;
    public static final int SLOT_ANALYZE_4 = 5;
    public static final int SLOT_ANALYZE_5 = 6;
    
    public ItemInventoryAlyzer(final EntityPlayer player, final ItemStack itemstack) {
        super(player, 7, itemstack);
    }
    
    public static boolean isAlyzingFuel(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            final Item item = itemstack.func_77973_b();
            return beeItems.honeyDrop == item || beeItems.honeydew == item;
        }
        return false;
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, ItemStack itemStack) {
        if (slotIndex == 0) {
            return isAlyzingFuel(itemStack);
        }
        if (this.hasSpecimen() && this.func_70301_a(slotIndex).func_190926_b()) {
            return false;
        }
        itemStack = GeneticsUtil.convertToGeneticEquivalent(itemStack);
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(itemStack);
        if (speciesRoot == null) {
            return false;
        }
        if (slotIndex == 1) {
            return true;
        }
        final IIndividual individual = speciesRoot.getMember(itemStack);
        return individual != null && individual.isAnalyzed();
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack itemStack) {
        super.func_70299_a(index, itemStack);
        if (index == 1) {
            this.analyzeSpecimen(itemStack);
        }
    }
    
    private void analyzeSpecimen(ItemStack specimen) {
        if (specimen.func_190926_b()) {
            return;
        }
        final ItemStack convertedSpecimen = GeneticsUtil.convertToGeneticEquivalent(specimen);
        if (!ItemStack.func_77989_b(specimen, convertedSpecimen)) {
            this.func_70299_a(1, convertedSpecimen);
            specimen = convertedSpecimen;
        }
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(specimen);
        if (speciesRoot == null) {
            return;
        }
        final IIndividual individual = speciesRoot.getMember(specimen);
        if (individual != null && !individual.isAnalyzed()) {
            final boolean requiresEnergy = ModuleHelper.isEnabled("apiculture");
            if (requiresEnergy && !isAlyzingFuel(this.func_70301_a(0))) {
                return;
            }
            if (individual.analyze()) {
                final IBreedingTracker breedingTracker = speciesRoot.getBreedingTracker(this.player.field_70170_p, this.player.func_146103_bH());
                breedingTracker.registerSpecies(individual.getGenome().getPrimary());
                breedingTracker.registerSpecies(individual.getGenome().getSecondary());
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                individual.writeToNBT(nbttagcompound);
                specimen.func_77982_d(nbttagcompound);
                if (requiresEnergy) {
                    this.func_70298_a(0, 1);
                }
            }
        }
        this.func_70299_a(2, specimen);
        this.func_70299_a(1, ItemStack.field_190927_a);
    }
    
    @Override
    public final ImmutableSet<IErrorState> getErrorStates() {
        final ImmutableSet.Builder<IErrorState> errorStates = (ImmutableSet.Builder<IErrorState>)ImmutableSet.builder();
        if (!this.hasSpecimen()) {
            errorStates.add((Object)EnumErrorCode.NO_SPECIMEN);
        }
        else {
            final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(this.getSpecimen());
            if (speciesRoot != null && !isAlyzingFuel(this.func_70301_a(0))) {
                errorStates.add((Object)EnumErrorCode.NO_HONEY);
            }
        }
        return (ImmutableSet<IErrorState>)errorStates.build();
    }
    
    public ItemStack getSpecimen() {
        for (int i = 1; i <= 6; ++i) {
            final ItemStack itemStack = this.func_70301_a(i);
            if (!itemStack.func_190926_b()) {
                return itemStack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean hasSpecimen() {
        return !this.getSpecimen().func_190926_b();
    }
    
    @Override
    protected void onWriteNBT(final NBTTagCompound nbt) {
        final ItemStack energy = this.func_70301_a(0);
        int amount = 0;
        if (!energy.func_190926_b()) {
            amount = energy.func_190916_E();
        }
        nbt.func_74768_a("Charges", amount);
    }
}

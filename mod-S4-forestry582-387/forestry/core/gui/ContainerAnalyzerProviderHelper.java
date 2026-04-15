// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.nbt.NBTTagCompound;
import forestry.modules.ModuleHelper;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotAnalyzer;
import forestry.core.gui.slots.SlotLockable;
import net.minecraft.inventory.IInventory;
import forestry.core.ModuleCore;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import forestry.core.inventory.ItemInventoryAlyzer;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerAnalyzerProviderHelper
{
    private final EntityPlayer player;
    private final ContainerForestry container;
    @Nullable
    private final ItemInventoryAlyzer alyzerInventory;
    private final int analyzerIndex;
    
    public ContainerAnalyzerProviderHelper(final ContainerForestry container, final InventoryPlayer playerInventory) {
        this.player = playerInventory.field_70458_d;
        this.container = container;
        ItemInventoryAlyzer alyzerInventory = null;
        int analyzerIndex = -1;
        int i = 0;
        while (i < playerInventory.func_70302_i_()) {
            final ItemStack stack = playerInventory.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() == ModuleCore.getItems().portableAlyzer) {
                analyzerIndex = i;
                alyzerInventory = new ItemInventoryAlyzer(playerInventory.field_70458_d, stack);
                final Slot slot = container.func_75147_a((IInventory)playerInventory, i);
                if (slot instanceof SlotLockable) {
                    final SlotLockable lockable = (SlotLockable)slot;
                    lockable.lock();
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        this.analyzerIndex = analyzerIndex;
        if ((this.alyzerInventory = alyzerInventory) != null) {
            container.func_75146_a(new SlotAnalyzer(alyzerInventory, 0, -110, 20));
        }
    }
    
    @Nullable
    public Slot getAnalyzerSlot() {
        if (this.alyzerInventory == null) {
            return null;
        }
        return this.container.func_75147_a((IInventory)this.alyzerInventory, 0);
    }
    
    public void analyzeSpecimen(final int selectedSlot) {
        if (selectedSlot < 0 || this.alyzerInventory == null) {
            return;
        }
        final Slot specimenSlot = this.container.getForestrySlot(selectedSlot);
        ItemStack specimen = specimenSlot.func_75211_c();
        if (specimen.func_190926_b()) {
            return;
        }
        final ItemStack convertedSpecimen = GeneticsUtil.convertToGeneticEquivalent(specimen);
        if (!ItemStack.func_77989_b(specimen, convertedSpecimen)) {
            specimenSlot.func_75215_d(convertedSpecimen);
            specimen = convertedSpecimen;
        }
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(specimen);
        if (speciesRoot == null) {
            return;
        }
        final IIndividual individual = speciesRoot.getMember(specimen);
        if (individual != null && !individual.isAnalyzed()) {
            final boolean requiresEnergy = ModuleHelper.isEnabled("apiculture");
            final ItemStack energyStack = this.alyzerInventory.func_70301_a(0);
            if (requiresEnergy && !ItemInventoryAlyzer.isAlyzingFuel(energyStack)) {
                return;
            }
            if (individual.analyze()) {
                final IBreedingTracker breedingTracker = speciesRoot.getBreedingTracker(this.player.field_70170_p, this.player.func_146103_bH());
                breedingTracker.registerSpecies(individual.getGenome().getPrimary());
                breedingTracker.registerSpecies(individual.getGenome().getSecondary());
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                individual.writeToNBT(nbttagcompound);
                specimen = specimen.func_77946_l();
                specimen.func_77982_d(nbttagcompound);
                if (requiresEnergy) {
                    this.alyzerInventory.func_70298_a(0, 1);
                }
            }
            specimenSlot.func_75215_d(specimen);
        }
    }
}

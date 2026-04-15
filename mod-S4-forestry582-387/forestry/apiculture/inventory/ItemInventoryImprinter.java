// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.apiculture.IBeeGenome;
import java.util.Map;
import java.util.List;
import forestry.api.apiculture.IBeeRoot;
import forestry.apiculture.genetics.Bee;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.ItemInventory;

public class ItemInventoryImprinter extends ItemInventory
{
    private static final short specimenSlot = 0;
    private static final short imprintedSlot = 1;
    private int primaryIndex;
    private int secondaryIndex;
    
    public ItemInventoryImprinter(final EntityPlayer player, final ItemStack itemStack) {
        super(player, 2, itemStack);
        this.primaryIndex = 0;
        this.secondaryIndex = 0;
    }
    
    public void advancePrimary() {
        if (this.primaryIndex < BeeManager.beeRoot.getIndividualTemplates().size() - 1) {
            ++this.primaryIndex;
        }
        else {
            this.primaryIndex = 0;
        }
    }
    
    public void advanceSecondary() {
        if (this.secondaryIndex < BeeManager.beeRoot.getIndividualTemplates().size() - 1) {
            ++this.secondaryIndex;
        }
        else {
            this.secondaryIndex = 0;
        }
    }
    
    public void regressPrimary() {
        if (this.primaryIndex > 0) {
            --this.primaryIndex;
        }
        else {
            this.primaryIndex = BeeManager.beeRoot.getIndividualTemplates().size() - 1;
        }
    }
    
    public void regressSecondary() {
        if (this.secondaryIndex > 0) {
            --this.secondaryIndex;
        }
        else {
            this.secondaryIndex = BeeManager.beeRoot.getIndividualTemplates().size() - 1;
        }
    }
    
    public IAlleleBeeSpecies getPrimary() {
        return BeeManager.beeRoot.getIndividualTemplates().get(this.primaryIndex).getGenome().getPrimary();
    }
    
    public IAlleleBeeSpecies getSecondary() {
        return BeeManager.beeRoot.getIndividualTemplates().get(this.secondaryIndex).getGenome().getPrimary();
    }
    
    public IBee getSelectedBee() {
        final IBeeRoot beeRoot = BeeManager.beeRoot;
        final List<IBee> individualTemplates = beeRoot.getIndividualTemplates();
        final Map<String, IAllele[]> genomeTemplates = beeRoot.getGenomeTemplates();
        final IAllele[] templateActive = genomeTemplates.get(individualTemplates.get(this.primaryIndex).getIdent());
        final IAllele[] templateInactive = genomeTemplates.get(individualTemplates.get(this.secondaryIndex).getIdent());
        final IBeeGenome genome = beeRoot.templateAsGenome(templateActive, templateInactive);
        return new Bee(genome);
    }
    
    public int getPrimaryIndex() {
        return this.primaryIndex;
    }
    
    public int getSecondaryIndex() {
        return this.secondaryIndex;
    }
    
    public void setPrimaryIndex(final int index) {
        this.primaryIndex = index;
    }
    
    public void setSecondaryIndex(final int index) {
        this.secondaryIndex = index;
    }
    
    @Override
    public void onSlotClick(final int slotIndex, final EntityPlayer player) {
        final ItemStack specimen = this.func_70301_a(0);
        if (specimen.func_190926_b()) {
            return;
        }
        if (!BeeManager.beeRoot.isMember(specimen)) {
            return;
        }
        if (!this.func_70301_a(1).func_190926_b()) {
            return;
        }
        final IBee imprint = this.getSelectedBee();
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        imprint.writeToNBT(nbttagcompound);
        specimen.func_77982_d(nbttagcompound);
        this.func_70299_a(1, specimen);
        this.func_70299_a(0, ItemStack.field_190927_a);
    }
    
    @Override
    public String func_70005_c_() {
        return "Imprinter";
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return BeeManager.beeRoot.isMember(itemStack);
    }
}

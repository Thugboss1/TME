// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.circuit;

import java.util.Collection;
import binnie.core.util.Log;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import forestry.api.apiculture.IBeeGenome;
import com.google.common.collect.Lists;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.item.ItemStack;
import binnie.core.Mods;
import forestry.api.circuits.ICircuitLayout;
import java.util.List;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.circuits.ICircuit;

public class StimulatorCircuit implements ICircuit, IBeeModifier
{
    private final AlvearySimulatorCircuitType type;
    private final String uid;
    private final List<String> tooltip;
    
    public StimulatorCircuit(final AlvearySimulatorCircuitType type, final ICircuitLayout layout) {
        this.uid = "binnie.circuit.stimulator." + type.toString().toLowerCase();
        this.type = type;
        final ItemStack stack = new ItemStack(Mods.Forestry.item("thermionic_tubes"), 1, type.getRecipe());
        ChipsetManager.circuitRegistry.registerCircuit((ICircuit)this);
        ChipsetManager.solderManager.addRecipe(layout, stack, (ICircuit)this);
        this.tooltip = Lists.newArrayList();
    }
    
    public int getPowerUsage() {
        return this.type.getPower();
    }
    
    public void addTooltip(final String tt) {
        this.tooltip.add(tt);
    }
    
    public float getTerritoryModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.type.getTerritoryModifier(genome, currentModifier);
    }
    
    public float getMutationModifier(@Nonnull final IBeeGenome genome, @Nonnull final IBeeGenome mate, final float currentModifier) {
        return this.type.getMutationModifier(genome, mate, currentModifier);
    }
    
    public float getLifespanModifier(@Nonnull final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return this.type.getLifespanModifier(genome, mate, currentModifier);
    }
    
    public float getProductionModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.type.getProductionModifier(genome, currentModifier);
    }
    
    public float getFloweringModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.type.getFloweringModifier(genome, currentModifier);
    }
    
    public boolean isSealed() {
        return this.type.isSealed();
    }
    
    public boolean isSelfLighted() {
        return this.type.isSelfLighted();
    }
    
    public boolean isSunlightSimulated() {
        return this.type.isSunlightSimulated();
    }
    
    public boolean isHellish() {
        return this.type.isHellish();
    }
    
    public float getGeneticDecay(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.type.getGeneticDecay(genome, currentModifier);
    }
    
    @Nonnull
    public String getUID() {
        return this.uid;
    }
    
    @Nonnull
    public String getUnlocalizedName() {
        return this.uid;
    }
    
    public boolean isCircuitable(@Nonnull final Object tile) {
        Log.info("isCircuitable: " + tile, new Object[0]);
        return false;
    }
    
    public void onInsertion(final int slot, @Nonnull final Object tile) {
    }
    
    public void onLoad(final int slot, @Nonnull final Object tile) {
    }
    
    public void onRemoval(final int slot, @Nonnull final Object tile) {
    }
    
    public void onTick(final int slot, @Nonnull final Object tile) {
    }
    
    public void addTooltip(@Nonnull final List<String> list) {
        list.addAll(this.tooltip);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.stimulator;

import java.util.LinkedList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.apiculture.IBeeGenome;
import java.util.List;
import forestry.api.circuits.ICircuit;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitBoard;
import java.util.Arrays;
import binnie.core.machines.Machine;
import binnie.extrabees.circuit.StimulatorCircuit;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.core.machines.network.INetwork;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentStimulatorModifier extends ComponentBeeModifier implements INetwork.TilePacketSync, IBeeModifier, IBeeListener
{
    private float powerUsage;
    private boolean powered;
    private StimulatorCircuit[] modifiers;
    
    public ComponentStimulatorModifier(final Machine machine) {
        super(machine);
        this.powerUsage = 0.0f;
        this.powered = false;
        this.modifiers = new StimulatorCircuit[0];
    }
    
    public void onUpdate() {
        super.onUpdate();
        final StimulatorCircuit[] oldModifiers = this.modifiers;
        this.modifiers = this.getCircuits();
        this.powerUsage = 0.0f;
        for (final StimulatorCircuit beeMod : this.modifiers) {
            this.powerUsage += beeMod.getPowerUsage();
        }
        final boolean oldPowered = this.powered;
        this.powered = this.getUtil().hasEnergyMJ(this.powerUsage);
        if (this.powered != oldPowered || oldModifiers.length != this.modifiers.length || !Arrays.equals(oldModifiers, this.modifiers)) {
            this.getUtil().refreshBlock();
        }
    }
    
    @Nullable
    private ICircuitBoard getCircuit() {
        if (!this.getUtil().isSlotEmpty(0)) {
            return ChipsetManager.circuitRegistry.getCircuitBoard(this.getUtil().getStack(0));
        }
        return null;
    }
    
    private StimulatorCircuit[] getCircuits() {
        final ICircuitBoard board = this.getCircuit();
        if (board == null) {
            return new StimulatorCircuit[0];
        }
        final ICircuit[] circuits = board.getCircuits();
        final List<StimulatorCircuit> mod = new ArrayList<StimulatorCircuit>();
        for (final ICircuit circuit : circuits) {
            if (circuit instanceof StimulatorCircuit) {
                mod.add((StimulatorCircuit)circuit);
            }
        }
        return mod.toArray(new StimulatorCircuit[0]);
    }
    
    @Override
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getTerritoryModifier(genome, mod);
        }
        return mod;
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getMutationModifier(genome, mate, mod);
        }
        return mod;
    }
    
    @Override
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getLifespanModifier(genome, mate, mod);
        }
        return mod;
    }
    
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getProductionModifier(genome, mod);
        }
        return mod;
    }
    
    @Override
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getFloweringModifier(genome, mod);
        }
        return mod;
    }
    
    @Override
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        float mod = 1.0f;
        if (!this.powered) {
            return mod;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            mod *= beeMod.getGeneticDecay(genome, mod);
        }
        return mod;
    }
    
    @Override
    public boolean isSealed() {
        if (!this.powered) {
            return false;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            if (beeMod.isSealed()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isSelfLighted() {
        if (!this.powered) {
            return false;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            if (beeMod.isSelfLighted()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isSunlightSimulated() {
        if (!this.powered) {
            return false;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            if (beeMod.isSunlightSimulated()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isHellish() {
        if (!this.powered) {
            return false;
        }
        for (final IBeeModifier beeMod : this.modifiers) {
            if (beeMod.isHellish()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void wearOutEquipment(final int amount) {
        this.getUtil().useEnergyMJ(this.powerUsage);
    }
    
    @Override
    public void syncToNBT(final NBTTagCompound nbt) {
        final NBTTagList circuitsTag = new NBTTagList();
        for (final StimulatorCircuit modifier : this.modifiers) {
            circuitsTag.func_74742_a((NBTBase)new NBTTagString(modifier.getUID()));
        }
        nbt.func_74782_a("modifiers", (NBTBase)circuitsTag);
        nbt.func_74757_a("powered", this.powered);
    }
    
    @Override
    public void syncFromNBT(final NBTTagCompound nbt) {
        final NBTTagList circuitsTag = nbt.func_150295_c("modifiers", 8);
        final LinkedList<StimulatorCircuit> circuits = new LinkedList<StimulatorCircuit>();
        for (int i = 0; i < circuitsTag.func_74745_c(); ++i) {
            final ICircuit circuit = ChipsetManager.circuitRegistry.getCircuit(circuitsTag.func_150307_f(i));
            if (circuit instanceof StimulatorCircuit) {
                circuits.add((StimulatorCircuit)circuit);
            }
        }
        this.modifiers = circuits.toArray(new StimulatorCircuit[0]);
        this.powered = nbt.func_74767_n("powered");
    }
}

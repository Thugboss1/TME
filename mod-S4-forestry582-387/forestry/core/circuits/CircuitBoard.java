// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import forestry.core.utils.Translator;
import java.util.Collection;
import net.minecraft.client.gui.GuiScreen;
import java.util.ArrayList;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.circuits.ICircuit;
import javax.annotation.Nullable;
import forestry.api.circuits.ICircuitLayout;
import forestry.api.circuits.ICircuitBoard;

public class CircuitBoard implements ICircuitBoard
{
    private final EnumCircuitBoardType type;
    @Nullable
    private final ICircuitLayout layout;
    private final ICircuit[] circuits;
    
    public CircuitBoard(final EnumCircuitBoardType type, @Nullable final ICircuitLayout layout, final ICircuit[] circuits) {
        this.type = type;
        this.layout = layout;
        this.circuits = circuits;
    }
    
    public CircuitBoard(final NBTTagCompound nbttagcompound) {
        this.type = EnumCircuitBoardType.values()[nbttagcompound.func_74765_d("T")];
        ICircuitLayout layout = null;
        if (nbttagcompound.func_74764_b("LY")) {
            layout = ChipsetManager.circuitRegistry.getLayout(nbttagcompound.func_74779_i("LY"));
        }
        if (layout == null) {
            ChipsetManager.circuitRegistry.getDefaultLayout();
        }
        this.layout = layout;
        this.circuits = new ICircuit[4];
        for (int i = 0; i < 4; ++i) {
            if (nbttagcompound.func_74764_b("CA.I" + i)) {
                final ICircuit circuit = ChipsetManager.circuitRegistry.getCircuit(nbttagcompound.func_74779_i("CA.I" + i));
                if (circuit != null) {
                    this.circuits[i] = circuit;
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getPrimaryColor() {
        return this.type.getPrimaryColor();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getSecondaryColor() {
        return this.type.getSecondaryColor();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addTooltip(final List<String> list) {
        if (this.layout != null) {
            list.add(TextFormatting.GOLD + this.layout.getUsage() + ":");
            final List<String> extendedTooltip = new ArrayList<String>();
            for (final ICircuit circuit : this.circuits) {
                if (circuit != null) {
                    circuit.addTooltip(extendedTooltip);
                }
            }
            if (GuiScreen.func_146272_n() || extendedTooltip.size() <= 4) {
                list.addAll(extendedTooltip);
            }
            else {
                list.add(TextFormatting.ITALIC + "<" + Translator.translateToLocal("for.gui.tooltip.tmi") + ">");
            }
        }
        else {
            final int socketCount = this.type.getSockets();
            final String localizationKey = "item.for.circuitboard.tooltip." + ((socketCount == 1) ? "singular" : "plural");
            final String tooltip = Translator.translateToLocalFormatted(localizationKey, this.type.getSockets());
            list.add(tooltip);
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74777_a("T", (short)this.type.ordinal());
        if (this.layout != null) {
            nbttagcompound.func_74778_a("LY", this.layout.getUID());
        }
        for (int i = 0; i < this.circuits.length; ++i) {
            final ICircuit circuit = this.circuits[i];
            if (circuit != null) {
                nbttagcompound.func_74778_a("CA.I" + i, circuit.getUID());
            }
        }
        return nbttagcompound;
    }
    
    @Override
    public void onInsertion(final Object tile) {
        for (int i = 0; i < this.circuits.length; ++i) {
            final ICircuit circuit = this.circuits[i];
            if (circuit != null) {
                circuit.onInsertion(i, tile);
            }
        }
    }
    
    @Override
    public void onLoad(final Object tile) {
        for (int i = 0; i < this.circuits.length; ++i) {
            final ICircuit circuit = this.circuits[i];
            if (circuit != null) {
                circuit.onLoad(i, tile);
            }
        }
    }
    
    @Override
    public void onRemoval(final Object tile) {
        for (int i = 0; i < this.circuits.length; ++i) {
            final ICircuit circuit = this.circuits[i];
            if (circuit != null) {
                circuit.onRemoval(i, tile);
            }
        }
    }
    
    @Override
    public void onTick(final Object tile) {
        for (int i = 0; i < this.circuits.length; ++i) {
            final ICircuit circuit = this.circuits[i];
            if (circuit != null) {
                circuit.onTick(i, tile);
            }
        }
    }
    
    @Override
    public ICircuit[] getCircuits() {
        return this.circuits;
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        if (this.layout == null) {
            return CircuitSocketType.NONE;
        }
        return this.layout.getSocketType();
    }
}

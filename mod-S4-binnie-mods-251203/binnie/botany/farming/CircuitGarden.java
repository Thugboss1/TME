// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import forestry.api.farming.IFarmLogic;
import forestry.api.farming.FarmDirection;
import forestry.api.farming.IFarmHousing;
import com.google.common.base.Preconditions;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitLayout;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.core.circuits.BinnieCircuit;

public class CircuitGarden extends BinnieCircuit
{
    private boolean isManual;
    private final GardenLogic logic;
    
    public CircuitGarden(final EnumMoisture moisture, @Nullable final EnumAcidity ph, final boolean manual, final boolean fertilised, final ItemStack recipe, final ItemStack icon) {
        super(getName(moisture, ph, manual, fertilised), 4, getLayout(manual), recipe);
        this.isManual = manual;
        this.logic = new GardenLogic(moisture, ph, this.isManual, fertilised, icon, I18N.localise(this.getUnlocalizedName()));
        String info = I18N.localise("botany.moisture") + ": " + EnumHelper.getLocalisedName(moisture, true) + TextFormatting.GRAY + ", ";
        if (ph != null) {
            info = info + I18N.localise("botany.ph") + ": " + EnumHelper.getLocalisedName(ph, true) + TextFormatting.GRAY + ", ";
        }
        final String fertilizedKey = fertilised ? "for.binnie.circuit.garden.fertilized" : "for.binnie.circuit.garden.unfertilized";
        info = info + (fertilised ? TextFormatting.GREEN : TextFormatting.RED) + I18N.localise(fertilizedKey) + TextFormatting.GRAY;
        this.addTooltipString(I18N.localise("for.binnie.circuit.garden.info", info));
    }
    
    private static ICircuitLayout getLayout(final boolean manual) {
        final String layoutUid = manual ? "forestry.farms.manual" : "forestry.farms.managed";
        final ICircuitLayout layout = ChipsetManager.circuitRegistry.getLayout(layoutUid);
        Preconditions.checkState(layout != null, "Couldn't find Forestry circuit layout %s.", (Object)layoutUid);
        return layout;
    }
    
    private static String getName(final EnumMoisture moisture, @Nullable final EnumAcidity ph, final boolean manual, final boolean fertilised) {
        String name = "garden." + moisture.func_176610_l();
        if (ph != null) {
            name = name + '.' + ph.func_176610_l();
        }
        if (manual) {
            name += ".manual";
        }
        if (fertilised) {
            name += ".fert";
        }
        return name;
    }
    
    public CircuitGarden setManual() {
        this.isManual = true;
        return this;
    }
    
    @Override
    public boolean isCircuitable(final Object tile) {
        return tile instanceof IFarmHousing;
    }
    
    @Nullable
    private IFarmHousing getCircuitable(final Object tile) {
        if (!this.isCircuitable(tile)) {
            return null;
        }
        return (IFarmHousing)tile;
    }
    
    @Override
    public void onInsertion(final int slot, final Object tile) {
        final IFarmHousing housing = this.getCircuitable(tile);
        if (housing == null) {
            return;
        }
        this.logic.setManual(this.isManual);
        housing.setFarmLogic(FarmDirection.values()[slot], (IFarmLogic)this.logic);
    }
    
    @Override
    public void onLoad(final int slot, final Object tile) {
        this.onInsertion(slot, tile);
    }
    
    @Override
    public void onRemoval(final int slot, final Object tile) {
        final IFarmHousing farmHousing = this.getCircuitable(tile);
        if (farmHousing == null) {
            return;
        }
        farmHousing.resetFarmLogic(FarmDirection.values()[slot]);
    }
    
    @Override
    public void onTick(final int slot, final Object tile) {
    }
}

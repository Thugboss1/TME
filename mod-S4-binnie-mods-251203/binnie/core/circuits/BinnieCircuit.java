// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.circuits;

import java.util.Iterator;
import forestry.api.circuits.ChipsetManager;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ICircuitLayout;
import java.util.List;
import forestry.api.circuits.ICircuit;

public class BinnieCircuit implements ICircuit
{
    private final String uid;
    private final int limit;
    private final List<String> tooltips;
    
    public BinnieCircuit(final String uid, final int limit, final ICircuitLayout layout, final ItemStack itemStack) {
        this.tooltips = new ArrayList<String>();
        this.uid = "for.binnie.circuit." + uid;
        this.limit = limit;
        ChipsetManager.circuitRegistry.registerCircuit((ICircuit)this);
        if (!itemStack.func_190926_b()) {
            ChipsetManager.solderManager.addRecipe(layout, itemStack, (ICircuit)this);
        }
    }
    
    public void addTooltipString(final String string) {
        this.tooltips.add(string);
    }
    
    public String getUID() {
        return this.uid;
    }
    
    public String getUnlocalizedName() {
        return this.uid;
    }
    
    public void addTooltip(final List<String> list) {
        for (final String string : this.tooltips) {
            list.add(" - " + string);
        }
    }
    
    public boolean isCircuitable(final Object arg0) {
        return false;
    }
    
    public void onInsertion(final int arg0, final Object arg1) {
    }
    
    public void onLoad(final int arg0, final Object arg1) {
    }
    
    public void onRemoval(final int arg0, final Object arg1) {
    }
    
    public void onTick(final int arg0, final Object arg1) {
    }
}

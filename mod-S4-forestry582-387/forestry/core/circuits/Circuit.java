// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.core.utils.Translator;
import java.util.List;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuit;

public abstract class Circuit implements ICircuit
{
    private final String uid;
    
    protected Circuit(final String uid) {
        this.uid = uid;
        ChipsetManager.circuitRegistry.registerCircuit(this);
    }
    
    @Override
    public String getUID() {
        return "forestry." + this.uid;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.circuit." + this.uid;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        list.add(this.getLocalizedName());
        int i = 1;
        while (true) {
            final String unlocalizedDescription = this.getUnlocalizedName() + ".description." + i;
            final String description = Translator.translateToLocal(unlocalizedDescription);
            if (description.endsWith(unlocalizedDescription)) {
                break;
            }
            list.add(" - " + description);
            ++i;
        }
    }
}

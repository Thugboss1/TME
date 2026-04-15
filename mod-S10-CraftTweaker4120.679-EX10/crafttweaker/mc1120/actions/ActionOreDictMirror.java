// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.mc1120.oredict.MCOreDictEntry;
import net.minecraftforge.oredict.OreDictionary;
import crafttweaker.IAction;

public class ActionOreDictMirror implements IAction
{
    private final String idTarget;
    private final String idSource;
    
    public ActionOreDictMirror(final String idTarget, final String idSource) {
        this.idTarget = idTarget;
        this.idSource = idSource;
    }
    
    @Override
    public void apply() {
        final int sourceOreId = OreDictionary.getOreID(this.idSource);
        final int targetOreId = OreDictionary.getOreID(this.idTarget);
        MCOreDictEntry.getOredictContents().set(targetOreId, MCOreDictEntry.getOredictContents().get(sourceOreId));
        MCOreDictEntry.getOredictContentsUn().set(targetOreId, MCOreDictEntry.getOredictContentsUn().get(sourceOreId));
    }
    
    @Override
    public String describe() {
        return "Mirroring " + this.idSource + " to " + this.idTarget;
    }
}

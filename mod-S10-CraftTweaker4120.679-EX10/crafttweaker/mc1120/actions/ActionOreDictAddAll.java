// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import crafttweaker.IAction;

public class ActionOreDictAddAll implements IAction
{
    private final String idTarget;
    private final String idSource;
    
    public ActionOreDictAddAll(final String idTarget, final String idSource) {
        this.idTarget = idTarget;
        this.idSource = idSource;
    }
    
    @Override
    public void apply() {
        for (final ItemStack stack : OreDictionary.getOres(this.idSource)) {
            OreDictionary.registerOre(this.idTarget, stack);
        }
    }
    
    @Override
    public String describe() {
        return "Copying contents of ore dictionary entry " + this.idSource + " to " + this.idTarget;
    }
}

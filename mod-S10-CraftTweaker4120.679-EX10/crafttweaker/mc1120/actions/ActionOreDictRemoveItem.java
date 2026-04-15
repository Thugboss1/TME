// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;

public class ActionOreDictRemoveItem implements IAction
{
    private final String id;
    private final ItemStack item;
    
    public ActionOreDictRemoveItem(final String id, final ItemStack item) {
        this.id = id;
        this.item = item;
    }
    
    @Override
    public void apply() {
        OreDictionary.getOres(this.id, false).remove((Object)this.item);
    }
    
    @Override
    public String describe() {
        return "Removing " + this.item.func_82833_r() + " from ore dictionary entry " + this.id;
    }
}

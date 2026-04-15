// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;

public class ActionOreDictAddItem implements IAction
{
    private final String id;
    private final ItemStack item;
    
    public ActionOreDictAddItem(final String id, final ItemStack item) {
        this.id = id;
        this.item = item;
    }
    
    @Override
    public void apply() {
        OreDictionary.registerOre(this.id, this.item);
    }
    
    @Override
    public String describe() {
        return "Adding " + this.item.func_82833_r() + " to ore dictionary entry " + this.id;
    }
}

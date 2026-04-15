// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.block.BlockDispenser;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.IAction;

public class ActionRemoveDispenserBehavior implements IAction
{
    private final IItemDefinition item;
    
    public ActionRemoveDispenserBehavior(final IItemDefinition item) {
        this.item = item;
    }
    
    @Override
    public void apply() {
        BlockDispenser.field_149943_a.field_82596_a.remove(CraftTweakerMC.getItem(this.item));
    }
    
    @Override
    public String describe() {
        return "Removing dispenser behavior for item: " + this.item.getId();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.mc1120.dispenser.CTDispenserBehaviorWrapper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.block.BlockDispenser;
import crafttweaker.api.dispenser.IDispenserSoundFunction;
import crafttweaker.api.dispenser.IDispenserBehavior;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.IAction;

public class ActionAddDispenserBehavior implements IAction
{
    private final IItemDefinition item;
    private final IDispenserBehavior behavior;
    private final IDispenserSoundFunction soundFunction;
    
    public ActionAddDispenserBehavior(final IItemDefinition item, final IDispenserBehavior behavior, final IDispenserSoundFunction soundFunction) {
        this.item = item;
        this.behavior = behavior;
        this.soundFunction = soundFunction;
    }
    
    @Override
    public void apply() {
        BlockDispenser.field_149943_a.func_82595_a((Object)CraftTweakerMC.getItem(this.item), (Object)new CTDispenserBehaviorWrapper(this.behavior, this.soundFunction));
    }
    
    @Override
    public String describe() {
        return "Adding a dispenser behavior for item: " + this.item.getId();
    }
}

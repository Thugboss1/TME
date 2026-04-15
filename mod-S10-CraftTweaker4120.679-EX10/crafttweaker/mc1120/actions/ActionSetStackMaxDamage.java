// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraft.item.ItemStack;
import crafttweaker.IAction;

public class ActionSetStackMaxDamage implements IAction
{
    private final ItemStack stack;
    private final int damage;
    
    public ActionSetStackMaxDamage(final ItemStack stack, final int damage) {
        this.stack = stack;
        this.damage = damage;
    }
    
    private static void set(final ItemStack stack, final int damage) {
        if (!stack.func_190926_b()) {
            stack.func_77973_b().func_77656_e(damage);
        }
    }
    
    @Override
    public void apply() {
        set(this.stack, this.damage);
    }
    
    @Override
    public String describe() {
        return "Setting max damage of  " + this.stack.func_82833_r() + " to " + this.damage;
    }
}

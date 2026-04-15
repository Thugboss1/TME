// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraft.util.ResourceLocation;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;

public class ActionSetBlockHardness implements IAction
{
    private final ItemStack stack;
    private final float hardness;
    
    public ActionSetBlockHardness(final ItemStack stack, final float hardness) {
        this.stack = stack;
        this.hardness = hardness;
    }
    
    private static void set(final ItemStack stack, final float hardness) {
        if (isBlock(stack)) {
            final Block block = Block.func_149634_a(stack.func_77973_b());
            block.func_149711_c(hardness);
        }
        else {
            CraftTweakerAPI.logError("Item is not a block");
        }
    }
    
    public static boolean isBlock(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final ResourceLocation name = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)Block.func_149634_a(stack.func_77973_b()));
        return !name.toString().equals("minecraft:air") && Block.field_149771_c.func_148741_d((Object)name);
    }
    
    @Override
    public void apply() {
        if (isBlock(this.stack)) {
            set(this.stack, this.hardness);
        }
    }
    
    @Override
    public String describe() {
        if (isBlock(this.stack)) {
            return "Setting hardness of " + this.stack.func_82833_r() + " to " + this.hardness;
        }
        return "Unable to set hardness of " + this.stack.func_82833_r() + " because it is an Item";
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import java.util.List;
import net.minecraft.item.ItemStack;

public class XUMachineEnchanter
{
    public static final MachineSlotItem INPUT;
    public static final MachineSlotItem INPUT_LAPIS;
    public static final MachineSlotItem OUTPUT;
    public static Machine INSTANCE;
    
    public static void addRecipe(final ItemStack input, final ItemStack output, final int lapisNum, final int energy, final String gemLapis) {
        final RecipeBuilder builder = RecipeBuilder.newbuilder(XUMachineEnchanter.INSTANCE);
        builder.setItemInput(XUMachineEnchanter.INPUT, input);
        builder.setItemOutput(XUMachineEnchanter.OUTPUT, output);
        if (lapisNum > 0) {
            builder.setItemInput(XUMachineEnchanter.INPUT_LAPIS, gemLapis, lapisNum);
        }
        builder.setRFRate(energy, 40.0f);
        XUMachineEnchanter.INSTANCE.recipes_registry.addRecipe(builder.build());
    }
    
    public static void addRecipe(final List<ItemStack> input, final int input_amount, final ItemStack output, final int lapisNum, final int energy, final String gemLapis) {
        final RecipeBuilder builder = RecipeBuilder.newbuilder(XUMachineEnchanter.INSTANCE);
        builder.setItemInput(XUMachineEnchanter.INPUT, input, input_amount);
        builder.setItemOutput(XUMachineEnchanter.OUTPUT, output);
        if (lapisNum > 0) {
            builder.setItemInput(XUMachineEnchanter.INPUT_LAPIS, gemLapis, lapisNum);
        }
        builder.setRFRate(energy, 40.0f);
        XUMachineEnchanter.INSTANCE.recipes_registry.addRecipe(builder.build());
    }
    
    static {
        INPUT = new MachineSlotItem("input");
        INPUT_LAPIS = new MachineSlotItem("input_lapis", true, 64);
        OUTPUT = new MachineSlotItem("output");
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import java.util.List;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class XUMachineFurnace
{
    public static final MachineSlotItem INPUT;
    public static final MachineSlotItem OUTPUT;
    public static final Machine INSTANCE;
    
    public static void addRecipe(@Nonnull final ItemStack input, @Nonnull final ItemStack output) {
        final RecipeBuilder recipeBuilder = RecipeBuilder.newbuilder(XUMachineFurnace.INSTANCE);
        recipeBuilder.setItemInput(XUMachineFurnace.INPUT, input.func_77946_l());
        recipeBuilder.setItemOutput(XUMachineFurnace.OUTPUT, output.func_77946_l());
        recipeBuilder.setEnergy(2000);
        recipeBuilder.setProcessingTime(200);
        XUMachineFurnace.INSTANCE.recipes_registry.addRecipe(recipeBuilder.build());
    }
    
    static {
        INPUT = new MachineSlotItem("input");
        OUTPUT = new MachineSlotItem("output");
        INSTANCE = new Machine("extrautils2:furnace", 10000, 80, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineFurnace.INPUT), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineFurnace.OUTPUT), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/furnace_off", "extrautils2:machine/furnace_on", Machine.EnergyMode.USES_ENERGY, 16777215, null, null, null, null).setDefaults(2000, 100);
    }
}

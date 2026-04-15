// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.common.util.IEPotions;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;

public class ForestryHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
        final Fluid fluidHoney = FluidRegistry.getFluid("for.honey");
        if (fluidHoney != null) {
            SqueezerRecipe.addRecipe(new FluidStack(fluidHoney, 100), ItemStack.field_190927_a, "dropHoney", 6400);
            SqueezerRecipe.addRecipe(new FluidStack(fluidHoney, 100), ItemStack.field_190927_a, "dropHoneydew", 6400);
        }
    }
    
    @Override
    public void init() {
        FMLInterModComms.sendMessage("forestry", "add-backpack-items", "forestry.forester@immersiveengineering:seed:*");
    }
    
    @Override
    public void postInit() {
        ChemthrowerHandler.registerFlammable("bio.ethanol");
        ChemthrowerHandler.registerEffect("for.honey", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.sticky, 60, 1));
        ChemthrowerHandler.registerEffect("juice", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.sticky, 40, 0));
        final Item fertilizer = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "fertilizer_compound"));
        if (fertilizer != null) {
            BelljarHandler.registerBasicItemFertilizer(new ItemStack(fertilizer), 1.5f);
        }
    }
}

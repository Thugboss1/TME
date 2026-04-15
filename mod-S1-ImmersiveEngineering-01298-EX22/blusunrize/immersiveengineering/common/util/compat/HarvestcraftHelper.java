// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import java.lang.reflect.Field;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.HashMap;

public class HarvestcraftHelper extends IECompatModule
{
    static HashMap<String, Item> seeds;
    static HashMap<String, Item> foods;
    static HashMap<String, Block> crops;
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        final ItemStack waterBucket = new ItemStack(Items.field_151131_as);
        AssemblerHandler.registerSpecialQueryConverters(o -> {
            if (!(o instanceof OreIngredient)) {
                return null;
            }
            else if (((OreIngredient)o).apply(waterBucket)) {
                new AssemblerHandler.RecipeQuery(new FluidStack(FluidRegistry.WATER, 1000), 1000);
                return;
            }
            else {
                return null;
            }
        });
        final Fluid milk = FluidRegistry.getFluid("milk");
        if (milk != null) {
            final ItemStack milkBucket = new ItemStack(Items.field_151117_aB);
            AssemblerHandler.registerSpecialQueryConverters(o -> {
                if (!(o instanceof Ingredient)) {
                    return null;
                }
                else if (((Ingredient)o).apply(milkBucket)) {
                    new AssemblerHandler.RecipeQuery(new FluidStack(milk, 1000), 1000);
                    return;
                }
                else {
                    return null;
                }
            });
        }
    }
    
    @Override
    public void postInit() {
        try {
            final Class c_Types = Class.forName("com.pam.harvestcraft.blocks.CropRegistry");
            if (c_Types != null) {
                final Field f_seeds = c_Types.getDeclaredField("seeds");
                final Field f_foods = c_Types.getDeclaredField("foods");
                final Field f_crops = c_Types.getDeclaredField("crops");
                f_seeds.setAccessible(true);
                f_foods.setAccessible(true);
                f_crops.setAccessible(true);
                HarvestcraftHelper.seeds = (HashMap)f_seeds.get(null);
                HarvestcraftHelper.foods = (HashMap)f_foods.get(null);
                HarvestcraftHelper.crops = (HashMap)f_crops.get(null);
                final Field f_cropNames = c_Types.getDeclaredField("cropNames");
                for (final String type : (String[])f_cropNames.get(null)) {
                    addType(type);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static void addType(final String type) {
        final Item itemSeeds = HarvestcraftHelper.seeds.get(type);
        final Item itemFood = HarvestcraftHelper.foods.get(type);
        final Block blockCrop = HarvestcraftHelper.crops.get(type);
        if (itemSeeds != null && itemFood != null && blockCrop != null) {
            BelljarHandler.cropHandler.register(new ItemStack(itemSeeds), new ItemStack[] { new ItemStack(itemFood, 3), new ItemStack(itemSeeds) }, new ItemStack(Blocks.field_150346_d), blockCrop.func_176223_P());
        }
    }
    
    static {
        HarvestcraftHelper.seeds = new HashMap<String, Item>();
        HarvestcraftHelper.foods = new HashMap<String, Item>();
        HarvestcraftHelper.crops = new HashMap<String, Block>();
    }
}

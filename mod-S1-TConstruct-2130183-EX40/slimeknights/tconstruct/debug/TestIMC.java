// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.debug;

import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import slimeknights.tconstruct.shared.TinkerFluids;
import net.minecraft.nbt.NBTTagCompound;

public class TestIMC
{
    public static void testAll() {
        TinkerDebug.log.warn("IMC testing enabled, this will add unexpected recipes to the registries");
        alloy();
        blacklistMelting();
        addDryingRecipe();
        addHeadDrop();
    }
    
    public static void integrateSmeltery() {
        NBTTagCompound tag = new NBTTagCompound();
        FluidRegistry.registerFluid((Fluid)TinkerFluids.iron);
        tag.func_74778_a("fluid", "iron");
        tag.func_74778_a("ore", "Iron");
        FMLInterModComms.sendMessage("tconstruct", "integrateSmeltery", tag);
        tag = new NBTTagCompound();
        FluidRegistry.registerFluid((Fluid)TinkerFluids.gold);
        tag.func_74778_a("fluid", "gold");
        tag.func_74778_a("ore", "Gold");
        tag.func_74757_a("toolforge", true);
        final NBTTagList tagList = new NBTTagList();
        NBTTagCompound fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "gold");
        fluid.func_74768_a("Amount", 144);
        tagList.func_74742_a((NBTBase)fluid);
        fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "iron");
        fluid.func_74768_a("Amount", 108);
        tagList.func_74742_a((NBTBase)fluid);
        fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "water");
        fluid.func_74768_a("Amount", 1000);
        tagList.func_74742_a((NBTBase)fluid);
        tag.func_74782_a("alloy", (NBTBase)tagList);
        FMLInterModComms.sendMessage("tconstruct", "integrateSmeltery", tag);
    }
    
    private static void alloy() {
        final NBTTagList tagList = new NBTTagList();
        NBTTagCompound fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "manyullyn");
        fluid.func_74768_a("Amount", 144);
        tagList.func_74742_a((NBTBase)fluid);
        fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "iron");
        fluid.func_74768_a("Amount", 108);
        tagList.func_74742_a((NBTBase)fluid);
        fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "gold");
        fluid.func_74768_a("Amount", 36);
        tagList.func_74742_a((NBTBase)fluid);
        final NBTTagCompound message = new NBTTagCompound();
        message.func_74782_a("alloy", (NBTBase)tagList);
        FMLInterModComms.sendMessage("tconstruct", "alloy", message);
    }
    
    private static void blacklistMelting() {
        FMLInterModComms.sendMessage("tconstruct", "blacklistMelting", new ItemStack((Item)Items.field_151030_Z));
        OreDictionary.registerOre("ironHelmet", (Item)Items.field_151028_Y);
        FMLInterModComms.sendMessage("tconstruct", "blacklistMelting", "ironHelmet");
    }
    
    private static void addDryingRecipe() {
        NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74782_a("input", (NBTBase)new ItemStack(Blocks.field_150352_o).func_77955_b(new NBTTagCompound()));
        tagCompound.func_74782_a("output", (NBTBase)new ItemStack(Blocks.field_150340_R).func_77955_b(new NBTTagCompound()));
        tagCompound.func_74768_a("time", 180);
        FMLInterModComms.sendMessage("tconstruct", "addDryingRecipe", tagCompound);
        tagCompound = new NBTTagCompound();
        tagCompound.func_74778_a("input", "oreIron");
        tagCompound.func_74782_a("output", (NBTBase)new ItemStack(Blocks.field_150339_S).func_77955_b(new NBTTagCompound()));
        tagCompound.func_74768_a("time", 120);
        FMLInterModComms.sendMessage("tconstruct", "addDryingRecipe", tagCompound);
    }
    
    private static void addHeadDrop() {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74782_a("head", (NBTBase)new ItemStack(Blocks.field_150352_o).func_77955_b(new NBTTagCompound()));
        tagCompound.func_74778_a("entity", "minecraft:sheep");
        FMLInterModComms.sendMessage("tconstruct", "addHeadDrop", tagCompound);
    }
}

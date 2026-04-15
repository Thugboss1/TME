// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.fluid;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.nbt.NBTTagCompound;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public class IFOreFluid extends IFCustomFluid
{
    public static HashMap<String, Integer> CACHED_COLORS;
    
    public IFOreFluid(final String type) {
        super("if.ore_fluid_" + type, 300, new ResourceLocation("industrialforegoing", "blocks/fluids/ore_fluid_" + type + "_still"), new ResourceLocation("industrialforegoing", "blocks/fluids/ore_fluid_" + type + "_flow"));
    }
    
    public static String getOre(final FluidStack stack) {
        return (stack.tag != null && stack.tag.func_74764_b("Ore")) ? stack.tag.func_74779_i("Ore") : null;
    }
    
    public int getColor(final FluidStack stack) {
        final String ore = getOre(stack);
        if (ore != null) {
            if (IFOreFluid.CACHED_COLORS.containsKey(ore)) {
                return IFOreFluid.CACHED_COLORS.get(ore);
            }
            final String dust = "dust" + ore.replaceAll("ore", "");
            if (OreDictionary.doesOreNameExist(dust)) {
                final int color = ItemStackUtils.getColor((ItemStack)OreDictionary.getOres(ore).get(0));
                IFOreFluid.CACHED_COLORS.put(ore, color);
                return color;
            }
        }
        return super.getColor(stack);
    }
    
    public FluidStack getWithOre(final String ore, final int amount) {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("Ore", ore);
        return new FluidStack((Fluid)this, amount, compound);
    }
    
    public String getLocalizedName(final FluidStack stack) {
        final String ore = getOre(stack);
        if (ore != null && OreDictionary.getOres(ore).size() > 0) {
            return super.getLocalizedName(stack) + " (" + ((ItemStack)OreDictionary.getOres(ore).get(0)).func_82833_r() + ")";
        }
        return super.getLocalizedName(stack);
    }
    
    static {
        IFOreFluid.CACHED_COLORS = new HashMap<String, Integer>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.generator.PetrifiedFuelGeneratorTile;

public class PetrifiedFuelGeneratorBlock extends CustomOrientedBlock<PetrifiedFuelGeneratorTile>
{
    private int timeModifier;
    private float burnTimeMultiplier;
    
    public PetrifiedFuelGeneratorBlock() {
        super("petrified_fuel_generator", PetrifiedFuelGeneratorTile.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 1), "pdp", "gmg", "pfp", 'p', ItemRegistry.plastic, 'd', "gemDiamond", 'g', "gearGold", 'm', MachineCaseItem.INSTANCE, 'f', Blocks.field_150460_al);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.timeModifier = CustomConfiguration.config.getInt("timeModifier", "machines." + this.getRegistryName().func_110623_a().toString(), 20, 1, Integer.MAX_VALUE, "This config changes the RF/t the fuel produces based in the fuel burning time also changing for how much it burns. (RF/t = FuelBurningTime/%value%)");
        this.burnTimeMultiplier = CustomConfiguration.config.getFloat("burnTimeMultiplier", "machines." + this.getRegistryName().func_110623_a().toString(), 0.75f, 0.0f, Float.MAX_VALUE, "This config only changes for how much time a fuel burns. (FuelBurningTime = ItemBurningTime*%value%)");
    }
    
    public BookCategory getCategory() {
        return BookCategory.GENERATORS;
    }
    
    public int getTimeModifier() {
        return this.timeModifier;
    }
    
    public float getBurnTimeMultiplier() {
        return this.burnTimeMultiplier;
    }
}

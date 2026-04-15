// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.ResourcefulFurnaceTile;

public class ResourcefulFurnaceBlock extends CustomOrientedBlock<ResourcefulFurnaceTile>
{
    private int experienceMultiplier;
    
    public ResourcefulFurnaceBlock() {
        super("resourceful_furnace", ResourcefulFurnaceTile.class, Material.field_151576_e, 8000, 80);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.experienceMultiplier = CustomConfiguration.config.getInt("experienceMultiplier", "machines." + this.getRegistryName().func_110623_a().toString(), 50, 1, Integer.MAX_VALUE, "Essence multiplier for the furnace recipes.");
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 1), "pbp", "rmr", "pgp", 'p', ItemRegistry.plastic, 'b', Items.field_151133_ar, 'r', Blocks.field_150460_al, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
    
    public int getExperienceMultiplier() {
        return this.experienceMultiplier;
    }
}

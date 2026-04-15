// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.generator.BiofuelGeneratorTile;

public class BiofuelGeneratorBlock extends CustomOrientedBlock<BiofuelGeneratorTile>
{
    public int powerGeneration;
    
    public BiofuelGeneratorBlock() {
        super("biofuel_generator", BiofuelGeneratorTile.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "imi", "rir", 'p', ItemRegistry.plastic, 'f', Blocks.field_150460_al, 'i', Blocks.field_150331_J, 'm', MachineCaseItem.INSTANCE, 'r', Items.field_151072_bj);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.powerGeneration = CustomConfiguration.config.getInt("powerGeneration", "machines." + this.getRegistryName().func_110623_a().toString(), 160, 0, Integer.MAX_VALUE, "How much power the generator produces every tick");
    }
    
    public BookCategory getCategory() {
        return BookCategory.GENERATORS;
    }
}

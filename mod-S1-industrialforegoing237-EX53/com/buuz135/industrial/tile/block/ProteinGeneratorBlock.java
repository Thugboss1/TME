// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.tile.generator.ProteinGeneratorTile;

public class ProteinGeneratorBlock extends CustomOrientedBlock<ProteinGeneratorTile>
{
    public int powerGeneration;
    
    public ProteinGeneratorBlock() {
        super("protein_generator", ProteinGeneratorTile.class);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.powerGeneration = CustomConfiguration.config.getInt("powerGeneration", "machines." + this.getRegistryName().func_110623_a().toString(), 320, 0, Integer.MAX_VALUE, "How much power the generator produces every tick");
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "imi", "rir", 'p', ItemRegistry.plastic, 'f', Blocks.field_150460_al, 'i', Blocks.field_150331_J, 'm', BlockRegistry.biofuelGeneratorBlock, 'r', Items.field_151070_bp);
    }
    
    public BookCategory getCategory() {
        return BookCategory.GENERATORS;
    }
}

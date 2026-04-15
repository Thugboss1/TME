// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.MaterialStoneWorkFactoryTile;

public class MaterialStoneWorkFactoryBlock extends CustomOrientedBlock<MaterialStoneWorkFactoryTile>
{
    private boolean produceExNihiloDust;
    private boolean produceSilicon;
    
    public MaterialStoneWorkFactoryBlock() {
        super("material_stonework_factory", MaterialStoneWorkFactoryTile.class, Material.field_151576_e, 400, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pip", "amf", "lrw", 'p', ItemRegistry.plastic, 'i', Blocks.field_150462_ai, 'a', Items.field_151035_b, 'f', Blocks.field_150460_al, 'm', MachineCaseItem.INSTANCE, 'l', Items.field_151129_at, 'w', Items.field_151131_as, 'r', ItemRegistry.pinkSlime);
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.produceExNihiloDust = CustomConfiguration.config.getBoolean("produceExNihiloDust", "machines." + this.getRegistryName().func_110623_a().toString(), true, "If true, it will produce exnihilo dust crushing sand.");
        this.produceSilicon = CustomConfiguration.config.getBoolean("produceSilicon", "machines." + this.getRegistryName().func_110623_a().toString(), true, "If true, it will produce AE/RS silicon crushing sand or dust if it exist and 'produceExNihiloDust' is enabled.");
    }
    
    public boolean produceExNihiloDust() {
        return this.produceExNihiloDust;
    }
    
    public boolean produceSilicon() {
        return this.produceSilicon;
    }
}

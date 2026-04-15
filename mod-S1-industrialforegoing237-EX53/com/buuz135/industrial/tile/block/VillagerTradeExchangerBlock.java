// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.mob.VillagerTradeExchangerTile;

public class VillagerTradeExchangerBlock extends CustomOrientedBlock<VillagerTradeExchangerTile>
{
    public VillagerTradeExchangerBlock() {
        super("villager_trade_exchanger", VillagerTradeExchangerTile.class, Material.field_151576_e, 10000, 10);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 1), "pbp", "rmr", "pgp", 'p', ItemRegistry.plastic, 'b', Items.field_151043_k, 'r', Items.field_151166_bC, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.BlockDestroyerTile;

public class BlockDestroyerBlock extends CustomAreaOrientedBlock<BlockDestroyerTile>
{
    public BlockDestroyerBlock() {
        super("block_destroyer", BlockDestroyerTile.class, Material.field_151576_e, 100, 20, RangeType.FRONT, 0, 0, false);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pgp", "ams", "iri", 'p', ItemRegistry.plastic, 'g', "gearGold", 'a', Items.field_151035_b, 'm', MachineCaseItem.INSTANCE, 's', Items.field_151037_a, 'i', "gearIron", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> t = super.getTooltip(stack);
        t.add(new TextComponentTranslation("text.industrialforegoing.tooltip.fortune_addon", new Object[0]).func_150254_d());
        return t;
    }
}

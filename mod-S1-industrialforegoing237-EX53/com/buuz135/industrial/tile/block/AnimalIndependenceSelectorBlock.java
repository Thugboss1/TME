// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.AnimalIndependenceSelectorTile;

public class AnimalIndependenceSelectorBlock extends CustomAreaOrientedBlock<AnimalIndependenceSelectorTile>
{
    public AnimalIndependenceSelectorBlock() {
        super("animal_independence_selector", AnimalIndependenceSelectorTile.class, Material.field_151576_e, 400, 20, RangeType.FRONT, 5, 1, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pep", "eme", "dgd", 'p', ItemRegistry.plastic, 'e', "gemEmerald", 'm', MachineCaseItem.INSTANCE, 'd', "dyePurple", 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.ANIMAL_HUSBANDRY;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> t = super.getTooltip(stack);
        t.add(new TextComponentTranslation("text.industrialforegoing.tooltip.adult_filter", new Object[0]).func_150254_d());
        return t;
    }
}

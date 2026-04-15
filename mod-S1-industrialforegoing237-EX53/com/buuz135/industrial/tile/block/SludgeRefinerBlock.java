// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import java.util.Collection;
import com.buuz135.industrial.api.book.page.PageItemList;
import net.minecraft.client.resources.I18n;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.buuz135.industrial.api.book.IPage;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.api.recipe.SludgeEntry;
import java.util.List;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.utils.ItemStackWeightedItem;
import java.util.ArrayList;
import com.buuz135.industrial.tile.agriculture.SludgeRefinerTile;

public class SludgeRefinerBlock extends CustomOrientedBlock<SludgeRefinerTile>
{
    private static ArrayList<ItemStackWeightedItem> OUTPUTS;
    
    public SludgeRefinerBlock() {
        super("sludge_refiner", SludgeRefinerTile.class, Material.field_151576_e, 200, 10);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
    }
    
    public List<ItemStackWeightedItem> getItems() {
        if (SludgeRefinerBlock.OUTPUTS == null) {
            SludgeRefinerBlock.OUTPUTS = new ArrayList<ItemStackWeightedItem>();
            SludgeEntry.SLUDGE_RECIPES.forEach(entry -> SludgeRefinerBlock.OUTPUTS.add(new ItemStackWeightedItem(entry.getStack(), entry.getWeight())));
        }
        return SludgeRefinerBlock.OUTPUTS;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pbp", "fmf", "igi", 'p', ItemRegistry.plastic, 'b', Items.field_151133_ar, 'f', Blocks.field_150460_al, 'm', MachineCaseItem.INSTANCE, 'i', "gearIron", 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.AGRICULTURE;
    }
    
    @Override
    public List<IPage> getBookDescriptionPages() {
        final List<IPage> pages = super.getBookDescriptionPages();
        pages.addAll(PageItemList.generatePagesFromItemStacks((List<ItemStack>)SludgeEntry.SLUDGE_RECIPES.stream().map((Function<? super Object, ?>)SludgeEntry::getStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), I18n.func_135052_a("text.book.produced_items", new Object[0])));
        return pages;
    }
}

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
import com.buuz135.industrial.api.recipe.IReactorEntry;
import com.buuz135.industrial.api.recipe.BioReactorEntry;
import com.buuz135.industrial.api.book.IPage;
import java.util.List;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.generator.BioReactorTile;

public class BioReactorBlock extends CustomOrientedBlock<BioReactorTile>
{
    private int baseAmount;
    
    public BioReactorBlock() {
        super("bioreactor", BioReactorTile.class, Material.field_151576_e, 2000, 10);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.baseAmount = CustomConfiguration.config.getInt("baseBiofuel", "machines." + this.getRegistryName().func_110623_a().toString(), 80, 1, 4000, "Base biofuel amount in mb");
    }
    
    public int getBaseAmount() {
        return this.baseAmount;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pep", "sms", "bcb", 'p', ItemRegistry.plastic, 'e', Items.field_151071_bq, 's', Items.field_151123_aH, 'm', MachineCaseItem.INSTANCE, 'b', Items.field_151118_aC, 'c', Items.field_151102_aT);
    }
    
    public BookCategory getCategory() {
        return BookCategory.GENERATORS;
    }
    
    @Override
    public List<IPage> getBookDescriptionPages() {
        final List<IPage> pages = super.getBookDescriptionPages();
        pages.addAll(PageItemList.generatePagesFromItemStacks((List<ItemStack>)BioReactorEntry.BIO_REACTOR_ENTRIES.stream().map((Function<? super Object, ?>)IReactorEntry::getStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), I18n.func_135052_a("text.book.accepted_items", new Object[0])));
        return pages;
    }
}

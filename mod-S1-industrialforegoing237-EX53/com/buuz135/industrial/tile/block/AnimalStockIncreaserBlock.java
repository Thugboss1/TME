// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import java.util.Arrays;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.block.material.Material;
import java.util.List;
import com.buuz135.industrial.tile.agriculture.AnimalStockIncreaserTile;

public class AnimalStockIncreaserBlock extends CustomAreaOrientedBlock<AnimalStockIncreaserTile>
{
    public List<String> entityBlacklist;
    
    public AnimalStockIncreaserBlock() {
        super("animal_stock_increaser", AnimalStockIncreaserTile.class, Material.field_151576_e, 400, 20, RangeType.FRONT, 5, 1, true);
        this.entityBlacklist = new ArrayList<String>();
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pgp", "cmc", "dad", 'p', ItemRegistry.plastic, 'g', Items.field_151153_ao, 'c', Items.field_151150_bK, 'm', MachineCaseItem.INSTANCE, 'd', "dyePurple", 'a', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.ANIMAL_HUSBANDRY;
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.entityBlacklist = Arrays.asList(CustomConfiguration.config.getStringList("entityBlacklist", "machines." + this.getRegistryName().func_110623_a().toString(), new String[0], "A list of entities blacklist from being fed with the machine. Format: 'modid:entityid'"));
    }
}

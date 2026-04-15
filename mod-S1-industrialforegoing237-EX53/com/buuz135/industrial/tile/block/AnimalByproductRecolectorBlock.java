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
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.AnimalByproductRecolectorTile;

public class AnimalByproductRecolectorBlock extends CustomAreaOrientedBlock<AnimalByproductRecolectorTile>
{
    private int sewageAdult;
    private int sewageBaby;
    private int maxSludgeOperation;
    
    public AnimalByproductRecolectorBlock() {
        super("animal_byproduct_recolector", AnimalByproductRecolectorTile.class, Material.field_151576_e, 40, 2, RangeType.UP, 11, 0, true);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.sewageAdult = CustomConfiguration.config.getInt("sewageAdult", "machines." + this.getRegistryName().func_110623_a().toString(), 15, 1, Integer.MAX_VALUE, "Sewage produced by an adult animal");
        this.sewageBaby = CustomConfiguration.config.getInt("sewageBaby", "machines." + this.getRegistryName().func_110623_a().toString(), 5, 1, Integer.MAX_VALUE, "Sewage produced by a baby animal");
        this.maxSludgeOperation = CustomConfiguration.config.getInt("maxSludgeOperation", "machines." + this.getRegistryName().func_110623_a().toString(), 150, 1, Integer.MAX_VALUE, "Max sludge produced in an operation");
    }
    
    public int getSewageAdult() {
        return this.sewageAdult;
    }
    
    public int getSewageBaby() {
        return this.sewageBaby;
    }
    
    public int getMaxSludgeOperation() {
        return this.maxSludgeOperation;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pep", "bmb", "brb", 'p', ItemRegistry.plastic, 'e', Items.field_151133_ar, 'b', Items.field_151118_aC, 'm', MachineCaseItem.INSTANCE, 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.ANIMAL_HUSBANDRY;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.PlantInteractorTile;

public class PlantInteractorBlock extends CustomAreaOrientedBlock<PlantInteractorTile>
{
    private boolean rightClickCocoBeansEnabled;
    
    public PlantInteractorBlock() {
        super("plant_interactor", PlantInteractorTile.class, Material.field_151576_e, 400, 40, RangeType.FRONT, 11, 4, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "php", "hmh", "grg", 'p', ItemRegistry.plastic, 'h', Items.field_151019_K, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.AGRICULTURE;
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.rightClickCocoBeansEnabled = CustomConfiguration.config.getBoolean("rightClickCocoBeansEnabled", "machines." + this.getRegistryName().func_110623_a().toString(), true, "If true, you will be able to harvest cocoa beans by right clicking them.");
    }
    
    public boolean isRightClickCocoBeansEnabled() {
        return this.rightClickCocoBeansEnabled;
    }
}

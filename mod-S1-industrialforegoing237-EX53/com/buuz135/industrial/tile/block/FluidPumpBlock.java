// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.FluidPumpTile;

public class FluidPumpBlock extends CustomAreaOrientedBlock<FluidPumpTile>
{
    private boolean replaceFluidWithCobble;
    
    public FluidPumpBlock() {
        super("fluid_pump", FluidPumpTile.class, Material.field_151576_e, 1000, 40, RangeType.UP, 11, 1, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pbp", "lmw", "pgp", 'p', ItemRegistry.plastic, 'b', Items.field_151133_ar, 'l', Items.field_151129_at, 'w', Items.field_151131_as, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold");
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.replaceFluidWithCobble = CustomConfiguration.config.getBoolean("replaceFluidWithCobble", "machines." + this.getRegistryName().func_110623_a().toString(), true, "Fluid pump should replace the picked up fluid with cobblestone");
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
    
    public boolean isReplaceFluidWithCobble() {
        return this.replaceFluidWithCobble;
    }
}

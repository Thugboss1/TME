// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.init.Items;
import net.minecraft.block.BlockDispenser;
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import com.buuz135.industrial.tile.mob.WitherBuilderTile;

public class WitherBuilderBlock extends CustomAreaOrientedBlock<WitherBuilderTile>
{
    public boolean HCWither;
    private IBehaviorDispenseItem dispenser;
    
    public WitherBuilderBlock() {
        super("wither_builder", WitherBuilderTile.class, Material.field_151576_e, 20000, 500, RangeType.UP, 1, 1, false);
        this.func_149752_b(Float.MAX_VALUE);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.HCWither = CustomConfiguration.config.getBoolean("HCWither", "machines." + this.getRegistryName().func_110623_a().toString(), false, "If enabled, only the wither builder will be able to place wither skulls. That means that players won't be able to place wither skulls. The recipe will change, but that will need a restart.");
        if (this.HCWither) {
            if (this.dispenser == null) {
                this.dispenser = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151144_bL);
            }
            BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151144_bL, (Object)new BehaviorDefaultDispenseItem());
        }
        else if (this.dispenser != null) {
            BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151144_bL, (Object)this.dispenser);
        }
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pnp", "sms", "ggg", 'p', ItemRegistry.plastic, 'n', "IFWITHER", 's', new ItemStack(Items.field_151144_bL, 1, 1), 'm', MachineCaseItem.INSTANCE, 'g', Blocks.field_150425_aM);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
    
    public boolean isHCWither() {
        return this.HCWither;
    }
}

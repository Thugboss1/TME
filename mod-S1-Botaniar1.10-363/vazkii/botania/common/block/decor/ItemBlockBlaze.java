// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import vazkii.botania.common.Botania;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import vazkii.botania.common.item.block.ItemBlockMod;

public class ItemBlockBlaze extends ItemBlockMod
{
    public ItemBlockBlaze(final Block block) {
        super(block);
    }
    
    public int getItemBurnTime(final ItemStack stack) {
        return TileEntityFurnace.func_145952_a(new ItemStack(Items.field_151072_bj)) * (Botania.gardenOfGlassLoaded ? 5 : 10);
    }
}

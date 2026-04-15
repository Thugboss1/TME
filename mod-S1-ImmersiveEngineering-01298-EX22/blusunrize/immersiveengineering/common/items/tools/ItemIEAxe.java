// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items.tools;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemIEAxe extends ItemToolBase
{
    public ItemIEAxe(final Item.ToolMaterial materialIn, final String name, final String toolclass, final String oreDict) {
        super(materialIn, name, toolclass, oreDict, ItemIEAxe.AXE_EFFECTIVE, 5.5f, -3.1f);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final Material material = state.func_185904_a();
        return (material != Material.field_151575_d && material != Material.field_151585_k && material != Material.field_151582_l) ? super.func_150893_a(stack, state) : this.field_77864_a;
    }
}

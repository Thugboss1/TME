// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items.tools;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;

public class ItemIEPickaxe extends ItemToolBase
{
    public ItemIEPickaxe(final Item.ToolMaterial materialIn, final String name, final String toolclass, final String oreDict) {
        super(materialIn, name, toolclass, oreDict, ItemIEPickaxe.PICKAXE_EFFECTIVE, 1.0f, -2.8f);
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        final Block block = blockIn.func_177230_c();
        if (block == Blocks.field_150343_Z) {
            return this.field_77862_b.func_77996_d() == 3;
        }
        if (block == Blocks.field_150484_ah || block == Blocks.field_150482_ag) {
            return this.field_77862_b.func_77996_d() >= 2;
        }
        if (block == Blocks.field_150412_bA || block == Blocks.field_150475_bE) {
            return this.field_77862_b.func_77996_d() >= 2;
        }
        if (block == Blocks.field_150340_R || block == Blocks.field_150352_o) {
            return this.field_77862_b.func_77996_d() >= 2;
        }
        if (block == Blocks.field_150339_S || block == Blocks.field_150366_p) {
            return this.field_77862_b.func_77996_d() >= 1;
        }
        if (block == Blocks.field_150368_y || block == Blocks.field_150369_x) {
            return this.field_77862_b.func_77996_d() >= 1;
        }
        if (block != Blocks.field_150450_ax && block != Blocks.field_150439_ay) {
            final Material material = blockIn.func_185904_a();
            return material == Material.field_151576_e || material == Material.field_151573_f || material == Material.field_151574_g;
        }
        return this.field_77862_b.func_77996_d() >= 2;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final Material material = state.func_185904_a();
        return (material != Material.field_151573_f && material != Material.field_151574_g && material != Material.field_151576_e) ? super.func_150893_a(stack, state) : this.field_77864_a;
    }
}

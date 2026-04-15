// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitPetramor extends AbstractTrait
{
    private static final float chance = 0.1f;
    
    public TraitPetramor() {
        super("petramor", TextFormatting.RED);
    }
    
    @Override
    public void afterBlockBreak(final ItemStack tool, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player, final boolean wasEffective) {
        if (!world.field_72995_K && state.func_185904_a() == Material.field_151576_e && TraitPetramor.random.nextFloat() < 0.1f) {
            ToolHelper.healTool(tool, 5, player);
        }
    }
}

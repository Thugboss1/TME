// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.quark.block;

import net.minecraft.block.Block;
import slimeknights.tconstruct.plugin.quark.QuarkPlugin;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.quark.api.INonSticky;
import slimeknights.tconstruct.shared.block.BlockSlime;

public class BlockSlimeQuark extends BlockSlime implements INonSticky
{
    public boolean canStickToBlock(final World world, final BlockPos pistonPos, final BlockPos pos, final BlockPos slimePos, final IBlockState state, final IBlockState slimeState, final EnumFacing direction) {
        final SlimeType type = (SlimeType)state.func_177229_b((IProperty)BlockSlimeQuark.TYPE);
        if (type == SlimeType.PINK) {
            return true;
        }
        final Block slimeBlock = slimeState.func_177230_c();
        if (slimeBlock == Blocks.field_180399_cE) {
            return type == SlimeType.GREEN;
        }
        if (slimeBlock == this) {
            final SlimeType slimeType = (SlimeType)slimeState.func_177229_b((IProperty)BlockSlimeQuark.TYPE);
            return type == slimeType || slimeType == SlimeType.PINK;
        }
        if (slimeBlock != QuarkPlugin.colorSlime) {
            return true;
        }
        final int meta = slimeState.func_177230_c().func_176201_c(slimeState);
        switch (type) {
            case GREEN: {
                return meta == 2 || meta == 4;
            }
            case BLUE: {
                return meta == 1 || meta == 2 || meta == 3;
            }
            case BLOOD: {
                return meta == 0 || meta == 3 || meta == 4;
            }
            default: {
                return false;
            }
        }
    }
}

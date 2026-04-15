// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockTotemBase extends VampirismBlock
{
    private static final String regName = "totem_base";
    
    public BlockTotemBase() {
        super("totem_base", Material.field_151576_e);
        this.func_149711_c(40.0f);
        this.func_149752_b(2000.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        final IBlockState up = world.func_180495_p(pos.func_177984_a());
        if (up.func_177230_c().equals(ModBlocks.totem_top)) {
            if (!up.func_177230_c().removedByPlayer(up, world, pos.func_177984_a(), player, willHarvest)) {
                return false;
            }
            ModBlocks.totem_top.func_176226_b(world, pos, state, 0);
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
}

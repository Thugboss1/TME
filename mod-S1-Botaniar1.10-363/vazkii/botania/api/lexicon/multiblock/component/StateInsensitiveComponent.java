// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock.component;

import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class StateInsensitiveComponent extends MultiblockComponent
{
    public StateInsensitiveComponent(final BlockPos relPos, final Block block) {
        super(relPos, block.func_176223_P(), false, null);
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == this.getBlockState().func_177230_c();
    }
    
    @Override
    public MultiblockComponent copy() {
        return new StateInsensitiveComponent(this.getRelativePosition(), this.getBlockState().func_177230_c());
    }
}

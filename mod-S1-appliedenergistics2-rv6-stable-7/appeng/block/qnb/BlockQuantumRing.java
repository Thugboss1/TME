// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import java.util.List;
import java.util.Collections;
import net.minecraft.world.IBlockAccess;
import appeng.tile.qnb.TileQuantumBridge;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;

public class BlockQuantumRing extends BlockQuantumBase
{
    public BlockQuantumRing() {
        super(Material.field_151573_f);
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        double onePixel = 0.125;
        final TileQuantumBridge bridge = this.getTileEntity((IBlockAccess)w, pos);
        if (bridge != null && bridge.isCorner()) {
            onePixel = 0.25;
        }
        else if (bridge != null && bridge.isFormed()) {
            onePixel = 0.0625;
        }
        return Collections.singletonList(new AxisAlignedBB(onePixel, onePixel, onePixel, 1.0 - onePixel, 1.0 - onePixel, 1.0 - onePixel));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        double onePixel = 0.125;
        final TileQuantumBridge bridge = this.getTileEntity((IBlockAccess)w, pos);
        if (bridge != null && bridge.isCorner()) {
            onePixel = 0.25;
        }
        else if (bridge != null && bridge.isFormed()) {
            onePixel = 0.0625;
        }
        out.add(new AxisAlignedBB(onePixel, onePixel, onePixel, 1.0 - onePixel, 1.0 - onePixel, 1.0 - onePixel));
    }
}

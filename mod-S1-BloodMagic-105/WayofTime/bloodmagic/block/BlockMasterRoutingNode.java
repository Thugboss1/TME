// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.tile.routing.TileMasterRoutingNode;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;

public class BlockMasterRoutingNode extends BlockRoutingNode
{
    public BlockMasterRoutingNode() {
        this.func_149663_c("bloodmagic.masterRouting");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileMasterRoutingNode();
    }
}

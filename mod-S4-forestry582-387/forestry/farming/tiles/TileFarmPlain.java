// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.tiles;

import net.minecraft.block.properties.IProperty;
import forestry.farming.blocks.EnumFarmBlockType;
import forestry.farming.blocks.BlockFarm;
import net.minecraft.util.math.BlockPos;
import forestry.api.multiblock.IMultiblockController;

public class TileFarmPlain extends TileFarm
{
    @Override
    public void onMachineAssembled(final IMultiblockController multiblockController, final BlockPos minCoord, final BlockPos maxCoord) {
        super.onMachineAssembled(multiblockController, minCoord, maxCoord);
        final int bandY = maxCoord.func_177956_o() - 1;
        if (this.func_174877_v().func_177956_o() == bandY) {
            this.field_145850_b.func_180501_a(this.func_174877_v(), this.func_145838_q().func_176223_P().func_177226_a((IProperty)BlockFarm.META, (Comparable)EnumFarmBlockType.BAND), 2);
        }
    }
    
    @Override
    public void onMachineBroken() {
        super.onMachineBroken();
        this.field_145850_b.func_180501_a(this.func_174877_v(), this.func_145838_q().func_176223_P(), 2);
    }
}

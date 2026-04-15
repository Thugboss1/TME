// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.fluid;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import slimeknights.tconstruct.smeltery.tileentity.TileChannel;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.templates.FluidHandlerConcatenate;

public class ChannelSideTank extends FluidHandlerConcatenate
{
    private EnumFacing side;
    private TileChannel channel;
    
    public ChannelSideTank(final TileChannel channel, final ChannelTank tank, final EnumFacing side) {
        super(new IFluidHandler[] { (IFluidHandler)tank });
        assert side.func_176740_k() != EnumFacing.Axis.Y;
        this.channel = channel;
        this.side = side;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        final int filled = super.fill(resource, doFill);
        if (doFill && filled > 0) {
            this.channel.setFlow(this.side, true);
        }
        return filled;
    }
}

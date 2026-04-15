// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.network;

import net.minecraft.tileentity.TileEntity;
import slimeknights.tconstruct.smeltery.tileentity.TileFaucet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;

public class FaucetActivationPacket extends FluidUpdatePacket
{
    public FaucetActivationPacket() {
    }
    
    public FaucetActivationPacket(final BlockPos pos, final FluidStack fluid) {
        super(pos, fluid);
    }
    
    @Override
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof TileFaucet) {
            ((TileFaucet)te).onActivationPacket(this.fluid);
        }
    }
}

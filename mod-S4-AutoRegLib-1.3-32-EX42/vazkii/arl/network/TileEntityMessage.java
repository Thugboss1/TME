// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.network;

import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityMessage<T extends TileEntity> extends NetworkMessage
{
    public BlockPos pos;
    public transient T tile;
    public transient MessageContext context;
    
    public TileEntityMessage() {
    }
    
    public TileEntityMessage(final BlockPos pos) {
        this.pos = pos;
    }
    
    @Override
    public final IMessage handleMessage(final MessageContext context) {
        this.context = context;
        final World world = context.getServerHandler().field_147369_b.func_130014_f_();
        final TileEntity tile = world.func_175625_s(this.pos);
        if (tile != null) {
            try {
                this.tile = (T)tile;
                ((WorldServer)world).func_152344_a(this.getAction());
            }
            catch (final ClassCastException ex) {}
        }
        return super.handleMessage(context);
    }
    
    public abstract Runnable getAction();
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.aspects.Aspect;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMeatyOrb;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketMeatyOrbAction implements IMessage
{
    private BlockPos tilePos;
    
    public PacketMeatyOrbAction() {
        this.tilePos = null;
    }
    
    public PacketMeatyOrbAction(final BlockPos tilePos) {
        this.tilePos = tilePos;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.tilePos = BlockPos.func_177969_a(buf.readLong());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.tilePos.func_177986_g());
    }
    
    public static class Handler implements IMessageHandler<PacketMeatyOrbAction, IMessage>
    {
        public IMessage onMessage(final PacketMeatyOrbAction message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        private void handle(final PacketMeatyOrbAction message, final MessageContext ctx) {
            final EntityPlayerMP entityPlayer = ctx.getServerHandler().field_147369_b;
            final World world = entityPlayer.func_130014_f_();
            final TileEntity tileEntity = world.func_175625_s(message.tilePos);
            if (tileEntity != null && tileEntity instanceof TileMeatyOrb) {
                final TileMeatyOrb tile = (TileMeatyOrb)tileEntity;
                if (tile.doesContainerContainAmount(Aspect.WATER, 250) && tile.doesContainerContainAmount(Aspect.LIFE, 250) && tile.doesContainerContainAmount(Aspect.ELDRITCH, 250)) {
                    tile.takeFromContainer(Aspect.WATER, 250);
                    tile.takeFromContainer(Aspect.LIFE, 250);
                    tile.takeFromContainer(Aspect.ELDRITCH, 250);
                    AuraHelper.polluteAura(world, message.tilePos, 10.0f, true);
                    tile.setActive(true);
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketLocalizedMessage("event.meaty_orb.used"), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)message.tilePos.func_177958_n(), (double)message.tilePos.func_177956_o(), (double)message.tilePos.func_177952_p(), 32.0));
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketMeteorbFx(message.tilePos, Aspect.ELDRITCH.getColor()), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)message.tilePos.func_177958_n(), (double)message.tilePos.func_177956_o(), (double)message.tilePos.func_177952_p(), 32.0));
                }
                else {
                    PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.meaty_orb.unfueled"), entityPlayer);
                }
            }
        }
    }
}

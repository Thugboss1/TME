// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import thaumcraft.api.aspects.Aspect;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMeteorb;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketMeteorbAction implements IMessage
{
    private int targetWeather;
    private BlockPos tilePos;
    
    public PacketMeteorbAction() {
        this.targetWeather = -1;
        this.tilePos = null;
    }
    
    public PacketMeteorbAction(final int targetWeather, final BlockPos tilePos) {
        this.targetWeather = targetWeather;
        this.tilePos = tilePos;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.targetWeather = buf.readInt();
        this.tilePos = BlockPos.func_177969_a(buf.readLong());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.targetWeather);
        buf.writeLong(this.tilePos.func_177986_g());
    }
    
    public static class Handler implements IMessageHandler<PacketMeteorbAction, IMessage>
    {
        public IMessage onMessage(final PacketMeteorbAction message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        private void handle(final PacketMeteorbAction message, final MessageContext ctx) {
            final EntityPlayerMP entityPlayer = ctx.getServerHandler().field_147369_b;
            final World world = entityPlayer.func_130014_f_();
            final WorldInfo worldinfo = world.func_72912_H();
            final TileEntity tileEntity = world.func_175625_s(message.tilePos);
            if (tileEntity != null && tileEntity instanceof TileMeteorb) {
                final TileMeteorb tile = (TileMeteorb)tileEntity;
                final int duration = (300 + world.field_73012_v.nextInt(600)) * 20;
                if (message.targetWeather == 0 && tile.doesContainerContainAmount(Aspect.AIR, 50)) {
                    tile.takeFromContainer(Aspect.AIR, 50);
                    worldinfo.func_176142_i(duration);
                    worldinfo.func_76080_g(0);
                    worldinfo.func_76090_f(0);
                    worldinfo.func_76084_b(false);
                    worldinfo.func_76069_a(false);
                    PacketHandler.INSTANCE.sendToDimension((IMessage)new PacketLocalizedMessage("event.meteorb.used"), world.field_73011_w.getDimension());
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketMeteorbFx(message.tilePos, Aspect.AIR.getColor()), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)message.tilePos.func_177958_n(), (double)message.tilePos.func_177956_o(), (double)message.tilePos.func_177952_p(), 32.0));
                }
                else if (message.targetWeather == 1 && tile.doesContainerContainAmount(Aspect.WATER, 50)) {
                    tile.takeFromContainer(Aspect.WATER, 50);
                    worldinfo.func_176142_i(0);
                    worldinfo.func_76080_g(duration);
                    worldinfo.func_76090_f(duration);
                    worldinfo.func_76084_b(true);
                    worldinfo.func_76069_a(false);
                    PacketHandler.INSTANCE.sendToDimension((IMessage)new PacketLocalizedMessage("event.meteorb.used"), world.field_73011_w.getDimension());
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketMeteorbFx(message.tilePos, Aspect.WATER.getColor()), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)message.tilePos.func_177958_n(), (double)message.tilePos.func_177956_o(), (double)message.tilePos.func_177952_p(), 32.0));
                }
                else if (message.targetWeather == 2 && tile.doesContainerContainAmount(Aspect.ENERGY, 50)) {
                    tile.takeFromContainer(Aspect.ENERGY, 50);
                    worldinfo.func_176142_i(0);
                    worldinfo.func_76080_g(duration);
                    worldinfo.func_76090_f(duration);
                    worldinfo.func_76084_b(true);
                    worldinfo.func_76069_a(true);
                    PacketHandler.INSTANCE.sendToDimension((IMessage)new PacketLocalizedMessage("event.meteorb.used"), world.field_73011_w.getDimension());
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketMeteorbFx(message.tilePos, Aspect.ENERGY.getColor()), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)message.tilePos.func_177958_n(), (double)message.tilePos.func_177956_o(), (double)message.tilePos.func_177952_p(), 32.0));
                }
                else {
                    PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.meteorb.unfueled"), entityPlayer);
                }
            }
        }
    }
}

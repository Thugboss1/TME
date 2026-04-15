// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net;

import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.Minecraft;
import java.lang.reflect.Constructor;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.util.EnumHand;
import com.zeitheron.hammercore.net.internal.PacketParticle;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.internal.PacketSyncMouseStack;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.network.Packet;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.util.function.Supplier;
import java.util.Map;
import net.minecraftforge.fml.common.network.FMLEventChannel;

public enum HCNet
{
    INSTANCE;
    
    public final String ch_name = "hammercore2";
    final FMLEventChannel channel;
    private final Map<Class<? extends IPacket>, Supplier<? extends IPacket>> reconstruction;
    
    private HCNet() {
        this.channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("hammercore2");
        this.reconstruction = new HashMap<Class<? extends IPacket>, Supplier<? extends IPacket>>();
    }
    
    @SideOnly(Side.CLIENT)
    public static void c_sendToServer(final Packet<?> packet) {
        HammerCore.pipelineProxy.sendToServer(packet);
    }
    
    public static void s_sendTo(final Packet<?> packet, final EntityPlayerMP player) {
        HammerCore.pipelineProxy.sendTo(packet, player);
    }
    
    public static void s_sendToDimension(final Packet<?> packet, final int dim) {
        final MinecraftServer mcs = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (mcs != null) {
            mcs.func_71218_a(dim).func_175661_b((Class)EntityPlayerMP.class, p -> !(p instanceof FakePlayer)).forEach(player -> s_sendTo((Packet<?>)packet, player));
        }
    }
    
    public static void setMouseStack(final EntityPlayer player, final ItemStack stack) {
        if (player != null) {
            if (!player.field_70170_p.field_72995_K) {
                HCNet.INSTANCE.sendTo(new PacketSyncMouseStack(stack), (EntityPlayerMP)player);
            }
            player.field_71071_by.func_70437_b(stack);
        }
    }
    
    public static ItemStack getMouseStack(final EntityPlayer player) {
        return (player != null) ? player.field_71071_by.func_70445_o() : ItemStack.field_190927_a;
    }
    
    public static void spawnParticle(final World world, final EnumParticleTypes particle, final double x, final double y, final double z, final double motionX, final double motionY, final double motionZ, final int... args) {
        final PacketParticle pp = new PacketParticle(world, particle, new Vec3d(x, y, z), new Vec3d(motionX, motionY, motionZ), args);
        if (!world.field_72995_K) {
            HCNet.INSTANCE.sendToAllAround(pp, new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), x, y, z, 100.0));
        }
        else {
            try {
                pp.executeOnClient(null);
            }
            catch (final Throwable err) {
                err.printStackTrace();
            }
        }
    }
    
    public static void swingArm(final EntityPlayer player, final EnumHand hand) {
        player.func_184609_a(hand);
        if (player instanceof EntityPlayerMP && !player.field_70170_p.field_72995_K) {
            s_sendTo((Packet<?>)new SPacketAnimation((Entity)player, (hand == EnumHand.MAIN_HAND) ? 0 : 3), (EntityPlayerMP)player);
        }
    }
    
    public void init() {
        this.channel.register((Object)this);
    }
    
    public <T extends IPacket> void handle(final Class<T> t, final Supplier<T> nev) {
        this.reconstruction.put(t, nev);
    }
    
    public <T extends IPacket> T newPacket(final Class<T> t) {
        final Supplier sup = this.reconstruction.get(t);
        if (sup != null) {
            return sup.get();
        }
        try {
            final Constructor<T> c = t.getDeclaredConstructor((Class<?>[])new Class[0]);
            c.setAccessible(true);
            return c.newInstance(new Object[0]);
        }
        catch (final Throwable t2) {
            return null;
        }
    }
    
    public void sendToAll(final IPacket packet) {
        this.channel.sendToAll(this.wrap(new PacketHolder(packet), null));
    }
    
    public void sendTo(final IPacket packet, final EntityPlayerMP player) {
        this.channel.sendTo(this.wrap(new PacketHolder(packet), null), player);
    }
    
    public void sendToAllAround(final IPacket packet, final NetworkRegistry.TargetPoint point) {
        this.channel.sendToAllAround(this.wrap(new PacketHolder(packet), null), point);
    }
    
    public void sendToDimension(final IPacket packet, final int dimensionId) {
        this.channel.sendToDimension(this.wrap(new PacketHolder(packet), null), dimensionId);
    }
    
    @SideOnly(Side.CLIENT)
    public void sendToServer(final IPacket packet) {
        final EntityPlayer ep = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (ep != null) {
            this.channel.sendToServer(this.wrap(new PacketHolder(packet, ep), null));
        }
    }
    
    public static NBTTagCompound writePacket(final IPacket packet, final NBTTagCompound nbt) {
        if (packet == null) {
            return nbt;
        }
        final NBTTagCompound data;
        packet.writeToNBT(data = new NBTTagCompound());
        nbt.func_74782_a("D", (NBTBase)data);
        nbt.func_74778_a("C", packet.getClass().getCanonicalName());
        return nbt;
    }
    
    public static IPacket readPacket(final NBTTagCompound nbt) {
        try {
            final Class<? extends IPacket> pktc = Class.forName(nbt.func_74779_i("C")).asSubclass(IPacket.class);
            final IPacket pkt = HCNet.INSTANCE.newPacket(pktc);
            pkt.readFromNBT(nbt.func_74775_l("D"));
            return pkt;
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return null;
        }
    }
    
    public static NetworkRegistry.TargetPoint point(final Entity entity, final double range) {
        return point(entity.field_70170_p, new Vec3d(entity.field_70165_t + entity.field_70130_N / 2.0f, entity.field_70163_u + entity.field_70131_O / 2.0f, entity.field_70161_v + entity.field_70130_N / 2.0f), range);
    }
    
    public static NetworkRegistry.TargetPoint point(final World world, final Vec3d pos, final double range) {
        return new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, range);
    }
    
    private FMLProxyPacket wrap(final PacketHolder pkt, final Side target) {
        return this.wrap(pkt, target, null);
    }
    
    private FMLProxyPacket wrap(final PacketHolder pkt, final Side target, @Nullable final FMLProxyPacket origin) {
        final PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
        buf.func_150786_a(pkt.writeToNBT(new NBTTagCompound()));
        final FMLProxyPacket fmlpp = new FMLProxyPacket(buf, "hammercore2");
        if (origin != null) {
            fmlpp.setDispatcher(origin.getDispatcher());
        }
        if (target != null) {
            fmlpp.setTarget(target);
        }
        return fmlpp;
    }
    
    private PacketHolder unwrap(final FMLProxyPacket pkt) {
        final PacketBuffer payload = new PacketBuffer(pkt.payload());
        NBTTagCompound nbt = null;
        try {
            nbt = payload.func_150793_b();
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
        payload.release();
        return (nbt != null) ? new PacketHolder(nbt) : null;
    }
    
    @SubscribeEvent
    public void packetToClient(final FMLNetworkEvent.ClientCustomPacketEvent e) {
        final FMLProxyPacket fmlpp = e.getPacket();
        final PacketHolder pkt = this.unwrap(fmlpp);
        if (pkt == null) {
            return;
        }
        final NetworkManager networker = e.getManager();
        final Runnable task = () -> {
            final PacketHolder reply = pkt.execute(e);
            if (reply != null && reply.packet != null) {
                networker.func_179290_a((Packet)this.wrap(reply, this.oppositeSide(e.side()), fmlpp));
            }
            return;
        };
        if (pkt.enforceMainThread()) {
            HammerCore.pipelineProxy.runFromMainThread(e.side(), task);
        }
        else {
            task.run();
        }
    }
    
    @SubscribeEvent
    public void packetToServer(final FMLNetworkEvent.ServerCustomPacketEvent e) {
        final FMLProxyPacket fmlpp = e.getPacket();
        final PacketHolder pkt = this.unwrap(fmlpp);
        if (pkt == null) {
            return;
        }
        final NetworkManager networker = e.getManager();
        final Runnable task = () -> {
            final PacketHolder reply = pkt.execute(e);
            if (reply != null && reply.packet != null) {
                networker.func_179290_a((Packet)this.wrap(reply, this.oppositeSide(e.side()), fmlpp));
            }
            return;
        };
        if (pkt.enforceMainThread()) {
            HammerCore.pipelineProxy.runFromMainThread(e.side(), task);
        }
        else {
            task.run();
        }
    }
    
    private Side oppositeSide(final Side s) {
        return (s == Side.CLIENT) ? Side.SERVER : Side.CLIENT;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.server.MinecraftServer;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.lang.reflect.Constructor;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.relauncher.Side;

public class PipelineProxy_Common
{
    public Side getGameSide() {
        return Side.SERVER;
    }
    
    public void sendToServer(final Packet packet) {
    }
    
    public void sendTo(final Packet packet, final EntityPlayerMP player) {
        player.field_71135_a.func_147359_a(packet);
    }
    
    @Nullable
    public final <T> T pipeIfOnGameSide(final T t, final Side passSide) {
        if (passSide == this.getGameSide()) {
            return t;
        }
        return null;
    }
    
    @Nullable
    public final <T> T createAndPipeIfOnGameSide(final String pipedClass, final Side passSide, final Object... arguments) {
        if (passSide == this.getGameSide()) {
            try {
                final Class<T> c = (Class<T>)Class.forName(pipedClass);
                final Class<?>[] args = new Class[arguments.length];
                for (int i = 0; i < args.length; ++i) {
                    args[i] = arguments[i].getClass();
                }
                final Constructor<T> constr = c.getConstructor(args);
                return constr.newInstance(arguments);
            }
            catch (final Throwable t) {}
        }
        return null;
    }
    
    @Nullable
    public final <T> T createAndPipeDependingOnSide(final String clientClass, final String serverClass, final Object... arguments) {
        if (this.getGameSide() == Side.CLIENT) {
            return this.createAndPipeIfOnGameSide(clientClass, this.getGameSide(), arguments);
        }
        if (this.getGameSide() == Side.SERVER) {
            return this.createAndPipeIfOnGameSide(serverClass, this.getGameSide(), arguments);
        }
        return null;
    }
    
    public void runFromMainThread(final Side side, final Runnable task) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (side == Side.SERVER) {
            if (server != null) {
                server.func_152344_a(task);
            }
            else {
                HammerCore.LOG.error("Dropped runnable task " + task + "! This shouldn't happen!");
            }
        }
    }
}

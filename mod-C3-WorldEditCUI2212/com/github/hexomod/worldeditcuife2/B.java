// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.io.IOException;
import com.google.common.base.Throwables;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.IThreadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.lang.annotation.Annotation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class B<T extends B<T>> implements C, IMessage, IMessageHandler<T, IMessage>
{
    protected String a;
    
    public B() {
        this.a = null;
        if (this.getClass().isAnnotationPresent(C.a.class)) {
            this.a = this.getClass().getAnnotation(C.a.class).a();
        }
        else {
            this.a = this.a();
        }
    }
    
    @Override
    public String a() {
        return this.a;
    }
    
    @Override
    public EntityPlayer a(final MessageContext ctx) {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public IThreadListener b(final MessageContext ctx) {
        return (IThreadListener)Minecraft.func_71410_x();
    }
    
    @Override
    public void b() {
        x.a(this);
    }
    
    protected boolean a(final Side side) {
        return true;
    }
    
    protected boolean c() {
        return true;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        try {
            this.a(new PacketBuffer(buffer));
        }
        catch (final IOException e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public void toBytes(final ByteBuf buffer) {
        try {
            this.b(new PacketBuffer(buffer));
        }
        catch (final IOException e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public final IMessage a(final T msg, final MessageContext ctx) {
        if (!msg.a(ctx.side)) {
            throw new RuntimeException("Invalid side " + ctx.side.name() + " for " + msg.getClass().getSimpleName());
        }
        if (msg.c()) {
            b((B<B>)msg, ctx);
        }
        else {
            msg.a(this.a(ctx), ctx.side);
        }
        return null;
    }
    
    private static final <T extends B<T>> void b(final B<T> msg, final MessageContext ctx) {
        final IThreadListener thread = msg.b(ctx);
        final EntityPlayer player = msg.a(ctx);
        thread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                msg.a(player, ctx.side);
            }
        });
    }
    
    public abstract static class a<T extends B<T>> extends B<T>
    {
        @Override
        protected final boolean a(final Side side) {
            return side.isClient();
        }
    }
    
    public abstract static class b<T extends B<T>> extends B<T>
    {
        @Override
        protected final boolean a(final Side side) {
            return side.isServer();
        }
    }
}

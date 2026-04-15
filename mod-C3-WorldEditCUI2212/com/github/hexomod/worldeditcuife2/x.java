// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.LinkedHashMap;

public class x
{
    private static final LinkedHashMap<String, A> a;
    
    public static final <T extends B<T> & IMessageHandler<T, IMessage>> void a(final Class<T> clazz) throws Exception {
        final T newPacket = clazz.newInstance();
        final String channel = newPacket.a();
        if (channel == null || channel.isEmpty()) {
            throw new RuntimeException("Channel not declared dor class " + clazz.getSimpleName());
        }
        if (x.a.containsKey(channel)) {
            throw new RuntimeException("Channel " + channel + " is already registered!");
        }
        final A dispatcher = new A(channel);
        x.a.put(channel, dispatcher);
        a(channel, clazz);
    }
    
    private static final <T extends B<T> & IMessageHandler<T, IMessage>> void a(final String channel, final Class<T> clazz) {
        final A dispatcher = x.a.get(channel);
        if (B.a.class.isAssignableFrom(clazz)) {
            dispatcher.a((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<T, IMessage>>)clazz, clazz, Side.CLIENT);
        }
        else if (B.b.class.isAssignableFrom(clazz)) {
            dispatcher.a((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<T, IMessage>>)clazz, clazz, Side.SERVER);
        }
        else {
            dispatcher.a((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<T, IMessage>>)clazz, clazz, Side.CLIENT);
            dispatcher.a((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<T, IMessage>>)clazz, clazz, Side.SERVER);
        }
    }
    
    public static final void a(final B message) {
        x.a.get(message.a()).a((IMessage)message);
    }
    
    static {
        a = new LinkedHashMap<String, A>();
    }
}

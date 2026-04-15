// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.base;

import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import java.util.function.Function;

public class SideLocal<T>
{
    private T client;
    private T server;
    
    public static <T> SideLocal<T> createEmpty() {
        return new SideLocal<T>();
    }
    
    public static <T> SideLocal<T> initializeSideBased(final Function<Side, ? extends T> trade) {
        final SideLocal<T> s = createEmpty();
        s.server = (T)trade.apply(Side.SERVER);
        s.client = (T)trade.apply(Side.CLIENT);
        return s;
    }
    
    public static <T> SideLocal<T> initializeSeparately(final Supplier<? extends T> server, final Supplier<? extends T> client) {
        final SideLocal<T> s = createEmpty();
        s.server = (T)server.get();
        s.client = (T)client.get();
        return s;
    }
    
    public static <T> SideLocal<T> initializeForBoth(final Supplier<? extends T> both) {
        final SideLocal<T> s = createEmpty();
        s.server = (T)both.get();
        s.client = (T)both.get();
        return s;
    }
    
    public static <T> SideLocal<T> initializeForBothF(final Function<Side, ? extends T> both) {
        final SideLocal<T> s = createEmpty();
        s.server = (T)both.apply(Side.SERVER);
        s.client = (T)both.apply(Side.CLIENT);
        return s;
    }
    
    public static <T> SideLocal<T> withInitial(final T server, final T client) {
        final SideLocal<T> s = createEmpty();
        s.server = server;
        s.client = client;
        return s;
    }
    
    public T get() {
        return this.get(this.getCurrentSide());
    }
    
    public void set(final T data) {
        this.set(this.getCurrentSide(), data);
    }
    
    public T getAndSet(final T data) {
        return this.getAndSet(this.getCurrentSide(), data);
    }
    
    public T get(final Side side) {
        if (side.isClient()) {
            return this.client;
        }
        return this.server;
    }
    
    public void set(final Side side, final T data) {
        if (side.isClient()) {
            this.client = data;
        }
        else {
            this.server = data;
        }
    }
    
    public T getAndSet(final Side side, final T data) {
        final T prev = this.get(side);
        this.set(side, data);
        return prev;
    }
    
    public Side getCurrentSide() {
        return FMLCommonHandler.instance().getEffectiveSide();
    }
    
    @Override
    public String toString() {
        return "SideLocal{client=" + this.client + ", server=" + this.server + '}';
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.common;

import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class Proxy
{
    public static <T> Class<? extends T> getClass(final Class<T> clazz) throws ClassNotFoundException {
        final Side side = FMLCommonHandler.instance().getSide();
        try {
            return (Class<? extends T>)Class.forName(clazz.getPackage().getName().replaceFirst("common", "side." + side.name().toLowerCase()) + "." + side.name().charAt(0) + clazz.getSimpleName());
        }
        catch (final ClassNotFoundException ex) {
            return (Class<? extends T>)clazz;
        }
    }
    
    public static <T> Constructor<? extends T> getConstructor(final Class<T> clazz, final Class... params) throws ClassNotFoundException, NoSuchMethodException {
        return getClass(clazz).getConstructor((Class<?>[])params);
    }
    
    public static <T> T getInstance(final Class<T> clazz) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        return (T)getClass(clazz).newInstance();
    }
    
    public static <T> T getInstance(final Class<T> clazz, final Class[] params, final Object[] args) throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
        final Constructor<? extends T> constructor = getConstructor(clazz, params);
        constructor.setAccessible(true);
        return (T)constructor.newInstance(args);
    }
    
    public static void registerEvents(final Object obj) {
        MinecraftForge.EVENT_BUS.register(obj);
    }
    
    public static void unregisterEvents(final Object obj) {
        MinecraftForge.EVENT_BUS.unregister(obj);
    }
    
    public void preInit(final FMLPreInitializationEvent event) {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public void serverStarting(final FMLServerStartingEvent event) {
    }
    
    public void serverStarted(final FMLServerStartedEvent event) {
    }
}

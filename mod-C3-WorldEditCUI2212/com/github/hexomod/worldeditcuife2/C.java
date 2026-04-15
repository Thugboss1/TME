// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import net.minecraftforge.fml.relauncher.Side;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.IThreadListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public interface C
{
    String a();
    
    EntityPlayer a(final MessageContext p0);
    
    IThreadListener b(final MessageContext p0);
    
    void a(final PacketBuffer p0) throws IOException;
    
    void b(final PacketBuffer p0) throws IOException;
    
    void a(final EntityPlayer p0, final Side p1);
    
    void b();
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.TYPE })
    public @interface a {
        String a();
    }
}

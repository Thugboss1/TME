// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Joiner;
import java.io.IOException;
import com.google.common.base.Charsets;
import net.minecraft.network.PacketBuffer;
import java.util.Arrays;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@C.a(a = "WECUI")
@SideOnly(Side.CLIENT)
public class cA extends a<cA>
{
    private static String b;
    private String c;
    private String[] d;
    
    public cA() {
    }
    
    public cA(final String command) {
        this.c = command;
    }
    
    public cA(final String command, final String... params) {
        this.c = command;
        this.d = Arrays.copyOfRange(params, 0, params.length);
    }
    
    @Override
    public void a(final PacketBuffer buffer) throws IOException {
        final String message = buffer.toString(Charsets.UTF_8);
        cB.a("Received CUI event from server: " + message);
        final String[] split = message.split("[|]");
        this.c = split[0];
        this.d = ((split.length > 1) ? message.substring(this.c.length() + 1).split("[|]") : new String[0]);
    }
    
    @Override
    public void b(final PacketBuffer buffer) throws IOException {
        final String message = this.c + ((this.d.length > 0) ? ("|" + Joiner.on('|').join((Object[])this.d)) : "");
        cB.a("Sending CUI event to server: " + message);
        buffer.writeBytes(message.getBytes(Charsets.UTF_8));
    }
    
    @Override
    public void a(final EntityPlayer player, final Side side) {
        try {
            final cs cmdArgs = new cs(this.c, this.d);
            if (MinecraftForge.EVENT_BUS.post((Event)cmdArgs)) {
                return;
            }
        }
        catch (final Exception ex) {}
    }
    
    public static void d() {
        final cA handShake = new cA("v", new String[] { cA.b });
        x.a(handShake);
    }
    
    public static void e() {
        if (Minecraft.func_71410_x().field_71439_g != null) {
            Minecraft.func_71410_x().field_71439_g.func_71165_d("/we cui");
        }
    }
    
    static {
        cA.b = "3";
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import com.google.common.base.Joiner;
import net.minecraftforge.fml.common.eventhandler.Event;

public class cs extends Event
{
    private String a;
    private String[] b;
    
    public cs(final String command, final String[] params) {
        this.a = command;
        this.b = params;
        cB.a("Received command from WE : " + command + " - Params: " + Joiner.on(", ").join((Object[])params));
    }
    
    public String a() {
        return this.a;
    }
    
    public String[] b() {
        return this.b;
    }
    
    public int a(final int index) {
        return Integer.parseInt(this.b[index]);
    }
    
    public double b(final int index) {
        return Double.parseDouble(this.b[index]);
    }
    
    public String c(final int index) {
        return this.b[index];
    }
    
    public String toString() {
        return "" + this.a + "|" + Joiner.on("|").join((Object[])this.b);
    }
}

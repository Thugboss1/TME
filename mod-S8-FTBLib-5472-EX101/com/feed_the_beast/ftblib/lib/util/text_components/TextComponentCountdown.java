// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.text_components;

import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import com.feed_the_beast.ftblib.FTBLib;
import net.minecraft.util.text.TextComponentString;

public class TextComponentCountdown extends TextComponentString
{
    public final long countdown;
    
    public TextComponentCountdown(final String s, final long t) {
        super(s);
        this.countdown = t;
    }
    
    public TextComponentCountdown(final long t) {
        this("", t);
    }
    
    public String func_150265_g() {
        return Ticks.get(this.countdown - FTBLib.PROXY.getWorldTime() - this.countdown % 20L).toTimeString();
    }
    
    public String func_150261_e() {
        return this.func_150265_g();
    }
    
    public TextComponentCountdown createCopy() {
        final TextComponentCountdown component = new TextComponentCountdown(this.countdown);
        component.func_150255_a(this.func_150256_b().func_150232_l());
        for (final ITextComponent itextcomponent : this.func_150253_a()) {
            component.func_150257_a(itextcomponent.func_150259_f());
        }
        return component;
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof TextComponentCountdown) {
            final TextComponentCountdown t = (TextComponentCountdown)o;
            return this.countdown == t.countdown && this.func_150256_b().equals((Object)t.func_150256_b()) && this.func_150253_a().equals(t.func_150253_a());
        }
        if (o instanceof TextComponentString) {
            final TextComponentString t2 = (TextComponentString)o;
            return this.func_150265_g().equals(t2.func_150265_g()) && this.func_150256_b().equals((Object)t2.func_150256_b()) && this.func_150253_a().equals(t2.func_150253_a());
        }
        return false;
    }
    
    public String toString() {
        return "CountdownComponent{" + StringJoiner.with(", ").joinObjects("countdown=" + this.countdown, "text=" + this.func_150265_g(), "siblings=" + this.field_150264_a, "style=" + this.func_150256_b()) + '}';
    }
}

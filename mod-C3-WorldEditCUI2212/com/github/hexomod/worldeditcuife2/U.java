// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;

public abstract class U extends T
{
    private final T a;
    
    public U() {
        this((T)Minecraft.func_71410_x().field_71462_r);
    }
    
    public U(final T parent) {
        super(parent);
        this.a = parent;
    }
    
    public T h() {
        return this.a;
    }
    
    public boolean func_73868_f() {
        return this.a.func_73868_f();
    }
    
    @Override
    public void func_73866_w_() {
        this.a.field_146294_l = this.field_146294_l;
        this.a.field_146295_m = this.field_146295_m;
        this.a.func_73866_w_();
        super.func_73866_w_();
    }
    
    public void b() {
        this.a.func_73863_a(-1, -1, 0.0f);
    }
}

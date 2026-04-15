// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class bL extends br<bL>
{
    private List<bB> e;
    private bM f;
    private bO g;
    private bN h;
    
    public bL() {
        this.e = Collections.synchronizedList(new ArrayList<bB>());
        this.f = new bM();
        this.g = new bO();
        this.h = new bN();
    }
    
    public synchronized bL a(final int index, final int x, final int y, final int z) {
        if (index < this.e.size()) {
            this.e.set(index, new bB(x, y, z));
        }
        else {
            for (int i = 0; i < index - this.e.size(); ++i) {
                this.e.add(null);
            }
            this.e.add(new bB(x, y, z));
        }
        this.h();
        return this;
    }
    
    public synchronized bL a(final int x, final int y, final int z) {
        this.e.add(new bB(x, y, z));
        this.h();
        return this;
    }
    
    public synchronized bL d() {
        this.e.clear();
        return this;
    }
    
    private synchronized void h() {
    }
    
    public bM e() {
        return this.f;
    }
    
    public bO f() {
        return this.g;
    }
    
    public bN g() {
        return this.h;
    }
    
    public void a(final bI viewPos) {
        synchronized (this.e) {
            bB first = null;
            bB second = null;
            bB current = null;
            bB previous = null;
            for (int i = 0; i < this.e.size(); ++i) {
                final bB blockAt = this.e.get(i);
                if (i == 0) {
                    first = blockAt;
                    this.f.b(first).a(viewPos);
                }
                else if (i == 1) {
                    second = blockAt;
                    this.g.b(second).a(viewPos);
                    this.h.b(first.e(), second.e()).a(viewPos);
                    previous = blockAt;
                }
                else if (i == this.e.size() - 1) {
                    current = blockAt;
                    this.g.b(current).a(viewPos);
                    this.h.b(first.e(), current.e()).a(viewPos);
                    this.h.b(current.e(), previous.e()).a(viewPos);
                    this.h.b(current.e(), second.e()).a(viewPos);
                    previous = blockAt;
                }
                else {
                    current = blockAt;
                    this.g.b(current).a(viewPos);
                    this.h.b(first.e(), current.e()).a(viewPos);
                    this.h.b(current.e(), previous.e()).a(viewPos);
                    previous = blockAt;
                }
            }
        }
    }
}

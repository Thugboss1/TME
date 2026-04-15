// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class cc extends br<cc>
{
    private int e;
    private int f;
    private List<Pair<Integer, Integer>> g;
    private List<BlockPos> h;
    private cd i;
    private cb j;
    
    public cc() {
        this.e = 256;
        this.f = 0;
        this.g = Collections.synchronizedList(new ArrayList<Pair<Integer, Integer>>());
        this.h = Collections.synchronizedList(new ArrayList<BlockPos>());
        this.i = new cd();
        this.j = new cb();
    }
    
    public synchronized cc a(final int min, final int max) {
        this.e = Math.min(min, max);
        this.f = Math.max(min, max);
        this.g();
        return this;
    }
    
    public synchronized cc a(final int index, final int x, final int z) {
        if (index < this.g.size()) {
            this.g.set(index, (Pair<Integer, Integer>)Pair.of((Object)x, (Object)z));
        }
        else {
            for (int i = 0; i < index - this.g.size(); ++i) {
                this.g.add(null);
            }
            this.g.add((Pair<Integer, Integer>)Pair.of((Object)x, (Object)z));
        }
        this.g();
        return this;
    }
    
    public synchronized cc b(final int x, final int z) {
        this.g.add((Pair<Integer, Integer>)Pair.of((Object)x, (Object)z));
        this.g();
        return this;
    }
    
    public synchronized cc d() {
        this.g.clear();
        return this;
    }
    
    public cd e() {
        return this.i;
    }
    
    public cb f() {
        return this.j;
    }
    
    private synchronized void g() {
        this.h.clear();
        for (int i = 1; i < this.g.size(); ++i) {
            final Pair<Integer, Integer> vStart = this.g.get(i - 1);
            final Pair<Integer, Integer> vEnd = this.g.get(i);
            final BlockPos start = new BlockPos((int)vStart.getLeft(), this.e, (int)vStart.getRight());
            final BlockPos end = new BlockPos((int)vEnd.getLeft(), this.e, (int)vEnd.getRight());
            if (start.func_177958_n() != end.func_177958_n() || start.func_177956_o() != end.func_177956_o() || start.func_177952_p() != end.func_177952_p()) {
                final bC it = new bC(start, end);
                while (it.hasNext()) {
                    this.h.add(it.a());
                }
            }
        }
        if (this.g.size() > 2) {
            final Pair<Integer, Integer> vStart2 = this.g.get(this.g.size() - 1);
            final Pair<Integer, Integer> vEnd2 = this.g.get(0);
            final BlockPos start2 = new BlockPos((int)vStart2.getLeft(), this.e, (int)vStart2.getRight());
            final BlockPos end2 = new BlockPos((int)vEnd2.getLeft(), this.e, (int)vEnd2.getRight());
            final bC it2 = new bC(start2, end2);
            while (it2.hasNext()) {
                this.h.add(it2.a());
            }
        }
    }
    
    public void a(final bI viewPos) {
        synchronized (this.h) {
            for (final BlockPos blockPos : this.h) {
                this.j.b(blockPos.func_177958_n(), this.e, this.f, blockPos.func_177952_p()).a(viewPos);
            }
        }
        synchronized (this.g) {
            for (final Pair<Integer, Integer> pos : this.g) {
                this.i.b((int)pos.getLeft(), this.e, this.f, (int)pos.getRight()).a(viewPos);
            }
        }
    }
}

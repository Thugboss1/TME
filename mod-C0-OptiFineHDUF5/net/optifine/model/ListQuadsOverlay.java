// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.model;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class ListQuadsOverlay
{
    private List<bvp> listQuads;
    private List<awt> listBlockStates;
    private List<bvp> listQuadsSingle;
    
    public ListQuadsOverlay() {
        this.listQuads = new ArrayList<bvp>();
        this.listBlockStates = new ArrayList<awt>();
        this.listQuadsSingle = Arrays.asList(new bvp[1]);
    }
    
    public void addQuad(final bvp quad, final awt blockState) {
        if (quad == null) {
            return;
        }
        this.listQuads.add(quad);
        this.listBlockStates.add(blockState);
    }
    
    public int size() {
        return this.listQuads.size();
    }
    
    public bvp getQuad(final int index) {
        return this.listQuads.get(index);
    }
    
    public awt getBlockState(final int index) {
        if (index < 0 || index >= this.listBlockStates.size()) {
            return aox.a.t();
        }
        return this.listBlockStates.get(index);
    }
    
    public List<bvp> getListQuadsSingle(final bvp quad) {
        this.listQuadsSingle.set(0, quad);
        return this.listQuadsSingle;
    }
    
    public void clear() {
        this.listQuads.clear();
        this.listBlockStates.clear();
    }
}

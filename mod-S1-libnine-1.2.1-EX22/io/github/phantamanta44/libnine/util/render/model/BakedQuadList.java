// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.model;

import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;

public class BakedQuadList
{
    private final List<BakedQuad> unsidedQuads;
    private final EnumMap<EnumFacing, List<BakedQuad>> sidedQuads;
    
    public BakedQuadList() {
        this.unsidedQuads = new ArrayList<BakedQuad>();
        this.sidedQuads = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
    }
    
    public void addQuad(@Nullable final EnumFacing face, final BakedQuad quad) {
        if (face == null) {
            this.unsidedQuads.add(quad);
        }
        else {
            this.getOrCreateSidedList(face).add(quad);
        }
    }
    
    public void addQuads(@Nullable final EnumFacing face, final Iterator<BakedQuad> quads) {
        if (face == null) {
            while (quads.hasNext()) {
                this.unsidedQuads.add(quads.next());
            }
        }
        else {
            final List<BakedQuad> sidedQuadList = this.getOrCreateSidedList(face);
            while (quads.hasNext()) {
                sidedQuadList.add(quads.next());
            }
        }
    }
    
    public void addQuads(@Nullable final EnumFacing face, final Collection<BakedQuad> quads) {
        if (face == null) {
            this.unsidedQuads.addAll(quads);
        }
        else {
            this.getOrCreateSidedList(face).addAll(quads);
        }
    }
    
    private List<BakedQuad> getOrCreateSidedList(final EnumFacing face) {
        return this.sidedQuads.computeIfAbsent(face, k -> new ArrayList());
    }
    
    public List<BakedQuad> getQuads(@Nullable final EnumFacing face) {
        if (face == null) {
            return this.unsidedQuads;
        }
        final List<BakedQuad> quads = this.sidedQuads.get(face);
        return (quads != null) ? quads : Collections.emptyList();
    }
}

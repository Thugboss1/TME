// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraftforge.client.event.RenderWorldLastEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class FXGroupRenderer
{
    public static final FXGroupRenderer INSTANCE;
    final Map<ResourceLocation, FXGroup> groupMap;
    final List<FXGroup> groups;
    
    public FXGroupRenderer() {
        this.groupMap = new HashMap<ResourceLocation, FXGroup>();
        this.groups = new ArrayList<FXGroup>();
    }
    
    public void addParticle(final ParticleGrouped particle) {
        FXGroup group = this.groupMap.get(particle.getTexture());
        if (group == null) {
            this.groupMap.put(particle.getTexture(), group = new FXGroup(this, particle.getTexture()));
        }
        group.groupedParticles.add(particle);
    }
    
    public void update() {
        for (int i = 0; i < this.groups.size(); ++i) {
            final FXGroup p = this.groups.get(i);
            if (!p.isAlive()) {
                this.groups.remove(i);
            }
            else {
                p.update();
            }
        }
    }
    
    public void render(final RenderWorldLastEvent evt) {
        for (int i = 0; i < this.groups.size(); ++i) {
            final FXGroup p = this.groups.get(i);
            if (!p.isAlive()) {
                this.groups.remove(i);
            }
            else {
                p.render(evt);
            }
        }
    }
    
    static {
        INSTANCE = new FXGroupRenderer();
    }
}

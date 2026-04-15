// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own;

import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.utils.WorldLocation;
import java.util.LinkedList;

public class GuiTooltip implements ITooltip
{
    public final LinkedList<TooltipLine> infos;
    protected WorldLocation loc;
    protected Entity ent;
    protected int width;
    protected int height;
    
    public GuiTooltip() {
        this.infos = new LinkedList<TooltipLine>();
    }
    
    protected void refresh() {
        this.width = 0;
        this.height = 0;
        for (int i = 0; i < this.infos.size(); ++i) {
            final TooltipLine ln = this.infos.get(i);
            ln.refresh();
            this.width = Math.max(this.width, ln.width);
            this.height += ln.height;
        }
    }
    
    @Override
    public void append(final IRenderableInfo info) {
        if (this.infos.isEmpty()) {
            this.newLine();
        }
        this.infos.getLast().addLast(info);
        this.refresh();
    }
    
    @Override
    public void newLine() {
        this.infos.addLast(new TooltipLine());
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public void render(final float x, float y, final float partialTime) {
        for (int i = 0; i < this.infos.size(); ++i) {
            final TooltipLine ln = this.infos.get(i);
            ln.render(x, y, partialTime);
            y += ln.height;
        }
    }
    
    @Override
    public void reset() {
        this.infos.clear();
        this.refresh();
    }
    
    @Override
    public WorldLocation getLocation() {
        return this.loc;
    }
    
    @Override
    public Entity getEntity() {
        return this.ent;
    }
    
    public GuiTooltip withLocation(final WorldLocation loc) {
        this.loc = loc;
        return this;
    }
    
    public GuiTooltip withEntity(final Entity ent) {
        this.ent = ent;
        return this;
    }
    
    public GuiTooltip withProvider(final ITooltipProviderHC provider) {
        provider.addInformation(this);
        return this;
    }
    
    public static class TooltipLine extends LinkedList<IRenderableInfo>
    {
        protected int width;
        protected int height;
        
        public void render(float x, final float y, final float partialTime) {
            for (int i = 0; i < this.size(); ++i) {
                final IRenderableInfo info = this.get(i);
                info.render(x, y + (this.height - info.getHeight()) / 2, partialTime);
                x += info.getWidth();
            }
        }
        
        protected void refresh() {
            this.width = 0;
            this.height = 0;
            for (int i = 0; i < this.size(); ++i) {
                final IRenderableInfo info = this.get(i);
                this.width += info.getWidth();
                this.height = Math.max(this.height, info.getHeight());
            }
        }
    }
}

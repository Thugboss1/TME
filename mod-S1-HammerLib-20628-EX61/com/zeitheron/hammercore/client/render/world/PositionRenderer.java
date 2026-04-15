// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.world;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;

public abstract class PositionRenderer
{
    protected double posX;
    protected double posY;
    protected double posZ;
    protected double renderDistance;
    protected int dimension;
    protected boolean isDead;
    
    public PositionRenderer(final double posX, final double posY, final double posZ, final int dimension) {
        this.renderDistance = Double.POSITIVE_INFINITY;
        this.dimension = dimension;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }
    
    public double calcX() {
        return this.posX - TileEntityRendererDispatcher.field_147554_b;
    }
    
    public double calcY() {
        return this.posY - TileEntityRendererDispatcher.field_147555_c;
    }
    
    public double calcZ() {
        return this.posZ - TileEntityRendererDispatcher.field_147552_d;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
    
    public boolean canRender(final EntityPlayer player) {
        return this.dimension == player.field_70170_p.field_73011_w.getDimension() && player.func_70011_f(this.posX, this.posY, this.posZ) <= this.renderDistance;
    }
    
    public void render(final EntityPlayer player, final double x, final double y, final double z) {
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.draconicevolution.api.IENetEffectTile;

public abstract class CrystalGLFXBase<T extends IENetEffectTile> extends BCParticle
{
    protected final T tile;
    protected int ticksTillDeath;
    protected float fxState;
    public boolean renderEnabled;
    
    public CrystalGLFXBase(final World worldIn, final T tile) {
        super(worldIn, Vec3D.getCenter(((TileEntity)tile).func_174877_v()));
        this.ticksTillDeath = 0;
        this.renderEnabled = true;
        this.tile = tile;
        this.ticksTillDeath = 4;
        this.texturesPerRow = 8.0f;
        this.field_70544_f = 1.5f;
    }
    
    public boolean isRawGLParticle() {
        return true;
    }
    
    public void updateFX(final float fxState) {
        this.fxState = fxState;
        this.ticksTillDeath = 4;
    }
    
    public abstract void func_189213_a();
    
    public abstract void func_180434_a(final BufferBuilder p0, final Entity p1, final float p2, final float p3, final float p4, final float p5, final float p6, final float p7);
}

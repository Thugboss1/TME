// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.thaumicadditions.api.fx.TARParticleTypes;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityEssentiaShot extends EntityThrowable
{
    public static final DataParameter<Integer> COLOR;
    public final AspectList aspects;
    
    public EntityEssentiaShot(final World worldIn, final EntityLivingBase throwerIn, final AspectList aspects) {
        super(worldIn, throwerIn);
        this.aspects = aspects;
    }
    
    public EntityEssentiaShot(final World worldIn) {
        super(worldIn);
        this.aspects = new AspectList();
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityEssentiaShot.COLOR, (Object)(-1));
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        this.aspects.writeToNBT(compound);
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.aspects.readFromNBT(compound);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            this.particle();
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityEssentiaShot.COLOR, (Object)AspectUtil.getColor(this.aspects, true));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void particle() {
        final int color = (int)this.field_70180_af.func_187225_a((DataParameter)EntityEssentiaShot.COLOR);
        if (color != -1) {
            this.field_70170_p.func_175688_a(TARParticleTypes.COLOR_DROP, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[] { color });
        }
    }
    
    protected void func_70184_a(final RayTraceResult result) {
        if (this.field_70173_aa < 2) {
            return;
        }
        if (result.field_72308_g instanceof EntityLivingBase && this.aspects != null) {
            final AspectList aspects = new AspectList();
            for (final Aspect a : this.aspects.getAspectsSortedByAmount()) {
                aspects.add(a, Math.round(this.aspects.getAmount(a) * 1.5f));
            }
            EdibleAspect.execute((EntityLivingBase)result.field_72308_g, aspects);
        }
        if (!this.field_70170_p.field_72995_K) {
            SoundUtil.playSoundEffect(this.field_70170_p, "entity.slime.squish", this.func_180425_c(), 1.0f, 1.0f, SoundCategory.PLAYERS);
        }
        this.func_70106_y();
    }
    
    static {
        COLOR = EntityDataManager.func_187226_a((Class)EntityEssentiaShot.class, DataSerializers.field_187192_b);
    }
}

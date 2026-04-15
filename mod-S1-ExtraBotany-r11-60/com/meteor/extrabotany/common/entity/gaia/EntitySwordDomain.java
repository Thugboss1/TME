// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.DamageSource;
import vazkii.botania.common.Botania;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntitySwordDomain extends Entity
{
    private static final String TAG_SOURCE = "source";
    private static final String TAG_SOURCEX = "sourcex";
    private static final String TAG_SOURCEY = "sourcey";
    private static final String TAG_SOURCEZ = "sourcez";
    private static final String TAG_COUNT = "count";
    private static final String TAG_PLAYERLIST = "playerlist";
    private static final DataParameter<BlockPos> SOURCE;
    private static final String TAG_TYPE = "type";
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<Integer> COUNT;
    private static final DataParameter<Optional<UUID>> UUID;
    private static byte[] list;
    
    public EntitySwordDomain(final World world) {
        super(world);
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntitySwordDomain.SOURCE, (Object)null);
        this.field_70180_af.func_187214_a((DataParameter)EntitySwordDomain.TYPE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySwordDomain.COUNT, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySwordDomain.UUID, (Object)Optional.absent());
    }
    
    private void keepInsideArena(final EntityPlayer player) {
        final BlockPos source = this.getSource();
        if (MathHelper.pointDistanceSpace(player.field_70165_t, player.field_70163_u, player.field_70161_v, source.func_177958_n() + 0.5, source.func_177956_o() + 0.5, source.func_177952_p() + 0.5) >= 4.0f) {
            final Vector3 sourceVector = new Vector3(source.func_177958_n() + 0.5, source.func_177956_o() + 0.5, source.func_177952_p() + 0.5);
            final Vector3 playerVector = Vector3.fromEntityCenter((Entity)player);
            final Vector3 motion = sourceVector.subtract(playerVector).normalize();
            player.field_70159_w = motion.x;
            player.field_70181_x = 0.2;
            player.field_70179_y = motion.z;
            player.field_70133_I = true;
            player.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 400, 4));
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.getSource() == null) {
            this.func_70106_y();
            return;
        }
        if (this.getHostAround().isEmpty() && this.getVoidAround().isEmpty()) {
            this.func_70106_y();
        }
        this.func_70107_b(this.field_70165_t, Math.max(this.field_70163_u - 0.009999999776482582, this.getCount()), this.field_70161_v);
        final float m = 0.45f;
        if (this.getUUID() == null) {
            this.func_70106_y();
            return;
        }
        final EntityPlayer player = this.field_70170_p.func_152378_a(this.getUUID());
        if (player == null || !player.func_70089_S()) {
            this.func_70106_y();
            return;
        }
        if (this.field_70173_aa > 70) {
            this.keepInsideArena(player);
            if (MathHelper.pointDistancePlane(player.field_70165_t, player.field_70161_v, (double)this.getSource().func_177958_n(), (double)this.getSource().func_177952_p()) > 20.0f) {
                player.func_184595_k((double)this.getSource().func_177958_n(), (double)this.getSource().func_177956_o(), (double)this.getSource().func_177952_p());
            }
            for (int i = 0; i < (int)(2.0 * ConfigHandler.PARTICLE); ++i) {
                Botania.proxy.wispFX((double)this.getSource().func_177958_n(), (double)(this.getSource().func_177956_o() + 3), (double)this.getSource().func_177952_p(), 1.0f, 0.9f, 0.0f, 0.25f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
            }
            if (this.field_70173_aa % 50 == 0) {
                player.func_70097_a(DamageSource.field_76376_m, 1.0f);
            }
            if (this.field_70173_aa == 200) {
                player.func_70097_a(DamageSource.func_76365_a(player), 1.0f);
            }
        }
        if (this.field_70173_aa > 201) {
            for (int i = 0; i < 5.0 * ConfigHandler.PARTICLE; ++i) {
                Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.25f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
            }
            this.func_70106_y();
        }
    }
    
    private List<EntityGaiaIII> getHostAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntityGaiaIII.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    private List<EntityVoidHerrscher> getVoidAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntityVoidHerrscher.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    protected void func_70037_a(final NBTTagCompound cmp) {
        this.setType(cmp.func_74762_e("type"));
        this.setSource(new BlockPos(cmp.func_74762_e("sourcex"), cmp.func_74762_e("sourcey"), cmp.func_74762_e("sourcez")));
        this.setCount(cmp.func_74762_e("count"));
        this.setUUID(cmp.func_186857_a("playerlist"));
    }
    
    protected void func_70014_b(final NBTTagCompound cmp) {
        cmp.func_74768_a("sourcex", this.getSource().func_177958_n());
        cmp.func_74768_a("sourcey", this.getSource().func_177956_o());
        cmp.func_74768_a("sourcez", this.getSource().func_177952_p());
        cmp.func_74768_a("type", this.getType());
        cmp.func_74768_a("count", this.getCount());
        cmp.func_186854_a("playerlist", this.getUUID());
    }
    
    public UUID getUUID() {
        return (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntitySwordDomain.UUID)).orNull();
    }
    
    public void setUUID(final UUID u) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySwordDomain.UUID, (Object)Optional.fromNullable((Object)u));
    }
    
    public BlockPos getSource() {
        return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntitySwordDomain.SOURCE);
    }
    
    public void setSource(final BlockPos pos) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySwordDomain.SOURCE, (Object)pos);
    }
    
    public int getType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySwordDomain.TYPE);
    }
    
    public void setType(final int t) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySwordDomain.TYPE, (Object)t);
    }
    
    public int getCount() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySwordDomain.COUNT);
    }
    
    public void setCount(final int t) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySwordDomain.COUNT, (Object)t);
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public boolean func_96092_aw() {
        return false;
    }
    
    static {
        SOURCE = EntityDataManager.func_187226_a((Class)EntitySwordDomain.class, DataSerializers.field_187200_j);
        TYPE = EntityDataManager.func_187226_a((Class)EntitySwordDomain.class, DataSerializers.field_187192_b);
        COUNT = EntityDataManager.func_187226_a((Class)EntitySwordDomain.class, DataSerializers.field_187192_b);
        UUID = EntityDataManager.func_187226_a((Class)EntitySwordDomain.class, DataSerializers.field_187203_m);
    }
}

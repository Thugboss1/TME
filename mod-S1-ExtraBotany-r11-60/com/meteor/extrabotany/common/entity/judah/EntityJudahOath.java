// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.judah;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.util.math.BlockPos;
import java.awt.Point;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import com.meteor.extrabotany.common.entity.EntityThrowableCopy;

public class EntityJudahOath extends EntityThrowableCopy
{
    public static final Predicate<Entity> IGNORE_ALL_GAIA_PREDICATE;
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_PLAYERLIST = "playerlist";
    private static final DataParameter<Integer> DAMAGE;
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<Optional<UUID>> UUID;
    private Status preStatus;
    private Status status;
    private float range;
    private int fakecount;
    private int count;
    private int standby;
    
    public EntityJudahOath(final World worldIn) {
        super(worldIn);
        this.range = 5.0f;
        this.fakecount = 0;
        this.count = 0;
        this.standby = 0;
    }
    
    public EntityJudahOath(final World worldIn, final EntityLivingBase thrower) {
        super(worldIn, thrower);
        this.range = 5.0f;
        this.fakecount = 0;
        this.count = 0;
        this.standby = 0;
    }
    
    public float getGravityVelocity() {
        return 0.15f;
    }
    
    @Override
    protected void func_70088_a() {
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahOath.DAMAGE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahOath.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahOath.TYPE, (Object)Type.JUDAH.ordinal());
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahOath.UUID, (Object)Optional.absent());
    }
    
    @Override
    public void func_70071_h_() {
        this.preStatus = this.status;
        if (this.status != Status.STANDBY) {
            this.field_70181_x *= 0.6000000238418579;
            this.status = this.getStatus();
        }
        else {
            this.field_70179_y = 0.0;
            this.field_70181_x = 0.0;
            this.field_70159_w = 0.0;
        }
        super.func_70071_h_();
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (!(thrower instanceof EntityPlayer) || !thrower.func_70089_S())) {
            this.func_70106_y();
            return;
        }
        final EntityPlayer player = (EntityPlayer)thrower;
        if (this.preStatus == Status.INAIR && this.status == Status.STANDBY) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
        }
        if (this.status == Status.STANDBY) {
            ++this.standby;
            if (this.range <= 13.0f) {
                this.range += 0.5f;
            }
            if (this.getType() != Type.SAKURA) {
                if (this.field_70173_aa % 4 == 0 && this.fakecount < 13) {
                    final EntityJudahSpear spear = new EntityJudahSpear(player, this.field_70170_p);
                    spear.setUUID(this.func_110124_au());
                    spear.setRotation(180.0f);
                    spear.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                    spear.setDamage((float)this.getDamage());
                    spear.setFake(true);
                    spear.setType(EntityJudahSpear.Type.byId(this.getType().ordinal()));
                    if (!this.field_70170_p.field_72995_K) {
                        this.field_70170_p.func_72838_d((Entity)spear);
                    }
                    ++this.fakecount;
                }
                final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - this.range + 2.5, this.field_70163_u - this.range + 2.5, this.field_70161_v - this.range + 2.5, this.field_70142_S + this.range - 2.5, this.field_70137_T + this.range - 2.5, this.field_70136_U + this.range - 2.5);
                final List<EntityLivingBase> entities = this.field_70170_p.func_175647_a((Class)EntityLivingBase.class, axis, (Predicate)EntityJudahOath.IGNORE_ALL_GAIA_PREDICATE);
                double tx = this.field_70165_t;
                double ty = this.field_70163_u + 10.0;
                double tz = this.field_70161_v;
                for (final EntityLivingBase living : entities) {
                    if (!living.func_70089_S()) {
                        continue;
                    }
                    if (living.func_110124_au() == this.getUUID()) {
                        continue;
                    }
                    tx = living.field_70165_t;
                    ty = living.field_70163_u + 10.0;
                    tz = living.field_70161_v;
                    if (living instanceof EntityPlayer) {
                        continue;
                    }
                    if (!living.func_184222_aU()) {
                        continue;
                    }
                    living.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 20, 9));
                }
                if (this.standby > 20 && this.field_70173_aa % 10 == 0 && this.count < 13) {
                    final EntityJudahSpear spear2 = new EntityJudahSpear(player, this.field_70170_p);
                    spear2.setUUID(this.func_110124_au());
                    spear2.setRotation(0.0f);
                    spear2.func_70107_b(tx, ty, tz);
                    spear2.setDamage((float)this.getDamage());
                    spear2.setFake(false);
                    spear2.setType(EntityJudahSpear.Type.byId(this.getType().ordinal()));
                    if (!this.field_70170_p.field_72995_K) {
                        this.field_70170_p.func_72838_d((Entity)spear2);
                    }
                    ++this.count;
                }
            }
            else if (this.standby >= 20 && this.standby % 30 == 0 && this.count <= 2) {
                final Point center = new Point(this.func_180425_c().func_177958_n(), this.func_180425_c().func_177952_p());
                final double angle = 72.0;
                Point p = new Point(this.func_180425_c().func_177958_n() - 11, this.func_180425_c().func_177952_p());
                p = this.rotatePointAbout(p, center, this.getRotation());
                final Point[] points = new Point[5];
                for (int i = 0; i < 5; ++i) {
                    p = this.rotatePointAbout(p, center, angle);
                    points[i] = p;
                }
                for (int i = 0; i < 5; ++i) {
                    final int index = (i + 2 > 4) ? (i - 3) : (i + 2);
                    Point pstart = points[i];
                    pstart = this.rotatePointAbout(pstart, center, 36 * this.count);
                    Point pend = points[index];
                    pend = this.rotatePointAbout(pend, center, 36 * this.count);
                    final BlockPos start = new BlockPos(pstart.x, this.func_180425_c().func_177956_o() + 1, pstart.y);
                    final BlockPos end = new BlockPos(pend.x, this.func_180425_c().func_177956_o() + 1, pend.y);
                    if (!this.field_70170_p.field_72995_K) {
                        final EntityJudahSword sword = new EntityJudahSword(this.field_70170_p, start, end, player);
                        sword.setDamage(6.0f);
                        sword.func_70107_b((double)start.func_177958_n(), (double)start.func_177956_o(), (double)start.func_177952_p());
                        this.field_70170_p.func_72838_d((Entity)sword);
                    }
                }
                ++this.count;
            }
            for (int j = 0; j < 360; j += 2) {
                float r = 0.0f;
                float g = 0.0f;
                float b = 0.0f;
                switch (this.getType().metadata) {
                    case 0: {
                        r = 0.85f;
                        g = 0.6f;
                        b = 0.02f;
                        break;
                    }
                    case 1: {
                        r = 0.01f;
                        g = 0.6f;
                        b = 0.75f;
                        break;
                    }
                    case 2: {
                        r = 1.0f;
                        g = 0.8f;
                        b = 0.8f;
                        break;
                    }
                }
                final float rad = j * 3.1415927f / 180.0f;
                final double x = this.func_180425_c().func_177958_n() + 0.5 - Math.cos(rad) * this.range;
                final double y = this.field_70163_u + 0.2;
                final double z = this.func_180425_c().func_177952_p() + 0.5 - Math.sin(rad) * this.range;
                Botania.proxy.sparkleFX(x, y, z, r, g, b, 1.0f, 3);
            }
        }
        if (this.standby > 140 || this.field_70173_aa > 300) {
            this.func_70106_y();
        }
    }
    
    private Point rotatePointAbout(final Point in, final Point about, final double degrees) {
        final double rad = degrees * 3.141592653589793 / 180.0;
        final double newX = Math.cos(rad) * (in.x - about.x) - Math.sin(rad) * (in.y - about.y) + about.x;
        final double newY = Math.sin(rad) * (in.x - about.x) + Math.cos(rad) * (in.y - about.y) + about.y;
        return new Point((int)newX, (int)newY);
    }
    
    private Status getStatus() {
        if (this.field_70170_p.func_180495_p(this.func_180425_c().func_177982_a(0, -1, 0)).func_177230_c() != Blocks.field_150350_a) {
            return Status.STANDBY;
        }
        return Status.INAIR;
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound cmp) {
        cmp.func_74778_a("Type", this.getType().getName());
        cmp.func_74768_a("damage", this.getDamage());
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_186854_a("playerlist", this.getUUID());
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound cmp) {
        if (cmp.func_150297_b("Type", 8)) {
            this.setType(Type.getTypeFromString(cmp.func_74779_i("Type")));
        }
        this.setDamage(cmp.func_74762_e("damage"));
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setUUID(cmp.func_186857_a("playerlist"));
    }
    
    public UUID getUUID() {
        return (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityJudahOath.UUID)).orNull();
    }
    
    public void setUUID(final UUID u) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahOath.UUID, (Object)Optional.fromNullable((Object)u));
    }
    
    public Type getType() {
        return Type.byId((int)this.field_70180_af.func_187225_a((DataParameter)EntityJudahOath.TYPE));
    }
    
    public void setType(final Type raftType) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahOath.TYPE, (Object)raftType.ordinal());
    }
    
    public int getDamage() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityJudahOath.DAMAGE);
    }
    
    public void setDamage(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahOath.DAMAGE, (Object)delay);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityJudahOath.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahOath.ROTATION, (Object)rot);
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
    }
    
    static {
        IGNORE_ALL_GAIA_PREDICATE = (input -> input.func_70089_S() && !(input instanceof EntityDoppleganger) && !(input instanceof EntityGaiaIII) && !(input instanceof EntityVoidHerrscher));
        DAMAGE = EntityDataManager.func_187226_a((Class)EntityJudahOath.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntityJudahOath.class, DataSerializers.field_187193_c);
        TYPE = EntityDataManager.func_187226_a((Class)EntityJudahOath.class, DataSerializers.field_187192_b);
        UUID = EntityDataManager.func_187226_a((Class)EntityJudahOath.class, DataSerializers.field_187203_m);
    }
    
    public enum Status
    {
        INAIR, 
        STANDBY;
    }
    
    public enum Type
    {
        JUDAH(0, "judah"), 
        KIRA(1, "kira"), 
        SAKURA(2, "sakura");
        
        private final String name;
        private final int metadata;
        
        private Type(final int metadataIn, final String nameIn) {
            this.name = nameIn;
            this.metadata = metadataIn;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public static Type byId(int id) {
            if (id < 0 || id >= values().length) {
                id = 0;
            }
            return values()[id];
        }
        
        public static Type getTypeFromString(final String nameIn) {
            for (int i = 0; i < values().length; ++i) {
                if (values()[i].getName().equals(nameIn)) {
                    return values()[i];
                }
            }
            return values()[0];
        }
    }
}

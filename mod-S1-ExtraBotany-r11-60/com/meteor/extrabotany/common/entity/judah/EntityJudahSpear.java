// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.judah;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntityJudahSpear extends Entity
{
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_FAKE = "fake";
    private static final String TAG_FLAG = "flag";
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_PLAYERLIST = "playerlist";
    private static final DataParameter<Float> DAMAGE;
    private static final DataParameter<Boolean> FAKE;
    private static final DataParameter<Boolean> FLAG;
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Optional<UUID>> UUID;
    private static EntityPlayer thrower;
    
    public EntityJudahSpear(final World worldIn) {
        super(worldIn);
    }
    
    public EntityJudahSpear(final EntityPlayer thrower, final World worldIn) {
        super(worldIn);
        EntityJudahSpear.thrower = thrower;
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.FAKE, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.FLAG, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.DAMAGE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.TYPE, (Object)Type.JUDAH.ordinal());
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSpear.UUID, (Object)Optional.absent());
    }
    
    public void func_70071_h_() {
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
            }
        }
        Botania.proxy.sparkleFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 1.0f, 1);
        super.func_70071_h_();
        this.field_70159_w = 0.0;
        this.field_70179_y = 0.0;
        this.field_70181_x = 0.0;
        if (this.getFake()) {
            this.field_70163_u += 0.75;
        }
        else {
            this.field_70163_u -= 0.949999988079071;
        }
        if (!this.field_70170_p.field_72995_K && !this.getFake()) {
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 1.2999999523162842, this.field_70163_u - 6.0, this.field_70161_v - 1.2999999523162842, this.field_70142_S + 1.2999999523162842, this.field_70137_T + 5.0, this.field_70136_U + 1.2999999523162842);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living.func_110124_au() != this.getUUID()) {
                    if (FMLCommonHandler.instance().getMinecraftServerInstance() != null && !FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W() && living instanceof EntityPlayer) {
                        continue;
                    }
                    if (this.getFlag()) {
                        continue;
                    }
                    for (int i = 0; i < 4; ++i) {
                        Botania.proxy.wispFX(living.field_70165_t, living.field_70163_u + 0.5, living.field_70161_v, r, g, b, 0.45f, (float)(Math.random() - 0.5) * 0.5f, (float)(Math.random() - 0.5) * 0.5f, (float)(Math.random() - 0.5) * 0.5f);
                    }
                    if (ExtraBotany.isTableclothServer && EntityJudahSpear.thrower != null) {
                        living.func_70097_a(DamageSource.func_76365_a(EntityJudahSpear.thrower), this.getDamage() * 1.6f);
                    }
                    else {
                        living.func_70097_a(DamageSource.field_180137_b, this.getDamage() * 1.6f);
                    }
                    if (living.func_184222_aU()) {
                        ExtraBotanyAPI.addPotionEffect(living, ModPotions.divinejustice, 4);
                    }
                    ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)EntityJudahSpear.thrower, living, this.getDamage() * 0.15f);
                    this.setFlag(true);
                }
            }
        }
        if (this.field_70173_aa > 100) {
            this.func_70106_y();
        }
    }
    
    public void func_70014_b(final NBTTagCompound cmp) {
        cmp.func_74778_a("Type", this.getType().getName());
        cmp.func_74776_a("damage", this.getDamage());
        cmp.func_74757_a("fake", this.getFake());
        cmp.func_74757_a("flag", this.getFlag());
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_186854_a("playerlist", this.getUUID());
    }
    
    public void func_70037_a(final NBTTagCompound cmp) {
        if (cmp.func_150297_b("Type", 8)) {
            this.setType(Type.getTypeFromString(cmp.func_74779_i("Type")));
        }
        this.setDamage(cmp.func_74760_g("damage"));
        this.setFake(cmp.func_74767_n("fake"));
        this.setFlag(cmp.func_74767_n("flag"));
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setUUID(cmp.func_186857_a("playerlist"));
    }
    
    public UUID getUUID() {
        return (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.UUID)).orNull();
    }
    
    public void setUUID(final UUID u) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.UUID, (Object)Optional.fromNullable((Object)u));
    }
    
    public Type getType() {
        return Type.byId((int)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.TYPE));
    }
    
    public void setType(final Type raftType) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.TYPE, (Object)raftType.ordinal());
    }
    
    public float getDamage() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.DAMAGE);
    }
    
    public void setDamage(final float delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.DAMAGE, (Object)delay);
    }
    
    public boolean getFake() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.FAKE);
    }
    
    public void setFake(final boolean delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.FAKE, (Object)delay);
    }
    
    public boolean getFlag() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.FLAG);
    }
    
    public void setFlag(final boolean delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.FLAG, (Object)delay);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSpear.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSpear.ROTATION, (Object)rot);
    }
    
    static {
        DAMAGE = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187193_c);
        FAKE = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187198_h);
        FLAG = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187198_h);
        TYPE = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187193_c);
        UUID = EntityDataManager.func_187226_a((Class)EntityJudahSpear.class, DataSerializers.field_187203_m);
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
    }
}

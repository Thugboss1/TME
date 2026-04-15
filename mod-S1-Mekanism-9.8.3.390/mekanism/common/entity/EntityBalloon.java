// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.DamageSource;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRedstone;
import mekanism.api.Pos3D;
import mekanism.common.MekanismSounds;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.MoverType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import mekanism.api.Coord4D;
import mekanism.api.EnumColor;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.entity.Entity;

public class EntityBalloon extends Entity implements IEntityAdditionalSpawnData
{
    private static final DataParameter<Byte> IS_LATCHED;
    private static final DataParameter<Integer> LATCHED_X;
    private static final DataParameter<Integer> LATCHED_Y;
    private static final DataParameter<Integer> LATCHED_Z;
    private static final DataParameter<Integer> LATCHED_ID;
    public EnumColor color;
    public Coord4D latched;
    public EntityLivingBase latchedEntity;
    public boolean hasCachedEntity;
    public UUID cachedEntityUUID;
    
    public EntityBalloon(final World world) {
        super(world);
        this.color = EnumColor.DARK_BLUE;
        this.field_70158_ak = true;
        this.field_70156_m = true;
        this.func_70107_b(this.field_70165_t + 0.5, this.field_70163_u + 3.0, this.field_70161_v + 0.5);
        this.func_70105_a(0.25f, 0.25f);
        this.field_70181_x = 0.04;
        this.field_70180_af.func_187214_a((DataParameter)EntityBalloon.IS_LATCHED, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBalloon.LATCHED_X, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBalloon.LATCHED_Y, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBalloon.LATCHED_Z, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBalloon.LATCHED_ID, (Object)(-1));
    }
    
    public EntityBalloon(final World world, final double x, final double y, final double z, final EnumColor c) {
        this(world);
        this.func_70107_b(x + 0.5, y + 3.0, z + 0.5);
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.color = c;
    }
    
    public EntityBalloon(final EntityLivingBase entity, final EnumColor c) {
        this(entity.field_70170_p);
        this.latchedEntity = entity;
        this.func_70107_b(this.latchedEntity.field_70165_t, this.latchedEntity.field_70163_u + this.latchedEntity.field_70131_O + 1.7000000476837158, this.latchedEntity.field_70161_v);
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.color = c;
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.IS_LATCHED, (Object)2);
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_ID, (Object)entity.func_145782_y());
    }
    
    public EntityBalloon(final World world, final Coord4D obj, final EnumColor c) {
        this(world);
        this.latched = obj;
        this.func_70107_b((double)(this.latched.x + 0.5f), (double)(this.latched.y + 1.9f), (double)(this.latched.z + 0.5f));
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.color = c;
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.IS_LATCHED, (Object)1);
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_X, (Object)((this.latched != null) ? this.latched.x : 0));
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_Y, (Object)((this.latched != null) ? this.latched.y : 0));
        this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_Z, (Object)((this.latched != null) ? this.latched.z : 0));
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.field_70163_u > 255.0) {
            this.pop();
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            if ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.IS_LATCHED) == 1) {
                this.latched = new Coord4D((int)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.LATCHED_X), (int)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.LATCHED_Y), (int)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.LATCHED_Z), this.field_70170_p.field_73011_w.getDimension());
            }
            else {
                this.latched = null;
            }
            if ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.IS_LATCHED) == 2) {
                this.latchedEntity = (EntityLivingBase)this.field_70170_p.func_73045_a((int)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.LATCHED_ID));
            }
            else {
                this.latchedEntity = null;
            }
        }
        else {
            if (this.hasCachedEntity) {
                this.findCachedEntity();
                this.cachedEntityUUID = null;
                this.hasCachedEntity = false;
            }
            if (this.field_70173_aa == 1) {
                byte isLatched;
                if (this.latched != null) {
                    isLatched = 1;
                }
                else if (this.latchedEntity != null) {
                    isLatched = 2;
                }
                else {
                    isLatched = 0;
                }
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.IS_LATCHED, (Object)isLatched);
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_X, (Object)((this.latched != null) ? this.latched.x : 0));
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_Y, (Object)((this.latched != null) ? this.latched.y : 0));
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_Z, (Object)((this.latched != null) ? this.latched.z : 0));
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.LATCHED_ID, (Object)((this.latchedEntity != null) ? this.latchedEntity.func_145782_y() : -1));
            }
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.latched != null && this.latched.exists(this.field_70170_p) && this.latched.isAirBlock((IBlockAccess)this.field_70170_p)) {
                this.latched = null;
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.IS_LATCHED, (Object)0);
            }
            if (this.latchedEntity != null && (this.latchedEntity.func_110143_aJ() <= 0.0f || this.latchedEntity.field_70128_L || !this.field_70170_p.field_72996_f.contains(this.latchedEntity))) {
                this.latchedEntity = null;
                this.field_70180_af.func_187227_b((DataParameter)EntityBalloon.IS_LATCHED, (Object)0);
            }
        }
        if (!this.isLatched()) {
            this.field_70181_x = Math.min(this.field_70181_x * 1.0199999809265137, 0.20000000298023224);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.98;
            this.field_70179_y *= 0.98;
            if (this.field_70122_E) {
                this.field_70159_w *= 0.7;
                this.field_70179_y *= 0.7;
            }
            if (this.field_70181_x == 0.0) {
                this.field_70181_x = 0.04;
            }
        }
        else if (this.latched != null) {
            this.field_70159_w = 0.0;
            this.field_70181_x = 0.0;
            this.field_70179_y = 0.0;
        }
        else if (this.latchedEntity != null && this.latchedEntity.func_110143_aJ() > 0.0f) {
            final int floor = this.getFloor(this.latchedEntity);
            if (this.latchedEntity.field_70163_u - (floor + 1) < -0.1) {
                this.latchedEntity.field_70181_x = Math.max(0.04, this.latchedEntity.field_70181_x * 1.015);
            }
            else if (this.latchedEntity.field_70163_u - (floor + 1) > 0.1) {
                this.latchedEntity.field_70181_x = Math.min(-0.04, this.latchedEntity.field_70181_x * 1.015);
            }
            else {
                this.latchedEntity.field_70181_x = 0.0;
            }
            this.func_70107_b(this.latchedEntity.field_70165_t, this.latchedEntity.field_70163_u + this.getAddedHeight(), this.latchedEntity.field_70161_v);
        }
    }
    
    public double getAddedHeight() {
        return this.latchedEntity.field_70131_O + 0.8;
    }
    
    private int getFloor(final EntityLivingBase entity) {
        BlockPos posi;
        for (BlockPos pos = posi = new BlockPos((Entity)entity); posi.func_177956_o() > 0; posi = posi.func_177977_b()) {
            if (posi.func_177956_o() < 256 && !this.field_70170_p.func_175623_d(posi)) {
                return posi.func_177956_o() + 1 + ((entity instanceof EntityPlayer) ? 1 : 0);
            }
        }
        return -1;
    }
    
    private void findCachedEntity() {
        for (final Object obj : this.field_70170_p.field_72996_f) {
            if (obj instanceof EntityLivingBase) {
                final EntityLivingBase entity = (EntityLivingBase)obj;
                if (!entity.func_110124_au().equals(this.cachedEntityUUID)) {
                    continue;
                }
                this.latchedEntity = entity;
            }
        }
    }
    
    private void pop() {
        this.func_184185_a(MekanismSounds.POP, 1.0f, 1.0f);
        if (this.field_70170_p.field_72995_K) {
            for (int i = 0; i < 10; ++i) {
                try {
                    this.doParticle();
                }
                catch (final Throwable t) {}
            }
        }
        this.func_70106_y();
    }
    
    @SideOnly(Side.CLIENT)
    private void doParticle() {
        final Pos3D pos = new Pos3D(this.field_70165_t + (this.field_70146_Z.nextFloat() * 0.6 - 0.3), this.field_70163_u + (this.field_70146_Z.nextFloat() * 0.6 - 0.3), this.field_70161_v + (this.field_70146_Z.nextFloat() * 0.6 - 0.3));
        final Particle fx = new ParticleRedstone.Factory().func_178902_a(0, this.field_70170_p, pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, 0.0, 0.0, 0.0, new int[0]);
        fx.func_70538_b(this.color.getColor(0), this.color.getColor(1), this.color.getColor(2));
        Minecraft.func_71410_x().field_71452_i.func_78873_a(fx);
    }
    
    public boolean func_70104_M() {
        return this.latched == null;
    }
    
    public boolean func_70067_L() {
        return !this.field_70128_L;
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    protected void func_70088_a() {
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound nbtTags) {
        this.color = EnumColor.values()[nbtTags.func_74762_e("color")];
        if (nbtTags.func_74764_b("latched")) {
            this.latched = Coord4D.read(nbtTags.func_74775_l("latched"));
        }
        if (nbtTags.func_74764_b("idMost")) {
            this.hasCachedEntity = true;
            this.cachedEntityUUID = new UUID(nbtTags.func_74763_f("idMost"), nbtTags.func_74763_f("idLeast"));
        }
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound nbtTags) {
        nbtTags.func_74768_a("color", this.color.ordinal());
        if (this.latched != null) {
            nbtTags.func_74782_a("latched", (NBTBase)this.latched.write(new NBTTagCompound()));
        }
        if (this.latchedEntity != null) {
            nbtTags.func_74772_a("idMost", this.latchedEntity.func_110124_au().getMostSignificantBits());
            nbtTags.func_74772_a("idLeast", this.latchedEntity.func_110124_au().getLeastSignificantBits());
        }
    }
    
    public boolean func_85031_j(final Entity entity) {
        this.pop();
        return true;
    }
    
    public void writeSpawnData(final ByteBuf data) {
        data.writeDouble(this.field_70165_t);
        data.writeDouble(this.field_70163_u);
        data.writeDouble(this.field_70161_v);
        data.writeInt(this.color.ordinal());
        if (this.latched != null) {
            data.writeByte(1);
            this.latched.write(data);
        }
        else if (this.latchedEntity != null) {
            data.writeByte(2);
            data.writeInt(this.latchedEntity.func_145782_y());
        }
        else {
            data.writeByte(0);
        }
    }
    
    public void readSpawnData(final ByteBuf data) {
        this.func_70107_b(data.readDouble(), data.readDouble(), data.readDouble());
        this.color = EnumColor.values()[data.readInt()];
        final byte type = data.readByte();
        if (type == 1) {
            this.latched = Coord4D.read(data);
        }
        else if (type == 2) {
            this.latchedEntity = (EntityLivingBase)this.field_70170_p.func_73045_a(data.readInt());
        }
        else {
            this.latched = null;
        }
    }
    
    public void func_70106_y() {
        super.func_70106_y();
        if (this.latchedEntity != null) {
            this.latchedEntity.field_70160_al = false;
        }
    }
    
    public boolean func_70112_a(final double dist) {
        return dist <= 64.0;
    }
    
    public boolean func_145770_h(final double p_145770_1_, final double p_145770_3_, final double p_145770_5_) {
        return true;
    }
    
    public boolean func_70097_a(@Nonnull final DamageSource dmgSource, final float damage) {
        if (this.func_180431_b(dmgSource)) {
            return false;
        }
        this.func_70018_K();
        if (dmgSource != DamageSource.field_76376_m && dmgSource != DamageSource.field_76369_e && dmgSource != DamageSource.field_76379_h) {
            this.pop();
            return true;
        }
        return false;
    }
    
    public boolean isLatched() {
        if (!this.field_70170_p.field_72995_K) {
            return this.latched != null || this.latchedEntity != null;
        }
        return (byte)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.IS_LATCHED) > 0;
    }
    
    public boolean isLatchedToEntity() {
        return (byte)this.field_70180_af.func_187225_a((DataParameter)EntityBalloon.IS_LATCHED) == 2 && this.latchedEntity != null;
    }
    
    static {
        IS_LATCHED = EntityDataManager.func_187226_a((Class)EntityBalloon.class, DataSerializers.field_187191_a);
        LATCHED_X = EntityDataManager.func_187226_a((Class)EntityBalloon.class, DataSerializers.field_187192_b);
        LATCHED_Y = EntityDataManager.func_187226_a((Class)EntityBalloon.class, DataSerializers.field_187192_b);
        LATCHED_Z = EntityDataManager.func_187226_a((Class)EntityBalloon.class, DataSerializers.field_187192_b);
        LATCHED_ID = EntityDataManager.func_187226_a((Class)EntityBalloon.class, DataSerializers.field_187192_b);
    }
}

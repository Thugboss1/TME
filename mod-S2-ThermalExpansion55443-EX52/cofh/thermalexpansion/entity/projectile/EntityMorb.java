// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.entity.projectile;

import net.minecraft.init.Blocks;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.IEntityLivingData;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import cofh.thermalexpansion.item.ItemMorb;
import net.minecraft.entity.EntityList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityMorb extends EntityThrowable
{
    private static DataParameter<Byte> TYPE;
    private static DataParameter<NBTTagCompound> ENTITY_DATA;
    protected static ItemStack blockCheck;
    protected boolean drop;
    protected byte type;
    protected NBTTagCompound entityData;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("thermalexpansion:morb"), (Class)EntityMorb.class, "morb", id, (Object)ThermalExpansion.instance, 64, 10, true);
    }
    
    public EntityMorb(final World world) {
        super(world);
        this.drop = true;
        this.type = -1;
    }
    
    public EntityMorb(final World world, final EntityLivingBase thrower, final byte type, final NBTTagCompound entityData) {
        super(world, thrower);
        this.drop = true;
        this.type = -1;
        this.type = type;
        this.entityData = entityData;
        if ((thrower instanceof EntityPlayer && ((EntityPlayer)thrower).field_71075_bZ.field_75098_d) || (entityData != null && entityData.func_74767_n("Generic"))) {
            this.drop = false;
        }
        this.setManager();
    }
    
    public EntityMorb(final World world, final double x, final double y, final double z, final byte type, final NBTTagCompound entityData) {
        super(world, x, y, z);
        this.drop = true;
        this.type = -1;
        this.type = type;
        this.entityData = entityData;
        if ((this.field_70192_c instanceof EntityPlayer && ((EntityPlayer)this.field_70192_c).field_71075_bZ.field_75098_d) || (entityData != null && entityData.func_74767_n("Generic"))) {
            this.drop = false;
        }
        this.setManager();
    }
    
    private void setManager() {
        this.field_70180_af.func_187227_b((DataParameter)EntityMorb.TYPE, (Object)this.type);
        this.field_70180_af.func_187227_b((DataParameter)EntityMorb.ENTITY_DATA, (Object)this.entityData);
    }
    
    public int getType() {
        return this.type;
    }
    
    public NBTTagCompound getEntityData() {
        return this.entityData;
    }
    
    public void func_70030_z() {
        if (this.type < 0 && ServerHelper.isClientWorld(this.field_70170_p)) {
            this.type = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityMorb.TYPE);
        }
        if ((this.entityData == null || !this.entityData.func_74764_b("id")) && ServerHelper.isClientWorld(this.field_70170_p)) {
            this.entityData = (NBTTagCompound)this.field_70180_af.func_187225_a((DataParameter)EntityMorb.ENTITY_DATA);
        }
        super.func_70030_z();
    }
    
    protected void func_70184_a(final RayTraceResult traceResult) {
        if (this.entityData == null || !this.entityData.func_74764_b("id")) {
            this.attemptCapture(traceResult);
        }
        else {
            this.attemptRelease(traceResult);
        }
    }
    
    private void attemptCapture(final RayTraceResult traceResult) {
        final BlockPos pos = new BlockPos(traceResult.field_72307_f);
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            final boolean noAccess = traceResult.field_178784_b != null && this.func_85052_h() instanceof EntityPlayer && !((EntityPlayer)this.func_85052_h()).func_175151_a(pos, traceResult.field_178784_b, EntityMorb.blockCheck);
            if (traceResult.field_72308_g == null || EntityList.func_191301_a(traceResult.field_72308_g) == null || !ItemMorb.validMobs.contains(EntityList.func_191301_a(traceResult.field_72308_g).toString()) || noAccess) {
                ItemMorb.dropMorb(this.type, null, this.field_70170_p, pos);
                this.func_70106_y();
                return;
            }
            final NBTTagCompound tag = traceResult.field_72308_g.serializeNBT();
            ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.CLOUD, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.2, pos.func_177952_p() + 0.5, 2, 0.0, 0.0, 0.0, 0.0, new int[] { 0 });
            ItemMorb.dropMorb(this.type, tag, this.field_70170_p, pos);
            traceResult.field_72308_g.func_70106_y();
            this.func_70106_y();
        }
    }
    
    private void attemptRelease(final RayTraceResult traceResult) {
        BlockPos pos = new BlockPos(traceResult.field_72307_f);
        if (traceResult.field_72308_g != null) {
            pos = traceResult.field_72308_g.func_180425_c().func_177982_a(0, 1, 0);
            traceResult.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.func_85052_h()), 0.0f);
        }
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            if (traceResult.field_178784_b != null && this.func_85052_h() instanceof EntityPlayer && !((EntityPlayer)this.func_85052_h()).func_175151_a(pos, traceResult.field_178784_b, EntityMorb.blockCheck)) {
                ItemMorb.dropMorb(this.type, this.entityData, this.field_70170_p, pos);
                this.func_70106_y();
                return;
            }
            double x = traceResult.field_72307_f.field_72450_a;
            final double y = traceResult.field_72307_f.field_72448_b;
            double z = traceResult.field_72307_f.field_72449_c;
            if (traceResult.field_178784_b != null) {
                x += traceResult.field_178784_b.func_82601_c();
                z += traceResult.field_178784_b.func_82599_e();
            }
            spawnCreature(this.field_70170_p, this.entityData, x, y, z);
            if (this.drop && (this.field_70170_p.field_73012_v.nextInt(100) < 25 || this.type > 0)) {
                ItemMorb.dropMorb(this.type, null, this.field_70170_p, pos);
            }
            this.func_70106_y();
        }
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityMorb.TYPE, (Object)this.type);
        this.field_70180_af.func_187214_a((DataParameter)EntityMorb.ENTITY_DATA, (Object)new NBTTagCompound());
    }
    
    public NBTTagCompound getEntity() {
        return this.entityData;
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.drop = nbt.func_74767_n("Drop");
        this.type = nbt.func_74771_c("Type");
        this.entityData = nbt.func_74775_l("EntityData");
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74757_a("Drop", this.drop);
        nbt.func_74774_a("Type", this.type);
        nbt.func_74782_a("EntityData", (NBTBase)this.entityData);
    }
    
    public static Entity spawnCreature(final World world, final NBTTagCompound entityData, final double x, final double y, final double z) {
        if (entityData.func_74767_n("Generic")) {
            spawnGenericCreature(world, new ResourceLocation(entityData.func_74779_i("id")), x, y, z);
        }
        else {
            final Entity entity = EntityList.func_75615_a(entityData, world);
            if (entity == null) {
                return null;
            }
            entity.func_70012_b(x, y, z, MathHelper.func_76142_g(world.field_73012_v.nextFloat() * 360.0f), 0.0f);
            world.func_72838_d(entity);
            if (entity instanceof EntityLiving) {
                ((EntityLiving)entity).func_70642_aH();
            }
        }
        return null;
    }
    
    @Nullable
    public static Entity spawnGenericCreature(final World worldIn, @Nullable final ResourceLocation entityID, final double x, final double y, final double z) {
        Entity entity = null;
        if (entityID != null) {
            entity = EntityList.func_188429_b(entityID, worldIn);
            if (entity instanceof EntityLiving) {
                final EntityLiving entityliving = (EntityLiving)entity;
                entity.func_70012_b(x, y, z, MathHelper.func_76142_g(worldIn.field_73012_v.nextFloat() * 360.0f), 0.0f);
                entityliving.field_70759_as = entityliving.field_70177_z;
                entityliving.field_70761_aq = entityliving.field_70177_z;
                entityliving.func_180482_a(worldIn.func_175649_E(new BlockPos((Entity)entityliving)), (IEntityLivingData)null);
                worldIn.func_72838_d(entity);
                entityliving.func_70642_aH();
            }
        }
        return entity;
    }
    
    static {
        EntityMorb.TYPE = (DataParameter<Byte>)EntityDataManager.func_187226_a((Class)EntityMorb.class, DataSerializers.field_187191_a);
        EntityMorb.ENTITY_DATA = (DataParameter<NBTTagCompound>)EntityDataManager.func_187226_a((Class)EntityMorb.class, DataSerializers.field_192734_n);
        EntityMorb.blockCheck = new ItemStack(Blocks.field_150348_b);
    }
}

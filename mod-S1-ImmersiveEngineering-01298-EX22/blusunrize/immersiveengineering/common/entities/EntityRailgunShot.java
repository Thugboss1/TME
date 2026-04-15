// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.tool.RailgunHandler;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.item.ItemStack;

public class EntityRailgunShot extends EntityIEProjectile
{
    private ItemStack ammo;
    private static final DataParameter<ItemStack> dataMarker_ammo;
    private RailgunHandler.RailgunProjectileProperties ammoProperties;
    
    public EntityRailgunShot(final World world) {
        super(world);
        this.ammo = ItemStack.field_190927_a;
        this.func_70105_a(0.5f, 0.5f);
        this.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
    }
    
    public EntityRailgunShot(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final ItemStack ammo) {
        super(world, x, y, z, ax, ay, az);
        this.ammo = ItemStack.field_190927_a;
        this.func_70105_a(0.5f, 0.5f);
        this.ammo = ammo;
        this.setAmmoSynced();
        this.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
    }
    
    public EntityRailgunShot(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final ItemStack ammo) {
        super(world, living, ax, ay, az);
        this.ammo = ItemStack.field_190927_a;
        this.func_70105_a(0.5f, 0.5f);
        this.ammo = ammo;
        this.setAmmoSynced();
        this.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityRailgunShot.dataMarker_ammo, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    protected ItemStack func_184550_j() {
        return this.ammo;
    }
    
    public void setAmmoSynced() {
        if (!this.getAmmo().func_190926_b()) {
            this.field_70180_af.func_187227_b((DataParameter)EntityRailgunShot.dataMarker_ammo, (Object)this.getAmmo());
        }
    }
    
    public ItemStack getAmmoSynced() {
        return (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntityRailgunShot.dataMarker_ammo);
    }
    
    public ItemStack getAmmo() {
        return this.ammo;
    }
    
    public RailgunHandler.RailgunProjectileProperties getAmmoProperties() {
        if (this.ammoProperties == null && !this.ammo.func_190926_b()) {
            this.ammoProperties = RailgunHandler.getProjectileProperties(this.ammo);
        }
        return this.ammoProperties;
    }
    
    @Override
    public double getGravity() {
        return 0.005 * ((this.getAmmoProperties() != null) ? this.getAmmoProperties().gravity : 1.0);
    }
    
    @Override
    public int getMaxTicksInGround() {
        return 500;
    }
    
    public void func_70030_z() {
        if (this.getAmmo().func_190926_b() && this.field_70170_p.field_72995_K) {
            this.ammo = this.getAmmoSynced();
        }
        super.func_70030_z();
    }
    
    @Override
    public void onImpact(final RayTraceResult mop) {
        if (!this.field_70170_p.field_72995_K && !this.getAmmo().func_190926_b() && mop.field_72308_g != null && this.getAmmoProperties() != null && !this.getAmmoProperties().overrideHitEntity(mop.field_72308_g, this.getShooter())) {
            mop.field_72308_g.func_70097_a(IEDamageSources.causeRailgunDamage(this, this.getShooter()), (float)this.getAmmoProperties().damage * Config.IEConfig.Tools.railgun_damage);
        }
    }
    
    @Override
    protected boolean allowFriendlyFire(final EntityPlayer target) {
        return false;
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        if (!this.ammo.func_190926_b()) {
            nbt.func_74782_a("ammo", (NBTBase)this.ammo.func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.ammo = new ItemStack(nbt.func_74775_l("ammo"));
    }
    
    static {
        dataMarker_ammo = EntityDataManager.func_187226_a((Class)EntityRailgunShot.class, DataSerializers.field_187196_f);
    }
}

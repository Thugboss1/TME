// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.entity.projectile;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import arcaratus.bloodarsenal.util.Vector3;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraftforge.fml.common.registry.IThrowableEntity;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntitySummonedTool extends EntityThrowable implements IThrowableEntity, IEntityAdditionalSpawnData
{
    public EntityPlayer player;
    protected int field_70195_i;
    protected int maxTicksInAir;
    protected int delay;
    private ItemStack stack;
    
    public EntitySummonedTool(final World world) {
        super(world);
        this.field_70195_i = 0;
        this.maxTicksInAir = 16;
        this.delay = 10;
        this.stack = ItemStack.field_190927_a;
        this.func_70105_a(0.6f, 1.0f);
    }
    
    public EntitySummonedTool(final World world, final double x, final double y, final double z) {
        this(world);
        this.func_70107_b(x, y, z);
    }
    
    public EntitySummonedTool(final World world, final EntityPlayer player, final ItemStack stack) {
        super(world, (EntityLivingBase)player);
        this.field_70195_i = 0;
        this.maxTicksInAir = 16;
        this.delay = 10;
        this.stack = ItemStack.field_190927_a;
        this.player = player;
        this.stack = stack;
        this.func_70105_a(0.6f, 1.0f);
    }
    
    protected float func_70185_h() {
        return 0.0f;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.func_130014_f_().field_72995_K && (this.player == null || this.player.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        if (this.field_70173_aa < this.delay) {
            final double field_70159_w = 0.0;
            this.field_70179_y = field_70159_w;
            this.field_70181_x = field_70159_w;
            this.field_70159_w = field_70159_w;
        }
        else {
            final RayTraceResult look = BloodArsenalUtils.rayTrace(this.func_130014_f_(), this.player, true);
            Vector3 playerLook;
            if (look == null) {
                playerLook = new Vector3(this.player.func_70040_Z()).multiply(64.0).add(Vector3.fromEntity((Entity)this.player));
            }
            else {
                playerLook = new Vector3(look.func_178782_a().func_177958_n() + 0.5, look.func_178782_a().func_177956_o() + 0.5, look.func_178782_a().func_177952_p() + 0.5);
            }
            final Vector3 thisVec = Vector3.fromEntityCenter((Entity)this);
            final Vector3 motionVec = playerLook.subtract(thisVec).normalize().multiply(0.5);
            this.field_70159_w = motionVec.x;
            this.field_70181_x = motionVec.y;
            this.field_70179_y = motionVec.z;
        }
        if (!ItemStack.func_185132_d(this.getStack(), this.player.func_184614_ca()) || this.field_70173_aa > this.maxTicksInAir + this.delay) {
            this.func_70106_y();
        }
    }
    
    protected void func_70184_a(final RayTraceResult mop) {
        if (mop.field_72308_g != this.player) {
            if (mop.field_72308_g instanceof EntityLivingBase) {
                ((EntityLivingBase)mop.field_72308_g).func_70604_c((EntityLivingBase)this.player);
                this.player.func_71059_n(mop.field_72308_g);
            }
            else if (mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                final IBlockState block = this.func_130014_f_().func_180495_p(mop.func_178782_a());
                if (BloodArsenalUtils.canItemBreakBlock(this.player, this.getStack(), block) && block.func_185887_b(this.func_130014_f_(), mop.func_178782_a()) != -1.0f) {
                    this.func_130014_f_().func_175655_b(mop.func_178782_a(), true);
                }
            }
            this.func_70106_y();
        }
    }
    
    public void writeSpawnData(final ByteBuf data) {
        data.writeByte(this.field_70195_i);
    }
    
    public void readSpawnData(final ByteBuf data) {
        this.field_70195_i = data.readByte();
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("projectileTicksInAir", this.field_70195_i);
        nbt.func_74768_a("projectileMaxTicksInAir", this.maxTicksInAir);
        nbt.func_74768_a("delay", this.delay);
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.field_70195_i = nbt.func_74762_e("projectileTicksInAir");
        this.maxTicksInAir = nbt.func_74762_e("projectileMaxTicksInAir");
        this.delay = nbt.func_74762_e("delay");
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    public void setThrower(final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            this.player = (EntityPlayer)entity;
        }
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
}

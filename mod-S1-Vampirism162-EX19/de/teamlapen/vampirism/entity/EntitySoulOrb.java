// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.MoverType;
import com.google.common.base.Predicates;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.block.material.Material;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntitySoulOrb extends Entity
{
    public static final DataParameter<String> TYPE_PARAMETER;
    private int delayBeforePickup;
    private EntityPlayer player;
    private int age;
    @Nullable
    private ItemStack soulItemStack;
    
    public EntitySoulOrb(final World worldIn, final double x, final double y, final double z, final TYPE type) {
        super(worldIn);
        this.setType(type);
        this.field_70178_ae = true;
        this.delayBeforePickup = 10;
        this.func_70105_a(0.25f, 0.25f);
        this.func_70107_b(x, y, z);
        this.field_70177_z = (float)(Math.random() * 360.0);
        this.field_70159_w = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 2.0f;
        this.field_70181_x = (float)(Math.random() * 0.2) * 2.0f;
        this.field_70179_y = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 2.0f;
    }
    
    public EntitySoulOrb(final World worldIn) {
        super(worldIn);
        this.func_70105_a(0.25f, 0.25f);
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return false;
    }
    
    public boolean func_70075_an() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        float f = 0.5f;
        f = MathHelper.func_76131_a(f, 0.0f, 1.0f);
        final int i = super.func_70070_b();
        int j = i & 0xFF;
        final int k = i >> 16 & 0xFF;
        j += (int)(f * 15.0f * 16.0f);
        if (j > 240) {
            j = 240;
        }
        return j | k << 16;
    }
    
    @Nonnull
    public ItemStack getSoulItemStack() {
        if (this.soulItemStack == null) {
            this.soulItemStack = this.createSoulItemStack();
        }
        return this.soulItemStack;
    }
    
    public boolean func_70072_I() {
        return this.field_70170_p.func_72918_a(this.func_174813_aQ(), Material.field_151586_h, (Entity)this);
    }
    
    public boolean func_98034_c(@Nonnull final EntityPlayer player) {
        switch (this.getType()) {
            case VAMPIRE: {
                return !Helper.isHunter((Entity)player) || player.func_175149_v();
            }
            default: {
                return true;
            }
        }
    }
    
    public void func_70100_b_(final EntityPlayer entityIn) {
        if (!this.field_70170_p.field_72995_K && this.delayBeforePickup == 0 && Helper.isHunter((Entity)entityIn) && entityIn.field_71071_by.func_70441_a(this.getSoulItemStack())) {
            entityIn.func_71001_a((Entity)this, 1);
            this.func_70106_y();
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.delayBeforePickup > 0) {
            --this.delayBeforePickup;
        }
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (!this.func_189652_ae()) {
            this.field_70181_x -= 0.03;
        }
        if (this.field_70170_p.func_180495_p(new BlockPos((Entity)this)).func_185904_a() == Material.field_151587_i) {
            this.field_70181_x = 0.2;
            this.field_70159_w = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f;
            this.field_70179_y = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f;
        }
        this.func_145771_j(this.field_70165_t, (this.func_174813_aQ().field_72338_b + this.func_174813_aQ().field_72337_e) / 2.0, this.field_70161_v);
        if (this.age % 10 == 5 & (this.player == null || this.player.field_70128_L || this.player.func_70068_e((Entity)this) > 64.0)) {
            this.player = this.field_70170_p.func_190525_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, 8.0, Predicates.and(EntitySelectors.field_180132_d, Helper::isHunter));
        }
        if (this.player != null) {
            final double relDiffX = (this.player.field_70165_t - this.field_70165_t) / 8.0;
            final double relDiffY = (this.player.field_70163_u + this.player.func_70047_e() / 2.0 - this.field_70163_u) / 8.0;
            final double relDiffZ = (this.player.field_70161_v - this.field_70161_v) / 8.0;
            final double relDist = Math.sqrt(relDiffX * relDiffX + relDiffY * relDiffY + relDiffZ * relDiffZ);
            double d5 = 1.0 - relDist;
            if (d5 > 0.0) {
                d5 *= d5;
                this.field_70159_w += relDiffX / relDist * d5 * 0.08;
                this.field_70181_x += relDiffY / relDist * d5 * 0.08;
                this.field_70179_y += relDiffZ / relDist * d5 * 0.08;
            }
        }
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        float f = 0.98f;
        if (this.field_70122_E) {
            final BlockPos underPos = new BlockPos(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.func_174813_aQ().field_72338_b) - 1, MathHelper.func_76128_c(this.field_70161_v));
            final IBlockState underState = this.field_70170_p.func_180495_p(underPos);
            f = underState.func_177230_c().getSlipperiness(underState, (IBlockAccess)this.field_70170_p, underPos, (Entity)this) * 0.98f;
        }
        this.field_70159_w *= f;
        this.field_70181_x *= 0.9800000190734863;
        this.field_70179_y *= f;
        if (this.field_70122_E) {
            this.field_70181_x *= -0.8999999761581421;
        }
        ++this.age;
        if (this.age >= 6000) {
            this.func_70106_y();
        }
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    protected void func_70088_a() {
        this.func_184212_Q().func_187214_a((DataParameter)EntitySoulOrb.TYPE_PARAMETER, (Object)TYPE.NONE.name());
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        this.setType(TYPE.valueOf(compound.func_74779_i("type")));
        this.age = compound.func_74762_e("age");
        this.soulItemStack = null;
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
        compound.func_74778_a("type", this.getType().name());
        compound.func_74768_a("age", this.age);
    }
    
    private ItemStack createSoulItemStack() {
        switch (this.getType()) {
            case VAMPIRE: {
                return new ItemStack((Item)ModItems.soul_orb_vampire);
            }
            default: {
                return new ItemStack((Item)ModItems.soul_orb_vampire);
            }
        }
    }
    
    private TYPE getType() {
        return TYPE.valueOf((String)this.func_184212_Q().func_187225_a((DataParameter)EntitySoulOrb.TYPE_PARAMETER));
    }
    
    private void setType(final TYPE type) {
        this.func_184212_Q().func_187227_b((DataParameter)EntitySoulOrb.TYPE_PARAMETER, (Object)type.name());
    }
    
    static {
        TYPE_PARAMETER = EntityDataManager.func_187226_a((Class)EntitySoulOrb.class, DataSerializers.field_187194_d);
    }
    
    public enum TYPE
    {
        NONE, 
        VAMPIRE;
    }
}

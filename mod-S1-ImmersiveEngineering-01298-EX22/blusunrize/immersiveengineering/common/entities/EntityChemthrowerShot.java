// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.EntityDataManager;
import blusunrize.immersiveengineering.common.util.IEFluid;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import elucent.albedo.lighting.Light;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.Optional;
import elucent.albedo.lighting.ILightProvider;

@Optional.Interface(iface = "elucent.albedo.lighting.ILightProvider", modid = "albedo")
public class EntityChemthrowerShot extends EntityIEProjectile implements ILightProvider
{
    private FluidStack fluid;
    private static final DataParameter<com.google.common.base.Optional<FluidStack>> dataMarker_fluid;
    
    public EntityChemthrowerShot(final World world) {
        super(world);
    }
    
    public EntityChemthrowerShot(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final FluidStack fluid) {
        super(world, x, y, z, ax, ay, az);
        this.fluid = fluid;
        this.setFluidSynced();
    }
    
    public EntityChemthrowerShot(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final FluidStack fluid) {
        super(world, living, ax, ay, az);
        this.fluid = fluid;
        this.setFluidSynced();
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityChemthrowerShot.dataMarker_fluid, (Object)com.google.common.base.Optional.absent());
    }
    
    public void setFluidSynced() {
        if (this.getFluid() != null) {
            this.field_70180_af.func_187227_b((DataParameter)EntityChemthrowerShot.dataMarker_fluid, (Object)com.google.common.base.Optional.of((Object)this.getFluid()));
        }
    }
    
    public FluidStack getFluidSynced() {
        return (FluidStack)((com.google.common.base.Optional)this.field_70180_af.func_187225_a((DataParameter)EntityChemthrowerShot.dataMarker_fluid)).orNull();
    }
    
    public FluidStack getFluid() {
        return this.fluid;
    }
    
    @Override
    public double getGravity() {
        if (this.getFluid() != null) {
            final FluidStack fluidStack = this.getFluid();
            final boolean isGas = fluidStack.getFluid().isGaseous(fluidStack) || ChemthrowerHandler.isGas(fluidStack.getFluid());
            return (isGas ? 0.025f : 0.05f) * ((fluidStack.getFluid().getDensity(fluidStack) < 0) ? -1 : 1);
        }
        return super.getGravity();
    }
    
    @Override
    public boolean canIgnite() {
        return ChemthrowerHandler.isFlammable((this.getFluid() == null) ? null : this.getFluid().getFluid());
    }
    
    public void func_70030_z() {
        if (this.getFluid() == null && this.field_70170_p.field_72995_K) {
            this.fluid = this.getFluidSynced();
        }
        final IBlockState state = this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t, this.field_70163_u, this.field_70161_v));
        final Block b = state.func_177230_c();
        if (b != null && this.canIgnite() && (state.func_185904_a() == Material.field_151581_o || state.func_185904_a() == Material.field_151587_i)) {
            this.func_70015_d(6);
        }
        super.func_70030_z();
    }
    
    public void func_70015_d(final int seconds) {
        if (!this.canIgnite()) {
            return;
        }
        super.func_70015_d(seconds);
    }
    
    @Override
    public void onImpact(final RayTraceResult mop) {
        if (!this.field_70170_p.field_72995_K && this.getFluid() != null) {
            final FluidStack fluidStack = this.getFluid();
            final Fluid fluid = fluidStack.getFluid();
            final ChemthrowerHandler.ChemthrowerEffect effect = ChemthrowerHandler.getEffect(fluid);
            final boolean fire = fluid.getTemperature(fluidStack) > 1000;
            if (effect != null) {
                ItemStack thrower = ItemStack.field_190927_a;
                final EntityPlayer shooter = (EntityPlayer)this.getShooter();
                if (shooter != null) {
                    thrower = shooter.func_184586_b(EnumHand.MAIN_HAND);
                }
                if (mop.field_72313_a == RayTraceResult.Type.ENTITY && mop.field_72308_g instanceof EntityLivingBase) {
                    effect.applyToEntity((EntityLivingBase)mop.field_72308_g, shooter, thrower, fluidStack);
                }
                else if (mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                    effect.applyToBlock(this.field_70170_p, mop, shooter, thrower, fluidStack);
                }
            }
            else if (mop.field_72308_g != null && fluid.getTemperature(fluidStack) > 500) {
                final int tempDiff = fluid.getTemperature(fluidStack) - 300;
                final int damage = Math.abs(tempDiff) / 500;
                if (mop.field_72308_g.func_70097_a(DamageSource.field_76371_c, (float)damage)) {
                    mop.field_72308_g.field_70172_ad *= (int)0.75;
                }
            }
            if (mop.field_72308_g != null) {
                final int f = this.func_70027_ad() ? this.field_190534_ay : (fire ? 3 : 0);
                if (f > 0) {
                    mop.field_72308_g.func_70015_d(f);
                    if (mop.field_72308_g.func_70097_a(DamageSource.field_76372_a, 2.0f)) {
                        mop.field_72308_g.field_70172_ad *= (int)0.75;
                    }
                }
            }
        }
    }
    
    @Override
    protected boolean allowFriendlyFire(final EntityPlayer target) {
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack != null) {
            final ChemthrowerHandler.ChemthrowerEffect effect = ChemthrowerHandler.getEffect(fluidStack.getFluid());
            return effect instanceof ChemthrowerHandler.ChemthrowerEffect_Potion && !((ChemthrowerHandler.ChemthrowerEffect_Potion)effect).getIsNegative();
        }
        return false;
    }
    
    @Nullable
    public Light provideLight() {
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack != null) {
            final int light = this.func_70027_ad() ? 15 : fluidStack.getFluid().getLuminosity(fluidStack);
            if (light > 0) {
                return Light.builder().pos((Entity)this).radius(0.05f * light).color(1.0f, 1.0f, 1.0f).build();
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack != null) {
            int light = this.func_70027_ad() ? 15 : fluidStack.getFluid().getLuminosity(fluidStack);
            final int superBrightness = super.func_70070_b();
            light = ((superBrightness & 0xFF00000) | light << 4);
            if (light > 0) {
                return Math.max(light, superBrightness);
            }
        }
        return super.func_70070_b();
    }
    
    public float func_70013_c() {
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack != null) {
            final int light = this.func_70027_ad() ? 15 : fluidStack.getFluid().getLuminosity(fluidStack);
            if (light > 0) {
                return Math.max((float)light, super.func_70013_c());
            }
        }
        return super.func_70013_c();
    }
    
    static {
        dataMarker_fluid = EntityDataManager.func_187226_a((Class)EntityChemthrowerShot.class, (DataSerializer)IEFluid.OPTIONAL_FLUID_STACK);
    }
}

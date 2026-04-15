// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.entity.projectile;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.item.ItemFlorb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityFlorb extends EntityThrowable
{
    private static DataParameter<String> FLUID;
    protected static ItemStack blockCheck;
    protected float gravity;
    protected Fluid fluid;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("thermalexpansion:florb"), (Class)EntityFlorb.class, "florb", id, (Object)ThermalExpansion.instance, 64, 10, true);
    }
    
    public EntityFlorb(final World world) {
        super(world);
        this.gravity = 0.03f;
    }
    
    public EntityFlorb(final World world, final EntityLivingBase thrower, final Fluid fluid) {
        super(world, thrower);
        this.gravity = 0.03f;
        this.fluid = fluid;
        this.setGravity();
        this.setManager();
    }
    
    public EntityFlorb(final World world, final double x, final double y, final double z, final Fluid fluid) {
        super(world, x, y, z);
        this.gravity = 0.03f;
        this.fluid = fluid;
        this.setGravity();
        this.setManager();
    }
    
    private void setGravity() {
        if (this.fluid.getDensity() < 0) {
            this.gravity = MathHelper.minF(0.01f, 0.03f + 0.03f * this.fluid.getDensity() / 1000.0f);
        }
    }
    
    private void setManager() {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlorb.FLUID, (Object)this.fluid.getName());
    }
    
    public void func_70030_z() {
        if (this.fluid == null && ServerHelper.isClientWorld(this.field_70170_p)) {
            this.fluid = FluidRegistry.getFluid((String)this.field_70180_af.func_187225_a((DataParameter)EntityFlorb.FLUID));
        }
        super.func_70030_z();
    }
    
    protected void func_70184_a(final RayTraceResult traceResult) {
        BlockPos pos = traceResult.func_178782_a();
        if (traceResult.field_72308_g != null) {
            pos = traceResult.field_72308_g.func_180425_c().func_177982_a(0, 1, 0);
            traceResult.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.func_85052_h()), 0.0f);
        }
        if (traceResult.field_178784_b != null && !this.field_70170_p.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)this.field_70170_p, pos)) {
            pos = pos.func_177972_a(traceResult.field_178784_b);
        }
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            if (traceResult.field_178784_b != null && this.func_85052_h() instanceof EntityPlayer && !((EntityPlayer)this.func_85052_h()).func_175151_a(pos, traceResult.field_178784_b, EntityFlorb.blockCheck)) {
                ItemFlorb.dropFlorb(this.getFluid(), this.field_70170_p, pos);
                this.func_70106_y();
                return;
            }
            Block block = this.fluid.getBlock();
            final IBlockState state = this.field_70170_p.func_180495_p(pos);
            if ("water".equals(this.fluid.getName())) {
                block = (Block)Blocks.field_150358_i;
            }
            else if ("lava".equals(this.fluid.getName())) {
                block = (Block)Blocks.field_150356_k;
            }
            else if (block == null) {
                block = (Block)Blocks.field_150358_i;
            }
            if (this.field_70170_p.func_175623_d(pos) || state.func_185904_a() == Material.field_151581_o || state.func_177230_c().func_176200_f((IBlockAccess)this.field_70170_p, pos)) {
                if (!this.fluid.getName().equals("water") || !BiomeDictionary.hasType(this.field_70170_p.func_180494_b(pos), BiomeDictionary.Type.NETHER)) {
                    this.field_70170_p.func_180501_a(pos, block.func_176223_P(), 3);
                    this.field_70170_p.func_184138_a(pos, state, state, 3);
                }
            }
            else {
                ItemFlorb.dropFlorb(this.getFluid(), this.field_70170_p, pos);
            }
            this.func_70106_y();
        }
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityFlorb.FLUID, (Object)"");
    }
    
    protected float func_70185_h() {
        return this.gravity;
    }
    
    public Fluid getFluid() {
        return this.fluid;
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.fluid = FluidRegistry.getFluid(nbt.func_74779_i("Fluid"));
        if (this.fluid == null || this.fluid.getBlock() == null) {
            this.fluid = FluidRegistry.WATER;
        }
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74778_a("Fluid", this.fluid.getName());
    }
    
    static {
        EntityFlorb.FLUID = (DataParameter<String>)EntityDataManager.func_187226_a((Class)EntityFlorb.class, DataSerializers.field_187194_d);
        EntityFlorb.blockCheck = new ItemStack(Blocks.field_150348_b);
    }
}

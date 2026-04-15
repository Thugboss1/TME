// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Random;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidCore;

public class BlockFluidAerotheum extends BlockFluidCore
{
    public static final int LEVELS = 6;
    public static final Material materialFluidAerotheum;
    private static boolean effect;
    private static boolean enableSourceDissipate;
    private static boolean enableSourceFloat;
    private static int maxHeight;
    
    public BlockFluidAerotheum(final Fluid fluid) {
        super(fluid, BlockFluidAerotheum.materialFluidAerotheum, "thermalfoundation", "aerotheum");
        this.setQuantaPerBlock(6);
        this.setTickRate(8);
        this.func_149711_c(1.0f);
        this.func_149713_g(0);
        this.setParticleColor(0.65f, 0.65f, 0.48f);
    }
    
    public static void config() {
        final String category = "Fluid.Aerotheum";
        String comment = "If TRUE, Fluid Aerotheum will slow and redirect entities on contact.";
        BlockFluidAerotheum.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, BlockFluidAerotheum.effect, comment);
        comment = "If TRUE, Fluid Aerotheum Source blocks will dissipate back into air above a given y-value.";
        BlockFluidAerotheum.enableSourceDissipate = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Dissipate", category, BlockFluidAerotheum.enableSourceDissipate, comment);
        comment = "If TRUE, Fluid Aerotheum Source blocks will gradually float upwards.";
        BlockFluidAerotheum.enableSourceFloat = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Float", category, BlockFluidAerotheum.enableSourceFloat, comment);
        comment = "This adjusts the y-value where Fluid Aerotheum will *always* dissipate, if that is enabled.";
        BlockFluidAerotheum.maxHeight = ThermalFoundation.CONFIG.getConfiguration().getInt("MaxHeight", category, BlockFluidAerotheum.maxHeight, BlockFluidAerotheum.maxHeight / 2, BlockFluidAerotheum.maxHeight * 2, comment);
    }
    
    private boolean shouldSourceBlockDissipate(final World world, final BlockPos pos) {
        final int y = pos.func_177956_o();
        return BlockFluidAerotheum.enableSourceDissipate && (y + this.densityDir > BlockFluidAerotheum.maxHeight || y + this.densityDir > world.func_72800_K() || (y + this.densityDir > BlockFluidAerotheum.maxHeight * 0.8f && !this.canDisplace((IBlockAccess)world, pos.func_177982_a(0, this.densityDir, 0))));
    }
    
    private boolean shouldSourceBlockFloat(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos.func_177982_a(0, this.densityDir, 0));
        return BlockFluidAerotheum.enableSourceFloat && state.func_177230_c() == this && this.func_176201_c(state) != 0;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (!BlockFluidAerotheum.effect) {
            return;
        }
        if (entity instanceof EntityLivingBase) {
            if (entity.field_70159_w > 0.1) {
                entity.field_70159_w = 0.1;
            }
            if (entity.field_70179_y > 0.1) {
                entity.field_70179_y = 0.1;
            }
            if (entity.field_70181_x < -0.2) {
                entity.field_70181_x *= 0.5;
                if (entity.field_70143_R > 20.0f) {
                    entity.field_70143_R = 20.0f;
                }
                else {
                    entity.field_70143_R *= 0.5;
                }
            }
        }
        else if (entity instanceof IProjectile) {
            entity.field_70159_w *= world.field_73012_v.nextGaussian() * 1.5;
            entity.field_70179_y *= world.field_73012_v.nextGaussian() * 1.5;
        }
        if (ServerHelper.isClientWorld(world)) {
            return;
        }
        if (world.func_82737_E() % 8L == 0L && entity instanceof EntityLivingBase && !((EntityLivingBase)entity).func_70662_br()) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_188424_y, 120, 0));
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return TFFluids.fluidAerotheum.getLuminosity();
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (this.func_176201_c(state) == 0) {
            if (this.shouldSourceBlockDissipate(world, pos)) {
                world.func_175698_g(pos);
                return;
            }
            if (rand.nextInt(3) == 0 && this.shouldSourceBlockFloat(world, pos)) {
                world.func_180501_a(pos.func_177982_a(0, this.densityDir, 0), this.func_176223_P(), 3);
                world.func_175698_g(pos);
                return;
            }
        }
        else if (pos.func_177956_o() > BlockFluidAerotheum.maxHeight) {
            world.func_175698_g(pos);
            return;
        }
        super.func_180650_b(world, pos, state, rand);
    }
    
    protected void flowIntoBlock(final World world, final BlockPos pos, final int meta) {
        if (pos.func_177956_o() > BlockFluidAerotheum.maxHeight) {
            return;
        }
        super.flowIntoBlock(world, pos, meta);
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_aerotheum");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        return true;
    }
    
    static {
        materialFluidAerotheum = (Material)new MaterialLiquid(MapColor.field_151660_b);
        BlockFluidAerotheum.effect = true;
        BlockFluidAerotheum.enableSourceDissipate = true;
        BlockFluidAerotheum.enableSourceFloat = true;
        BlockFluidAerotheum.maxHeight = 120;
    }
}

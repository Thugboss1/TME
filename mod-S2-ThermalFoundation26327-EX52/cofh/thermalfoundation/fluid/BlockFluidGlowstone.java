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
import net.minecraft.init.Blocks;
import java.util.Random;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import cofh.core.util.helpers.ServerHelper;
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

public class BlockFluidGlowstone extends BlockFluidCore
{
    public static final int LEVELS = 2;
    public static final Material materialFluidGlowstone;
    private static boolean effect;
    private static boolean enableSourceCondense;
    private static boolean enableSourceFloat;
    private static int maxHeight;
    
    public BlockFluidGlowstone(final Fluid fluid) {
        super(fluid, BlockFluidGlowstone.materialFluidGlowstone, "thermalfoundation", "glowstone");
        this.setQuantaPerBlock(2);
        this.setTickRate(10);
        this.func_149711_c(1.0f);
        this.func_149713_g(0);
        this.setParticleColor(1.0f, 0.9f, 0.05f);
    }
    
    public static void config() {
        final String category = "Fluid.Glowstone";
        String comment = "If TRUE, Fluid Glowstone will provide buffs to entities on contact.";
        BlockFluidGlowstone.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, BlockFluidGlowstone.effect, comment);
        comment = "If TRUE, Fluid Glowstone Source blocks will condense back into solid Glowstone above a given y-value.";
        BlockFluidGlowstone.enableSourceCondense = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Condense", category, BlockFluidGlowstone.enableSourceCondense, comment);
        comment = "If TRUE, Fluid Glowstone Source blocks will gradually float upwards.";
        BlockFluidGlowstone.enableSourceFloat = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Float", category, BlockFluidGlowstone.enableSourceFloat, comment);
        comment = "This adjusts the y-value where Fluid Glowstone will *always* condense, if that is enabled. It will also condense above 80% of this value, if it cannot flow.";
        BlockFluidGlowstone.maxHeight = ThermalFoundation.CONFIG.getConfiguration().getInt("MaxHeight", category, BlockFluidGlowstone.maxHeight, BlockFluidGlowstone.maxHeight / 2, BlockFluidGlowstone.maxHeight * 2, comment);
    }
    
    private boolean shouldSourceBlockCondense(final World world, final BlockPos pos) {
        final int y = pos.func_177956_o();
        return BlockFluidGlowstone.enableSourceCondense && (y + this.densityDir > BlockFluidGlowstone.maxHeight || y + this.densityDir > world.func_72800_K() || (y + this.densityDir > BlockFluidGlowstone.maxHeight * 0.8f && !this.canDisplace((IBlockAccess)world, pos.func_177982_a(0, this.densityDir, 0))));
    }
    
    private boolean shouldSourceBlockFloat(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos.func_177982_a(0, this.densityDir, 0));
        return BlockFluidGlowstone.enableSourceFloat && state.func_177230_c() == this && state.func_177230_c().func_176201_c(state) != 0;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (!BlockFluidGlowstone.effect) {
            return;
        }
        if (entity instanceof EntityLivingBase && entity.field_70181_x < -0.2) {
            entity.field_70181_x *= 0.5;
            if (entity.field_70143_R > 20.0f) {
                entity.field_70143_R = 20.0f;
            }
            else {
                entity.field_70143_R *= (float)0.95;
            }
        }
        if (ServerHelper.isClientWorld(world)) {
            return;
        }
        if (world.func_82737_E() % 8L == 0L && entity instanceof EntityLivingBase && !((EntityLivingBase)entity).func_70662_br()) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76424_c, 120));
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76430_j, 120));
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_188423_x, 600));
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return TFFluids.fluidGlowstone.getLuminosity();
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (this.func_176201_c(state) == 0) {
            if (this.shouldSourceBlockCondense(world, pos)) {
                world.func_175656_a(pos, Blocks.field_150426_aN.func_176223_P());
                return;
            }
            if (rand.nextInt(3) == 0 && this.shouldSourceBlockFloat(world, pos)) {
                world.func_180501_a(pos.func_177982_a(0, this.densityDir, 0), this.func_176223_P(), 3);
                world.func_175698_g(pos);
                return;
            }
        }
        else if (pos.func_177956_o() > BlockFluidGlowstone.maxHeight) {
            world.func_175698_g(pos);
            return;
        }
        super.func_180650_b(world, pos, state, rand);
    }
    
    protected void flowIntoBlock(final World world, final BlockPos pos, final int meta) {
        if (pos.func_177956_o() > BlockFluidGlowstone.maxHeight) {
            return;
        }
        super.flowIntoBlock(world, pos, meta);
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_glowstone");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        return true;
    }
    
    static {
        materialFluidGlowstone = (Material)new MaterialLiquid(MapColor.field_151673_t);
        BlockFluidGlowstone.effect = true;
        BlockFluidGlowstone.enableSourceCondense = true;
        BlockFluidGlowstone.enableSourceFloat = true;
        BlockFluidGlowstone.maxHeight = 120;
    }
}

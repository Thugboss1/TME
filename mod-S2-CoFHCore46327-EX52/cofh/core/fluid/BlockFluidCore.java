// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.fluid;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import cofh.core.util.StateMapper;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraftforge.fml.client.FMLClientHandler;
import cofh.core.render.particle.EntityDropParticleFX;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import net.minecraftforge.fluids.BlockFluidClassic;

public abstract class BlockFluidCore extends BlockFluidClassic implements IInitializer, IModelRegister
{
    protected String modName;
    protected String name;
    protected float particleRed;
    protected float particleGreen;
    protected float particleBlue;
    protected boolean shouldDisplaceFluids;
    
    public BlockFluidCore(final Fluid fluid, final Material material, final String modName, final String name) {
        super(fluid, material);
        this.particleRed = 1.0f;
        this.particleGreen = 1.0f;
        this.particleBlue = 1.0f;
        this.shouldDisplaceFluids = false;
        this.name = name;
        this.modName = modName;
        this.func_149663_c(modName + ".fluid." + name);
        this.displacements.put(this, false);
    }
    
    public BlockFluidCore(final Fluid fluid, final Material material, final String name) {
        this(fluid, material, "cofh", name);
    }
    
    public BlockFluidCore setParticleColor(final int c) {
        return this.setParticleColor((c >> 16 & 0xFF) / 255.0f, (c >> 8 & 0xFF) / 255.0f, (c & 0xFF) / 255.0f);
    }
    
    public BlockFluidCore setParticleColor(final float particleRed, final float particleGreen, final float particleBlue) {
        this.particleRed = particleRed;
        this.particleGreen = particleGreen;
        this.particleBlue = particleBlue;
        return this;
    }
    
    public BlockFluidCore setDisplaceFluids(final boolean a) {
        this.shouldDisplaceFluids = a;
        return this;
    }
    
    public Boolean isEntityInsideMaterial(final IBlockAccess world, final BlockPos blockpos, final IBlockState iblockstate, final Entity entity, final double yToTest, final Material materialIn, final boolean testingHead) {
        if (this.density < 0) {
            return false;
        }
        if (testingHead) {
            return true;
        }
        return super.isEntityInsideMaterial(world, blockpos, iblockstate, entity, yToTest, materialIn, testingHead);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final double px = pos.func_177958_n() + rand.nextFloat();
        double py = pos.func_177956_o() - 1.05;
        final double pz = pos.func_177952_p() + rand.nextFloat();
        if (this.density < 0) {
            py = pos.func_177956_o() + 2.1;
        }
        if (rand.nextInt(20) == 0 && world.isSideSolid(pos.func_177982_a(0, this.densityDir, 0), (this.densityDir == -1) ? EnumFacing.UP : EnumFacing.DOWN) && !world.func_180495_p(pos.func_177982_a(0, 2 * this.densityDir, 0)).func_185904_a().func_76230_c()) {
            final Particle fx = new EntityDropParticleFX(world, px, py, pz, this.particleRed, this.particleGreen, this.particleBlue, this.densityDir);
            FMLClientHandler.instance().getClient().field_71452_i.func_78873_a(fx);
        }
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean canDisplace(final IBlockAccess world, final BlockPos pos) {
        return (this.shouldDisplaceFluids || !world.func_180495_p(pos).func_185904_a().func_76224_d()) && super.canDisplace(world, pos);
    }
    
    public boolean displaceIfPossible(final World world, final BlockPos pos) {
        return (this.shouldDisplaceFluids || !world.func_180495_p(pos).func_185904_a().func_76224_d()) && super.displaceIfPossible(world, pos);
    }
    
    public int getDensitySafe() {
        return this.density;
    }
    
    public int getDensityDirSafe() {
        return this.densityDir;
    }
    
    public float getParticleRed() {
        return this.particleRed;
    }
    
    public float getParticleGreen() {
        return this.particleGreen;
    }
    
    public float getParticleBlue() {
        return this.particleBlue;
    }
    
    @SideOnly(Side.CLIENT)
    public Vec3d getFogColor(final World world, final BlockPos pos, final IBlockState state, final Entity entity, final Vec3d originalColor, final float partialTicks) {
        return new Vec3d((double)this.getParticleRed(), (double)this.getParticleGreen(), (double)this.getParticleBlue());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final Item item = Item.func_150898_a((Block)this);
        final StateMapper mapper = new StateMapper(this.modName, "fluid", this.name);
        ModelBakery.registerItemVariants(item, new ResourceLocation[0]);
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)mapper);
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)mapper);
    }
    
    public boolean preInit() {
        return false;
    }
    
    public boolean initialize() {
        return false;
    }
}

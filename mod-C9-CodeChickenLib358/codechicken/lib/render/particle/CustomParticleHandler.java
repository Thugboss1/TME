// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.particle;

import net.minecraft.client.resources.IResourceManager;
import codechicken.lib.util.ResourceUtils;
import java.util.HashSet;
import com.google.common.collect.Lists;
import java.util.Random;
import codechicken.lib.vec.Vector3;
import codechicken.lib.raytracer.CuboidRayTraceResult;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.particle.Particle;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import codechicken.lib.internal.network.PacketDispatcher;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Set;

public class CustomParticleHandler
{
    @SideOnly(Side.CLIENT)
    private static Set<TextureAtlasSprite> ignoredParticleSprites;
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public static void addHitEffects(final IBlockState state, final World world, final RayTraceResult trace, final ParticleManager particleManager, final IWorldBlockTextureProvider provider) {
        final TextureAtlasSprite sprite = provider.getTexture(trace.field_178784_b, state, BlockRenderLayer.SOLID, (IBlockAccess)world, trace.func_178782_a());
        final Cuboid6 cuboid = new Cuboid6(state.func_185900_c((IBlockAccess)world, trace.func_178782_a())).add(trace.func_178782_a());
        addBlockHitEffects(world, cuboid, trace.field_178784_b, sprite, particleManager);
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public static void addDestroyEffects(final World world, final BlockPos pos, final ParticleManager particleManager, final IWorldBlockTextureProvider provider) {
        final TextureAtlasSprite[] sprites = new TextureAtlasSprite[6];
        final IBlockState state = world.func_180495_p(pos);
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            sprites[face.ordinal()] = provider.getTexture(face, state, BlockRenderLayer.SOLID, (IBlockAccess)world, pos);
        }
        final Cuboid6 cuboid = new Cuboid6(state.func_185900_c((IBlockAccess)world, pos)).add(pos);
        addBlockDestroyEffects(world, cuboid, sprites, particleManager);
    }
    
    public static boolean handleLandingEffects(final WorldServer world, final BlockPos pos, final EntityLivingBase entity, final int numParticles) {
        PacketDispatcher.dispatchLandingEffects((World)world, pos, entity, numParticles);
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean handleRunningEffects(final World world, final BlockPos pos, IBlockState state, final Entity entity) {
        final RayTraceResult traceResult = new RayTraceResult(new Vec3d(entity.field_70165_t, (double)(pos.func_177956_o() + 1), entity.field_70161_v), EnumFacing.UP, pos);
        final BlockModelShapes modelProvider = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
        try {
            state = state.func_185899_b((IBlockAccess)world, pos);
        }
        catch (final Throwable t) {}
        final IBakedModel model = modelProvider.func_178125_b(state);
        state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
        if (model instanceof IModelParticleProvider) {
            final ParticleManager particleManager = Minecraft.func_71410_x().field_71452_i;
            final Set<TextureAtlasSprite> hitSprites = ((IModelParticleProvider)model).getHitEffects(traceResult, state, (IBlockAccess)world, pos);
            final List<TextureAtlasSprite> sprites = hitSprites.stream().filter(sprite -> !CustomParticleHandler.ignoredParticleSprites.contains(sprite)).collect((Collector<? super Object, ?, List<TextureAtlasSprite>>)Collectors.toList());
            final TextureAtlasSprite rolledSprite = sprites.get(world.field_73012_v.nextInt(sprites.size()));
            final double x = entity.field_70165_t + (world.field_73012_v.nextFloat() - 0.5) * entity.field_70130_N;
            final double y = entity.func_174813_aQ().field_72338_b + 0.1;
            final double z = entity.field_70161_v + (world.field_73012_v.nextFloat() - 0.5) * entity.field_70130_N;
            particleManager.func_78873_a((Particle)new DigIconParticle(world, x, y, z, -entity.field_70159_w * 4.0, 1.5, -entity.field_70179_y * 4.0, rolledSprite));
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean handleHitEffects(IBlockState state, final World world, final RayTraceResult traceResult, final ParticleManager manager) {
        if (traceResult != null && traceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = traceResult.func_178782_a();
            final BlockModelShapes modelProvider = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
            try {
                state = state.func_185899_b((IBlockAccess)world, pos);
            }
            catch (final Throwable t) {}
            final IBakedModel model = modelProvider.func_178125_b(state);
            state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
            if (model instanceof IModelParticleProvider) {
                Cuboid6 bounds;
                if (traceResult instanceof CuboidRayTraceResult) {
                    bounds = ((CuboidRayTraceResult)traceResult).cuboid6;
                }
                else {
                    bounds = new Cuboid6(state.func_185900_c((IBlockAccess)world, pos));
                }
                bounds = bounds.copy().add(pos);
                final Set<TextureAtlasSprite> hitSprites = ((IModelParticleProvider)model).getHitEffects(traceResult, state, (IBlockAccess)world, pos);
                final List<TextureAtlasSprite> sprites = hitSprites.stream().filter(sprite -> !CustomParticleHandler.ignoredParticleSprites.contains(sprite)).collect((Collector<? super Object, ?, List<TextureAtlasSprite>>)Collectors.toList());
                addBlockHitEffects(world, bounds, traceResult.field_178784_b, sprites.get(world.field_73012_v.nextInt(sprites.size())), manager);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean handleDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        IBlockState state = world.func_180495_p(pos);
        final BlockModelShapes modelProvider = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
        try {
            state = state.func_185899_b((IBlockAccess)world, pos);
        }
        catch (final Throwable t) {}
        final IBakedModel model = modelProvider.func_178125_b(state);
        state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
        if (model instanceof IModelParticleProvider) {
            final Cuboid6 bounds = new Cuboid6(state.func_185900_c((IBlockAccess)world, pos));
            final Set<TextureAtlasSprite> destroySprites = ((IModelParticleProvider)model).getDestroyEffects(state, (IBlockAccess)world, pos);
            final List<TextureAtlasSprite> sprites = destroySprites.stream().filter(sprite -> !CustomParticleHandler.ignoredParticleSprites.contains(sprite)).collect((Collector<? super Object, ?, List<TextureAtlasSprite>>)Collectors.toList());
            addBlockDestroyEffects(world, bounds.add(pos), sprites, manager);
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static void addLandingEffects(final World world, final BlockPos pos, IBlockState state, final Vector3 entityPos, final int numParticles) {
        final RayTraceResult traceResult = new RayTraceResult(new Vec3d(entityPos.x, (double)(pos.func_177956_o() + 1), entityPos.z), EnumFacing.UP, pos);
        final ParticleManager manager = Minecraft.func_71410_x().field_71452_i;
        final Random randy = new Random();
        final BlockModelShapes modelProvider = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
        try {
            state = state.func_185899_b((IBlockAccess)world, pos);
        }
        catch (final Throwable t) {}
        final IBakedModel model = modelProvider.func_178125_b(state);
        state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
        if (model instanceof IModelParticleProvider) {
            final Set<TextureAtlasSprite> hitSprites = ((IModelParticleProvider)model).getHitEffects(traceResult, state, (IBlockAccess)world, pos);
            final List<TextureAtlasSprite> sprites = hitSprites.stream().filter(sprite -> !CustomParticleHandler.ignoredParticleSprites.contains(sprite)).collect((Collector<? super Object, ?, List<TextureAtlasSprite>>)Collectors.toList());
            final double speed = 0.15000000596046448;
            if (numParticles != 0) {
                for (int i = 0; i < numParticles; ++i) {
                    final double mX = randy.nextGaussian() * speed;
                    final double mY = randy.nextGaussian() * speed;
                    final double mZ = randy.nextGaussian() * speed;
                    manager.func_78873_a((Particle)DigIconParticle.newLandingParticle(world, entityPos.x, entityPos.y, entityPos.z, mX, mY, mZ, sprites.get(randy.nextInt(sprites.size()))));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void addBlockHitEffects(final World world, final Cuboid6 bounds, final EnumFacing side, final TextureAtlasSprite icon, final ParticleManager particleManager) {
        final float border = 0.1f;
        final Vector3 add;
        final Vector3 diff = add = bounds.max.copy().subtract(bounds.min).add(-2.0f * border);
        add.x *= world.field_73012_v.nextDouble();
        final Vector3 vector3 = diff;
        vector3.y *= world.field_73012_v.nextDouble();
        final Vector3 vector4 = diff;
        vector4.z *= world.field_73012_v.nextDouble();
        final Vector3 pos = diff.add(bounds.min).add(border);
        if (side == EnumFacing.DOWN) {
            diff.y = bounds.min.y - border;
        }
        if (side == EnumFacing.UP) {
            diff.y = bounds.max.y + border;
        }
        if (side == EnumFacing.NORTH) {
            diff.z = bounds.min.z - border;
        }
        if (side == EnumFacing.SOUTH) {
            diff.z = bounds.max.z + border;
        }
        if (side == EnumFacing.WEST) {
            diff.x = bounds.min.x - border;
        }
        if (side == EnumFacing.EAST) {
            diff.x = bounds.max.x + border;
        }
        particleManager.func_78873_a(new DigIconParticle(world, pos.x, pos.y, pos.z, 0.0, 0.0, 0.0, icon).func_70543_e(0.2f).func_70541_f(0.6f));
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static void addBlockDestroyEffects(final World world, final Cuboid6 bounds, final TextureAtlasSprite[] icons, final ParticleManager particleManager) {
        addBlockDestroyEffects(world, bounds, Lists.newArrayList((Object[])icons), particleManager);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addBlockDestroyEffects(final World world, final Cuboid6 bounds, final List<TextureAtlasSprite> icons, final ParticleManager particleManager) {
        final Vector3 diff = bounds.max.copy().subtract(bounds.min);
        final Vector3 center = bounds.min.copy().add(bounds.max).multiply(0.5);
        final Vector3 density = diff.copy().multiply(4.0).ceil();
        for (int i = 0; i < density.x; ++i) {
            for (int j = 0; j < density.y; ++j) {
                for (int k = 0; k < density.z; ++k) {
                    final double x = bounds.min.x + (i + 0.5) * diff.x / density.x;
                    final double y = bounds.min.y + (j + 0.5) * diff.y / density.y;
                    final double z = bounds.min.z + (k + 0.5) * diff.z / density.z;
                    particleManager.func_78873_a((Particle)new DigIconParticle(world, x, y, z, x - center.x, y - center.y, z - center.z, icons.get(world.field_73012_v.nextInt(icons.size()))));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void addIgnoredSprite(final TextureAtlasSprite sprite) {
        CustomParticleHandler.ignoredParticleSprites.add(sprite);
    }
    
    @SideOnly(Side.CLIENT)
    public static void init() {
        CustomParticleHandler.ignoredParticleSprites = new HashSet<TextureAtlasSprite>();
        ResourceUtils.registerReloadListener(resourceManager -> CustomParticleHandler.ignoredParticleSprites.clear());
    }
}

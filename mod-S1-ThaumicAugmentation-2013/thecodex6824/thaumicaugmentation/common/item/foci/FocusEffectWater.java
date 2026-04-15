// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import thecodex6824.thaumicaugmentation.common.integration.IntegrationBotania;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import thaumcraft.common.tiles.TileThaumcraft;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.BlockFarmland;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.SoundCategory;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thaumcraft.common.lib.network.fx.PacketFXFocusPartImpact;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import javax.annotation.Nullable;
import thaumcraft.api.casters.Trajectory;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.NodeSetting;
import thaumcraft.api.aspects.Aspect;
import java.util.function.Consumer;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Predicate;
import thaumcraft.api.casters.FocusEffect;

public class FocusEffectWater extends FocusEffect
{
    private static final Predicate<TileEntity> IS_APOTHECARY;
    private static final Consumer<TileEntity> FILL_APOTHECARY;
    
    private static void invoke(final Consumer<TileEntity> c, final TileEntity t) {
        c.accept(t);
    }
    
    private static boolean invokePredicate(final Predicate<TileEntity> c, final TileEntity t) {
        return c.test(t);
    }
    
    public Aspect getAspect() {
        return Aspect.WATER;
    }
    
    public String getKey() {
        return "focus.thaumicaugmentation.water";
    }
    
    public NodeSetting[] createSettings() {
        return new NodeSetting[] { new NodeSetting("power", "focus.common.power", (NodeSetting.INodeSettingType)new NodeSetting.NodeSettingIntRange(0, 5)) };
    }
    
    public int getComplexity() {
        return 3 + this.getSettingValue("power") * 2;
    }
    
    public float getDamageForDisplay(final float finalPower) {
        return (this.getSettingValue("power") + 1) * finalPower;
    }
    
    public String getResearch() {
        return "FOCUS_WATER";
    }
    
    public boolean execute(final RayTraceResult result, @Nullable final Trajectory trajectory, final float power, final int something) {
        final World world = this.getPackage().world;
        final Vec3d hit = result.field_72307_f;
        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketFXFocusPartImpact(hit.field_72450_a, hit.field_72448_b, hit.field_72449_c, new String[] { this.getKey() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), hit.field_72450_a, hit.field_72448_b, hit.field_72449_c, 64.0));
        double rangeMod = 1.0;
        BlockPos.MutableBlockPos pos = null;
        Entity exclude = null;
        if (result.field_72313_a == RayTraceResult.Type.ENTITY && result.field_72308_g != null) {
            rangeMod = 0.5;
            exclude = result.field_72308_g;
            pos = new BlockPos.MutableBlockPos(result.field_72308_g.func_180425_c());
            if ((result.field_72308_g instanceof EntityCreature || result.field_72308_g instanceof EntityWaterMob || result.field_72308_g instanceof EntityPlayer) && ((EntityLivingBase)result.field_72308_g).func_70648_aU()) {
                final EntityLivingBase base = (EntityLivingBase)result.field_72308_g;
                base.func_70050_g(Math.max(base.func_70086_ai(), 300));
            }
            else {
                float damageMultiplier = world.field_73011_w.func_177500_n() ? 0.75f : 1.0f;
                if (result.field_72308_g instanceof EntityBlaze || result.field_72308_g instanceof EntityMagmaCube) {
                    damageMultiplier = 2.0f;
                }
                else if (result.field_72308_g instanceof EntitySlime || result.field_72308_g instanceof EntityWitch) {
                    damageMultiplier = 1.5f;
                }
                if (result.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)((result.field_72308_g != null) ? result.field_72308_g : this.getPackage().getCaster()), (Entity)this.getPackage().getCaster()), this.getDamageForDisplay(power) * damageMultiplier)) {
                    if (result.field_72308_g instanceof EntityWolf) {
                        ((EntityWolf)result.field_72308_g).field_70925_g = true;
                    }
                    if (damageMultiplier > 1.0f) {
                        world.func_184133_a((EntityPlayer)null, (BlockPos)pos, SoundEvents.field_187541_bC, result.field_72308_g.func_184176_by(), Math.min(damageMultiplier - 1.0f, 1.0f), 1.0f);
                        final Vec3d eyes = result.field_72308_g.func_174824_e(1.0f);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SMOKE_LARGE, new double[] { eyes.field_72450_a, eyes.field_72448_b, eyes.field_72449_c }), result.field_72308_g);
                    }
                }
                if (result.field_72308_g.func_70027_ad()) {
                    result.field_72308_g.func_70066_B();
                    world.func_184133_a((EntityPlayer)null, (BlockPos)pos, TASounds.FOCUS_WATER_IMPACT, result.field_72308_g.func_184176_by(), 0.25f, 1.0f);
                }
            }
        }
        else if (result.field_72313_a == RayTraceResult.Type.BLOCK) {
            pos = new BlockPos.MutableBlockPos(result.func_178782_a().func_177972_a(result.field_178784_b));
        }
        if (pos != null) {
            int maxDist = (int)((this.getSettingValue("power") + 1) * rangeMod);
            if (world.field_73011_w.func_177500_n()) {
                maxDist = MathHelper.func_76123_f(maxDist / 2.0f);
            }
            if (maxDist > 0) {
                final BlockPos start = pos.func_185334_h();
                final List<Entity> entities = world.func_175674_a(exclude, new AxisAlignedBB((double)(start.func_177958_n() - maxDist / 2), (double)(start.func_177956_o() - maxDist / 2), (double)(start.func_177952_p() - maxDist / 2), start.func_177958_n() + Math.ceil(maxDist / 2.0), start.func_177956_o() + Math.ceil(maxDist / 2.0), start.func_177952_p() + Math.ceil(maxDist / 2.0)), entity -> entity != null && (entity.func_70027_ad() || entity instanceof EntityWolf));
                final ArrayList<Vec3d> splashPositions = new ArrayList<Vec3d>();
                for (final Entity e : entities) {
                    if (e.func_174818_b(start) <= maxDist * maxDist) {
                        e.func_70066_B();
                        world.func_184133_a((EntityPlayer)null, (BlockPos)pos, TASounds.FOCUS_WATER_IMPACT, e.func_184176_by(), 0.25f, 1.0f);
                        splashPositions.add(e.func_174791_d());
                        if (!(e instanceof EntityWolf)) {
                            continue;
                        }
                        ((EntityWolf)e).field_70925_g = true;
                    }
                }
                for (int x = -maxDist; x < maxDist + 1; ++x) {
                    for (int z = -maxDist; z < maxDist + 1; ++z) {
                        pos.func_181079_c(x + start.func_177958_n(), 0, z + start.func_177952_p());
                        for (int y = -maxDist; y < maxDist + 1; ++y) {
                            pos.func_185336_p(y + start.func_177956_o());
                            if (x * x + y * y + z * z <= maxDist * maxDist) {
                                final IBlockState state = world.func_180495_p((BlockPos)pos);
                                if (state.func_185904_a() == Material.field_151581_o) {
                                    world.func_175698_g((BlockPos)pos);
                                    world.func_184133_a((EntityPlayer)null, (BlockPos)pos, TASounds.FOCUS_WATER_IMPACT, SoundCategory.BLOCKS, 0.25f, 1.0f);
                                    splashPositions.add(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5));
                                }
                                else if (!world.field_73011_w.func_177500_n()) {
                                    if (state.func_185904_a() == Material.field_151587_i && state.func_177227_a().contains(BlockLiquid.field_176367_b) && x == 0 && y == 0 && z == 0) {
                                        if ((int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) {
                                            world.func_175656_a((BlockPos)pos, Blocks.field_150343_Z.func_176223_P());
                                        }
                                        else {
                                            world.func_175656_a((BlockPos)pos, Blocks.field_150347_e.func_176223_P());
                                        }
                                        world.func_184133_a((EntityPlayer)null, (BlockPos)pos, TASounds.FOCUS_WATER_IMPACT, SoundCategory.BLOCKS, 0.25f, 1.0f);
                                        splashPositions.add(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5));
                                    }
                                    else if (state.func_177227_a().contains(BlockFarmland.field_176531_a)) {
                                        world.func_175656_a((BlockPos)pos, state.func_177226_a((IProperty)BlockFarmland.field_176531_a, (Comparable)7));
                                        world.func_184133_a((EntityPlayer)null, (BlockPos)pos, TASounds.FOCUS_WATER_IMPACT, SoundCategory.BLOCKS, 0.25f, 1.0f);
                                        splashPositions.add(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5));
                                    }
                                    else if (state.func_177227_a().contains(BlockCauldron.field_176591_a)) {
                                        world.func_175656_a((BlockPos)pos, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Math.min((int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) + 1, 3)));
                                        world.func_184133_a((EntityPlayer)null, (BlockPos)pos, SoundEvents.field_191241_J, SoundCategory.BLOCKS, 0.25f, 1.0f);
                                        splashPositions.add(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5));
                                    }
                                    else {
                                        final TileEntity tile = world.func_175625_s((BlockPos)pos);
                                        if (tile != null) {
                                            if (IntegrationHandler.isIntegrationPresent("botania") && FocusEffectWater.IS_APOTHECARY.test(tile)) {
                                                FocusEffectWater.FILL_APOTHECARY.accept(tile);
                                            }
                                            else {
                                                final IFluidHandler fluid = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                                                if (fluid != null) {
                                                    fluid.fill(new FluidStack(FluidRegistry.WATER, 334), true);
                                                    if (tile instanceof TileThaumcraft) {
                                                        tile.func_70296_d();
                                                        ((TileThaumcraft)tile).syncTile(false);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                List<Vec3d> list = splashPositions;
                if (list.size() * 3 > PacketParticleEffect.maxPacketData) {
                    list = list.subList(0, PacketParticleEffect.maxPacketData / 3);
                }
                final double[] coords = new double[list.size() * 3];
                for (int i = 0; i < list.size(); ++i) {
                    final Vec3d vec = list.get(i);
                    coords[i * 3] = vec.field_72450_a;
                    coords[i * 3 + 1] = vec.field_72448_b;
                    coords[i * 3 + 2] = vec.field_72449_c;
                }
                TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPLASH_BATCH, coords), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)start.func_177958_n(), (double)start.func_177956_o(), (double)start.func_177952_p(), 64.0));
            }
            return true;
        }
        return false;
    }
    
    public void onCast(final Entity caster) {
        caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_187547_bF, SoundCategory.PLAYERS, 0.2f, 1.2f);
        caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_187542_ac, SoundCategory.PLAYERS, 0.2f, 1.2f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderParticleFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        final FXGeneric bubble = new FXGeneric(world, posX, posY, posZ, velX, velY, velZ);
        bubble.func_187114_a(25 + world.field_73012_v.nextInt(30));
        bubble.setScale(new float[] { world.field_73012_v.nextFloat() * 0.3f + 0.3f });
        bubble.setAlphaF(new float[] { 1.0f, 0.0f });
        bubble.setParticle(64);
        bubble.setGravity(-0.001f);
        final int color = this.getAspect().getColor();
        bubble.func_70538_b((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f);
        bubble.setRotationSpeed(world.field_73012_v.nextFloat(), 0.0f);
        bubble.setFinalFrames(new int[] { 65, 66, 66 });
        ParticleEngine.addEffect(world, (Particle)bubble);
    }
    
    static {
        IS_APOTHECARY = (tile -> invokePredicate(t -> ((IntegrationBotania)IntegrationHandler.getIntegration("botania")).isPetalApothecary(t), tile));
        FILL_APOTHECARY = (tile -> invoke(t -> ((IntegrationBotania)IntegrationHandler.getIntegration("botania")).fillPetalApothecary(t), tile));
    }
}

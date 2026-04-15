// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.UUID;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.api.ward.entity.CapabilityWardOwnerProvider;
import thecodex6824.thaumicaugmentation.api.ward.entity.IWardOwnerProvider;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.util.ITickable;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import javax.annotation.Nullable;
import thaumcraft.api.casters.Trajectory;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.casters.FocusEffect;

public class FocusEffectWard extends FocusEffect
{
    public Aspect getAspect() {
        return Aspect.PROTECT;
    }
    
    public int getComplexity() {
        return 23;
    }
    
    public String getKey() {
        return "focus.thaumicaugmentation.ward";
    }
    
    public String getResearch() {
        return "FOCUS_WARD";
    }
    
    public boolean execute(final RayTraceResult result, @Nullable final Trajectory trajectory, final float finalPower, final int whatever) {
        if (!TAConfig.disableWardFocus.getValue()) {
            final World world = this.getPackage().getCaster().func_130014_f_();
            if (!world.field_72995_K && result.field_72313_a == RayTraceResult.Type.BLOCK && this.getPackage().getCaster() instanceof EntityPlayer && world.func_175660_a((EntityPlayer)this.getPackage().getCaster(), result.func_178782_a()) && !world.func_175623_d(result.func_178782_a())) {
                final BlockPos pos = result.func_178782_a();
                final IBlockState state = world.func_180495_p(pos);
                if (state.func_177230_c() instanceof IUnwardableBlock && ((IUnwardableBlock)state.func_177230_c()).shouldBeUnwardable(world, pos, state, (Entity)this.getPackage().getCaster())) {
                    return false;
                }
                final Chunk chunk = this.getPackage().getCaster().func_130014_f_().func_175726_f(pos);
                if (TAConfig.tileWardMode.getValue() != TAConfig.TileWardMode.ALL) {
                    final TileEntity tile = chunk.func_177424_a(pos, Chunk.EnumCreateEntityType.CHECK);
                    if (TAConfig.tileWardMode.getValue() == TAConfig.TileWardMode.NOTICK && tile instanceof ITickable) {
                        return false;
                    }
                    if (TAConfig.tileWardMode.getValue() == TAConfig.TileWardMode.NONE && tile != null) {
                        return false;
                    }
                }
                final IWardStorage wardStorage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                if (wardStorage instanceof IWardStorageServer) {
                    final IWardStorageServer storage = (IWardStorageServer)wardStorage;
                    UUID owner = this.getPackage().getCasterUUID();
                    final IWardOwnerProvider provider = (IWardOwnerProvider)this.getPackage().getCaster().getCapability((Capability)CapabilityWardOwnerProvider.WARD_OWNER, (EnumFacing)null);
                    if (provider != null) {
                        final UUID maybe = provider.getWardOwnerUUID();
                        if (maybe != null) {
                            owner = maybe;
                        }
                    }
                    if (!storage.hasWard(pos)) {
                        storage.setWard(pos, owner, world);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.POOF, new double[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), Aspect.PROTECT.getColor(), result.field_178784_b.func_176745_a() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 64.0));
                    }
                    else if (storage.getWard(pos).equals(owner)) {
                        storage.clearWard(pos, world);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.POOF, new double[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), Aspect.PROTECT.getColor(), result.field_178784_b.func_176745_a() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 64.0));
                    }
                }
            }
        }
        return false;
    }
    
    public void onCast(final Entity caster) {
        caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_190021_aL, SoundCategory.PLAYERS, 0.2f, 1.2f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderParticleFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        final FXGeneric fb = new FXGeneric(world, posX, posY, posZ, velX, velY, velZ);
        fb.func_187114_a(40 + world.field_73012_v.nextInt(40));
        fb.setParticles(16, 1, 1);
        fb.setSlowDown(0.5);
        fb.setAlphaF(new float[] { 1.0f, 0.0f });
        fb.setScale(new float[] { (float)(0.699999988079071 + world.field_73012_v.nextGaussian() * 0.30000001192092896) });
        final int color = this.getAspect().getColor();
        fb.func_70538_b((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f);
        fb.setRotationSpeed(world.field_73012_v.nextFloat(), 0.0f);
        ParticleEngine.addEffectWithDelay(world, (Particle)fb, 0);
    }
}

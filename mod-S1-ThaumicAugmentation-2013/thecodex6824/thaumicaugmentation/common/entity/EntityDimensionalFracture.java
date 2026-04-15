// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.MoverType;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.EntityAreaEffectCloud;
import thaumcraft.common.entities.projectile.EntityFocusCloud;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.api.entity.PortalStateManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.common.util.ITeleporter;
import thecodex6824.thaumicaugmentation.common.world.DimensionalFractureTeleporter;
import thecodex6824.thaumicaugmentation.common.world.feature.FractureUtils;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.entity.CapabilityPortalState;
import thecodex6824.thaumicaugmentation.api.entity.IPortalState;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import thecodex6824.thaumicaugmentation.api.entity.IPortalEntity;
import thecodex6824.thaumicaugmentation.api.entity.IDimensionalFracture;
import net.minecraft.entity.Entity;

public class EntityDimensionalFracture extends Entity implements IDimensionalFracture, IPortalEntity
{
    protected static final int OPEN_TIME = 360;
    protected static final String NULL_BIOME = "thaumicaugmentation:null";
    protected static final DataParameter<Boolean> OPEN;
    protected static final DataParameter<Optional<UUID>> TIME_OPENED;
    protected static final DataParameter<String> LINKED_BIOME;
    protected int linkedDim;
    protected BlockPos linkedTo;
    protected boolean linkLocated;
    protected boolean linkInvalid;
    protected Biome linkedBiome;
    
    public EntityDimensionalFracture(final World world) {
        super(world);
        this.func_70105_a(1.0f, 3.0f);
    }
    
    protected void verifyChunk(final World worldToVerify, final BlockPos pos) {
        final IChunkProvider provider = worldToVerify.func_72863_F();
        if (provider.func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) == null) {
            worldToVerify.func_175726_f(pos.func_177982_a(16, 0, 0));
            worldToVerify.func_175726_f(pos.func_177982_a(0, 0, 16));
            worldToVerify.func_175726_f(pos.func_177982_a(16, 0, 16));
            worldToVerify.func_175726_f(pos);
        }
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    protected void onCollide(Entity entity) {
        if (!this.field_70170_p.field_72995_K && entity.field_71088_bW == 0 && !entity.func_184218_aH() && !entity.func_184207_aI() && entity.func_184222_aU()) {
            final IPortalState state = (IPortalState)entity.getCapability((Capability)CapabilityPortalState.PORTAL_STATE, (EnumFacing)null);
            if ((state == null || !state.isInPortal()) && this.isOpen()) {
                if (this.linkInvalid && !TAConfig.fracturesAlwaysTeleport.getValue()) {
                    if (this.field_70170_p.func_82737_E() % 20L == 0L && entity instanceof EntityPlayer) {
                        ((EntityPlayer)entity).func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.no_fracture_target", new Object[0]), true);
                    }
                }
                else if (this.linkedTo != null) {
                    World targetWorld = null;
                    try {
                        targetWorld = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(this.linkedDim);
                    }
                    catch (final IllegalArgumentException ex) {}
                    if (!this.linkLocated || targetWorld == null) {
                        if (targetWorld != null) {
                            final BlockPos toComplete = this.linkedTo;
                            this.verifyChunk(targetWorld, toComplete);
                            for (int y = targetWorld.func_72940_L() - 1; y >= 0; --y) {
                                final BlockPos check = toComplete.func_177982_a(0, y, 0);
                                for (final EntityDimensionalFracture fracture : targetWorld.func_72872_a((Class)EntityDimensionalFracture.class, new AxisAlignedBB(check))) {
                                    final BlockPos yAdjusted = new BlockPos(fracture.getLinkedPosition().func_177958_n(), this.func_180425_c().func_177956_o(), fracture.getLinkedPosition().func_177952_p());
                                    if (this.func_174813_aQ().func_72326_a(new AxisAlignedBB(yAdjusted))) {
                                        fracture.open(true);
                                        this.linkedTo = check.func_177979_c(2);
                                        this.linkLocated = true;
                                        break;
                                    }
                                }
                                if (this.linkLocated) {
                                    break;
                                }
                            }
                        }
                        if (!this.linkLocated || targetWorld == null) {
                            ThaumicAugmentation.getLogger().warn("A fracture is invalid, due to the destination lacking a fracture. This is probably a result of adding/removing dimensions. Recalculating fracture...");
                            ThaumicAugmentation.getLogger().debug("Dest dim: " + ((targetWorld != null) ? Integer.valueOf(targetWorld.field_73011_w.getDimension()) : "null"));
                            ThaumicAugmentation.getLogger().debug("Dest pos (not including y): " + this.linkedTo);
                            ThaumicAugmentation.getLogger().debug("Src pos: " + this.func_180425_c());
                            FractureUtils.redoFractureLinkage(this);
                            try {
                                targetWorld = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(this.linkedDim);
                            }
                            catch (final IllegalArgumentException ex2) {}
                            if (targetWorld == null) {
                                ThaumicAugmentation.getLogger().warn("Fracture relink failed. The requested dimension (" + this.linkedDim + ") was not able to be used.");
                                this.linkInvalid = true;
                                return;
                            }
                            final BlockPos toComplete = this.linkedTo;
                            this.verifyChunk(targetWorld, toComplete);
                            for (int y = targetWorld.func_72940_L() - 1; y >= 0; --y) {
                                final BlockPos check = toComplete.func_177982_a(0, y, 0);
                                for (final EntityDimensionalFracture fracture : targetWorld.func_72872_a((Class)EntityDimensionalFracture.class, new AxisAlignedBB(check))) {
                                    final BlockPos yAdjusted = new BlockPos(fracture.getLinkedPosition().func_177958_n(), this.func_180425_c().func_177956_o(), fracture.getLinkedPosition().func_177952_p());
                                    if (this.func_174813_aQ().func_72326_a(new AxisAlignedBB(yAdjusted))) {
                                        fracture.open(true);
                                        this.linkedTo = check.func_177979_c(2);
                                        this.linkLocated = true;
                                        break;
                                    }
                                }
                                if (this.linkLocated) {
                                    break;
                                }
                            }
                            if (!this.linkLocated) {
                                ThaumicAugmentation.getLogger().warn("Fracture relink failed. This is probably due the fracture in the void pointing to a new dimension.");
                                this.linkInvalid = true;
                                return;
                            }
                        }
                    }
                    if (!targetWorld.func_175723_af().func_177746_a(this.linkedTo)) {
                        if (this.field_70170_p.func_82737_E() % 20L == 0L && entity instanceof EntityPlayer) {
                            ((EntityPlayer)entity).func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.no_fracture_target", new Object[0]), true);
                        }
                    }
                    else {
                        this.verifyChunk(targetWorld, this.linkedTo);
                        if (!TAConfig.fracturesAlwaysTeleport.getValue() && targetWorld.func_72872_a((Class)EntityDimensionalFracture.class, new AxisAlignedBB(this.linkedTo)).isEmpty()) {
                            ThaumicAugmentation.getLogger().warn("A fracture is invalid, due to the destination lacking a fracture. This fracture has passed verification before, suggesting that either the destination fracture was removed or new linkable dimensions were introduced to the world.");
                            ThaumicAugmentation.getLogger().debug("Dest dim: " + targetWorld.field_73011_w.getDimension());
                            ThaumicAugmentation.getLogger().debug("Dest pos (not including y): " + this.linkedTo);
                            ThaumicAugmentation.getLogger().debug("Src pos: " + this.func_180425_c());
                            this.linkInvalid = true;
                        }
                        else {
                            if (targetWorld.field_73011_w.getDimension() != entity.field_71093_bK) {
                                entity = entity.changeDimension(targetWorld.field_73011_w.getDimension(), (ITeleporter)new DimensionalFractureTeleporter(this.linkedTo));
                            }
                            else if (entity instanceof EntityPlayerMP) {
                                ((EntityPlayerMP)entity).field_71135_a.func_147364_a((double)this.linkedTo.func_177958_n(), (double)this.linkedTo.func_177956_o(), (double)this.linkedTo.func_177952_p(), entity.field_70177_z, entity.field_70125_A);
                            }
                            else {
                                entity.func_70012_b((double)this.linkedTo.func_177958_n(), (double)this.linkedTo.func_177956_o(), (double)this.linkedTo.func_177952_p(), entity.field_70177_z, entity.field_70125_A);
                            }
                            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
                            targetWorld.func_184133_a((EntityPlayer)null, this.linkedTo, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
                            if (entity != null) {
                                entity.field_71088_bW = entity.func_82147_ab();
                                PortalStateManager.markEntityInPortal(entity);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && (boolean)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.OPEN) && this.field_70170_p.func_82737_E() % 20L == 0L && this.field_70170_p.func_82736_K().func_82766_b("doMobSpawning") && this.field_70170_p.field_73012_v.nextInt(2000) < this.field_70170_p.func_175659_aa().func_151525_a() && (this.field_70170_p.func_175677_d(this.func_180425_c().func_177977_b(), false) || this.field_70170_p.func_175677_d(this.func_180425_c().func_177979_c(2), false))) {
            final EntityTAEldritchGuardian guardian = new EntityTAEldritchGuardian(this.field_70170_p);
            guardian.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)this.field_70170_p.field_73012_v.nextInt(360), 0.0f);
            guardian.func_110149_m(guardian.func_110139_bj() + (float)guardian.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b() / 2.0f);
            guardian.field_71088_bW = guardian.func_82147_ab();
            final IPortalState state = (IPortalState)guardian.getCapability((Capability)CapabilityPortalState.PORTAL_STATE, (EnumFacing)null);
            if (state != null) {
                state.setInPortal(true);
            }
            guardian.func_180482_a(this.field_70170_p.func_175649_E(guardian.func_180425_c()), null);
            this.field_70170_p.func_72838_d((Entity)guardian);
        }
        if (!this.field_70170_p.field_72995_K) {
            final RayTraceResult blockCheck = this.field_70170_p.func_72933_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v), new Vec3d(this.field_70165_t, this.field_70163_u + 2.0, this.field_70161_v));
            if (blockCheck != null && blockCheck.func_178782_a() != null && !this.field_70170_p.func_175623_d(blockCheck.func_178782_a())) {
                final IBlockState state2 = this.field_70170_p.func_180495_p(blockCheck.func_178782_a());
                if (state2.func_185887_b(this.field_70170_p, blockCheck.func_178782_a()) >= 0.0f && state2.func_177230_c().func_176209_a(state2, false)) {
                    this.field_70170_p.func_175655_b(blockCheck.func_178782_a(), false);
                }
            }
            for (final Entity entity : this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ())) {
                if (!entity.field_70128_L && !(entity instanceof EntityFocusCloud) && !(entity instanceof EntityAreaEffectCloud)) {
                    this.onCollide(entity);
                }
            }
            if (!this.field_70128_L && this.field_70173_aa % 300 == 0) {
                this.func_184185_a(SoundsTC.evilportal, 0.1f + this.field_70146_Z.nextFloat() / 5.0f, 0.75f + this.field_70146_Z.nextFloat() / 2.0f);
            }
            if (this.isOpening()) {
                for (int i = 0; i < 16; ++i) {
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SMOKE_SPIRAL, new double[] { this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70130_N / 2.0f, this.field_70146_Z.nextInt(360), this.field_70163_u - 1.0, 2236207.0 }), new NetworkRegistry.TargetPoint(this.field_70170_p.field_73011_w.getDimension(), this.field_70165_t, this.field_70163_u, this.field_70161_v, 64.0));
                }
                if (this.field_70173_aa % 5 == 0) {
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.CURLY_WISP, new double[] { this.field_70165_t + this.field_70146_Z.nextGaussian() / 4.0, this.field_70163_u + this.field_70146_Z.nextGaussian() / 2.0 + 1.0, this.field_70161_v + this.field_70146_Z.nextGaussian() / 4.0 }), new NetworkRegistry.TargetPoint(this.field_70170_p.field_73011_w.getDimension(), this.field_70165_t, this.field_70163_u, this.field_70161_v, 64.0));
                }
            }
        }
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityDimensionalFracture.OPEN, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityDimensionalFracture.TIME_OPENED, (Object)Optional.of((Object)new UUID(0L, Long.MAX_VALUE)));
        this.field_70180_af.func_187214_a((DataParameter)EntityDimensionalFracture.LINKED_BIOME, (Object)"thaumicaugmentation:null");
    }
    
    public void setLinkedPosition(final BlockPos pos) {
        this.linkedTo = pos;
    }
    
    public BlockPos getLinkedPosition() {
        return this.linkedTo;
    }
    
    public void setLinkedDimension(final int dim) {
        this.linkedDim = dim;
    }
    
    public int getLinkedDimension() {
        return this.linkedDim;
    }
    
    public void setLinkLocated() {
        this.setLinkLocated(true);
    }
    
    public void setLinkLocated(final boolean located) {
        this.linkLocated = located;
    }
    
    public boolean wasLinkLocated() {
        return this.linkLocated;
    }
    
    public void setLinkInvalid() {
        this.setLinkInvalid(true);
    }
    
    public void setLinkInvalid(final boolean invalid) {
        this.linkInvalid = invalid;
    }
    
    public boolean isLinkInvalid() {
        return this.linkInvalid;
    }
    
    public void open() {
        this.open(false);
    }
    
    public void open(final boolean skipTransition) {
        this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.OPEN, (Object)true);
        this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.TIME_OPENED, (Object)Optional.of((Object)new UUID(0L, this.field_70170_p.func_82737_E() - (skipTransition ? 360 : 0))));
    }
    
    public int getOpeningDuration() {
        return 360;
    }
    
    public void close() {
        this.func_184212_Q().func_187227_b((DataParameter)EntityDimensionalFracture.OPEN, (Object)false);
    }
    
    public boolean isOpening() {
        return (boolean)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.OPEN) && this.field_70170_p.func_82737_E() < ((UUID)((Optional)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.TIME_OPENED)).get()).getLeastSignificantBits() + 360L;
    }
    
    public boolean isOpen() {
        return (boolean)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.OPEN) && this.field_70170_p.func_82737_E() >= ((UUID)((Optional)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.TIME_OPENED)).get()).getLeastSignificantBits() + 360L;
    }
    
    public long getTimeOpened() {
        return ((UUID)((Optional)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.TIME_OPENED)).get()).getLeastSignificantBits();
    }
    
    @Nullable
    public Biome getDestinationBiome() {
        if (this.linkedBiome == null && this.field_70170_p.field_72995_K) {
            this.linkedBiome = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation((String)this.field_70180_af.func_187225_a((DataParameter)EntityDimensionalFracture.LINKED_BIOME)));
        }
        return this.linkedBiome;
    }
    
    public void setDestinationBiome(@Nullable final Biome biome) {
        this.linkedBiome = biome;
        this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.LINKED_BIOME, (Object)((this.linkedBiome != null) ? this.linkedBiome.getRegistryName().toString() : "thaumicaugmentation:null"));
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        if (compound.func_150297_b("linkedPos", 11)) {
            this.linkedDim = compound.func_74762_e("linkedDim");
            final int[] pos = compound.func_74759_k("linkedPos");
            this.linkedTo = new BlockPos(pos[0], pos[1], pos[2]);
            this.linkLocated = compound.func_74767_n("linkLocated");
            this.linkInvalid = compound.func_74767_n("linkInvalid");
            this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.OPEN, (Object)compound.func_74767_n("open"));
            this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.TIME_OPENED, (Object)Optional.of((Object)new UUID(0L, compound.func_74763_f("timeOpened"))));
            String biome = compound.func_74779_i("linkedBiome");
            biome = (biome.isEmpty() ? "thaumicaugmentation:null" : biome);
            if (!biome.equals("thaumicaugmentation:null")) {
                this.linkedBiome = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(biome));
            }
            this.field_70180_af.func_187227_b((DataParameter)EntityDimensionalFracture.LINKED_BIOME, (Object)biome);
        }
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
        if (this.linkedTo != null) {
            compound.func_74768_a("linkedDim", this.linkedDim);
            compound.func_74783_a("linkedPos", new int[] { this.linkedTo.func_177958_n(), this.linkedTo.func_177956_o(), this.linkedTo.func_177952_p() });
            compound.func_74757_a("linkLocated", this.linkLocated);
            compound.func_74757_a("linkInvalid", this.linkInvalid);
            compound.func_74757_a("open", (boolean)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.OPEN));
            compound.func_74772_a("timeOpened", ((UUID)((Optional)this.func_184212_Q().func_187225_a((DataParameter)EntityDimensionalFracture.TIME_OPENED)).get()).getLeastSignificantBits());
            compound.func_74778_a("linkedBiome", (this.linkedBiome != null) ? this.linkedBiome.getRegistryName().toString() : "thaumicaugmentation:null");
        }
    }
    
    public boolean func_189652_ae() {
        return true;
    }
    
    public boolean func_70027_ad() {
        return false;
    }
    
    public boolean func_90999_ad() {
        return false;
    }
    
    public void func_70015_d(final int seconds) {
    }
    
    public void func_70091_d(final MoverType type, final double x, final double y, final double z) {
    }
    
    static {
        OPEN = EntityDataManager.func_187226_a((Class)EntityDimensionalFracture.class, DataSerializers.field_187198_h);
        TIME_OPENED = EntityDataManager.func_187226_a((Class)EntityDimensionalFracture.class, DataSerializers.field_187203_m);
        LINKED_BIOME = EntityDataManager.func_187226_a((Class)EntityDimensionalFracture.class, DataSerializers.field_187194_d);
    }
}

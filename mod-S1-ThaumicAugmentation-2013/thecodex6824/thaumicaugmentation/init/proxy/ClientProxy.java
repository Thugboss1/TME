// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init.proxy;

import thecodex6824.thaumicaugmentation.api.graph.INode;
import java.lang.reflect.Field;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraft.item.ItemArmor;
import net.minecraftforge.registries.IRegistryDelegate;
import java.util.Map;
import net.minecraft.client.renderer.color.BlockColors;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.ItemColors;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.api.augment.builder.IElytraHarnessAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemKey;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.item.IDyeableItem;
import thaumcraft.common.items.casters.ItemFocus;
import thaumcraft.api.casters.ICaster;
import net.minecraft.client.renderer.color.IItemColor;
import thecodex6824.thaumicaugmentation.client.shader.TAShaders;
import thecodex6824.thaumicaugmentation.client.shader.TAShaderManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderFluxRiftOptimized;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import thecodex6824.thaumicaugmentation.client.renderer.layer.RenderLayerHarness;
import net.minecraft.client.renderer.entity.RenderPlayer;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderRiftBarrier;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftBarrier;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderEldritchLock;
import thecodex6824.thaumicaugmentation.common.tile.TileEldritchLock;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderAltar;
import thecodex6824.thaumicaugmentation.common.tile.TileAltar;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderObeliskVisual;
import thecodex6824.thaumicaugmentation.common.tile.TileObeliskVisual;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderObelisk;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderStarfieldGlass;
import thecodex6824.thaumicaugmentation.common.tile.TileStarfieldGlass;
import thecodex6824.thaumicaugmentation.common.tile.TileStabilityFieldGenerator;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderRiftMonitor;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMonitor;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderImpetusGate;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusGate;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderImpetusMirror;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMirror;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderVoidRechargePedestal;
import thecodex6824.thaumicaugmentation.common.tile.TileVoidRechargePedestal;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderRiftMoverOutput;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMoverOutput;
import thecodex6824.thaumicaugmentation.client.renderer.tile.RenderRiftJar;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMatrix;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusDiffuser;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusDrainer;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import thecodex6824.thaumicaugmentation.client.renderer.tile.ListeningAnimatedTESR;
import thecodex6824.thaumicaugmentation.common.tile.TileVisRegenerator;
import thecodex6824.thaumicaugmentation.client.sound.ClientSoundHandler;
import thecodex6824.thaumicaugmentation.client.model.MorphicArmorExclusions;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.client.model.DirectionalRetexturingModel;
import thecodex6824.thaumicaugmentation.client.model.BuiltInRendererModel;
import thecodex6824.thaumicaugmentation.client.model.MorphicToolModel;
import thecodex6824.thaumicaugmentation.client.model.CustomCasterAugmentModel;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterEffectProvider;
import net.minecraftforge.client.model.ICustomModelLoader;
import thecodex6824.thaumicaugmentation.client.model.ProviderModel;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterStrengthProvider;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thecodex6824.thaumicaugmentation.client.model.TAModelLoader;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderTAGolemOrb;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAGolemOrb;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderTAEldritchGolem;
import thaumcraft.client.renderers.models.entity.ModelEldritchGolem;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGolem;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderPrimalWisp;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchWarden;
import thaumcraft.client.renderers.models.entity.ModelEldritchGuardian;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderTAEldritchGuardian;
import thecodex6824.thaumicaugmentation.client.model.ModelEldritchGuardianFixed;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGuardian;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterEldritch;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderAutocaster;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocaster;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderFocusShield;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import thecodex6824.thaumicaugmentation.client.renderer.entity.RenderDimensionalFracture;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import net.minecraft.init.Biomes;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.EnumHand;
import thecodex6824.thaumicaugmentation.client.fx.FXGenericP2ECustomSpeed;
import net.minecraft.inventory.EntityEquipmentSlot;
import thecodex6824.thaumicaugmentation.client.event.ClientEventHandler;
import thecodex6824.thaumicaugmentation.client.event.ClientLivingEquipmentChangeEvent;
import thecodex6824.thaumicaugmentation.client.fx.FXImpulseBeam;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeUtil;
import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftJar;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import thecodex6824.thaumicaugmentation.client.event.RenderEventHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import thecodex6824.thaumicaugmentation.common.item.ItemFractureLocator;
import thecodex6824.thaumicaugmentation.api.ward.storage.ClientWardStorageValue;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageClient;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import java.util.Iterator;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.augment.AugmentAPI;
import thecodex6824.thaumicaugmentation.api.config.TAConfigManager;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.util.EnumParticleTypes;
import thaumcraft.common.lib.events.EssentiaHandler;
import net.minecraft.client.particle.Particle;
import thecodex6824.thaumicaugmentation.client.fx.FXBlockWardFixed;
import net.minecraft.world.IBlockAccess;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraftforge.fml.client.FMLClientHandler;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.client.sound.SoundHandleSpecialSound;
import net.minecraft.client.audio.ISound;
import thecodex6824.thaumicaugmentation.client.sound.MovingSoundRecord;
import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;
import net.minecraft.util.math.Vec3d;
import java.util.function.Function;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import thaumcraft.common.golems.client.gui.SealBaseGUI;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.client.gui.GUIAutocaster;
import thecodex6824.thaumicaugmentation.common.container.ContainerAutocaster;
import thecodex6824.thaumicaugmentation.client.gui.GUIArcaneTerraformer;
import thecodex6824.thaumicaugmentation.common.container.ContainerArcaneTerraformer;
import thecodex6824.thaumicaugmentation.client.gui.GUIWardedChest;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import thecodex6824.thaumicaugmentation.api.client.ImpetusRenderingManager;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.ward.storage.WardStorageServer;
import thecodex6824.thaumicaugmentation.api.ward.storage.WardStorageClient;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.client.renderer.TARenderHelperClient;
import thecodex6824.thaumicaugmentation.common.util.ITARenderHelper;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.network.PacketTerraformerWork;
import thecodex6824.thaumicaugmentation.common.network.PacketRecoil;
import thecodex6824.thaumicaugmentation.common.network.PacketBoostState;
import thecodex6824.thaumicaugmentation.common.network.PacketFlightState;
import thecodex6824.thaumicaugmentation.common.network.PacketFollowingOrb;
import thecodex6824.thaumicaugmentation.common.network.PacketWispZap;
import thecodex6824.thaumicaugmentation.common.network.PacketBaubleChange;
import thecodex6824.thaumicaugmentation.common.network.PacketLivingEquipmentChange;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseRailgunProjectile;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseBurst;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseBeam;
import thaumcraft.common.lib.network.fx.PacketFXShield;
import thecodex6824.thaumicaugmentation.common.network.PacketBiomeUpdate;
import thecodex6824.thaumicaugmentation.common.network.PacketRiftJarInstability;
import thecodex6824.thaumicaugmentation.common.network.PacketImpetusTransaction;
import thecodex6824.thaumicaugmentation.common.network.PacketImpetusNodeUpdate;
import thecodex6824.thaumicaugmentation.common.network.PacketFullImpetusNodeSync;
import thecodex6824.thaumicaugmentation.common.network.PacketEntityCast;
import thecodex6824.thaumicaugmentation.common.network.PacketFractureLocatorUpdate;
import thecodex6824.thaumicaugmentation.common.network.PacketWardUpdate;
import thecodex6824.thaumicaugmentation.common.network.PacketFullWardSync;
import thecodex6824.thaumicaugmentation.common.network.PacketAugmentableItemSync;
import thecodex6824.thaumicaugmentation.common.network.PacketConfigSync;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.function.BiConsumer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.util.HashMap;
import net.minecraft.client.settings.KeyBinding;

public class ClientProxy extends ServerProxy
{
    private KeyBinding elytraBoost;
    private HashMap<Class<? extends IMessage>, BiConsumer<IMessage, MessageContext>> handlers;
    
    public ClientProxy() {
        (this.handlers = new HashMap<Class<? extends IMessage>, BiConsumer<IMessage, MessageContext>>()).put((Class<? extends IMessage>)PacketParticleEffect.class, (message, ctx) -> this.handleParticlePacket((PacketParticleEffect)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketConfigSync.class, (message, ctx) -> this.handleConfigSyncPacket((PacketConfigSync)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketAugmentableItemSync.class, (message, ctx) -> this.handleAugmentableItemSyncPacket((PacketAugmentableItemSync)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFullWardSync.class, (message, ctx) -> this.handleFullWardSyncPacket((PacketFullWardSync)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketWardUpdate.class, (message, ctx) -> this.handleWardUpdatePacket((PacketWardUpdate)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFractureLocatorUpdate.class, (message, ctx) -> this.handleFractureLocatorUpdatePacket((PacketFractureLocatorUpdate)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketEntityCast.class, (message, ctx) -> this.handleEntityCastPacket((PacketEntityCast)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFullImpetusNodeSync.class, (message, ctx) -> this.handleFullImpetusNodeSyncPacket((PacketFullImpetusNodeSync)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketImpetusNodeUpdate.class, (message, ctx) -> this.handleImpetusNodeUpdatePacket((PacketImpetusNodeUpdate)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketImpetusTransaction.class, (message, ctx) -> this.handleImpetusTransationPacket((PacketImpetusTransaction)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketRiftJarInstability.class, (message, ctx) -> this.handleRiftJarInstabilityPacket((PacketRiftJarInstability)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketBiomeUpdate.class, (message, ctx) -> this.handleBiomeUpdatePacket((PacketBiomeUpdate)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFXShield.class, (message, ctx) -> this.handleFXShieldPacket((PacketFXShield)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketImpulseBeam.class, (message, ctx) -> this.handleImpulseBeamPacket((PacketImpulseBeam)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketImpulseBurst.class, (message, ctx) -> this.handleImpulseBurstPacket((PacketImpulseBurst)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketImpulseRailgunProjectile.class, (message, ctx) -> this.handleImpulseRailgunPacket((PacketImpulseRailgunProjectile)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketLivingEquipmentChange.class, (message, ctx) -> this.handleLivingEquipmentChangePacket((PacketLivingEquipmentChange)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketBaubleChange.class, (message, ctx) -> this.handleBaubleChangePacket((PacketBaubleChange)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketWispZap.class, (message, ctx) -> this.handleWispZapPacket((PacketWispZap)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFollowingOrb.class, (message, ctx) -> this.handleFollowingOrbPacket((PacketFollowingOrb)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketFlightState.class, (message, ctx) -> this.handleFlightStatePacket((PacketFlightState)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketBoostState.class, (message, ctx) -> this.handleBoostStatePacket((PacketBoostState)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketRecoil.class, (message, ctx) -> this.handleRecoilPacket((PacketRecoil)message, ctx));
        this.handlers.put((Class<? extends IMessage>)PacketTerraformerWork.class, (message, ctx) -> this.handleTerraformerWorkPacket((PacketTerraformerWork)message, ctx));
    }
    
    @Override
    public IAnimationStateMachine loadASM(final ResourceLocation loc, final ImmutableMap<String, ITimeValue> params) {
        return ModelLoaderRegistry.loadASM(loc, (ImmutableMap)params);
    }
    
    @Override
    public ITARenderHelper getRenderHelper() {
        if (ClientProxy.renderHelper == null) {
            ClientProxy.renderHelper = new TARenderHelperClient();
        }
        return ClientProxy.renderHelper;
    }
    
    @Override
    public IWardStorage createWardStorageInstance(final World world) {
        return (IWardStorage)(world.field_72995_K ? new WardStorageClient() : new WardStorageServer());
    }
    
    @Override
    public void registerRenderableImpetusNode(final IImpetusNode node) {
        ImpetusRenderingManager.registerRenderableNode(node);
    }
    
    @Override
    public boolean deregisterRenderableImpetusNode(final IImpetusNode node) {
        return ImpetusRenderingManager.deregisterRenderableNode(node);
    }
    
    @Override
    public boolean isOpenToLAN() {
        return Minecraft.func_71410_x().func_71401_C() != null && Minecraft.func_71410_x().func_71401_C().func_71344_c();
    }
    
    @Override
    public boolean isSingleplayer() {
        return Minecraft.func_71410_x().func_71356_B();
    }
    
    @Override
    public boolean isElytraBoostKeyDown() {
        if (this.elytraBoost != null) {
            return this.elytraBoost.func_151470_d();
        }
        return Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151470_d();
    }
    
    @Override
    public boolean isPvPEnabled() {
        return Minecraft.func_71410_x().func_71401_C() != null && Minecraft.func_71410_x().func_71401_C().func_71219_W();
    }
    
    @Override
    public boolean isEntityClientPlayer(final Entity e) {
        return e == Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public boolean isEntityRenderView(final Entity e) {
        return e == Minecraft.func_71410_x().func_175606_aa();
    }
    
    @Override
    public float getPartialTicks() {
        return Minecraft.func_71410_x().func_184121_ak();
    }
    
    @Override
    public Object getClientGUIElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (GUIHandler.TAInventory.values()[ID]) {
            case WARDED_CHEST: {
                return new GUIWardedChest(this.getServerGUIElement(ID, player, world, x, y, z), player.field_71071_by);
            }
            case ARCANE_TERRAFORMER: {
                return new GUIArcaneTerraformer((ContainerArcaneTerraformer)this.getServerGUIElement(ID, player, world, x, y, z));
            }
            case AUTOCASTER: {
                return new GUIAutocaster((ContainerAutocaster)this.getServerGUIElement(ID, player, world, x, y, z));
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object getSealGUI(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final ISealEntity seal) {
        return new SealBaseGUI(player.field_71071_by, world, seal);
    }
    
    @Override
    public ISoundHandle playSpecialSound(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick, final float x, final float y, final float z, final float vol, final float pitch, final boolean repeat, final int repeatDelay) {
        final MovingSoundRecord audio = new MovingSoundRecord(sound, category, tick, x, y, z, vol, pitch, repeat, repeatDelay);
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)audio);
        return new SoundHandleSpecialSound(audio);
    }
    
    @Override
    public void handlePacketServer(final IMessage message, final MessageContext context) {
        if (Minecraft.func_71410_x().func_71401_C() == null) {
            ThaumicAugmentation.getLogger().warn("A packet was received on the wrong side: " + message.getClass().toString());
        }
        else {
            super.handlePacketServer(message, context);
        }
    }
    
    @Override
    public void handlePacketClient(final IMessage message, final MessageContext context) {
        final BiConsumer<IMessage, MessageContext> handler = this.handlers.get(message.getClass());
        if (handler != null) {
            handler.accept(message, context);
        }
        else {
            ThaumicAugmentation.getLogger().warn("An unknown packet was received and will be dropped: " + message.getClass().toString());
        }
    }
    
    protected void handleParticlePacket(final PacketParticleEffect message, final MessageContext context) {
        if (Minecraft.func_71410_x().field_71441_e != null) {
            final Random rand = FMLClientHandler.instance().getClient().field_71441_e.field_73012_v;
            final double[] d = message.getData();
            switch (message.getEffect()) {
                case VIS_REGENERATOR: {
                    if (d.length == 3) {
                        for (int i = 0; i < rand.nextInt(3) + 3; ++i) {
                            final double x = d[0] + rand.nextGaussian() / 4.0;
                            final double y = d[1] + rand.nextDouble() / 2.0;
                            final double z = d[2] + rand.nextGaussian() / 4.0;
                            final double vX = rand.nextGaussian() / 4.0;
                            final double vY = rand.nextDouble() / 2.0;
                            final double vZ = rand.nextGaussian() / 4.0;
                            FXDispatcher.INSTANCE.drawVentParticles(x, y, z, vX, vY, vZ, Aspect.AURA.getColor());
                        }
                        break;
                    }
                    break;
                }
                case VOID_STREAKS: {
                    if (d.length == 7) {
                        final double x2 = d[0];
                        final double y2 = d[1];
                        final double z2 = d[2];
                        final double x3 = d[3];
                        final double y3 = d[4];
                        final double z3 = d[5];
                        final float scale = (float)d[6];
                        FXDispatcher.INSTANCE.voidStreak(x2, y2, z2, x3, y3, z3, rand.nextInt(), scale);
                        break;
                    }
                    break;
                }
                case WARD: {
                    if (d.length == 4) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final EnumFacing dir = EnumFacing.func_82600_a((int)d[3]);
                        final BlockPos pos = new BlockPos(x4, y4, z4);
                        final IBlockState state = Minecraft.func_71410_x().field_71441_e.func_180495_p(pos);
                        final AxisAlignedBB box = state.func_185900_c((IBlockAccess)Minecraft.func_71410_x().field_71441_e, pos);
                        float hitX = (float)(box.field_72336_d + box.field_72340_a) / 2.0f;
                        float hitY = (float)(box.field_72337_e + box.field_72338_b) / 2.0f;
                        float hitZ = (float)(box.field_72334_f + box.field_72339_c) / 2.0f;
                        if (dir.func_82601_c() != 0) {
                            hitX = 0.5f * -dir.func_82601_c() + (float)((dir.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72340_a : box.field_72336_d);
                        }
                        if (dir.func_96559_d() != 0) {
                            hitY = 0.5f * -dir.func_96559_d() + (float)((dir.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72338_b : box.field_72337_e);
                        }
                        if (dir.func_82599_e() != 0) {
                            hitZ = 0.5f * -dir.func_82599_e() + (float)((dir.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72339_c : box.field_72334_f);
                        }
                        final FXBlockWardFixed ward = new FXBlockWardFixed(FXDispatcher.INSTANCE.getWorld(), x4, y4, z4, dir, hitX, hitY, hitZ);
                        FMLClientHandler.instance().getClient().field_71452_i.func_78873_a((Particle)ward);
                        break;
                    }
                    break;
                }
                case POOF: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final int color = (int)d[3];
                        final int index = (int)d[4];
                        FXDispatcher.INSTANCE.drawBamf(new BlockPos(x4, y4, z4), color, true, true, EnumFacing.func_82600_a(index));
                        break;
                    }
                    break;
                }
                case SMOKE_SPIRAL: {
                    if (d.length == 7) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float radius = (float)d[3];
                        final int start = (int)d[4];
                        final int minY = (int)d[5];
                        final int color2 = (int)d[6];
                        FXDispatcher.INSTANCE.smokeSpiral(x4, y4, z4, radius, start, minY, color2);
                        break;
                    }
                    break;
                }
                case CURLY_WISP: {
                    if (d.length == 3) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        FXDispatcher.INSTANCE.drawCurlyWisp(x4, y4, z4, 0.0, 0.0, 0.0, rand.nextFloat() + 0.1f, 1.0f, 1.0f, 1.0f, 0.45f, (EnumFacing)null, 1, 0, 0);
                        break;
                    }
                    break;
                }
                case ESSENTIA_TRAIL: {
                    if (d.length == 7) {
                        final int x5 = (int)d[0];
                        final int y5 = (int)d[1];
                        final int z5 = (int)d[2];
                        final int x6 = (int)d[3];
                        final int y6 = (int)d[4];
                        final int z6 = (int)d[5];
                        final int color = (int)d[6];
                        final String key = x6 + ":" + y6 + ":" + z6 + ":" + x5 + ":" + y5 + ":" + z5 + ":" + color;
                        if (!EssentiaHandler.sourceFX.containsKey(key)) {
                            EssentiaHandler.sourceFX.put(key, new EssentiaHandler.EssentiaSourceFX(new BlockPos(x6, y6, z6), new BlockPos(x5, y5, z5), color, 15));
                        }
                        break;
                    }
                    break;
                }
                case EXPLOSION: {
                    if (d.length == 3) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        Minecraft.func_71410_x().field_71441_e.func_175682_a(EnumParticleTypes.EXPLOSION_HUGE, false, x4, y4, z4, 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                    break;
                }
                case SPARK: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float size = (float)d[3];
                        final int color3 = (int)d[4];
                        this.getRenderHelper().renderSpark((World)Minecraft.func_71410_x().field_71441_e, x4, y4, z4, size, color3, false);
                        break;
                    }
                    break;
                }
                case FIRE: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float size = (float)d[3];
                        final int color3 = (int)d[4];
                        final float r = (color3 >> 16 & 0xFF) / 255.0f;
                        final float g = (color3 >> 8 & 0xFF) / 255.0f;
                        final float b = (color3 & 0xFF) / 255.0f;
                        FXDispatcher.INSTANCE.drawFireMote((float)x4, (float)y4, (float)z4, 0.0f, 0.0f, 0.0f, r, g, b, 0.75f, size);
                        break;
                    }
                    break;
                }
                case FIRE_EXPLOSION: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float size = (float)d[3];
                        final int color3 = (int)d[4];
                        final float r = (color3 >> 16 & 0xFF) / 255.0f;
                        final float g = (color3 >> 8 & 0xFF) / 255.0f;
                        final float b = (color3 & 0xFF) / 255.0f;
                        for (int j = 0; j < 16; ++j) {
                            FXDispatcher.INSTANCE.drawFireMote((float)x4, (float)y4, (float)z4, (rand.nextFloat() - rand.nextFloat()) / 10.0f, (rand.nextFloat() - rand.nextFloat()) / 10.0f, (rand.nextFloat() - rand.nextFloat()) / 10.0f, r, g, b, 0.75f, size);
                        }
                        break;
                    }
                    break;
                }
                case GENERIC_SPHERE: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float size = (float)d[3];
                        final int color3 = (int)d[4];
                        final float r = (color3 >> 16 & 0xFF) / 255.0f;
                        final float g = (color3 >> 8 & 0xFF) / 255.0f;
                        final float b = (color3 & 0xFF) / 255.0f;
                        final FXGeneric fx = new FXGeneric((World)Minecraft.func_71410_x().field_71441_e, x4, y4, z4, 0.0, 0.0, 0.0);
                        fx.func_70538_b(r, g, b);
                        fx.setAlphaF(new float[] { 0.9f, 0.0f });
                        fx.setGridSize(64);
                        fx.setParticles(264, 8, 1);
                        fx.setScale(new float[] { size });
                        fx.setLayer(1);
                        fx.setLoop(true);
                        fx.setRotationSpeed(rand.nextFloat(), rand.nextBoolean() ? 1.0f : -1.0f);
                        ParticleEngine.addEffect((World)Minecraft.func_71410_x().field_71441_e, (Particle)fx);
                        break;
                    }
                    break;
                }
                case SPLASH_BATCH: {
                    if (d.length % 3 == 0) {
                        for (int i = 0; i < d.length; i += 3) {
                            final double x = d[i];
                            final double y = d[i + 1];
                            final double z = d[i + 2];
                            final World world = (World)Minecraft.func_71410_x().field_71441_e;
                            world.func_175682_a(EnumParticleTypes.WATER_SPLASH, false, x, y, z, (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.5, (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.5, (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.5, new int[0]);
                        }
                        break;
                    }
                    break;
                }
                case SMOKE_LARGE: {
                    if (d.length == 3) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        Minecraft.func_71410_x().field_71441_e.func_175682_a(EnumParticleTypes.SMOKE_LARGE, false, x4, y4, z4, 0.0, 0.05, 0.0, new int[0]);
                        break;
                    }
                    break;
                }
                case FIRE_MULTIPLE_RAND: {
                    if (d.length == 5) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        final float size = (float)d[3];
                        final int color3 = (int)d[4];
                        final float r = (color3 >> 16 & 0xFF) / 255.0f;
                        final float g = (color3 >> 8 & 0xFF) / 255.0f;
                        final float b = (color3 & 0xFF) / 255.0f;
                        for (int j = 0; j < rand.nextInt(4) + 3; ++j) {
                            FXDispatcher.INSTANCE.drawFireMote((float)x4 + (rand.nextFloat() - rand.nextFloat()), (float)y4 + (rand.nextFloat() - rand.nextFloat()), (float)z4 + (rand.nextFloat() - rand.nextFloat()), 0.0f, 0.0f, 0.0f, r, g, b, 0.75f, size);
                        }
                        break;
                    }
                    break;
                }
                case BLOCK_RUNES: {
                    if (d.length == 3) {
                        final double x4 = d[0];
                        final double y4 = d[1];
                        final double z4 = d[2];
                        for (int k = 0; k < 10; ++k) {
                            FXDispatcher.INSTANCE.blockRunes(x4, y4 + 0.25, z4, 0.3f + rand.nextFloat() * 0.7f, 0.0f, 0.3f + rand.nextFloat() * 0.7f, 15, 0.03f);
                        }
                        break;
                    }
                    break;
                }
                case FLUX: {
                    if (d.length == 3) {
                        final int x7 = (int)d[0];
                        final int y7 = (int)d[1];
                        final int z7 = (int)d[2];
                        FXDispatcher.INSTANCE.drawPollutionParticles(new BlockPos(x7, y7, z7));
                        break;
                    }
                    break;
                }
                case FLUX_BATCH: {
                    if (d.length % 3 == 0) {
                        for (int i = 0; i < d.length; i += 3) {
                            final int x8 = (int)d[i];
                            final int y8 = (int)d[i + 1];
                            final int z8 = (int)d[i + 2];
                            FXDispatcher.INSTANCE.drawPollutionParticles(new BlockPos(x8, y8, z8));
                        }
                        break;
                    }
                    break;
                }
                case ARC: {
                    if (d.length == 8) {
                        final double sx = d[0];
                        final double sy = d[1];
                        final double sz = d[2];
                        final double dx = d[3];
                        final double dy = d[4];
                        final double dz = d[5];
                        final int color4 = (int)d[6];
                        final double height = d[7];
                        this.getRenderHelper().renderArc((World)Minecraft.func_71410_x().field_71441_e, sx, sy, sz, dx, dy, dz, color4, height);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    protected void handleConfigSyncPacket(final PacketConfigSync message, final MessageContext context) {
        TAConfigManager.sync(context.side, message.getBuffer());
    }
    
    protected void handleAugmentableItemSyncPacket(final PacketAugmentableItemSync message, final MessageContext context) {
        final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (entity != null) {
            int i = 0;
            for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
                for (final ItemStack stack : func.apply(entity)) {
                    if (i == message.getItemIndex()) {
                        final IAugmentableItem augmentable = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (augmentable != null) {
                            augmentable.readSyncNBT(message.getTagCompound());
                            return;
                        }
                    }
                    ++i;
                }
            }
        }
    }
    
    protected void handleFullWardSyncPacket(final PacketFullWardSync message, final MessageContext context) {
        final NBTTagCompound tag = message.getTag();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final int chunkX = tag.func_74762_e("x");
        final int chunkZ = tag.func_74762_e("z");
        if (world.func_175667_e(new BlockPos(chunkX << 4, 0, chunkZ << 4))) {
            final IWardStorage s = (IWardStorage)world.func_72964_e(chunkX, chunkZ).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (s instanceof IWardStorageClient) {
                ((IWardStorageClient)s).deserializeNBT(tag);
            }
        }
    }
    
    protected void handleWardUpdatePacket(final PacketWardUpdate message, final MessageContext context) {
        final BlockPos pos = new BlockPos(message.getX(), message.getY(), message.getZ());
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world.func_175667_e(pos)) {
            final IWardStorage s = (IWardStorage)world.func_175726_f(pos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (s instanceof IWardStorageClient) {
                ((IWardStorageClient)s).setWard(pos, ClientWardStorageValue.fromID(message.getStatus()));
            }
        }
    }
    
    protected void handleFractureLocatorUpdatePacket(final PacketFractureLocatorUpdate message, final MessageContext context) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (stack.func_77973_b() instanceof ItemFractureLocator) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74757_a("found", message.wasFractureFound());
                if (message.wasFractureFound()) {
                    stack.func_77978_p().func_74783_a("pos", new int[] { message.getX(), message.getY(), message.getZ() });
                }
            }
        }
    }
    
    protected void handleEntityCastPacket(final PacketEntityCast message, final MessageContext context) {
        RenderEventHandler.onEntityCast(message.getEntityID());
    }
    
    protected void handleFullImpetusNodeSyncPacket(final PacketFullImpetusNodeSync message, final MessageContext context) {
        final NBTTagCompound tag = message.getTag();
        final BlockPos pos = message.getNode();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world.func_175667_e(pos)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IImpetusNode node = (IImpetusNode)tile.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (node != null) {
                    node.readSyncNBT(tag);
                }
            }
        }
    }
    
    protected void handleImpetusNodeUpdatePacket(final PacketImpetusNodeUpdate message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world.func_175667_e(message.getNode())) {
            final TileEntity tile = world.func_175625_s(message.getNode());
            if (tile != null) {
                final IImpetusNode node = (IImpetusNode)tile.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (node != null) {
                    final DimensionalBlockPos dest = message.getDest();
                    if (dest.getDimension() == world.field_73011_w.getDimension() && world.func_175667_e(dest.getPos())) {
                        final TileEntity destTile = world.func_175625_s(dest.getPos());
                        if (destTile != null) {
                            final IImpetusNode destNode = (IImpetusNode)destTile.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                            if (destNode != null) {
                                if (message.isOutput()) {
                                    if (message.shouldRemove()) {
                                        ((INode<Graph, IImpetusNode>)node).removeOutput(destNode);
                                    }
                                    else {
                                        ((INode<Graph, IImpetusNode>)node).addOutput(destNode);
                                    }
                                }
                                else if (message.shouldRemove()) {
                                    ((INode<Graph, IImpetusNode>)node).removeInput(destNode);
                                }
                                else {
                                    ((INode<Graph, IImpetusNode>)node).addInput(destNode);
                                }
                                return;
                            }
                        }
                    }
                    if (message.isOutput()) {
                        if (message.shouldRemove()) {
                            node.removeOutputLocation(message.getDest());
                        }
                        else {
                            node.addOutputLocation(message.getDest());
                        }
                    }
                    else if (message.shouldRemove()) {
                        node.removeInputLocation(message.getDest());
                    }
                    else {
                        node.addInputLocation(message.getDest());
                    }
                }
            }
        }
    }
    
    protected void handleImpetusTransationPacket(final PacketImpetusTransaction message, final MessageContext context) {
        RenderEventHandler.onImpetusTransaction(message.getPositions());
    }
    
    protected void handleRiftJarInstabilityPacket(final PacketRiftJarInstability message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world.func_175667_e(message.getPosition())) {
            final TileEntity tile = world.func_175625_s(message.getPosition());
            if (tile instanceof TileRiftJar) {
                ((TileRiftJar)tile).setRiftStability(message.getStability());
            }
        }
    }
    
    protected void handleBiomeUpdatePacket(final PacketBiomeUpdate message, final MessageContext context) {
        BiomeUtil.setBiome((World)Minecraft.func_71410_x().field_71441_e, new BlockPos(message.getX(), 64, message.getZ()), Biome.func_150568_d(message.getBiome()));
    }
    
    protected void handleFXShieldPacket(final PacketFXShield message, final MessageContext context) {
        message.onMessage(message, context);
    }
    
    protected void handleImpulseBeamPacket(final PacketImpulseBeam message, final MessageContext context) {
        final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (entity instanceof EntityLivingBase) {
            RenderEventHandler.onImpulseBeam((EntityLivingBase)entity, message.shouldStopBeam());
        }
    }
    
    protected void handleImpulseBurstPacket(final PacketImpulseBurst message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final Entity entity = world.func_73045_a(message.getEntityID());
        if (entity instanceof EntityLivingBase) {
            final Vec3d t = message.getTarget();
            final FXImpulseBeam beam = new FXImpulseBeam(world, (EntityLivingBase)entity, t.field_72450_a, t.field_72448_b, t.field_72449_c, 0.35f, 0.35f, 0.65f, (message.getBurstNum() == 2) ? 20 : 15);
            beam.setAlphaFunc(b -> Math.min((b.getMaxAge() - b.getAge()) / (float)b.getMaxAge(), 0.85f));
            beam.setImpactTicks(9);
            beam.setSize(0.8f);
            ParticleEngine.addEffect(world, (Particle)beam);
        }
    }
    
    protected void handleImpulseRailgunPacket(final PacketImpulseRailgunProjectile message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final Entity entity = world.func_73045_a(message.getEntityID());
        if (entity instanceof EntityLivingBase) {
            final Vec3d t = message.getTarget();
            final FXImpulseBeam beam = new FXImpulseBeam(world, (EntityLivingBase)entity, t.field_72450_a, t.field_72448_b, t.field_72449_c, 0.35f, 0.35f, 0.65f, 40);
            beam.setAlphaFunc(b -> Math.min((b.getMaxAge() - b.getAge()) / (float)b.getMaxAge(), 0.85f));
            beam.setImpactTicks(10);
            beam.setSize(0.8f);
            ParticleEngine.addEffect(world, (Particle)beam);
        }
    }
    
    protected void handleLivingEquipmentChangePacket(final PacketLivingEquipmentChange message, final MessageContext context) {
        final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (entity instanceof EntityLivingBase) {
            ClientEventHandler.onClientEquipmentChange(new ClientLivingEquipmentChangeEvent((EntityLivingBase)entity, message.getSlot(), message.getStack()));
        }
    }
    
    protected void handleBaubleChangePacket(final PacketBaubleChange message, final MessageContext context) {
        final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (entity instanceof EntityLivingBase) {
            ClientEventHandler.onClientEquipmentChange(new ClientLivingEquipmentChangeEvent((EntityLivingBase)entity, EntityEquipmentSlot.HEAD, ItemStack.field_190927_a));
        }
    }
    
    protected void handleWispZapPacket(final PacketWispZap message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final Entity source = world.func_73045_a(message.getSourceID());
        final Entity target = world.func_73045_a(message.getTargetID());
        if (source != null && target != null) {
            final int packed = message.getZapColor();
            final float r = (packed >> 16 & 0xFF) / 255.0f;
            final float g = (packed >> 8 & 0xFF) / 255.0f;
            final float b = (packed & 0xFF) / 255.0f;
            FXDispatcher.INSTANCE.arcBolt(source.field_70165_t, source.field_70163_u, source.field_70161_v, target.field_70165_t, target.field_70163_u, target.field_70161_v, r, g, b, 0.6f);
        }
    }
    
    protected void handleFollowingOrbPacket(final PacketFollowingOrb message, final MessageContext context) {
        final int entityID = message.getEntityID();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final Entity e = world.func_73045_a(entityID);
        if (e != null) {
            final int color = message.getColor();
            final FXGenericP2ECustomSpeed orb = new FXGenericP2ECustomSpeed(world, message.getX(), message.getY(), message.getZ(), e, -0.2, 0.2);
            orb.func_70538_b((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f);
            orb.func_187114_a(200);
            orb.setAlphaF(new float[] { 0.75f, 1.0f, 0.0f });
            orb.setGridSize(64);
            orb.setParticles(264, 8, 1);
            orb.setScale(new float[] { 2.0f });
            orb.setLayer(1);
            orb.setLoop(true);
            orb.setNoClip(false);
            orb.setRotationSpeed(world.field_73012_v.nextFloat(), world.field_73012_v.nextBoolean() ? 1.0f : -1.0f);
            ParticleEngine.addEffect(world, (Particle)orb);
        }
    }
    
    protected void handleFlightStatePacket(final PacketFlightState message, final MessageContext context) {
        final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (e instanceof EntityPlayer) {
            ClientEventHandler.onFlightChange((EntityPlayer)e, message.isFlying());
        }
    }
    
    protected void handleBoostStatePacket(final PacketBoostState message, final MessageContext context) {
        final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (e instanceof EntityPlayer) {
            ClientEventHandler.onBoostChange((EntityPlayer)e, message.isBoosting());
        }
    }
    
    protected boolean isImpulseCannonStable(final EntityLivingBase entity) {
        if (entity.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == TAItems.IMPULSE_CANNON) {
            return entity.func_184586_b(EnumHand.OFF_HAND).func_190926_b();
        }
        return entity.func_184586_b(EnumHand.OFF_HAND).func_77973_b() == TAItems.IMPULSE_CANNON && entity.func_184586_b(EnumHand.MAIN_HAND).func_190926_b();
    }
    
    protected void handleRecoilPacket(final PacketRecoil message, final MessageContext context) {
        final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.getEntityID());
        if (e instanceof EntityLivingBase) {
            switch (message.getRecoilType()) {
                case IMPULSE_BURST: {
                    ClientEventHandler.onRecoil((EntityLivingBase)e, (entity, time) -> {
                        final float mult = this.isImpulseCannonStable(entity) ? 1.0f : 1.5f;
                        return Float.valueOf(-MathHelper.func_76134_b(time * 3.1415927f / 11.0f) * mult);
                    }, 12L);
                    break;
                }
                case IMPULSE_RAILGUN: {
                    ClientEventHandler.onRecoil((EntityLivingBase)e, (entity, time) -> {
                        final float mult2 = this.isImpulseCannonStable(entity) ? 1.0f : 1.5f;
                        if (time < 4L) {
                            return Float.valueOf((float)(Math.pow(time / 3.0f, 2.0) - 1.0) * 5.0f * mult2);
                        }
                        else {
                            return Float.valueOf(1.01875f * mult2);
                        }
                    }, 16L);
                    break;
                }
            }
        }
    }
    
    protected void handleTerraformerWorkPacket(final PacketTerraformerWork message, final MessageContext context) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final BlockPos pos = new BlockPos(message.getX(), message.getY(), message.getZ());
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileArcaneTerraformer) {
            final ResourceLocation activeBiome = ((TileArcaneTerraformer)tile).getActiveBiome();
            if (activeBiome != null) {
                Biome biome = null;
                if (activeBiome.equals((Object)IBiomeSelector.RESET)) {
                    biome = BiomeUtil.getNaturalBiome(world, pos, Biomes.field_76772_c);
                    BiomeUtil.resetBiome(world, pos);
                }
                else {
                    biome = (Biome)Biome.field_185377_q.func_82594_a((Object)activeBiome);
                    BiomeUtil.setBiome(world, pos, biome);
                }
                int color = world.field_73012_v.nextInt(3);
                if (color == 0) {
                    color = biome.func_180627_b(pos);
                }
                else if (color == 1) {
                    color = biome.func_180625_c(pos);
                }
                else if (biome == Biomes.field_76778_j) {
                    color = 16729344;
                }
                else {
                    color = (biome.func_185361_o() & 0x3F76E4);
                }
                ThaumicAugmentation.proxy.getRenderHelper().renderTerraformerParticle(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.6, pos.func_177952_p() + 0.5, (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) / 8.0, 0.125, (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) / 8.0, color);
                ThaumicAugmentation.proxy.getRenderHelper().renderSpark(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.25, pos.func_177952_p() + 0.5, 5.0f, Aspect.ELDRITCH.getColor(), false);
            }
        }
    }
    
    @Override
    public void preInit() {
        super.preInit();
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDimensionalFracture.class, (IRenderFactory)new IRenderFactory<EntityDimensionalFracture>() {
            public Render<EntityDimensionalFracture> createRenderFor(final RenderManager manager) {
                return new RenderDimensionalFracture(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFocusShield.class, (IRenderFactory)new IRenderFactory<EntityFocusShield>() {
            public Render<EntityFocusShield> createRenderFor(final RenderManager manager) {
                return new RenderFocusShield(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAutocaster.class, (IRenderFactory)new IRenderFactory<EntityAutocaster>() {
            public Render<? super EntityAutocaster> createRenderFor(final RenderManager manager) {
                return new RenderAutocaster<Object>(manager, false);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAutocasterEldritch.class, (IRenderFactory)new IRenderFactory<EntityAutocasterEldritch>() {
            public Render<? super EntityAutocasterEldritch> createRenderFor(final RenderManager manager) {
                return new RenderAutocaster<Object>(manager, true);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTAEldritchGuardian.class, (IRenderFactory)new IRenderFactory<EntityTAEldritchGuardian>() {
            public Render<? super EntityTAEldritchGuardian> createRenderFor(final RenderManager manager) {
                return (Render<? super EntityTAEldritchGuardian>)new RenderTAEldritchGuardian(manager, new ModelEldritchGuardianFixed(), 0.5f);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTAEldritchWarden.class, (IRenderFactory)new IRenderFactory<EntityTAEldritchWarden>() {
            public Render<? super EntityTAEldritchWarden> createRenderFor(final RenderManager manager) {
                return (Render<? super EntityTAEldritchWarden>)new RenderTAEldritchGuardian(manager, new ModelEldritchGuardianFixed(), 0.6f);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPrimalWisp.class, (IRenderFactory)new IRenderFactory<EntityPrimalWisp>() {
            public Render<? super EntityPrimalWisp> createRenderFor(final RenderManager manager) {
                return new RenderPrimalWisp(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTAEldritchGolem.class, (IRenderFactory)new IRenderFactory<EntityTAEldritchGolem>() {
            public Render<? super EntityTAEldritchGolem> createRenderFor(final RenderManager manager) {
                return (Render<? super EntityTAEldritchGolem>)new RenderTAEldritchGolem(manager, new ModelEldritchGolem(), 0.5f);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTAGolemOrb.class, (IRenderFactory)new IRenderFactory<EntityTAGolemOrb>() {
            public Render<? super EntityTAGolemOrb> createRenderFor(final RenderManager manager) {
                return new RenderTAGolemOrb(manager);
            }
        });
        final TAModelLoader loader = new TAModelLoader();
        loader.registerLoader((ICustomModelLoader)new ProviderModel.Loader(new ResourceLocation("ta_special", "models/item/strength_provider"), () -> CasterAugmentBuilder.getAllStrengthProviders(), stack -> ItemCustomCasterStrengthProvider.getProviderID(stack)));
        loader.registerLoader((ICustomModelLoader)new ProviderModel.Loader(new ResourceLocation("ta_special", "models/item/effect_provider"), () -> CasterAugmentBuilder.getAllEffectProviders(), stack -> ItemCustomCasterEffectProvider.getProviderID(stack)));
        loader.registerLoader((ICustomModelLoader)new CustomCasterAugmentModel.Loader());
        loader.registerLoader((ICustomModelLoader)new MorphicToolModel.Loader());
        loader.registerLoader((ICustomModelLoader)new BuiltInRendererModel.Loader());
        loader.registerLoader((ICustomModelLoader)new DirectionalRetexturingModel.Loader());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)loader);
        if (TAConfig.enableBoosterKeybind.getValue()) {
            ClientRegistry.registerKeyBinding(this.elytraBoost = new KeyBinding("thaumicaugmentation.key.elytra_boost", 57, "thaumicaugmentation.key.category"));
        }
        for (final String s : TAConfig.morphicArmorExclusions.getValue()) {
            MorphicArmorExclusions.addExcludedModelPattern(s);
        }
    }
    
    @Override
    public void init() {
        super.init();
        ClientSoundHandler.init();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileVisRegenerator.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileWardedChest.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileImpetusDrainer.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileImpetusDiffuser.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileImpetusMatrix.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRiftJar.class, (TileEntitySpecialRenderer)new RenderRiftJar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRiftMoverOutput.class, (TileEntitySpecialRenderer)new RenderRiftMoverOutput());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileVoidRechargePedestal.class, (TileEntitySpecialRenderer)new RenderVoidRechargePedestal());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileImpetusMirror.class, (TileEntitySpecialRenderer)new RenderImpetusMirror());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileImpetusGate.class, (TileEntitySpecialRenderer)new RenderImpetusGate());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRiftMonitor.class, (TileEntitySpecialRenderer)new RenderRiftMonitor());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStabilityFieldGenerator.class, (TileEntitySpecialRenderer)new ListeningAnimatedTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStarfieldGlass.class, (TileEntitySpecialRenderer)new RenderStarfieldGlass());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileObelisk.class, (TileEntitySpecialRenderer)new RenderObelisk());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileObeliskVisual.class, (TileEntitySpecialRenderer)new RenderObeliskVisual());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAltar.class, (TileEntitySpecialRenderer)new RenderAltar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEldritchLock.class, (TileEntitySpecialRenderer)new RenderEldritchLock());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRiftBarrier.class, (TileEntitySpecialRenderer)new RenderRiftBarrier());
        registerItemColorHandlers();
        registerBlockColorHandlers();
        for (final RenderPlayer render : Minecraft.func_71410_x().func_175598_ae().getSkinMap().values()) {
            render.func_177094_a((LayerRenderer)new RenderLayerHarness(render));
        }
        if (TAConfig.optimizedFluxRiftRenderer.getValue()) {
            RenderingRegistry.registerEntityRenderingHandler((Class)EntityFluxRift.class, (Render)new RenderFluxRiftOptimized(Minecraft.func_71410_x().func_175598_ae()));
        }
    }
    
    @Override
    public void postInit() {
        super.postInit();
        TATextures.setupTextures();
        TAShaderManager.init();
        if (TAShaderManager.shouldUseShaders()) {
            TAShaders.FRACTURE = TAShaderManager.registerShader(new ResourceLocation("thaumicaugmentation", "fracture"));
            TAShaders.EMPTINESS_SKY = TAShaderManager.registerShader(new ResourceLocation("thaumicaugmentation", "emptiness_sky"));
            TAShaders.FLUX_RIFT = TAShaderManager.registerShader(new ResourceLocation("thaumicaugmentation", "ender"));
            TAShaders.MIRROR = TAShaderManager.registerShader(new ResourceLocation("thaumicaugmentation", "mirror"));
            TAShaders.FLUX_RIFT_HUD = TAShaderManager.registerShader(new ResourceLocation("thaumicaugmentation", "ender_hud"));
        }
        overrideArmorColorHandlers();
    }
    
    private static void registerItemColorHandlers() {
        final ItemColors registerTo = Minecraft.func_71410_x().getItemColors();
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1 && stack.func_77973_b() instanceof ICaster && ((ICaster)stack.func_77973_b()).getFocus(stack) != null) {
                    return ((ItemFocus)((ICaster)stack.func_77973_b()).getFocus(stack)).getFocusColor(((ICaster)stack.func_77973_b()).getFocusStack(stack));
                }
                if (tintIndex == 2 && stack.func_77973_b() instanceof IDyeableItem) {
                    return ((IDyeableItem)stack.func_77973_b()).getDyedColor(stack);
                }
                return -1;
            }
        }, new Item[] { TAItems.GAUNTLET });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1 && stack.func_77973_b() instanceof ItemKey) {
                    return ((ItemKey)stack.func_77973_b()).getKeyColor(stack);
                }
                return -1;
            }
        }, new Item[] { TAItems.KEY });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1 && stack.func_77973_b() instanceof IDyeableItem) {
                    return ((IDyeableItem)stack.func_77973_b()).getDyedColor(stack);
                }
                return -1;
            }
        }, new Item[] { TAItems.VOID_BOOTS });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1 && stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof ICustomCasterAugment) {
                    final ICustomCasterAugment augment = (ICustomCasterAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                    return CasterAugmentBuilder.getStrengthProvider(CasterAugmentBuilder.getStrengthProviderID(augment.getStrengthProvider())).calculateTintColor(augment);
                }
                return -1;
            }
        }, new Item[] { TAItems.AUGMENT_CUSTOM });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1 && stack.func_77973_b() instanceof ItemFractureLocator) {
                    return ((ItemFractureLocator)stack.func_77973_b()).getTintColor(stack);
                }
                return -1;
            }
        }, new Item[] { TAItems.FRACTURE_LOCATOR });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                final ItemStack display = ((IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).getDisplayStack();
                if (!display.func_190926_b()) {
                    return Minecraft.func_71410_x().getItemColors().func_186728_a(display, tintIndex);
                }
                return -1;
            }
        }, new Item[] { TAItems.MORPHIC_TOOL });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                final IBiomeSelector selected = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
                if (tintIndex == 1 && selected != null) {
                    final Biome biome = (Biome)Biome.field_185377_q.func_82594_a((Object)selected.getBiomeID());
                    if (biome != null) {
                        return biome.func_180627_b(Minecraft.func_71410_x().field_71439_g.func_180425_c());
                    }
                    if (selected.getBiomeID().equals((Object)IBiomeSelector.RESET)) {
                        return 16716947;
                    }
                }
                return -1;
            }
        }, new Item[] { TAItems.BIOME_SELECTOR });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 0 && stack.func_77973_b() instanceof ItemFocus) {
                    return ((ItemFocus)stack.func_77973_b()).getFocusColor(stack);
                }
                return -1;
            }
        }, new Item[] { TAItems.FOCUS_ANCIENT });
        registerTo.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 0) {
                    final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                    if (item != null) {
                        for (final ItemStack augment : item.getAllAugments()) {
                            final IAugment a = (IAugment)augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                            if (a instanceof IElytraHarnessAugment && ((IElytraHarnessAugment)a).isCosmetic()) {
                                return ((IElytraHarnessAugment)a).getCosmeticItemTint();
                            }
                        }
                    }
                }
                return -1;
            }
        }, new Item[] { TAItems.ELYTRA_HARNESS });
        registerTo.func_186731_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 1) {
                    return 10027161;
                }
                return -1;
            }
        }, new Block[] { TABlocks.IMPETUS_GATE });
        registerTo.func_186731_a((IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                if (tintIndex == 0) {
                    return 0;
                }
                return -1;
            }
        }, new Block[] { TABlocks.IMPETUS_MATRIX });
    }
    
    private static void registerBlockColorHandlers() {
        final BlockColors registerTo = Minecraft.func_71410_x().func_184125_al();
        registerTo.func_186722_a((IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
                if (tintIndex == 0 && world != null && pos != null) {
                    final TileEntity tile = world.func_175625_s(pos);
                    if (tile instanceof TileArcaneTerraformer) {
                        final IItemHandler inv = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                        if (inv != null) {
                            final ItemStack stack = inv.getStackInSlot(0);
                            final IBiomeSelector item = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
                            if (item != null) {
                                if (item.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                                    return -1;
                                }
                                if (item.getBiomeID().equals((Object)IBiomeSelector.RESET)) {
                                    return 16716947;
                                }
                                final Biome biome = (Biome)Biome.field_185377_q.func_82594_a((Object)item.getBiomeID());
                                if (biome != null) {
                                    return biome.func_180627_b(pos);
                                }
                            }
                        }
                    }
                }
                return -1;
            }
        }, new Block[] { TABlocks.ARCANE_TERRAFORMER });
        registerTo.func_186722_a((IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
                if (tintIndex == 1 && world != null && pos != null) {
                    final TileEntity tile = world.func_175625_s(pos);
                    if (tile instanceof TileImpetusGate) {
                        if (tile.func_145831_w().func_175687_A(pos) > 0) {
                            return 0;
                        }
                        return 10027161;
                    }
                }
                return -1;
            }
        }, new Block[] { TABlocks.IMPETUS_GATE });
        registerTo.func_186722_a((IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
                if (world != null && pos != null && tintIndex == 0) {
                    final TileEntity tile = world.func_175625_s(pos);
                    if (tile instanceof TileImpetusMatrix) {
                        final IImpetusStorage s = (IImpetusStorage)tile.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                        if (s != null) {
                            final int base = ImpetusAPI.getSuggestedColorForDescriptor(s);
                            final double brightness = (Math.sin(Minecraft.func_71386_F() / 1000.0 + pos.hashCode()) + 1.0) / 2.0;
                            final int r = (int)((base >> 16 & 0xFF) * brightness) << 16;
                            final int g = (int)((base >> 8 & 0xFF) * brightness) << 8;
                            final int b = (int)((base & 0xFF) * brightness);
                            return r | g | b;
                        }
                    }
                }
                return -1;
            }
        }, new Block[] { TABlocks.IMPETUS_MATRIX });
    }
    
    private static void overrideArmorColorHandlers() {
        Map<IRegistryDelegate<Item>, IItemColor> registry = null;
        try {
            final Field f = ItemColors.class.getDeclaredField("itemColorMap");
            f.setAccessible(true);
            registry = (Map)f.get(Minecraft.func_71410_x().getItemColors());
        }
        catch (final Exception ex) {
            ThaumicAugmentation.getLogger().error("Could not access ItemColors#itemColorMap");
            throw new RuntimeException(ex);
        }
        final HashMap<IRegistryDelegate<Item>, IItemColor> toReplace = new HashMap<IRegistryDelegate<Item>, IItemColor>();
        for (final Item item : Item.field_150901_e) {
            if (item instanceof ItemArmor) {
                final IItemColor original = registry.get(item.delegate);
                toReplace.put((IRegistryDelegate<Item>)item.delegate, (IItemColor)new IItemColor() {
                    public int func_186726_a(final ItemStack stack, final int tintIndex) {
                        if (MorphicArmorHelper.hasMorphicArmor(stack)) {
                            final ItemStack armor = MorphicArmorHelper.getMorphicArmor(stack);
                            return Minecraft.func_71410_x().getItemColors().func_186728_a(armor, tintIndex);
                        }
                        return (original != null) ? original.func_186726_a(stack, tintIndex) : -1;
                    }
                });
            }
        }
        registry.putAll(toReplace);
    }
}

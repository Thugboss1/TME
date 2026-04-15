// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.api.mana.ILens;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.api.mana.ILensEffect;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.api.state.enums.SpreaderVariant;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.mana.ILensControl;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import com.google.common.base.Predicates;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.mana.ManaNetworkEvent;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.common.entity.EntityManaBurst;
import java.util.List;
import vazkii.botania.api.mana.IManaReceiver;
import java.util.UUID;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IDirectioned;
import vazkii.botania.api.mana.IManaSpreader;
import vazkii.botania.api.mana.IThrottledPacket;
import vazkii.botania.api.mana.IKeyLocked;
import vazkii.botania.api.wand.IWandBindable;
import vazkii.botania.api.mana.IManaCollector;
import vazkii.botania.common.block.tile.TileSimpleInventory;

public class TileSpreader extends TileSimpleInventory implements IManaCollector, IWandBindable, IKeyLocked, IThrottledPacket, IManaSpreader, IDirectioned, ITickable
{
    private static final int MAX_MANA = 1000;
    private static final int ULTRA_MAX_MANA = 6400;
    private static final int TICKS_ALLOWED_WITHOUT_PINGBACK = 20;
    private static final double PINGBACK_EXPIRED_SEARCH_DISTANCE = 0.5;
    private static final String TAG_HAS_IDENTITY = "hasIdentity";
    private static final String TAG_UUID_MOST = "uuidMost";
    private static final String TAG_UUID_LEAST = "uuidLeast";
    private static final String TAG_MANA = "mana";
    private static final String TAG_KNOWN_MANA = "knownMana";
    private static final String TAG_REQUEST_UPDATE = "requestUpdate";
    private static final String TAG_ROTATION_X = "rotationX";
    private static final String TAG_ROTATION_Y = "rotationY";
    private static final String TAG_PADDING_COLOR = "paddingColor";
    private static final String TAG_CAN_SHOOT_BURST = "canShootBurst";
    private static final String TAG_PINGBACK_TICKS = "pingbackTicks";
    private static final String TAG_LAST_PINGBACK_X = "lastPingbackX";
    private static final String TAG_LAST_PINGBACK_Y = "lastPingbackY";
    private static final String TAG_LAST_PINGBACK_Z = "lastPingbackZ";
    private static final String TAG_FORCE_CLIENT_BINDING_X = "forceClientBindingX";
    private static final String TAG_FORCE_CLIENT_BINDING_Y = "forceClientBindingY";
    private static final String TAG_FORCE_CLIENT_BINDING_Z = "forceClientBindingZ";
    private static final String TAG_INPUT_KEY = "inputKey";
    private static final String TAG_OUTPUT_KEY = "outputKey";
    private static final String TAG_MAPMAKER_OVERRIDE = "mapmakerOverrideEnabled";
    private static final String TAG_FORCED_COLOR = "mmForcedColor";
    private static final String TAG_FORCED_MANA_PAYLOAD = "mmForcedManaPayload";
    private static final String TAG_FORCED_TICKS_BEFORE_MANA_LOSS = "mmForcedTicksBeforeManaLoss";
    private static final String TAG_FORCED_MANA_LOSS_PER_TICK = "mmForcedManaLossPerTick";
    private static final String TAG_FORCED_GRAVITY = "mmForcedGravity";
    private static final String TAG_FORCED_VELOCITY_MULTIPLIER = "mmForcedVelocityMultiplier";
    boolean mapmakerOverride;
    int mmForcedColor;
    int mmForcedManaPayload;
    int mmForcedTicksBeforeManaLoss;
    float mmForcedManaLossPerTick;
    float mmForcedGravity;
    float mmForcedVelocityMultiplier;
    String inputKey;
    final String outputKey = "";
    public static final boolean staticRedstone = false;
    public static final boolean staticDreamwood = false;
    public static final boolean staticUltra = false;
    UUID identity;
    int mana;
    int knownMana;
    public float rotationX;
    public float rotationY;
    public int paddingColor;
    boolean requestsClientUpdate;
    boolean hasReceivedInitialPacket;
    IManaReceiver receiver;
    IManaReceiver receiverLastTick;
    boolean redstoneLastTick;
    public boolean canShootBurst;
    public int lastBurstDeathTick;
    public int burstParticleTick;
    public int pingbackTicks;
    public double lastPingbackX;
    public double lastPingbackY;
    public double lastPingbackZ;
    List<EntityManaBurst.PositionProperties> lastTentativeBurst;
    boolean invalidTentativeBurst;
    
    public TileSpreader() {
        this.mapmakerOverride = false;
        this.mmForcedColor = 2162464;
        this.mmForcedManaPayload = 160;
        this.mmForcedTicksBeforeManaLoss = 60;
        this.mmForcedManaLossPerTick = 4.0f;
        this.mmForcedGravity = 0.0f;
        this.mmForcedVelocityMultiplier = 1.0f;
        this.inputKey = "";
        this.knownMana = -1;
        this.paddingColor = -1;
        this.requestsClientUpdate = false;
        this.hasReceivedInitialPacket = false;
        this.receiver = null;
        this.receiverLastTick = null;
        this.redstoneLastTick = true;
        this.canShootBurst = true;
        this.lastBurstDeathTick = -1;
        this.burstParticleTick = 0;
        this.pingbackTicks = 0;
        this.lastPingbackX = 0.0;
        this.lastPingbackY = -1.0;
        this.lastPingbackZ = 0.0;
        this.invalidTentativeBurst = false;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c() || (oldState.func_177230_c() != ModBlocks.spreader || newState.func_177230_c() != ModBlocks.spreader) || oldState.func_177229_b((IProperty)BotaniaStateProps.SPREADER_VARIANT) != newState.func_177229_b((IProperty)BotaniaStateProps.SPREADER_VARIANT);
    }
    
    public boolean isFull() {
        return this.mana >= this.getMaxMana();
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(this.mana + mana, this.getMaxMana());
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        ManaNetworkEvent.removeCollector(this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        ManaNetworkEvent.removeCollector(this);
    }
    
    public void func_73660_a() {
        final boolean wasInNetwork;
        final boolean inNetwork = wasInNetwork = ManaNetworkHandler.instance.isCollectorIn(this);
        if (!inNetwork && !this.func_145837_r()) {
            ManaNetworkEvent.addCollector(this);
        }
        boolean redstone = false;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final TileEntity tileAt = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(dir));
            Label_0242: {
                if (this.field_145850_b.func_175668_a(this.field_174879_c.func_177972_a(dir), false) && tileAt instanceof IManaPool) {
                    final IManaPool pool = (IManaPool)tileAt;
                    if (wasInNetwork && (pool != this.receiver || this.isRedstone())) {
                        if (pool instanceof IKeyLocked && !((IKeyLocked)pool).getOutputKey().equals(this.getInputKey())) {
                            break Label_0242;
                        }
                        final int manaInPool = pool.getCurrentMana();
                        if (manaInPool > 0 && !this.isFull()) {
                            final int manaMissing = this.getMaxMana() - this.mana;
                            final int manaToRemove = Math.min(manaInPool, manaMissing);
                            pool.recieveMana(-manaToRemove);
                            this.recieveMana(manaToRemove);
                        }
                    }
                }
                final int redstoneSide = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(dir), dir);
                if (redstoneSide > 0) {
                    redstone = true;
                }
            }
        }
        if (this.needsNewBurstSimulation()) {
            this.checkForReceiver();
        }
        if (!this.canShootBurst) {
            if (this.pingbackTicks <= 0) {
                final double x = this.lastPingbackX;
                final double y = this.lastPingbackY;
                final double z = this.lastPingbackZ;
                final AxisAlignedBB aabb = new AxisAlignedBB(x, y, z, x, y, z).func_72314_b(0.5, 0.5, 0.5);
                final List bursts = this.field_145850_b.func_175647_a((Class)EntityThrowable.class, aabb, Predicates.instanceOf((Class)IManaBurst.class));
                IManaBurst found = null;
                final UUID identity = this.getIdentifier();
                for (final IManaBurst burst : bursts) {
                    if (burst != null && identity.equals(burst.getShooterUUID())) {
                        found = burst;
                        break;
                    }
                }
                if (found != null) {
                    found.ping();
                }
                else {
                    this.setCanShoot(true);
                }
            }
            else {
                --this.pingbackTicks;
            }
        }
        boolean shouldShoot = !redstone;
        final boolean isredstone = this.isRedstone();
        if (isredstone) {
            shouldShoot = (redstone && !this.redstoneLastTick);
        }
        if (shouldShoot && this.receiver != null && this.receiver instanceof IKeyLocked) {
            shouldShoot = ((IKeyLocked)this.receiver).getInputKey().equals(this.getOutputKey());
        }
        final ItemStack lens = this.itemHandler.getStackInSlot(0);
        final ILensControl control = this.getLensController(lens);
        if (control != null) {
            if (isredstone) {
                if (shouldShoot) {
                    control.onControlledSpreaderPulse(lens, this, redstone);
                }
            }
            else {
                control.onControlledSpreaderTick(lens, this, redstone);
            }
            shouldShoot &= control.allowBurstShooting(lens, this, redstone);
        }
        if (shouldShoot) {
            this.tryShootBurst();
        }
        if (this.receiverLastTick != this.receiver && !this.field_145850_b.field_72995_K) {
            this.requestsClientUpdate = true;
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
        }
        this.redstoneLastTick = redstone;
        this.receiverLastTick = this.receiver;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        final UUID identity = this.getIdentifier();
        cmp.func_74757_a("hasIdentity", true);
        cmp.func_74772_a("uuidMost", identity.getMostSignificantBits());
        cmp.func_74772_a("uuidLeast", identity.getLeastSignificantBits());
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74776_a("rotationX", this.rotationX);
        cmp.func_74776_a("rotationY", this.rotationY);
        cmp.func_74757_a("requestUpdate", this.requestsClientUpdate);
        cmp.func_74768_a("paddingColor", this.paddingColor);
        cmp.func_74757_a("canShootBurst", this.canShootBurst);
        cmp.func_74768_a("pingbackTicks", this.pingbackTicks);
        cmp.func_74780_a("lastPingbackX", this.lastPingbackX);
        cmp.func_74780_a("lastPingbackY", this.lastPingbackY);
        cmp.func_74780_a("lastPingbackZ", this.lastPingbackZ);
        cmp.func_74778_a("inputKey", this.inputKey);
        cmp.func_74778_a("outputKey", "");
        cmp.func_74768_a("forceClientBindingX", (this.receiver == null) ? 0 : ((TileEntity)this.receiver).func_174877_v().func_177958_n());
        cmp.func_74768_a("forceClientBindingY", (this.receiver == null) ? -1 : ((TileEntity)this.receiver).func_174877_v().func_177956_o());
        cmp.func_74768_a("forceClientBindingZ", (this.receiver == null) ? 0 : ((TileEntity)this.receiver).func_174877_v().func_177952_p());
        cmp.func_74757_a("mapmakerOverrideEnabled", this.mapmakerOverride);
        cmp.func_74768_a("mmForcedColor", this.mmForcedColor);
        cmp.func_74768_a("mmForcedManaPayload", this.mmForcedManaPayload);
        cmp.func_74768_a("mmForcedTicksBeforeManaLoss", this.mmForcedTicksBeforeManaLoss);
        cmp.func_74776_a("mmForcedManaLossPerTick", this.mmForcedManaLossPerTick);
        cmp.func_74776_a("mmForcedGravity", this.mmForcedGravity);
        cmp.func_74776_a("mmForcedVelocityMultiplier", this.mmForcedVelocityMultiplier);
        this.requestsClientUpdate = false;
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        if (cmp.func_74767_n("hasIdentity")) {
            final long most = cmp.func_74763_f("uuidMost");
            final long least = cmp.func_74763_f("uuidLeast");
            final UUID identity = this.getIdentifierUnsafe();
            if (identity == null || most != identity.getMostSignificantBits() || least != identity.getLeastSignificantBits()) {
                this.identity = new UUID(most, least);
            }
        }
        else {
            this.getIdentifier();
        }
        this.mana = cmp.func_74762_e("mana");
        this.rotationX = cmp.func_74760_g("rotationX");
        this.rotationY = cmp.func_74760_g("rotationY");
        this.requestsClientUpdate = cmp.func_74767_n("requestUpdate");
        if (cmp.func_74764_b("inputKey")) {
            this.inputKey = cmp.func_74779_i("inputKey");
        }
        if (cmp.func_74764_b("outputKey")) {
            this.inputKey = cmp.func_74779_i("outputKey");
        }
        this.mapmakerOverride = cmp.func_74767_n("mapmakerOverrideEnabled");
        this.mmForcedColor = cmp.func_74762_e("mmForcedColor");
        this.mmForcedManaPayload = cmp.func_74762_e("mmForcedManaPayload");
        this.mmForcedTicksBeforeManaLoss = cmp.func_74762_e("mmForcedTicksBeforeManaLoss");
        this.mmForcedManaLossPerTick = cmp.func_74760_g("mmForcedManaLossPerTick");
        this.mmForcedGravity = cmp.func_74760_g("mmForcedGravity");
        this.mmForcedVelocityMultiplier = cmp.func_74760_g("mmForcedVelocityMultiplier");
        if (cmp.func_74764_b("knownMana")) {
            this.knownMana = cmp.func_74762_e("knownMana");
        }
        if (cmp.func_74764_b("paddingColor")) {
            this.paddingColor = cmp.func_74762_e("paddingColor");
        }
        if (cmp.func_74764_b("canShootBurst")) {
            this.canShootBurst = cmp.func_74767_n("canShootBurst");
        }
        this.pingbackTicks = cmp.func_74762_e("pingbackTicks");
        this.lastPingbackX = cmp.func_74769_h("lastPingbackX");
        this.lastPingbackY = cmp.func_74769_h("lastPingbackY");
        this.lastPingbackZ = cmp.func_74769_h("lastPingbackZ");
        if (this.requestsClientUpdate && this.field_145850_b != null) {
            final int x = cmp.func_74762_e("forceClientBindingX");
            final int y = cmp.func_74762_e("forceClientBindingY");
            final int z = cmp.func_74762_e("forceClientBindingZ");
            if (y != -1) {
                final TileEntity tile = this.field_145850_b.func_175625_s(new BlockPos(x, y, z));
                if (tile instanceof IManaReceiver) {
                    this.receiver = (IManaReceiver)tile;
                }
                else {
                    this.receiver = null;
                }
            }
            else {
                this.receiver = null;
            }
        }
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            this.hasReceivedInitialPacket = true;
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public void onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return;
        }
        if (!player.func_70093_af()) {
            if (!this.field_145850_b.field_72995_K) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                this.writePacketNBT(nbttagcompound);
                nbttagcompound.func_74768_a("knownMana", this.mana);
                if (player instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketUpdateTileEntity(this.field_174879_c, -999, nbttagcompound));
                }
            }
            this.field_145850_b.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 0.1f, 1.0f);
        }
        else {
            final RayTraceResult pos = this.raytraceFromEntity(this.field_145850_b, player, true);
            if (pos != null && pos.field_72307_f != null && !this.field_145850_b.field_72995_K) {
                final double x = pos.field_72307_f.field_72450_a - this.func_174877_v().func_177958_n() - 0.5;
                final double y = pos.field_72307_f.field_72448_b - this.func_174877_v().func_177956_o() - 0.5;
                final double z = pos.field_72307_f.field_72449_c - this.func_174877_v().func_177952_p() - 0.5;
                if (pos.field_178784_b != EnumFacing.DOWN && pos.field_178784_b != EnumFacing.UP) {
                    final Vector3 clickVector = new Vector3(x, 0.0, z);
                    final Vector3 relative = new Vector3(-0.5, 0.0, 0.0);
                    final double angle = Math.acos(clickVector.dotProduct(relative) / (relative.mag() * clickVector.mag())) * 180.0 / 3.141592653589793;
                    this.rotationX = (float)angle + 180.0f;
                    if (clickVector.z < 0.0) {
                        this.rotationX = 360.0f - this.rotationX;
                    }
                }
                final double angle2 = y * 180.0;
                this.rotationY = -(float)angle2;
                this.checkForReceiver();
                this.requestsClientUpdate = true;
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    private boolean needsNewBurstSimulation() {
        if (this.field_145850_b.field_72995_K && !this.hasReceivedInitialPacket) {
            return false;
        }
        if (this.lastTentativeBurst == null) {
            return true;
        }
        for (final EntityManaBurst.PositionProperties props : this.lastTentativeBurst) {
            if (!props.contentsEqual(this.field_145850_b)) {
                this.invalidTentativeBurst = props.invalid;
                return !this.invalidTentativeBurst;
            }
        }
        return false;
    }
    
    public void tryShootBurst() {
        if ((this.receiver != null || this.isRedstone()) && !this.invalidTentativeBurst && this.canShootBurst && (this.isRedstone() || (this.receiver.canRecieveManaFromBursts() && !this.receiver.isFull()))) {
            final EntityManaBurst burst = this.getBurst(false);
            if (burst != null && !this.field_145850_b.field_72995_K) {
                this.mana -= burst.getStartingMana();
                burst.setShooterUUID(this.getIdentifier());
                this.field_145850_b.func_72838_d((Entity)burst);
                burst.ping();
                if (!ConfigHandler.silentSpreaders) {
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.spreaderFire, SoundCategory.BLOCKS, 0.05f * ((this.paddingColor != -1) ? 0.2f : 1.0f), 0.7f + 0.3f * (float)Math.random());
                }
            }
        }
    }
    
    public boolean isRedstone() {
        this.func_145836_u();
        return this.field_145850_b != null && this.func_145832_p() == SpreaderVariant.REDSTONE.ordinal();
    }
    
    public boolean isDreamwood() {
        this.func_145836_u();
        final int variant = this.func_145832_p();
        return this.field_145850_b != null && variant == SpreaderVariant.ELVEN.ordinal();
    }
    
    public boolean isULTRA_SPREADER() {
        this.func_145836_u();
        return this.field_145850_b != null && this.func_145832_p() == SpreaderVariant.GAIA.ordinal();
    }
    
    public void checkForReceiver() {
        final ItemStack stack = this.itemHandler.getStackInSlot(0);
        final ILensControl control = this.getLensController(stack);
        if (control != null && !control.allowBurstShooting(stack, this, false)) {
            return;
        }
        final EntityManaBurst fakeBurst = this.getBurst(true);
        fakeBurst.setScanBeam();
        final TileEntity receiver = fakeBurst.getCollidedTile(true);
        if (receiver != null && receiver instanceof IManaReceiver && receiver.func_145830_o() && receiver.func_145831_w().func_175668_a(receiver.func_174877_v(), !receiver.func_145831_w().field_72995_K)) {
            this.receiver = (IManaReceiver)receiver;
        }
        else {
            this.receiver = null;
        }
        this.lastTentativeBurst = fakeBurst.propsList;
    }
    
    @Override
    public IManaBurst runBurstSimulation() {
        final EntityManaBurst fakeBurst = this.getBurst(true);
        fakeBurst.setScanBeam();
        fakeBurst.getCollidedTile(true);
        return fakeBurst;
    }
    
    public EntityManaBurst getBurst(final boolean fake) {
        final EntityManaBurst burst = new EntityManaBurst(this, fake);
        final boolean dreamwood = this.isDreamwood();
        final boolean ultra = this.isULTRA_SPREADER();
        final int maxMana = ultra ? 640 : (dreamwood ? 240 : 160);
        final int color = this.isRedstone() ? 16719904 : (dreamwood ? 16729540 : 2162464);
        final int ticksBeforeManaLoss = ultra ? 120 : (dreamwood ? 80 : 60);
        final float manaLossPerTick = ultra ? 20.0f : 4.0f;
        final float motionModifier = ultra ? 2.0f : (dreamwood ? 1.25f : 1.0f);
        final float gravity = 0.0f;
        final BurstProperties props = new BurstProperties(maxMana, ticksBeforeManaLoss, manaLossPerTick, gravity, motionModifier, color);
        final ItemStack lens = this.itemHandler.getStackInSlot(0);
        if (!lens.func_190926_b() && lens.func_77973_b() instanceof ILensEffect) {
            ((ILensEffect)lens.func_77973_b()).apply(lens, props);
        }
        burst.setSourceLens(lens);
        if (this.getCurrentMana() >= props.maxMana || fake) {
            if (this.mapmakerOverride) {
                burst.setColor(this.mmForcedColor);
                burst.setMana(this.mmForcedManaPayload);
                burst.setStartingMana(this.mmForcedManaPayload);
                burst.setMinManaLoss(this.mmForcedTicksBeforeManaLoss);
                burst.setManaLossPerTick(this.mmForcedManaLossPerTick);
                burst.setGravity(this.mmForcedGravity);
                burst.setMotion(burst.field_70159_w * this.mmForcedVelocityMultiplier, burst.field_70181_x * this.mmForcedVelocityMultiplier, burst.field_70179_y * this.mmForcedVelocityMultiplier);
            }
            else {
                burst.setColor(props.color);
                burst.setMana(props.maxMana);
                burst.setStartingMana(props.maxMana);
                burst.setMinManaLoss(props.ticksBeforeManaLoss);
                burst.setManaLossPerTick(props.manaLossPerTick);
                burst.setGravity(props.gravity);
                burst.setMotion(burst.field_70159_w * props.motionModifier, burst.field_70181_x * props.motionModifier, burst.field_70179_y * props.motionModifier);
            }
            return burst;
        }
        return null;
    }
    
    public ILensControl getLensController(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ILensControl) {
            final ILensControl control = (ILensControl)stack.func_77973_b();
            if (control.isControlLens(stack)) {
                return control;
            }
        }
        return null;
    }
    
    protected RayTraceResult raytraceFromEntity(final World worldIn, final EntityPlayer playerIn, final boolean useLiquids) {
        final float f = playerIn.field_70125_A;
        final float f2 = playerIn.field_70177_z;
        final double d0 = playerIn.field_70165_t;
        final double d2 = playerIn.field_70163_u + playerIn.func_70047_e();
        final double d3 = playerIn.field_70161_v;
        final Vec3d vec3d = new Vec3d(d0, d2, d3);
        final float f3 = MathHelper.func_76134_b(-f2 * 0.017453292f - 3.1415927f);
        final float f4 = MathHelper.func_76126_a(-f2 * 0.017453292f - 3.1415927f);
        final float f5 = -MathHelper.func_76134_b(-f * 0.017453292f);
        final float f6 = MathHelper.func_76126_a(-f * 0.017453292f);
        final float f7 = f4 * f5;
        final float f8 = f3 * f5;
        double d4 = 5.0;
        if (playerIn instanceof EntityPlayerMP) {
            d4 = ((EntityPlayerMP)playerIn).field_71134_c.getBlockReachDistance();
        }
        final Vec3d vec3d2 = vec3d.func_72441_c(f7 * d4, f6 * d4, f8 * d4);
        return worldIn.func_147447_a(vec3d, vec3d2, useLiquids, !useLiquids, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final String name = I18n.func_135052_a(new ItemStack(ModBlocks.spreader, 1, ((SpreaderVariant)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.SPREADER_VARIANT)).ordinal()).func_77977_a().replaceAll("tile.", "tile.botania:") + ".name", new Object[0]);
        final int color = this.isRedstone() ? 16711680 : (this.isDreamwood() ? 16711854 : 65280);
        HUDHandler.drawSimpleManaHUD(color, this.knownMana, this.getMaxMana(), name, res);
        final ItemStack lens = this.itemHandler.getStackInSlot(0);
        if (!lens.func_190926_b()) {
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            final String lensName = lens.func_82833_r();
            final int width = 16 + mc.field_71466_p.func_78256_a(lensName) / 2;
            final int x = res.func_78326_a() / 2 - width;
            final int y = res.func_78328_b() / 2 + 50;
            mc.field_71466_p.func_175063_a(lensName, (float)(x + 20), (float)(y + 5), color);
            RenderHelper.func_74520_c();
            mc.func_175599_af().func_180450_b(lens, x, y);
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179084_k();
        }
        if (this.receiver != null) {
            final TileEntity receiverTile = (TileEntity)this.receiver;
            final ItemStack recieverStack = new ItemStack(this.field_145850_b.func_180495_p(receiverTile.func_174877_v()).func_177230_c(), 1, receiverTile.func_145832_p());
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            if (!recieverStack.func_190926_b()) {
                final String stackName = recieverStack.func_82833_r();
                final int width2 = 16 + mc.field_71466_p.func_78256_a(stackName) / 2;
                final int x2 = res.func_78326_a() / 2 - width2;
                final int y2 = res.func_78328_b() / 2 + 30;
                mc.field_71466_p.func_175063_a(stackName, (float)(x2 + 20), (float)(y2 + 5), color);
                RenderHelper.func_74520_c();
                mc.func_175599_af().func_180450_b(recieverStack, x2, y2);
                RenderHelper.func_74518_a();
            }
            GlStateManager.func_179140_f();
            GlStateManager.func_179084_k();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void onClientDisplayTick() {
        if (this.field_145850_b != null) {
            final EntityManaBurst burst = this.getBurst(true);
            burst.getCollidedTile(false);
        }
    }
    
    @Override
    public float getManaYieldMultiplier(final IManaBurst burst) {
        return 1.0f;
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
            
            @Nonnull
            @Override
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ILens) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
        };
    }
    
    public void func_70296_d() {
        this.checkForReceiver();
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    public BlockPos getBinding() {
        if (this.receiver == null) {
            return null;
        }
        final TileEntity tile = (TileEntity)this.receiver;
        return tile.func_174877_v();
    }
    
    @Override
    public int getMaxMana() {
        return this.isULTRA_SPREADER() ? 6400 : 1000;
    }
    
    @Override
    public String getInputKey() {
        return this.inputKey;
    }
    
    @Override
    public String getOutputKey() {
        return "";
    }
    
    @Override
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        final Vector3 thisVec = Vector3.fromTileEntityCenter(this);
        Vector3 blockVec = new Vector3(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
        AxisAlignedBB axis = player.field_70170_p.func_180495_p(pos).func_185890_d((IBlockAccess)player.field_70170_p, pos);
        if (axis != null) {
            axis = axis.func_186670_a(pos);
        }
        else {
            axis = new AxisAlignedBB(pos, pos.func_177982_a(1, 1, 1));
        }
        if (!blockVec.isInside(axis)) {
            blockVec = new Vector3(axis.field_72340_a + (axis.field_72336_d - axis.field_72340_a) / 2.0, axis.field_72338_b + (axis.field_72337_e - axis.field_72338_b) / 2.0, axis.field_72339_c + (axis.field_72334_f - axis.field_72339_c) / 2.0);
        }
        final Vector3 diffVec = blockVec.subtract(thisVec);
        final Vector3 diffVec2D = new Vector3(diffVec.x, diffVec.z, 0.0);
        Vector3 rotVec = new Vector3(0.0, 1.0, 0.0);
        double angle = rotVec.angle(diffVec2D) / 3.141592653589793 * 180.0;
        if (blockVec.x < thisVec.x) {
            angle = -angle;
        }
        this.rotationX = (float)angle + 90.0f;
        rotVec = new Vector3(diffVec.x, 0.0, diffVec.z);
        angle = diffVec.angle(rotVec) * 180.0 / 3.141592653589793;
        if (blockVec.y < thisVec.y) {
            angle = -angle;
        }
        this.rotationY = (float)angle;
        this.checkForReceiver();
        return true;
    }
    
    @Override
    public void markDispatchable() {
    }
    
    @Override
    public float getRotationX() {
        return this.rotationX;
    }
    
    @Override
    public float getRotationY() {
        return this.rotationY;
    }
    
    @Override
    public void setRotationX(final float rot) {
        this.rotationX = rot;
    }
    
    @Override
    public void setRotationY(final float rot) {
        this.rotationY = rot;
    }
    
    public void func_189667_a(final Rotation rotationIn) {
        switch (rotationIn) {
            case CLOCKWISE_90: {
                this.rotationX += 270.0f;
                break;
            }
            case CLOCKWISE_180: {
                this.rotationX += 180.0f;
                break;
            }
            case COUNTERCLOCKWISE_90: {
                this.rotationX += 90.0f;
                break;
            }
        }
        if (this.rotationX >= 360.0f) {
            this.rotationX -= 360.0f;
        }
    }
    
    public void func_189668_a(final Mirror mirrorIn) {
        switch (mirrorIn) {
            case LEFT_RIGHT: {
                this.rotationX = 360.0f - this.rotationX;
                break;
            }
            case FRONT_BACK: {
                this.rotationX = 180.0f - this.rotationX;
                break;
            }
        }
        if (this.rotationX < 0.0f) {
            this.rotationX += 360.0f;
        }
    }
    
    @Override
    public void commitRedirection() {
        this.checkForReceiver();
    }
    
    @Override
    public void setCanShoot(final boolean canShoot) {
        this.canShootBurst = canShoot;
    }
    
    @Override
    public int getBurstParticleTick() {
        return this.burstParticleTick;
    }
    
    @Override
    public void setBurstParticleTick(final int i) {
        this.burstParticleTick = i;
    }
    
    @Override
    public int getLastBurstDeathTick() {
        return this.lastBurstDeathTick;
    }
    
    @Override
    public void setLastBurstDeathTick(final int i) {
        this.lastBurstDeathTick = i;
    }
    
    public void pingback(final IManaBurst burst, final UUID expectedIdentity) {
        if (this.getIdentifier().equals(expectedIdentity)) {
            this.pingbackTicks = 20;
            final Entity e = (Entity)burst;
            this.lastPingbackX = e.field_70165_t;
            this.lastPingbackY = e.field_70163_u;
            this.lastPingbackZ = e.field_70161_v;
            this.setCanShoot(false);
        }
    }
    
    public UUID getIdentifier() {
        if (this.identity == null) {
            this.identity = UUID.randomUUID();
        }
        return this.identity;
    }
    
    private UUID getIdentifierUnsafe() {
        return this.identity;
    }
}

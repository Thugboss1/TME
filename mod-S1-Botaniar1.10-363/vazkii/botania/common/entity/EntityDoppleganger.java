// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.init.Blocks;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.MovingSound;
import java.util.Arrays;
import com.google.common.collect.ImmutableList;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.client.audio.ISound;
import io.netty.buffer.ByteBuf;
import org.lwjgl.opengl.ARBShaderObjects;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import vazkii.botania.client.core.handler.BossBarHandler;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.util.text.TextComponentString;
import vazkii.botania.common.item.ModItems;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketRemoveEntityEffect;
import net.minecraft.world.WorldServer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.block.Block;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import vazkii.botania.common.advancements.DopplegangerNoArmorTrigger;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.PylonVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import vazkii.botania.common.Botania;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.BossInfo;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.lib.LibEntityNames;
import java.util.ArrayList;
import net.minecraft.world.World;
import vazkii.botania.api.internal.ShaderCallback;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Rectangle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.BossInfoServer;
import java.util.UUID;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import vazkii.botania.api.boss.IBotaniaBoss;
import net.minecraft.entity.EntityLiving;

public class EntityDoppleganger extends EntityLiving implements IBotaniaBoss, IEntityAdditionalSpawnData
{
    public static final float ARENA_RANGE = 12.0f;
    public static final int ARENA_HEIGHT = 5;
    private static final int SPAWN_TICKS = 160;
    private static final float MAX_HP = 320.0f;
    private static final int MOB_SPAWN_START_TICKS = 20;
    private static final int MOB_SPAWN_END_TICKS = 80;
    private static final int MOB_SPAWN_BASE_TICKS = 800;
    private static final int MOB_SPAWN_TICKS = 900;
    private static final int MOB_SPAWN_WAVES = 10;
    private static final int MOB_SPAWN_WAVE_TIME = 80;
    private static final String TAG_INVUL_TIME = "invulTime";
    private static final String TAG_AGGRO = "aggro";
    private static final String TAG_SOURCE_X = "sourceX";
    private static final String TAG_SOURCE_Y = "sourceY";
    private static final String TAG_SOURCE_Z = "sourcesZ";
    private static final String TAG_MOB_SPAWN_TICKS = "mobSpawnTicks";
    private static final String TAG_HARD_MODE = "hardMode";
    private static final String TAG_PLAYER_COUNT = "playerCount";
    private static final DataParameter<Integer> INVUL_TIME;
    private static final List<BlockPos> PYLON_LOCATIONS;
    private static final List<ResourceLocation> CHEATY_BLOCKS;
    private boolean spawnLandmines;
    private boolean spawnPixies;
    private boolean anyWithArmor;
    private boolean aggro;
    private int tpDelay;
    private int mobSpawnTicks;
    private int playerCount;
    private boolean hardMode;
    private BlockPos source;
    private final List<UUID> playersWhoAttacked;
    private final BossInfoServer bossInfo;
    private UUID bossInfoUUID;
    public EntityPlayer trueKiller;
    private static final int MAX_DAMAGE = 25;
    private static final int PLAYERS_AROUND_RADIUS = 15;
    @SideOnly(Side.CLIENT)
    private static Rectangle barRect;
    @SideOnly(Side.CLIENT)
    private static Rectangle hpBarRect;
    @SideOnly(Side.CLIENT)
    private ShaderCallback shaderCallback;
    
    public EntityDoppleganger(final World world) {
        super(world);
        this.spawnLandmines = false;
        this.spawnPixies = false;
        this.anyWithArmor = false;
        this.aggro = false;
        this.tpDelay = 0;
        this.mobSpawnTicks = 0;
        this.playerCount = 0;
        this.hardMode = false;
        this.source = BlockPos.field_177992_a;
        this.playersWhoAttacked = new ArrayList<UUID>();
        this.bossInfo = (BossInfoServer)new BossInfoServer((ITextComponent)new TextComponentTranslation("entity." + LibEntityNames.DOPPLEGANGER_REGISTRY + ".name", new Object[0]), BossInfo.Color.PINK, BossInfo.Overlay.PROGRESS).func_186743_c(true);
        this.bossInfoUUID = this.bossInfo.func_186737_d();
        this.trueKiller = null;
        this.func_70105_a(0.6f, 1.8f);
        this.field_70178_ae = true;
        this.field_70728_aV = 825;
        if (world.field_72995_K) {
            Botania.proxy.addBoss(this);
        }
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos p : EntityDoppleganger.PYLON_LOCATIONS) {
            mb.addComponent(p.func_177984_a(), ModBlocks.pylon.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PYLON_VARIANT, (Comparable)PylonVariant.GAIA));
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                mb.addComponent(new BeaconComponent(new BlockPos(i - 1, 0, j - 1)));
            }
        }
        mb.addComponent(new BeaconBeamComponent(new BlockPos(0, 1, 0)));
        mb.setRenderOffset(new BlockPos(0, -1, 0));
        return mb.makeSet();
    }
    
    public static boolean spawn(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final boolean hard) {
        if (!(world.func_175625_s(pos) instanceof TileEntityBeacon) || !isTruePlayer((Entity)player) || countGaiaGuardiansAround(world, pos) > 0) {
            return false;
        }
        if (world.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            if (!world.field_72995_K) {
                player.func_145747_a(new TextComponentTranslation("botaniamisc.peacefulNoob", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            return false;
        }
        final List<BlockPos> invalidPylonBlocks = checkPylons(world, pos);
        if (!invalidPylonBlocks.isEmpty()) {
            if (world.field_72995_K) {
                warnInvalidBlocks(invalidPylonBlocks);
            }
            else {
                player.func_145747_a(new TextComponentTranslation("botaniamisc.needsCatalysts", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            return false;
        }
        final List<BlockPos> invalidArenaBlocks = checkArena(world, pos);
        if (!invalidArenaBlocks.isEmpty()) {
            if (world.field_72995_K) {
                warnInvalidBlocks(invalidArenaBlocks);
            }
            else {
                PacketHandler.sendTo((EntityPlayerMP)player, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.ARENA_INDICATOR, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), new int[0]));
                player.func_145747_a(new TextComponentTranslation("botaniamisc.badArena", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            return false;
        }
        if (!world.field_72995_K) {
            stack.func_190918_g(1);
            final EntityDoppleganger e = new EntityDoppleganger(world);
            e.func_70107_b(pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 3), pos.func_177952_p() + 0.5);
            e.setInvulTime(160);
            e.func_70606_j(1.0f);
            e.source = pos;
            e.mobSpawnTicks = 900;
            e.hardMode = hard;
            final int playerCount = e.getPlayersAround().size();
            e.playerCount = playerCount;
            e.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)(320.0f * playerCount));
            if (hard) {
                e.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_188791_g).func_111128_a(15.0);
            }
            e.func_184185_a(SoundEvents.field_187525_aO, 10.0f, 0.1f);
            e.func_180482_a(world.func_175649_E(new BlockPos((Entity)e)), (IEntityLivingData)null);
            world.func_72838_d((Entity)e);
        }
        return true;
    }
    
    private static List<BlockPos> checkPylons(final World world, final BlockPos beaconPos) {
        final List<BlockPos> invalidPylonBlocks = new ArrayList<BlockPos>();
        for (final BlockPos coords : EntityDoppleganger.PYLON_LOCATIONS) {
            final BlockPos pos_ = beaconPos.func_177971_a((Vec3i)coords);
            final IBlockState state = world.func_180495_p(pos_);
            if (state.func_177230_c() != ModBlocks.pylon || state.func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT) != PylonVariant.GAIA) {
                invalidPylonBlocks.add(pos_);
            }
        }
        return invalidPylonBlocks;
    }
    
    private static List<BlockPos> checkArena(final World world, final BlockPos beaconPos) {
        final List<BlockPos> trippedPositions = new ArrayList<BlockPos>();
        for (int range = (int)Math.ceil(12.0), x = -range; x <= range; ++x) {
            for (int z = -range; z <= range; ++z) {
                if (Math.abs(x) != 4 || Math.abs(z) != 4) {
                    if (MathHelper.pointDistancePlane(x, z, 0.0, 0.0) <= 12.0f) {
                        boolean hasFloor = false;
                        for (int y = -2; y <= 5; ++y) {
                            if (x != 0 || y != 0 || z != 0) {
                                final BlockPos pos = beaconPos.func_177982_a(x, y, z);
                                final IBlockState state = world.func_180495_p(pos);
                                final boolean allowBlockHere = y < 0;
                                final boolean isBlockHere = state.func_185890_d((IBlockAccess)world, pos) != null;
                                if (allowBlockHere && isBlockHere) {
                                    hasFloor = true;
                                }
                                if (y == 0 && !hasFloor) {
                                    trippedPositions.add(pos.func_177977_b());
                                }
                                if (!allowBlockHere && isBlockHere && !BotaniaAPI.gaiaBreakBlacklist.contains(state.func_177230_c())) {
                                    trippedPositions.add(pos);
                                }
                            }
                        }
                    }
                }
            }
        }
        return trippedPositions;
    }
    
    private static void warnInvalidBlocks(final Iterable<BlockPos> invalidPositions) {
        Botania.proxy.setWispFXDepthTest(false);
        for (final BlockPos pos_ : invalidPositions) {
            Botania.proxy.wispFX(pos_.func_177958_n() + 0.5, pos_.func_177956_o() + 0.5, pos_.func_177952_p() + 0.5, 1.0f, 0.2f, 0.2f, 0.5f, 0.0f, 8.0f);
        }
        Botania.proxy.setWispFXDepthTest(true);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 18.0f));
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityDoppleganger.INVUL_TIME, (Object)0);
    }
    
    public int getInvulTime() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityDoppleganger.INVUL_TIME);
    }
    
    public BlockPos getSource() {
        return this.source;
    }
    
    public void setInvulTime(final int time) {
        this.field_70180_af.func_187227_b((DataParameter)EntityDoppleganger.INVUL_TIME, (Object)time);
    }
    
    public void func_70014_b(final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("invulTime", this.getInvulTime());
        cmp.func_74757_a("aggro", this.aggro);
        cmp.func_74768_a("mobSpawnTicks", this.mobSpawnTicks);
        cmp.func_74768_a("sourceX", this.source.func_177958_n());
        cmp.func_74768_a("sourceY", this.source.func_177956_o());
        cmp.func_74768_a("sourcesZ", this.source.func_177952_p());
        cmp.func_74757_a("hardMode", this.hardMode);
        cmp.func_74768_a("playerCount", this.playerCount);
    }
    
    public void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setInvulTime(cmp.func_74762_e("invulTime"));
        this.aggro = cmp.func_74767_n("aggro");
        this.mobSpawnTicks = cmp.func_74762_e("mobSpawnTicks");
        final int x = cmp.func_74762_e("sourceX");
        final int y = cmp.func_74762_e("sourceY");
        final int z = cmp.func_74762_e("sourcesZ");
        this.source = new BlockPos(x, y, z);
        this.hardMode = cmp.func_74767_n("hardMode");
        if (cmp.func_74764_b("playerCount")) {
            this.playerCount = cmp.func_74762_e("playerCount");
        }
        else {
            this.playerCount = 1;
        }
        if (this.func_145818_k_()) {
            this.bossInfo.func_186739_a(this.func_145748_c_());
        }
    }
    
    public void func_96094_a(@Nonnull final String name) {
        super.func_96094_a(name);
        this.bossInfo.func_186739_a(this.func_145748_c_());
    }
    
    public void func_70691_i(final float amount) {
        if (this.getInvulTime() == 0) {
            super.func_70691_i(amount);
        }
    }
    
    public void func_174812_G() {
        this.func_70606_j(0.0f);
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        final Entity entity = source.func_76346_g();
        if (!(entity instanceof EntityPlayer) || !isTruePlayer(entity) || this.getInvulTime() != 0) {
            return false;
        }
        if (MathHelper.pointDistancePlane(entity.field_70165_t, entity.field_70161_v, this.getSource().func_177958_n(), this.getSource().func_177952_p()) > 12.0f) {
            return false;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        if (!this.playersWhoAttacked.contains(player.func_110124_au())) {
            this.playersWhoAttacked.add(player.func_110124_au());
        }
        return super.func_70097_a(source, Math.min(amount, 25.0f));
    }
    
    public static boolean isTruePlayer(final Entity entity) {
        return !(entity instanceof FakePlayer) && entity instanceof EntityPlayer && entity.func_70089_S();
    }
    
    protected void func_70665_d(@Nonnull final DamageSource source, final float par2) {
        super.func_70665_d(source, par2);
        final Entity attacker = source.func_76364_f();
        if (attacker != null) {
            final Vector3 thisVector = Vector3.fromEntityCenter((Entity)this);
            final Vector3 playerVector = Vector3.fromEntityCenter(attacker);
            final Vector3 motionVector = thisVector.subtract(playerVector).normalize().multiply(0.75);
            if (this.func_110143_aJ() > 0.0f) {
                this.field_70159_w = -motionVector.x;
                this.field_70181_x = 0.5;
                this.field_70179_y = -motionVector.z;
                this.tpDelay = 4;
                this.spawnPixies = this.aggro;
            }
            this.aggro = true;
        }
    }
    
    public void func_70645_a(@Nonnull final DamageSource source) {
        super.func_70645_a(source);
        final EntityLivingBase entitylivingbase = this.func_94060_bK();
        if (entitylivingbase instanceof EntityPlayerMP && !this.anyWithArmor) {
            DopplegangerNoArmorTrigger.INSTANCE.trigger((EntityPlayerMP)entitylivingbase, this, source);
        }
        this.func_184185_a(SoundEvents.field_187539_bB, 20.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
        this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(320.0);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    public ResourceLocation func_184647_J() {
        return new ResourceLocation("botania", this.hardMode ? "gaia_guardian_2" : "gaia_guardian");
    }
    
    protected void func_184610_a(final boolean wasRecentlyHit, final int lootingModifier, @Nonnull final DamageSource source) {
        if (wasRecentlyHit && source.func_76346_g() instanceof EntityPlayer) {
            this.trueKiller = (EntityPlayer)source.func_76346_g();
        }
        super.func_82160_b(wasRecentlyHit, lootingModifier);
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            this.func_184201_a(slot, ItemStack.field_190927_a);
        }
        for (final UUID u : this.playersWhoAttacked) {
            final EntityPlayer player = this.field_70170_p.func_152378_a(u);
            if (player == null) {
                continue;
            }
            final EntityPlayer saveLastAttacker = this.field_70717_bb;
            final double savePosX = this.field_70165_t;
            final double savePosY = this.field_70163_u;
            final double savePosZ = this.field_70161_v;
            this.field_70717_bb = player;
            this.field_70165_t = player.field_70165_t;
            this.field_70163_u = player.field_70163_u;
            this.field_70161_v = player.field_70161_v;
            super.func_184610_a(wasRecentlyHit, lootingModifier, DamageSource.func_76365_a(player));
            this.field_70165_t = savePosX;
            this.field_70163_u = savePosY;
            this.field_70161_v = savePosZ;
            this.field_70717_bb = saveLastAttacker;
        }
        this.trueKiller = null;
    }
    
    public void func_70106_y() {
        if (this.field_70170_p.field_72995_K) {
            Botania.proxy.removeBoss(this);
        }
        super.func_70106_y();
    }
    
    public List<EntityPlayer> getPlayersAround() {
        return this.field_70170_p.func_175647_a((Class)EntityPlayer.class, new AxisAlignedBB(this.source.func_177958_n() + 0.5 - 15.0, this.source.func_177956_o() + 0.5 - 15.0, this.source.func_177952_p() + 0.5 - 15.0, this.source.func_177958_n() + 0.5 + 15.0, this.source.func_177956_o() + 0.5 + 15.0, this.source.func_177952_p() + 0.5 + 15.0), EntityDoppleganger::isTruePlayer);
    }
    
    private static int countGaiaGuardiansAround(final World world, final BlockPos source) {
        final float range = 15.0f;
        final List<EntityDoppleganger> entities = world.func_175647_a((Class)EntityDoppleganger.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range), EntitySelectors.field_94557_a);
        return entities.size();
    }
    
    private void particles() {
        for (int i = 0; i < 360; i += 8) {
            final float r = 0.6f;
            final float g = 0.0f;
            final float b = 0.2f;
            final float m = 0.15f;
            final float mv = 0.35f;
            final float rad = i * 3.1415927f / 180.0f;
            final double x = this.source.func_177958_n() + 0.5 - Math.cos(rad) * 12.0;
            final double y = this.source.func_177956_o() + 0.5;
            final double z = this.source.func_177952_p() + 0.5 - Math.sin(rad) * 12.0;
            Botania.proxy.wispFX(x, y, z, r, g, b, 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * mv, (float)(Math.random() - 0.5) * m);
        }
        if (this.getInvulTime() > 10) {
            final Vector3 pos = Vector3.fromEntityCenter((Entity)this).subtract(new Vector3(0.0, 0.2, 0.0));
            for (final BlockPos arr : EntityDoppleganger.PYLON_LOCATIONS) {
                final Vector3 pylonPos = new Vector3(this.source.func_177958_n() + arr.func_177958_n(), this.source.func_177956_o() + arr.func_177956_o(), this.source.func_177952_p() + arr.func_177952_p());
                double worldTime = this.field_70173_aa;
                worldTime /= 5.0;
                final float rad = 0.75f + (float)Math.random() * 0.05f;
                final double xp = pylonPos.x + 0.5 + Math.cos(worldTime) * rad;
                final double zp = pylonPos.z + 0.5 + Math.sin(worldTime) * rad;
                final Vector3 partPos = new Vector3(xp, pylonPos.y, zp);
                final Vector3 mot = pos.subtract(partPos).multiply(0.04);
                final float r2 = 0.7f + (float)Math.random() * 0.3f;
                final float g2 = (float)Math.random() * 0.3f;
                final float b2 = 0.7f + (float)Math.random() * 0.3f;
                Botania.proxy.wispFX(partPos.x, partPos.y, partPos.z, r2, g2, b2, 0.25f + (float)Math.random() * 0.1f, -0.075f - (float)Math.random() * 0.015f);
                Botania.proxy.wispFX(partPos.x, partPos.y, partPos.z, r2, g2, b2, 0.4f, (float)mot.x, (float)mot.y, (float)mot.z);
            }
        }
    }
    
    private void smashBlocksAround(final int centerX, final int centerY, final int centerZ, final int radius) {
        for (int dx = -radius; dx <= radius; ++dx) {
            for (int dy = -radius; dy <= radius + 1; ++dy) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    final int x = centerX + dx;
                    final int y = centerY + dy;
                    final int z = centerZ + dz;
                    final BlockPos pos = new BlockPos(x, y, z);
                    final IBlockState state = this.field_70170_p.func_180495_p(pos);
                    final Block block = state.func_177230_c();
                    if (state.func_185887_b(this.field_70170_p, pos) != -1.0f) {
                        if (EntityDoppleganger.CHEATY_BLOCKS.contains(block.getRegistryName())) {
                            this.field_70170_p.func_175655_b(pos, true);
                        }
                        else if (!BotaniaAPI.gaiaBreakBlacklist.contains(block)) {
                            if (y >= this.source.func_177956_o()) {
                                if (Math.abs(this.source.func_177958_n() - x) != 4 || Math.abs(this.source.func_177952_p() - z) != 4) {
                                    this.field_70170_p.func_175655_b(pos, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void clearPotions(final EntityPlayer player) {
        final int posXInt = net.minecraft.util.math.MathHelper.func_76128_c(this.field_70165_t);
        final int posZInt = net.minecraft.util.math.MathHelper.func_76128_c(this.field_70161_v);
        final List<Potion> potionsToRemove = player.func_70651_bq().stream().filter(effect -> effect.func_76459_b() < 160 && effect.func_82720_e() && !effect.func_188419_a().func_76398_f()).map((Function<? super Object, ?>)PotionEffect::func_188419_a).distinct().collect((Collector<? super Object, ?, List<Potion>>)Collectors.toList());
        potionsToRemove.forEach(potion -> {
            player.func_184589_d(potion);
            final PlayerChunkMapEntry entry = ((WorldServer)this.field_70170_p).func_184164_w().func_187301_b(posXInt >> 4, posZInt >> 4);
            if (entry != null) {
                entry.func_187267_a((Packet)new SPacketRemoveEntityEffect(player.func_145782_y(), potion));
            }
        });
    }
    
    private void keepInsideArena(final EntityPlayer player) {
        if (MathHelper.pointDistanceSpace(player.field_70165_t, player.field_70163_u, player.field_70161_v, this.source.func_177958_n() + 0.5, this.source.func_177956_o() + 0.5, this.source.func_177952_p() + 0.5) >= 12.0f) {
            final Vector3 sourceVector = new Vector3(this.source.func_177958_n() + 0.5, this.source.func_177956_o() + 0.5, this.source.func_177952_p() + 0.5);
            final Vector3 playerVector = Vector3.fromEntityCenter((Entity)player);
            final Vector3 motion = sourceVector.subtract(playerVector).normalize();
            player.field_70159_w = motion.x;
            player.field_70181_x = 0.2;
            player.field_70179_y = motion.z;
            player.field_70133_I = true;
        }
    }
    
    private void spawnMobs(final List<EntityPlayer> players) {
        for (int pl = 0; pl < this.playerCount; ++pl) {
            for (int i = 0; i < 3 + this.field_70170_p.field_73012_v.nextInt(2); ++i) {
                EntityLiving entity = null;
                switch (this.field_70170_p.field_73012_v.nextInt(2)) {
                    case 0: {
                        entity = (EntityLiving)new EntityZombie(this.field_70170_p);
                        if (this.field_70170_p.field_73012_v.nextInt(this.hardMode ? 3 : 12) == 0) {
                            entity = (EntityLiving)new EntityWitch(this.field_70170_p);
                            break;
                        }
                        break;
                    }
                    case 1: {
                        entity = (EntityLiving)new EntitySkeleton(this.field_70170_p);
                        if (this.field_70170_p.field_73012_v.nextInt(8) == 0) {
                            entity = (EntityLiving)new EntityWitherSkeleton(this.field_70170_p);
                            break;
                        }
                        break;
                    }
                    case 3: {
                        if (!players.isEmpty()) {
                            for (int j = 0; j < 1 + this.field_70170_p.field_73012_v.nextInt(this.hardMode ? 8 : 5); ++j) {
                                final EntityPixie pixie = new EntityPixie(this.field_70170_p);
                                pixie.setProps((EntityLivingBase)players.get(this.field_70146_Z.nextInt(players.size())), (EntityLivingBase)this, 1, 8.0f);
                                pixie.func_70107_b(this.field_70165_t + this.field_70130_N / 2.0f, this.field_70163_u + 2.0, this.field_70161_v + this.field_70130_N / 2.0f);
                                pixie.func_180482_a(this.field_70170_p.func_175649_E(new BlockPos((Entity)pixie)), (IEntityLivingData)null);
                                this.field_70170_p.func_72838_d((Entity)pixie);
                            }
                            break;
                        }
                        break;
                    }
                }
                if (entity != null) {
                    if (!entity.func_70045_F()) {
                        entity.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 600, 0));
                    }
                    final float range = 6.0f;
                    entity.func_70107_b(this.field_70165_t + 0.5 + Math.random() * range - range / 2.0f, this.field_70163_u - 1.0, this.field_70161_v + 0.5 + Math.random() * range - range / 2.0f);
                    entity.func_180482_a(this.field_70170_p.func_175649_E(new BlockPos((Entity)entity)), (IEntityLivingData)null);
                    if (entity instanceof EntityWitherSkeleton && this.hardMode) {
                        entity.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack(ModItems.elementiumSword));
                    }
                    this.field_70170_p.func_72838_d((Entity)entity);
                }
            }
        }
    }
    
    private void punish() {
        final List<EntityPlayer> players = this.getPlayersAround();
        int size = 0;
        for (final EntityPlayer player : players) {
            if (player.func_193076_bZ().get(MobEffects.field_76441_p) == null) {
                ++size;
            }
        }
        if (size > this.playerCount) {
            for (final EntityPlayer player : players) {
                player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "\u041b\u044e\u0434\u0435\u0439 \u0441\u0442\u0430\u043b\u043e \u0431\u043e\u043b\u044c\u0448\u0435, \u0447\u0435\u043c \u0431\u044b\u043b\u043e, \u043a\u043e\u0433\u0434\u0430 \u043f\u0440\u0438\u0437\u0432\u0430\u043b\u0438 \u0431\u043e\u0441\u0441\u0430. \u042d\u0442\u043e \u043d\u0435\u0437\u0430\u043a\u043e\u043d\u043d\u043e!"));
            }
            this.func_70106_y();
        }
        if (size < this.playerCount) {
            for (final EntityPlayer player : players) {
                player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "\u041b\u044e\u0434\u0435\u0439 \u0441\u0442\u0430\u043b\u043e \u043c\u0435\u043d\u044c\u0448\u0435, \u0447\u0435\u043c \u0431\u044b\u043b\u043e, \u043a\u043e\u0433\u0434\u0430 \u043f\u0440\u0438\u0437\u0432\u0430\u043b\u0438 \u0431\u043e\u0441\u0441\u0430. \u042d\u0442\u043e \u043d\u0435\u0437\u0430\u043a\u043e\u043d\u043d\u043e!"));
            }
            this.func_70106_y();
        }
    }
    
    public void func_70636_d() {
        super.func_70636_d();
        if (!this.func_70089_S()) {
            return;
        }
        if (!this.func_130014_f_().field_72995_K) {
            this.punish();
        }
        final int invul = this.getInvulTime();
        if (this.field_70170_p.field_72995_K) {
            this.particles();
            final EntityPlayer player = Botania.proxy.getClientPlayer();
            if (this.getPlayersAround().contains(player)) {
                final PlayerCapabilities field_71075_bZ = player.field_71075_bZ;
                field_71075_bZ.field_75100_b &= player.field_71075_bZ.field_75098_d;
            }
            return;
        }
        this.bossInfo.func_186735_a(this.func_110143_aJ() / this.func_110138_aP());
        if (this.func_184218_aH()) {
            this.func_184210_p();
        }
        if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
        }
        this.smashBlocksAround(net.minecraft.util.math.MathHelper.func_76128_c(this.field_70165_t), net.minecraft.util.math.MathHelper.func_76128_c(this.field_70163_u), net.minecraft.util.math.MathHelper.func_76128_c(this.field_70161_v), 1);
        final List<EntityPlayer> players = this.getPlayersAround();
        if (players.isEmpty() && !this.field_70170_p.field_73010_i.isEmpty()) {
            this.func_70106_y();
        }
        else {
            for (final EntityPlayer player2 : players) {
                for (final EntityEquipmentSlot e : EntityEquipmentSlot.values()) {
                    if (e.func_188453_a() == EntityEquipmentSlot.Type.ARMOR && !player2.func_184582_a(e).func_190926_b()) {
                        this.anyWithArmor = true;
                        break;
                    }
                }
                if (player2.func_70608_bn()) {
                    player2.func_70999_a(true, true, false);
                }
                this.clearPotions(player2);
                this.keepInsideArena(player2);
                final PlayerCapabilities field_71075_bZ2 = player2.field_71075_bZ;
                field_71075_bZ2.field_75100_b &= player2.field_71075_bZ.field_75098_d;
            }
        }
        if (this.field_70128_L) {
            return;
        }
        boolean spawnMissiles = this.hardMode && this.field_70173_aa % 15 < 4;
        if (invul > 0 && this.mobSpawnTicks == 900) {
            if (invul < 160 && invul > 80 && this.field_70170_p.field_73012_v.nextInt(160 - invul + 1) == 0) {
                for (int i = 0; i < 2; ++i) {
                    this.func_70656_aK();
                }
            }
            this.func_70606_j(this.func_110143_aJ() + (this.func_110138_aP() - 1.0f) / 160.0f);
            this.setInvulTime(invul - 1);
            this.field_70181_x = 0.0;
        }
        else if (this.aggro) {
            final boolean dying = this.func_110143_aJ() / this.func_110138_aP() < 0.2;
            if (dying && this.mobSpawnTicks > 0) {
                this.field_70159_w = 0.0;
                this.field_70181_x = 0.0;
                this.field_70179_y = 0.0;
                final int reverseTicks = 900 - this.mobSpawnTicks;
                if (reverseTicks < 20) {
                    this.field_70181_x = 0.2;
                    this.setInvulTime(invul + 1);
                }
                if (reverseTicks > 40 && this.mobSpawnTicks > 80 && this.mobSpawnTicks % 80 == 0) {
                    this.spawnMobs(players);
                    if (this.hardMode && this.field_70173_aa % 3 < 2) {
                        for (int j = 0; j < this.playerCount; ++j) {
                            this.spawnMissile();
                        }
                        spawnMissiles = false;
                    }
                }
                --this.mobSpawnTicks;
                this.tpDelay = 10;
            }
            else if (this.tpDelay > 0) {
                if (invul > 0) {
                    this.setInvulTime(invul - 1);
                }
                --this.tpDelay;
                if (this.tpDelay == 0 && this.func_110143_aJ() > 0.0f) {
                    this.teleportRandomly();
                    if (this.spawnLandmines && !players.isEmpty()) {
                        for (int count = (dying && this.hardMode) ? 7 : 6, j = 0; j < count; ++j) {
                            final int x = this.source.func_177958_n() - 10 + this.field_70146_Z.nextInt(20);
                            final int y = (int)players.get(this.field_70146_Z.nextInt(players.size())).field_70163_u;
                            final int z = this.source.func_177952_p() - 10 + this.field_70146_Z.nextInt(20);
                            final EntityMagicLandmine landmine = new EntityMagicLandmine(this.field_70170_p);
                            landmine.func_70107_b(x + 0.5, (double)y, z + 0.5);
                            landmine.summoner = this;
                            this.field_70170_p.func_72838_d((Entity)landmine);
                        }
                    }
                    if (!players.isEmpty()) {
                        for (int pl = 0; pl < this.playerCount; ++pl) {
                            for (int j = 0; j < (this.spawnPixies ? this.field_70170_p.field_73012_v.nextInt(this.hardMode ? 6 : 3) : 1); ++j) {
                                final EntityPixie pixie = new EntityPixie(this.field_70170_p);
                                pixie.setProps((EntityLivingBase)players.get(this.field_70146_Z.nextInt(players.size())), (EntityLivingBase)this, 1, 8.0f);
                                pixie.func_70107_b(this.field_70165_t + this.field_70130_N / 2.0f, this.field_70163_u + 2.0, this.field_70161_v + this.field_70130_N / 2.0f);
                                pixie.func_180482_a(this.field_70170_p.func_175649_E(new BlockPos((Entity)pixie)), (IEntityLivingData)null);
                                this.field_70170_p.func_72838_d((Entity)pixie);
                            }
                        }
                    }
                    this.tpDelay = (this.hardMode ? (dying ? 35 : 45) : (dying ? 40 : 60));
                    this.spawnLandmines = true;
                    this.spawnPixies = false;
                }
            }
            if (spawnMissiles) {
                this.spawnMissile();
            }
        }
        else if (!players.isEmpty()) {
            this.func_70665_d(DamageSource.func_76365_a((EntityPlayer)players.get(0)), 0.0f);
        }
    }
    
    public boolean func_184222_aU() {
        return false;
    }
    
    public void func_184178_b(final EntityPlayerMP player) {
        super.func_184178_b(player);
        this.bossInfo.func_186760_a(player);
    }
    
    public void func_184203_c(final EntityPlayerMP player) {
        super.func_184203_c(player);
        this.bossInfo.func_186761_b(player);
    }
    
    protected void func_85033_bc() {
        if (this.getInvulTime() == 0) {
            super.func_85033_bc();
        }
    }
    
    public boolean func_70104_M() {
        return super.func_70104_M() && this.getInvulTime() == 0;
    }
    
    private void spawnMissile() {
        final EntityMagicMissile missile = new EntityMagicMissile((EntityLivingBase)this, true);
        missile.func_70107_b(this.field_70165_t + (Math.random() - 0.05), this.field_70163_u + 2.4 + (Math.random() - 0.05), this.field_70161_v + (Math.random() - 0.05));
        if (missile.findTarget()) {
            this.func_184185_a(ModSounds.missile, 0.6f, 0.8f + (float)Math.random() * 0.2f);
            this.field_70170_p.func_72838_d((Entity)missile);
        }
    }
    
    private void teleportRandomly() {
        final double oldX = this.field_70165_t;
        final double oldY = this.field_70163_u;
        final double oldZ = this.field_70161_v;
        double newY = this.source.func_177956_o();
        int tries = 0;
        double newX;
        double newZ;
        do {
            newX = this.source.func_177958_n() + (this.field_70146_Z.nextDouble() - 0.5) * 12.0;
            newZ = this.source.func_177952_p() + (this.field_70146_Z.nextDouble() - 0.5) * 12.0;
        } while (++tries < 50 && MathHelper.pointDistanceSpace(newX, newY, newZ, this.source.func_177958_n(), this.source.func_177956_o(), this.source.func_177952_p()) > 12.0f);
        if (tries == 50) {
            newX = this.source.func_177958_n() + 0.5;
            newY = this.source.func_177956_o() + 1.6;
            newZ = this.source.func_177952_p() + 0.5;
        }
        final BlockPos tentativeFloorPos = new BlockPos(newX, newY - 1.0, newZ);
        if (this.field_70170_p.func_180495_p(tentativeFloorPos).func_185890_d((IBlockAccess)this.field_70170_p, tentativeFloorPos) == null) {
            --newY;
        }
        this.func_70634_a(newX, newY, newZ);
        this.field_70170_p.func_184148_a((EntityPlayer)null, oldX, oldY, oldZ, SoundEvents.field_187534_aX, this.func_184176_by(), 1.0f, 1.0f);
        this.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
        final Random random = this.func_70681_au();
        for (int particleCount = 128, i = 0; i < particleCount; ++i) {
            final double progress = i / (double)(particleCount - 1);
            final float vx = (random.nextFloat() - 0.5f) * 0.2f;
            final float vy = (random.nextFloat() - 0.5f) * 0.2f;
            final float vz = (random.nextFloat() - 0.5f) * 0.2f;
            final double px = oldX + (newX - oldX) * progress + (random.nextDouble() - 0.5) * this.field_70130_N * 2.0;
            final double py = oldY + (newY - oldY) * progress + random.nextDouble() * this.field_70131_O;
            final double pz = oldZ + (newZ - oldZ) * progress + (random.nextDouble() - 0.5) * this.field_70130_N * 2.0;
            this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, px, py, pz, (double)vx, (double)vy, (double)vz, new int[0]);
        }
        final Vec3d oldPosVec = new Vec3d(oldX, oldY + this.field_70131_O / 2.0f, oldZ);
        final Vec3d newPosVec = new Vec3d(newX, newY + this.field_70131_O / 2.0f, newZ);
        if (oldPosVec.func_72436_e(newPosVec) > 1.0) {
            for (final EntityPlayer player : this.getPlayersAround()) {
                final RayTraceResult rtr = player.func_174813_aQ().func_186662_g(0.25).func_72327_a(oldPosVec, newPosVec);
                if (rtr != null) {
                    player.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 6.0f);
                }
            }
            final int breakSteps = (int)oldPosVec.func_72438_d(newPosVec);
            if (breakSteps >= 2) {
                for (int j = 0; j < breakSteps; ++j) {
                    final float progress2 = j / (float)(breakSteps - 1);
                    final int breakX = net.minecraft.util.math.MathHelper.func_76128_c(oldX + (newX - oldX) * progress2);
                    final int breakY = net.minecraft.util.math.MathHelper.func_76128_c(oldY + (newY - oldY) * progress2);
                    final int breakZ = net.minecraft.util.math.MathHelper.func_76128_c(oldZ + (newZ - oldZ) * progress2);
                    this.smashBlocksAround(breakX, breakY, breakZ, 1);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBossBarTexture() {
        return BossBarHandler.defaultBossBar;
    }
    
    @SideOnly(Side.CLIENT)
    public Rectangle getBossBarTextureRect() {
        if (EntityDoppleganger.barRect == null) {
            EntityDoppleganger.barRect = new Rectangle(0, 0, 185, 15);
        }
        return EntityDoppleganger.barRect;
    }
    
    @SideOnly(Side.CLIENT)
    public Rectangle getBossBarHPTextureRect() {
        if (EntityDoppleganger.hpBarRect == null) {
            EntityDoppleganger.hpBarRect = new Rectangle(0, EntityDoppleganger.barRect.y + EntityDoppleganger.barRect.height, 181, 7);
        }
        return EntityDoppleganger.hpBarRect;
    }
    
    @SideOnly(Side.CLIENT)
    public int bossBarRenderCallback(final ScaledResolution res, final int x, final int y) {
        GlStateManager.func_179094_E();
        final int px = x + 160;
        final int py = y + 12;
        final Minecraft mc = Minecraft.func_71410_x();
        final ItemStack stack = new ItemStack(Items.field_151144_bL, 1, 3);
        mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        mc.func_175599_af().func_175042_a(stack, px, py);
        RenderHelper.func_74518_a();
        final boolean unicode = mc.field_71466_p.func_82883_a();
        mc.field_71466_p.func_78264_a(true);
        mc.field_71466_p.func_175063_a("" + this.playerCount, (float)(px + 15), (float)(py + 4), 16777215);
        mc.field_71466_p.func_78264_a(unicode);
        GlStateManager.func_179121_F();
        return 5;
    }
    
    public UUID getBossInfoUuid() {
        return this.bossInfoUUID;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBossBarShaderProgram(final boolean background) {
        return background ? 0 : ShaderHelper.dopplegangerBar;
    }
    
    @SideOnly(Side.CLIENT)
    public ShaderCallback getBossBarShaderCallback(final boolean background, final int shader) {
        if (this.shaderCallback == null) {
            this.shaderCallback = (shader1 -> {
                final int grainIntensityUniform = ARBShaderObjects.glGetUniformLocationARB(shader1, (CharSequence)"grainIntensity");
                final int hpFractUniform = ARBShaderObjects.glGetUniformLocationARB(shader1, (CharSequence)"hpFract");
                final float time = (float)this.getInvulTime();
                float max;
                if (time > 20.0f) {
                    max = 1.0f;
                }
                else {
                    max = Math.max(this.hardMode ? 0.5f : 0.0f, time / 20.0f);
                }
                final float grainIntensity = max;
                ARBShaderObjects.glUniform1fARB(grainIntensityUniform, grainIntensity);
                ARBShaderObjects.glUniform1fARB(hpFractUniform, this.func_110143_aJ() / this.func_110138_aP());
                return;
            });
        }
        return background ? null : this.shaderCallback;
    }
    
    public void writeSpawnData(final ByteBuf buffer) {
        buffer.writeInt(this.playerCount);
        buffer.writeBoolean(this.hardMode);
        buffer.writeLong(this.source.func_177986_g());
        buffer.writeLong(this.bossInfoUUID.getMostSignificantBits());
        buffer.writeLong(this.bossInfoUUID.getLeastSignificantBits());
    }
    
    @SideOnly(Side.CLIENT)
    public void readSpawnData(final ByteBuf additionalData) {
        this.playerCount = additionalData.readInt();
        this.hardMode = additionalData.readBoolean();
        this.source = BlockPos.func_177969_a(additionalData.readLong());
        final long msb = additionalData.readLong();
        final long lsb = additionalData.readLong();
        this.bossInfoUUID = new UUID(msb, lsb);
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)new DopplegangerMusic(this));
    }
    
    static {
        INVUL_TIME = EntityDataManager.func_187226_a((Class)EntityDoppleganger.class, DataSerializers.field_187192_b);
        PYLON_LOCATIONS = (List)ImmutableList.of((Object)new BlockPos(4, 1, 4), (Object)new BlockPos(4, 1, -4), (Object)new BlockPos(-4, 1, 4), (Object)new BlockPos(-4, 1, -4));
        CHEATY_BLOCKS = Arrays.asList(new ResourceLocation("openblocks", "beartrap"), new ResourceLocation("thaumictinkerer", "magnet"));
    }
    
    @SideOnly(Side.CLIENT)
    private static class DopplegangerMusic extends MovingSound
    {
        private final EntityDoppleganger guardian;
        
        public DopplegangerMusic(final EntityDoppleganger guardian) {
            super(guardian.hardMode ? ModSounds.gaiaMusic2 : ModSounds.gaiaMusic1, SoundCategory.RECORDS);
            this.guardian = guardian;
            this.field_147660_d = (float)guardian.getSource().func_177958_n();
            this.field_147661_e = (float)guardian.getSource().func_177956_o();
            this.field_147658_f = (float)guardian.getSource().func_177952_p();
            this.field_147659_g = true;
        }
        
        public void func_73660_a() {
            if (!this.guardian.func_70089_S()) {
                this.field_147668_j = true;
            }
        }
    }
    
    private static class BeaconComponent extends MultiblockComponent
    {
        public BeaconComponent(final BlockPos relPos) {
            super(relPos, Blocks.field_150339_S.func_176223_P());
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return world.func_180495_p(pos).func_177230_c().isBeaconBase((IBlockAccess)world, pos, pos.func_177971_a((Vec3i)new BlockPos(-this.relPos.func_177958_n(), -this.relPos.func_177956_o(), -this.relPos.func_177952_p())));
        }
    }
    
    private static class BeaconBeamComponent extends MultiblockComponent
    {
        public BeaconBeamComponent(final BlockPos relPos) {
            super(relPos, Blocks.field_150461_bJ.func_176223_P());
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return world.func_175625_s(pos) instanceof TileEntityBeacon;
        }
    }
}

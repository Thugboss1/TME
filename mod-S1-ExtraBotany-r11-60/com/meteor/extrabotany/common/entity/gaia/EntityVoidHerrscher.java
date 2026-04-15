// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.MovingSound;
import java.util.Arrays;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.audio.ISound;
import io.netty.buffer.ByteBuf;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import vazkii.botania.client.core.handler.BossBarHandler;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketRemoveEntityEffect;
import net.minecraft.world.WorldServer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.potion.Potion;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumParticleTypes;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import java.util.Random;
import com.meteor.extrabotany.common.core.handler.ModSounds;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntitySubspace;
import net.minecraft.entity.IProjectile;
import com.meteor.extrabotany.api.entity.IBossProjectile;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.init.MobEffects;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.block.Block;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.state.enums.PylonVariant;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.math.Vec3i;
import java.util.Iterator;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.SharedMonsterAttributes;
import com.meteor.extrabotany.common.item.ItemMaterial;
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
import vazkii.botania.common.Botania;
import com.meteor.extrabotany.common.core.handler.PersistentVariableHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.BossInfo;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import com.google.common.collect.ImmutableSet;
import vazkii.botania.api.internal.ShaderCallback;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.BossInfoServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Rectangle;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import com.meteor.extrabotany.api.entity.IEntityWithShield;
import vazkii.botania.api.boss.IBotaniaBoss;
import net.minecraft.entity.EntityCreature;

public class EntityVoidHerrscher extends EntityCreature implements IBotaniaBoss, IEntityWithShield, IEntityAdditionalSpawnData
{
    public static final float ARENA_RANGE = 15.0f;
    private static final int SPAWN_TICKS = 160;
    private static final float MAX_HP = 400.0f;
    private static final String TAG_INVUL_TIME = "invulTime";
    private static final String TAG_AGGRO = "aggro";
    private static final String TAG_SOURCE_X = "sourceX";
    private static final String TAG_SOURCE_Y = "sourceY";
    private static final String TAG_SOURCE_Z = "sourcesZ";
    private static final String TAG_PLAYER_COUNT = "playerCount";
    private static final String TAG_RANKII = "rank2";
    private static final String TAG_RANKIII = "rank3";
    private static final String TAG_SHIELD = "shield";
    private static final String TAG_HARDCORE = "hardcore";
    private static final String TAG_SHIELDS = "shields";
    private static final String TAG_DAMAGETAKEN = "damagetaken";
    private static final DataParameter<Float> DAMAGE_TAKEN;
    private static final DataParameter<Integer> INVUL_TIME;
    private static final DataParameter<Integer> SHIELD;
    private static final DataParameter<Integer> SHIELDS;
    private static final DataParameter<Integer> PLAYER_COUNT;
    private static final DataParameter<BlockPos> SOURCE;
    private static final DataParameter<Optional<UUID>> BOSSINFO_ID;
    private static final DataParameter<Boolean> RANKII;
    private static final DataParameter<Boolean> RANKIII;
    private static final DataParameter<Boolean> HARDCORE;
    private static final BlockPos[] PYLON_LOCATIONS;
    private static final BlockPos[] MINION_LOCATIONS;
    private static final List<ResourceLocation> CHEATY_BLOCKS;
    public static int rot;
    @SideOnly(Side.CLIENT)
    private static Rectangle barRect;
    @SideOnly(Side.CLIENT)
    private static Rectangle hpBarRect;
    public final List<UUID> playersWhoAttacked;
    private final BossInfoServer bossInfo;
    public EntityPlayer trueKiller;
    private UUID bossInfoUUID;
    private int playerCount;
    private boolean hardMode;
    private BlockPos source;
    private boolean aggro;
    private int tpDelay;
    private int cd;
    private int dodgecd;
    private int skillType;
    private int supportcd;
    private final List<String> contributorlist;
    private boolean quickkill;
    @SideOnly(Side.CLIENT)
    private ShaderCallback shaderCallback;
    private static final ImmutableSet<DamageSource> sources;
    
    public EntityVoidHerrscher(final World world) {
        super(world);
        this.playersWhoAttacked = new ArrayList<UUID>();
        this.bossInfo = (BossInfoServer)new BossInfoServer((ITextComponent)new TextComponentTranslation("entity.extrabotany:voidherrscher.name", new Object[0]), BossInfo.Color.YELLOW, BossInfo.Overlay.PROGRESS).func_186743_c(true);
        this.trueKiller = null;
        this.bossInfoUUID = this.bossInfo.func_186737_d();
        this.playerCount = 0;
        this.hardMode = false;
        this.source = BlockPos.field_177992_a;
        this.aggro = false;
        this.tpDelay = 0;
        this.cd = 200;
        this.dodgecd = 300;
        this.skillType = 0;
        this.supportcd = 300;
        this.contributorlist = PersistentVariableHandler.contributors;
        this.quickkill = true;
        this.func_70105_a(0.6f, 1.8f);
        this.field_70178_ae = true;
        this.field_70728_aV = 1725;
        if (world.field_72995_K) {
            Botania.proxy.addBoss((IBotaniaBoss)this);
        }
    }
    
    private static boolean check(final EntityPlayer player) {
        if (player.func_184812_l_()) {
            return true;
        }
        if (!match(player.func_184614_ca())) {
            return false;
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackAt = player.field_71071_by.func_70301_a(i);
            if (!match(stackAt)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean match(final ItemStack stack) {
        final String m = stack.func_77973_b().getRegistryName().toString();
        return m.contains("botania") || m.contains("extrabotany") || m.contains("minecraft");
    }
    
    public static boolean spawn(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final boolean hard) {
        if (!(world.func_175625_s(pos) instanceof TileEntityBeacon) || !isTruePlayer((Entity)player) || getGaiaGuardiansAround(world, pos) > 0) {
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
                PacketHandler.sendTo((EntityPlayerMP)player, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.ARENA_INDICATOR, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new int[0]));
                player.func_145747_a(new TextComponentTranslation("botaniamisc.badArena", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            return false;
        }
        if (!check(player)) {
            if (world.field_72995_K) {
                player.func_145747_a(new TextComponentTranslation("botaniamisc.illegalInventory", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            return false;
        }
        if (!world.field_72995_K) {
            if (stack.func_77973_b() instanceof ItemMaterial) {
                stack.func_190918_g(1);
            }
            final EntityVoidHerrscher e = new EntityVoidHerrscher(world);
            e.func_70107_b(pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 3), pos.func_177952_p() + 0.5);
            e.source = pos;
            e.setHardcore(e.hardMode = hard);
            e.setShield(5);
            final int playerCount = e.getPlayersAround().size();
            e.playerCount = playerCount;
            e.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)(400.0f * playerCount));
            if (hard) {
                e.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_188791_g).func_111128_a(15.0);
            }
            e.func_70606_j(e.func_110138_aP());
            e.func_184185_a(SoundEvents.field_187525_aO, 10.0f, 0.1f);
            e.func_180482_a(world.func_175649_E(new BlockPos((Entity)e)), (IEntityLivingData)null);
            world.func_72838_d((Entity)e);
        }
        return true;
    }
    
    private static void warnInvalidBlocks(final Iterable<BlockPos> invalidPositions) {
        Botania.proxy.setWispFXDepthTest(false);
        for (final BlockPos pos_ : invalidPositions) {
            Botania.proxy.wispFX(pos_.func_177958_n() + 0.5, pos_.func_177956_o() + 0.5, pos_.func_177952_p() + 0.5, 1.0f, 0.2f, 0.2f, 0.5f, 0.0f, 8.0f);
        }
        Botania.proxy.setWispFXDepthTest(true);
    }
    
    private static List<BlockPos> checkPylons(final World world, final BlockPos beaconPos) {
        final List<BlockPos> invalidPylonBlocks = new ArrayList<BlockPos>();
        for (final BlockPos coords : EntityVoidHerrscher.PYLON_LOCATIONS) {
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
        for (int range = (int)Math.ceil(15.0), x = -range; x <= range; ++x) {
            for (int z = -range; z <= range; ++z) {
                if (Math.abs(x) != 4 || Math.abs(z) != 4) {
                    if (MathHelper.pointDistancePlane((double)x, (double)z, 0.0, 0.0) <= 15.0f) {
                        for (int y = -1; y <= 5; ++y) {
                            if (x != 0 || y != 0 || z != 0) {
                                final BlockPos pos = beaconPos.func_177982_a(x, y, z);
                                final boolean expectedBlockHere = y == -1;
                                final boolean isBlockHere = world.func_180495_p(pos).func_185890_d((IBlockAccess)world, pos) != null;
                                if (expectedBlockHere != isBlockHere) {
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
    
    public static boolean isTruePlayer(final Entity entity) {
        return !(entity instanceof FakePlayer) && entity instanceof EntityPlayer && entity.func_70089_S();
    }
    
    private static int getGaiaGuardiansAround(final World world, final BlockPos source) {
        final float range = 16.0f;
        final List<EntityVoidHerrscher> entities = world.func_175647_a((Class)EntityVoidHerrscher.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range), EntitySelectors.field_94557_a);
        return entities.size();
    }
    
    private static boolean isCheatyBlock(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        return EntityVoidHerrscher.CHEATY_BLOCKS.contains(Block.field_149771_c.func_177774_c((Object)block));
    }
    
    public void func_70606_j(final float health) {
        super.func_70606_j(Math.max(health, this.func_110143_aJ() - 25.0f));
    }
    
    private void punish() {
        if (!ConfigHandler.ENABLE_ILLEGALACTION) {
            final List<EntityPlayer> players = this.getPlayersAround();
            int size = 0;
            for (final EntityPlayer player : players) {
                if (player.func_193076_bZ().get(MobEffects.field_76441_p) == null) {
                    ++size;
                }
            }
            if (size > this.playerCount) {
                for (final EntityPlayer player : players) {
                    player.func_145747_a(new TextComponentTranslation("botaniamisc.illegalBattle", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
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
    }
    
    public void func_70636_d() {
        super.func_70636_d();
        if (!this.func_70089_S()) {
            return;
        }
        if (!this.func_130014_f_().field_72995_K) {
            this.punish();
        }
        final EntityPlayer entity = this.field_70170_p.func_72890_a((Entity)this, 6.0);
        if (entity != null && entity.func_70089_S()) {
            final Vec3d vec3d = RandomPositionGenerator.func_75461_b((EntityCreature)this, 16, 7, new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v));
            if (vec3d != null) {
                this.func_70661_as().func_75492_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 1.2000000476837158);
            }
        }
        if (this.field_70173_aa > 3600) {
            this.quickkill = false;
        }
        final int invul = this.getInvulTime();
        if (invul > 0) {
            this.setInvulTime(invul - 1);
            if (invul > 15) {
                this.field_70159_w = 0.0;
                this.field_70181_x = 0.0;
                this.field_70179_y = 0.0;
            }
        }
        final Iterator<EntityPlayer> iterator = this.getPlayersAround().iterator();
        if (iterator.hasNext()) {
            final EntityPlayer player = iterator.next();
            this.func_70625_a((Entity)player, 360.0f, 360.0f);
        }
        if (this.getShields() > 2) {
            for (final Entity p : this.field_70170_p.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_70165_t - 2.5, this.field_70163_u - 2.5, this.field_70161_v - 2.5, this.field_70165_t + 2.5, this.field_70163_u + 2.5, this.field_70161_v + 2.5))) {
                if (p instanceof IBossProjectile && ((IBossProjectile)p).isBoss(p)) {
                    continue;
                }
                if (!(p instanceof IProjectile)) {
                    continue;
                }
                ((IProjectile)p).func_70186_c((double)(-net.minecraft.util.math.MathHelper.func_76126_a(this.field_70177_z * 0.017453292f) * net.minecraft.util.math.MathHelper.func_76134_b(this.field_70125_A * 0.017453292f)), (double)(-net.minecraft.util.math.MathHelper.func_76126_a(this.field_70125_A * 0.017453292f)), (double)(net.minecraft.util.math.MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) * net.minecraft.util.math.MathHelper.func_76134_b(this.field_70125_A * 0.017453292f)), 1.5f, 0.0f);
                p.getEntityData().func_74778_a("ownerName", this.func_70005_c_());
            }
        }
        final EntitySubspace sub = new EntitySubspace(this.field_70170_p, (EntityLivingBase)this);
        sub.setLiveTicks(32);
        sub.setDelay(12);
        sub.field_70165_t = this.field_70165_t;
        sub.field_70163_u = this.field_70163_u + 1.899999976158142;
        sub.field_70161_v = this.field_70161_v;
        sub.field_70177_z = this.field_70177_z;
        sub.setRotation(net.minecraft.util.math.MathHelper.func_76142_g(-this.field_70177_z + 180.0f));
        sub.setType(1);
        sub.setSize(0.4f + this.field_70170_p.field_73012_v.nextFloat() * 0.15f);
        if (!this.field_70170_p.field_72995_K && (this.field_70173_aa % 72 == 0 || this.dodgecd == 280)) {
            this.field_70170_p.func_72838_d((Entity)sub);
        }
        if (this.field_70173_aa == 100) {
            final EntitySubspaceLance lance = new EntitySubspaceLance(this.field_70170_p, (EntityLivingBase)this);
            lance.setDamage(3);
            lance.setLife(4800);
            lance.setPitch(-90.0f);
            lance.func_70107_b((double)this.source.func_177958_n(), (double)this.source.func_177956_o(), (double)this.source.func_177952_p());
            if (!this.field_70170_p.field_72995_K) {
                this.field_70170_p.func_72838_d((Entity)lance);
            }
        }
        for (final EntityPlayer player2 : this.getPlayersAround()) {
            if (!this.playersWhoAttacked.contains(player2.func_110124_au())) {
                this.playersWhoAttacked.add(player2.func_110124_au());
            }
        }
        if (!this.getRankII() && this.func_110143_aJ() <= this.func_110138_aP() * 0.8f) {
            this.setRankII(true);
            this.setShield(5);
            this.spawnDivineJudge();
            this.setShields(1);
            for (int i = 0; i < 2; ++i) {
                this.spawnSubspaceLanceRandomly();
            }
        }
        if (!this.getRankIII() && this.func_110143_aJ() <= this.func_110138_aP() * 0.25f) {
            this.setRankIII(true);
            this.setShields(3);
            for (int i = 0; i < 4; ++i) {
                this.spawnSubspaceLanceRandomly();
            }
            if (this.playersWhoAttacked.size() > 0) {
                this.func_70606_j(this.func_110138_aP());
            }
        }
        final BlockPos source = this.getSource();
        if (this.getRankII() && this.field_70163_u < source.func_177956_o() + 2.0f) {
            this.field_70181_x = 0.10000000149011612;
        }
        if (this.field_70170_p.field_72995_K) {
            this.particles();
            final EntityPlayer player2 = Botania.proxy.getClientPlayer();
            if (this.getPlayersAround().contains(player2)) {
                player2.field_71075_bZ.field_75100_b = (player2.field_71075_bZ.field_75100_b && player2.field_71075_bZ.field_75098_d);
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
        this.smashCheatyBlocks();
        final List<EntityPlayer> players = this.getPlayersAround();
        if (players.isEmpty() && !this.field_70170_p.field_73010_i.isEmpty()) {
            this.func_70106_y();
        }
        else {
            for (final EntityPlayer player3 : players) {
                this.clearPotions(player3);
                this.keepInsideArena(player3);
                player3.field_71075_bZ.field_75100_b = (player3.field_71075_bZ.field_75100_b && player3.field_71075_bZ.field_75098_d);
                if (this.supportcd == 0) {
                    this.support(player3);
                }
            }
        }
        if (this.field_70128_L) {
            return;
        }
        if (this.getRankIII()) {
            if (this.supportcd > 0) {
                --this.supportcd;
            }
            if (this.field_70173_aa % 80 == 0) {
                for (int t = 0; t < 2; ++t) {
                    this.spawnMissile(2);
                }
                this.func_70691_i(1.0f);
            }
            if (this.cd == 0 && this.skillType == 1) {
                this.spawnVoidJudge();
                this.cd = 250;
                this.skillType = 2;
            }
        }
        if (this.getRankII() && this.field_70173_aa % 110 == 0) {
            this.spawnMissile(1);
        }
        if (this.field_70173_aa > 60 && this.field_70173_aa % 60 == 0) {
            this.spawnMissile(0);
            if (this.field_70170_p.field_73012_v.nextInt(10) < 4) {
                this.spawnMissile(1);
            }
        }
        final int base = this.getHardcore() ? (9 + this.playerCount * 3) : (7 + this.playerCount * 3);
        final int count = this.getRankIII() ? (base + 6) : (this.getRankII() ? (base + 2) : base);
        if (this.field_70173_aa > 200 && this.field_70173_aa % (this.getRankIII() ? 220 : (this.getRankII() ? 260 : 310)) == 0) {
            for (int j = 0; j < count; ++j) {
                final int x = source.func_177958_n() - 10 + this.field_70146_Z.nextInt(20);
                final int z = source.func_177952_p() - 10 + this.field_70146_Z.nextInt(20);
                final int y = (int)players.get(this.field_70146_Z.nextInt(players.size())).field_70163_u;
                final EntitySkullLandmine landmine = new EntitySkullLandmine(this.field_70170_p);
                if (j % 8 == 0) {
                    landmine.setType(2);
                }
                if (j % 6 == 0) {
                    landmine.setType(1);
                }
                landmine.func_70107_b(x + 0.5, (double)y, z + 0.5);
                landmine.summoner = (EntityLiving)this;
                this.field_70170_p.func_72838_d((Entity)landmine);
            }
        }
        for (final EntityPlayer player4 : this.getPlayersAround()) {
            if (!player4.func_184812_l_() && ConfigHandler.GAIA_DISARM) {
                this.disarm(player4);
            }
            if (player4.field_70181_x > 0.0) {
                player4.field_70181_x = -player4.field_70181_x;
            }
        }
        if (this.cd > 0 && this.getRankII()) {
            --this.cd;
        }
        if (this.cd == 250 && this.skillType == 1) {
            for (final EntityPlayer player4 : this.getPlayersAround()) {
                if (this.field_70170_p.field_72995_K) {
                    player4.func_145747_a(new TextComponentTranslation("extrabotanymisc.gaiaPreparing", new Object[] { "Boss" }).func_150255_a(new Style().func_150238_a(TextFormatting.WHITE)));
                }
            }
        }
        if (this.cd == 100 && this.skillType == 1) {
            for (final EntityPlayer player4 : this.getPlayersAround()) {
                if (this.field_70170_p.field_72995_K) {
                    player4.func_145747_a(new TextComponentTranslation("extrabotanymisc.gaiaWarning", new Object[] { "Boss" }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                }
            }
        }
        if (this.cd == 100 && this.skillType == 0) {
            for (final EntityPlayer player4 : this.getPlayersAround()) {
                if (this.field_70170_p.field_72995_K) {
                    player4.func_145747_a(new TextComponentTranslation("extrabotanymisc.gaiaWarning2", new Object[] { "Boss" }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                }
            }
        }
        if (this.cd == 0 && this.skillType == 0 && !this.getPlayersAround().isEmpty()) {
            final EntityPlayer player5 = this.getPlayersAround().get(this.field_70170_p.field_73012_v.nextInt(this.getPlayersAround().size()));
            if (this.field_70170_p.field_72995_K) {
                player5.func_145747_a(new TextComponentTranslation("extrabotanymisc.gaiaWarning3", new Object[] { "Boss" }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            if (!player5.func_184614_ca().func_190926_b()) {
                player5.func_184811_cZ().func_185145_a(player5.func_184614_ca().func_77973_b(), 120);
            }
            if (!this.field_70170_p.field_72995_K) {
                ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)this, (EntityLivingBase)player5, player5.func_110138_aP() * 0.2f + 6.0f);
            }
            this.spawnSubspaceLance(player5.func_180425_c());
            this.cd = 270;
            this.skillType = (this.getRankIII() ? 1 : this.field_70170_p.field_73012_v.nextInt(2));
        }
        if (this.cd == 0 && !this.field_70170_p.field_72995_K && this.skillType == 2) {
            if (ConfigHandler.GAIA_DIVINEJUDGE) {
                this.spawnDivineJudge();
            }
            else {
                this.spawnSubspaceLanceRandomly();
            }
            this.cd = 290;
            this.skillType = (this.getRankIII() ? 3 : 0);
        }
        if (this.cd == 0 && !this.field_70170_p.field_72995_K && this.skillType == 3) {
            this.spawnSubspaceLanceRandomly();
            this.cd = 180;
            this.skillType = this.field_70170_p.field_73012_v.nextInt(1);
        }
        if (this.tpDelay > 0) {
            --this.tpDelay;
        }
        if (this.tpDelay == 0 && this.func_110143_aJ() > 0.0f) {
            this.teleportRandomly();
            this.tpDelay = (this.getRankIII() ? 75 : 90);
        }
        if (this.dodgecd > 0) {
            --this.dodgecd;
        }
    }
    
    private void support(final EntityPlayer player) {
        if (!this.contributorlist.isEmpty()) {
            final int index = this.field_70170_p.field_73012_v.nextInt(this.contributorlist.size());
            final String contributor = this.contributorlist.get(index);
            this.supportcd = 400;
            final int rand = this.field_70170_p.field_73012_v.nextInt(7);
            int r = 0;
            switch (rand) {
                case 0: {
                    r = this.field_70170_p.field_73012_v.nextInt(2);
                    player.func_70691_i(player.func_110138_aP() * 0.25f);
                    break;
                }
                case 1: {
                    this.func_70097_a(DamageSource.func_76365_a(player), 15.0f);
                    break;
                }
                case 2: {
                    this.tpDelay += 200;
                    break;
                }
                case 3: {
                    r = this.field_70170_p.field_73012_v.nextInt(2);
                    this.cd += 120;
                    break;
                }
                case 4: {
                    r = this.field_70170_p.field_73012_v.nextInt(3);
                    this.supportcd = 200;
                    break;
                }
                case 5: {
                    r = this.field_70170_p.field_73012_v.nextInt(2);
                    player.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 300, 5));
                    break;
                }
                case 6: {
                    r = this.field_70170_p.field_73012_v.nextInt(3);
                    for (int i = 0; i < 2; ++i) {
                        final ItemStack stack = new ItemStack(ModItems.candy, 1, r);
                        stack.func_77950_b(this.field_70170_p, (EntityLivingBase)player);
                    }
                    break;
                }
            }
            player.func_145747_a(new TextComponentTranslation("extrabotanymisc.support" + rand + r, new Object[] { contributor }).func_150255_a(new Style().func_150238_a(TextFormatting.AQUA)));
            this.contributorlist.remove(index);
        }
    }
    
    private void disarm(final EntityPlayer player) {
        if (!match(player.func_184614_ca())) {
            final EntityItem item = player.func_71040_bB(true);
            item.func_174867_a(90);
        }
        if (player.field_71071_by.func_191420_l()) {
            return;
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackAt = player.field_71071_by.func_70301_a(i);
            if (!match(stackAt)) {
                if (!stackAt.func_190926_b()) {
                    final EntityItem item2 = player.func_70099_a(stackAt, 0.0f);
                    item2.func_174867_a(90);
                }
                player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    private boolean match(final Block block) {
        final String m = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString();
        return m.contains("botania") || m.contains("extrabotany") || m.contains("minecraft");
    }
    
    private void spawnSubspaceLanceRandomly() {
        final double newX = this.source.func_177958_n() + (this.field_70146_Z.nextDouble() - 0.5) * 15.0;
        final double newY = this.getRankII() ? (this.source.func_177956_o() + 2.0f) : ((double)this.source.func_177956_o());
        final double newZ = this.source.func_177952_p() + (this.field_70146_Z.nextDouble() - 0.5) * 15.0;
        this.spawnSubspaceLance(new BlockPos(newX, newY, newZ));
    }
    
    private void spawnSubspaceLance(final BlockPos pos) {
        final EntitySubspaceLance lance = new EntitySubspaceLance(this.field_70170_p, (EntityLivingBase)this);
        lance.setDamage(4);
        lance.setLife(1200);
        lance.setPitch(-90.0f);
        lance.func_70107_b((double)pos.func_177958_n(), (double)(pos.func_177956_o() + 12.0f), (double)pos.func_177952_p());
        if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72838_d((Entity)lance);
        }
    }
    
    private void spawnVoidJudge() {
        this.setInvulTime(120);
        this.func_70634_a((double)this.getSource().func_177958_n(), (double)(this.getSource().func_177956_o() + 2.0f), (double)this.getSource().func_177952_p());
        for (int i = 0; i < 24; ++i) {
            Vector3 look = new Vector3(this.func_70040_Z()).multiply(1.0, 0.0, 1.0);
            final double playerRot = Math.toRadians(this.field_70177_z + 90.0f);
            if (look.x == 0.0 && look.z == 0.0) {
                look = new Vector3(Math.cos(playerRot), 0.0, Math.sin(playerRot));
            }
            look = look.normalize().multiply(-2.0);
            final int div = i / 8;
            final int mod = i % 8;
            final Vector3 pl = look.add(Vector3.fromEntityCenter((Entity)this)).add(0.0, 1.6, div * 0.1);
            final Random rand = this.field_70170_p.field_73012_v;
            final Vector3 axis = look.normalize().crossProduct(new Vector3(-1.0, 0.0, -1.0)).normalize();
            final double rot = mod * 3.141592653589793 / 7.0 - 1.5707963267948966;
            Vector3 axis2 = axis.multiply(div * 3.5 + 5.0).rotate(rot, look);
            if (axis2.y < 0.0) {
                axis2 = axis2.multiply(1.0, -1.0, 1.0);
            }
            final Vector3 end = pl.add(axis2);
            if (!this.getPlayersAround().isEmpty()) {
                final EntitySubspace sub = new EntitySubspace(this.field_70170_p, (EntityLivingBase)this);
                sub.setLiveTicks(120);
                sub.setDelay(15 + this.field_70170_p.field_73012_v.nextInt(12));
                sub.field_70165_t = end.x;
                sub.field_70163_u = end.y - 0.5 + this.field_70170_p.field_73012_v.nextFloat();
                sub.field_70161_v = end.z;
                sub.field_70177_z = this.field_70177_z;
                sub.setRotation(net.minecraft.util.math.MathHelper.func_76142_g(-this.field_70177_z + 180.0f));
                sub.setInterval(10 + this.field_70170_p.field_73012_v.nextInt(10));
                sub.setSize(3.0f + this.field_70170_p.field_73012_v.nextFloat() * 0.5f);
                sub.setType(2);
                if (!this.field_70170_p.field_72995_K) {
                    this.field_70170_p.func_72838_d((Entity)sub);
                }
                if (i == 1) {
                    sub.func_184185_a(ModSounds.spearsubspace, 1.0f, 1.0f);
                }
            }
        }
    }
    
    private void spawnDivineJudge() {
        for (int i = 0; i < 8; ++i) {
            final float rad = i * 45 * 3.1415927f / 180.0f;
            final double x = this.getSource().func_177958_n() + 0.5 - Math.cos(rad) * 5.0;
            final double y = this.getSource().func_177956_o() + 7;
            final double z = this.getSource().func_177952_p() + 0.5 - Math.sin(rad) * 5.0;
            final EntitySwordDomain domain = new EntitySwordDomain(this.func_130014_f_());
            final EntityDomain d = new EntityDomain(this.func_130014_f_());
            d.func_70107_b(x, y - 0.5, z);
            this.func_130014_f_().func_72838_d((Entity)d);
            if (!this.playersWhoAttacked.isEmpty()) {
                domain.setUUID(this.playersWhoAttacked.get(Math.min(i, Math.max(0, this.playersWhoAttacked.size() - 1))));
            }
            domain.setType(i);
            domain.func_70107_b(x, y, z + 2.0);
            domain.setCount((int)(y - 2.0));
            domain.setSource(this.getSource());
            this.func_130014_f_().func_72838_d((Entity)domain);
        }
    }
    
    private void spawnMissile(final int type) {
        final EntitySkullMissile missile = new EntitySkullMissile((EntityLivingBase)this);
        missile.func_70107_b(this.field_70165_t + (Math.random() - 0.05), this.field_70163_u + 1.8 + (Math.random() - 0.05), this.field_70161_v + (Math.random() - 0.05));
        missile.setDamage(this.getHardcore() ? 7.0f : 5.0f);
        if (type > 0) {
            missile.setFire(true);
        }
        if (type > 1) {
            missile.setEffect(true);
            missile.setTrueDamage(this.getHardcore() ? 3.0f : 2.0f);
        }
        if (missile.findTarget()) {
            if (type > 2) {
                final int x = this.getSource().func_177958_n() - 10 + this.field_70146_Z.nextInt(20);
                final int z = this.getSource().func_177952_p() - 10 + this.field_70146_Z.nextInt(20);
                missile.func_70107_b((double)x, this.field_70163_u + 1.8 + (Math.random() - 0.05), (double)z);
            }
            this.func_184185_a(vazkii.botania.common.core.handler.ModSounds.missile, 0.6f, 0.8f + (float)Math.random() * 0.2f);
            if (!this.field_70170_p.field_72995_K) {
                this.field_70170_p.func_72838_d((Entity)missile);
            }
        }
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 22.5f));
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.INVUL_TIME, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.RANKII, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.RANKIII, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.HARDCORE, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.SHIELD, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.SHIELDS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityVoidHerrscher.DAMAGE_TAKEN, (Object)0.0f);
    }
    
    public int getShields() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.SHIELDS);
    }
    
    public void setShields(final int s) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.SHIELDS, (Object)s);
    }
    
    public boolean getHardcore() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.HARDCORE);
    }
    
    public void setHardcore(final boolean b) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.HARDCORE, (Object)b);
    }
    
    public boolean getRankII() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.RANKII);
    }
    
    public void setRankII(final boolean b) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.RANKII, (Object)b);
    }
    
    public boolean getRankIII() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.RANKIII);
    }
    
    public void setRankIII(final boolean b) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.RANKIII, (Object)b);
    }
    
    public int getInvulTime() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.INVUL_TIME);
    }
    
    public void setInvulTime(final int time) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.INVUL_TIME, (Object)time);
    }
    
    public float getDamageTaken() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.DAMAGE_TAKEN);
    }
    
    public void setDamageTaken(final float time) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.DAMAGE_TAKEN, (Object)time);
    }
    
    public BlockPos getSource() {
        return this.source;
    }
    
    public void func_70014_b(final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("invulTime", this.getInvulTime());
        cmp.func_74757_a("aggro", this.aggro);
        cmp.func_74768_a("sourceX", this.source.func_177958_n());
        cmp.func_74768_a("sourceY", this.source.func_177956_o());
        cmp.func_74768_a("sourcesZ", this.source.func_177952_p());
        cmp.func_74768_a("playerCount", this.playerCount);
        cmp.func_74768_a("shield", this.getShield());
        cmp.func_74757_a("rank2", this.getRankII());
        cmp.func_74757_a("rank3", this.getRankIII());
        cmp.func_74768_a("shields", this.getShields());
        cmp.func_74776_a("damagetaken", this.getDamageTaken());
    }
    
    public void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setInvulTime(cmp.func_74762_e("invulTime"));
        this.aggro = cmp.func_74767_n("aggro");
        final int x = cmp.func_74762_e("sourceX");
        final int y = cmp.func_74762_e("sourceY");
        final int z = cmp.func_74762_e("sourcesZ");
        this.source = new BlockPos(x, y, z);
        if (cmp.func_74764_b("playerCount")) {
            this.playerCount = cmp.func_74762_e("playerCount");
        }
        else {
            this.playerCount = 1;
        }
        if (this.func_145818_k_()) {
            this.bossInfo.func_186739_a(this.func_145748_c_());
        }
        this.setShields(cmp.func_74762_e("shields"));
        this.setDamageTaken(cmp.func_74760_g("damagetaken"));
    }
    
    public void func_96094_a(@Nonnull final String name) {
        super.func_96094_a(name);
        this.bossInfo.func_186739_a(this.func_145748_c_());
    }
    
    public void func_174812_G() {
        this.func_70606_j(0.0f);
    }
    
    public boolean func_70097_a(final DamageSource source, float amount) {
        if (EntityVoidHerrscher.sources.contains((Object)source) || this.getInvulTime() > 0) {
            return false;
        }
        final Entity e = source.func_76346_g();
        if (!(e instanceof EntityPlayer) || !isTruePlayer(e)) {
            return false;
        }
        final EntityPlayer player = (EntityPlayer)e;
        if (MathHelper.pointDistancePlane(player.field_70165_t, player.field_70161_v, (double)this.getSource().func_177958_n(), (double)this.getSource().func_177952_p()) > 15.0f) {
            return false;
        }
        if (!this.playersWhoAttacked.contains(player.func_110124_au())) {
            this.playersWhoAttacked.add(player.func_110124_au());
        }
        int cap = 25;
        this.setInvulTime(this.getInvulTime() + 10);
        if (this.cd > 80) {
            this.cd -= 15;
        }
        if (this.dodgecd == 0) {
            final EntityVoid vo = new EntityVoid((EntityLivingBase)this);
            vo.func_70107_b(player.field_70165_t, player.field_70163_u + 0.699999988079071, player.field_70161_v);
            this.field_70170_p.func_72838_d((Entity)vo);
            this.dodgecd = 300;
            if (Math.random() < 0.20000000298023224) {
                this.spawnSubspaceLance(player.func_180425_c());
            }
            return false;
        }
        if (this.getShields() > 0) {
            for (final PotionEffect pe : player.func_70651_bq()) {
                this.func_70690_d(pe);
            }
            for (int i = 0; i < this.getShields(); ++i) {
                amount *= 0.85f;
                cap *= (int)0.85f;
            }
            if (amount > 20.0f && !this.field_70170_p.field_72995_K) {
                this.setShields(this.getShields() - 1);
                this.dodgecd = 0;
            }
        }
        this.setDamageTaken(this.getDamageTaken() + Math.min((float)cap, amount));
        if (this.getDamageTaken() >= 80.0f) {
            this.setDamageTaken(0.0f);
            this.teleportRandomly();
            this.tpDelay = 65;
            if (!this.field_70170_p.field_72995_K) {
                ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)this, (EntityLivingBase)player, player.func_110138_aP() * 0.1f + 6.0f);
            }
        }
        return super.func_70097_a(source, Math.min((float)cap, amount));
    }
    
    protected void func_70665_d(@Nonnull final DamageSource source, final float damage) {
        super.func_70665_d(source, damage);
        final Entity attacker = source.func_76364_f();
        if (attacker != null) {
            final Vector3 thisVector = Vector3.fromEntityCenter((Entity)this);
            final Vector3 playerVector = Vector3.fromEntityCenter(attacker);
            final Vector3 motionVector = thisVector.subtract(playerVector).normalize().multiply(0.2);
            if (this.func_110143_aJ() > 0.0f) {
                this.field_70159_w = -motionVector.x;
                this.field_70181_x = 0.25;
                this.field_70179_y = -motionVector.z;
                this.tpDelay = Math.max(this.tpDelay - 4, 0);
            }
        }
    }
    
    public void func_70645_a(@Nonnull final DamageSource source) {
        super.func_70645_a(source);
        this.func_184185_a(SoundEvents.field_187539_bB, 20.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
        this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(400.0);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    public ResourceLocation func_184647_J() {
        return new ResourceLocation("extrabotany", "void_herrscher");
    }
    
    protected void func_184610_a(final boolean wasRecentlyHit, final int lootingModifier, @Nonnull final DamageSource source) {
        if ("player".equals(source.func_76355_l()) && source.func_76346_g() instanceof EntityPlayer) {
            this.trueKiller = (EntityPlayer)source.func_76346_g();
        }
        super.func_82160_b(wasRecentlyHit, lootingModifier);
        for (final EntityEquipmentSlot e : EntityEquipmentSlot.values()) {
            this.func_184201_a(e, ItemStack.field_190927_a);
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
            ExtraBotanyAPI.unlockAdvancement(player, LibAdvancements.HERRSCHER_DEFEAT_ID);
            if (this.quickkill) {
                ExtraBotanyAPI.unlockAdvancement(player, LibAdvancements.ENDGAME_GOAL_ID);
            }
            this.field_70165_t = savePosX;
            this.field_70163_u = savePosY;
            this.field_70161_v = savePosZ;
            this.field_70717_bb = saveLastAttacker;
        }
        this.trueKiller = null;
    }
    
    public void func_70106_y() {
        if (this.field_70170_p.field_72995_K) {
            Botania.proxy.removeBoss((IBotaniaBoss)this);
        }
        this.field_70170_p.func_175718_b(1010, this.getSource(), 0);
        super.func_70106_y();
    }
    
    public List<EntityPlayer> getPlayersAround() {
        final BlockPos source = this.getSource();
        final float range = 16.0f;
        return this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range * 2.0f, source.func_177952_p() + 0.5 + range));
    }
    
    private void particles() {
        final BlockPos source = this.getSource();
        for (int i = 0; i < 360; i += 12) {
            final float r = 0.3f;
            final float g = 0.0f;
            final float b = 1.0f;
            final float m = 0.15f;
            final float mv = 0.35f;
            final float rad = i * 3.1415927f / 180.0f;
            final double x = source.func_177958_n() + 0.5 - Math.cos(rad) * 15.0;
            final double y = source.func_177956_o() + 0.5;
            final double z = source.func_177952_p() + 0.5 - Math.sin(rad) * 15.0;
            if (this.field_70173_aa % 2 == 0) {
                Botania.proxy.wispFX(x, y, z, r, g, b, 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * mv, (float)(Math.random() - 0.5) * m);
            }
        }
        if (this.getInvulTime() > 10) {
            final Vector3 pos = Vector3.fromEntityCenter((Entity)this).subtract(new Vector3(0.0, 0.2, 0.0));
            for (final BlockPos arr : EntityVoidHerrscher.PYLON_LOCATIONS) {
                final Vector3 pylonPos = new Vector3((double)(source.func_177958_n() + arr.func_177958_n()), (double)(source.func_177956_o() + arr.func_177956_o()), (double)(source.func_177952_p() + arr.func_177952_p()));
                double worldTime = this.field_70173_aa;
                worldTime /= 5.0;
                final float rad2 = 0.75f + (float)Math.random() * 0.05f;
                final double xp = pylonPos.x + 0.5 + Math.cos(worldTime) * rad2;
                final double zp = pylonPos.z + 0.5 + Math.sin(worldTime) * rad2;
                final Vector3 partPos = new Vector3(xp, pylonPos.y, zp);
                final Vector3 mot = pos.subtract(partPos).multiply(0.04);
                final float r2 = 0.0f + (float)Math.random() * 0.3f;
                final float g2 = (float)Math.random() * 0.3f;
                final float b2 = 0.7f + (float)Math.random() * 0.3f;
                Botania.proxy.wispFX(partPos.x, partPos.y, partPos.z, r2, g2, b2, 0.25f + (float)Math.random() * 0.1f, -0.075f - (float)Math.random() * 0.015f);
                Botania.proxy.wispFX(partPos.x, partPos.y, partPos.z, r2, g2, b2, 0.4f, (float)mot.x, (float)mot.y, (float)mot.z);
            }
        }
    }
    
    private void smashCheatyBlocks() {
        final int radius = 10;
        final int posXInt = net.minecraft.util.math.MathHelper.func_76141_d((float)this.getSource().func_177958_n());
        final int posYInt = net.minecraft.util.math.MathHelper.func_76141_d((float)this.getSource().func_177956_o());
        final int posZInt = net.minecraft.util.math.MathHelper.func_76141_d((float)this.getSource().func_177952_p());
        for (int i = -radius; i < radius + 1; ++i) {
            for (int j = -radius; j < radius + 1; ++j) {
                for (int k = -radius; k < radius + 1; ++k) {
                    final int xp = posXInt + i;
                    final int yp = posYInt + j;
                    final int zp = posZInt + k;
                    final BlockPos posp = new BlockPos(xp, yp, zp);
                    if (isCheatyBlock(this.field_70170_p, posp) || (ConfigHandler.GAIA_SMASH && !this.match(this.field_70170_p.func_180495_p(posp).func_177230_c()))) {
                        this.field_70170_p.func_175655_b(posp, true);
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
        final BlockPos source = this.getSource();
        if (MathHelper.pointDistanceSpace(player.field_70165_t, player.field_70163_u, player.field_70161_v, source.func_177958_n() + 0.5, source.func_177956_o() + 0.5, source.func_177952_p() + 0.5) >= 15.0f) {
            final Vector3 sourceVector = new Vector3(source.func_177958_n() + 0.5, source.func_177956_o() + 0.5, source.func_177952_p() + 0.5);
            final Vector3 playerVector = Vector3.fromEntityCenter((Entity)player);
            final Vector3 motion = sourceVector.subtract(playerVector).normalize();
            player.field_70159_w = motion.x;
            player.field_70181_x = 0.2;
            player.field_70179_y = motion.z;
            player.field_70133_I = true;
            if (player.func_184218_aH()) {
                final Entity rideon = player.func_184187_bx();
                rideon.field_70159_w = motion.x;
                rideon.field_70181_x = 0.2;
                rideon.field_70179_y = motion.z;
                rideon.field_70133_I = true;
            }
            player.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 400, 4));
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
    
    private void teleportRandomly() {
        if (this.getInvulTime() > 10) {
            return;
        }
        final double oldX = this.field_70165_t;
        final double oldY = this.field_70163_u;
        final double oldZ = this.field_70161_v;
        int tries = 0;
        double newX;
        double newY;
        double newZ;
        do {
            newX = this.source.func_177958_n() + (this.field_70146_Z.nextDouble() - 0.5) * 15.0;
            newY = (this.getRankII() ? (this.source.func_177956_o() + 2.0f) : ((double)this.source.func_177956_o()));
            newZ = this.source.func_177952_p() + (this.field_70146_Z.nextDouble() - 0.5) * 15.0;
        } while (++tries < 50 && MathHelper.pointDistanceSpace(newX, newY, newZ, (double)this.source.func_177958_n(), (double)this.source.func_177956_o(), (double)this.source.func_177952_p()) > 12.0f);
        if (tries == 50) {
            newX = this.source.func_177958_n() + 0.5f;
            newY = this.source.func_177956_o() + 2;
            newZ = this.source.func_177952_p() + 0.5f;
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
                        if (EntityVoidHerrscher.CHEATY_BLOCKS.contains(block.getRegistryName())) {
                            this.field_70170_p.func_175655_b(pos, true);
                        }
                        else if (!ExtraBotanyAPI.gaiaBreakBlacklist.contains(block)) {
                            if (y != this.source.func_177956_o() - 1) {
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
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBossBarTexture() {
        return BossBarHandler.defaultBossBar;
    }
    
    @SideOnly(Side.CLIENT)
    public Rectangle getBossBarTextureRect() {
        if (EntityVoidHerrscher.barRect == null) {
            EntityVoidHerrscher.barRect = new Rectangle(0, 0, 185, 15);
        }
        return EntityVoidHerrscher.barRect;
    }
    
    @SideOnly(Side.CLIENT)
    public Rectangle getBossBarHPTextureRect() {
        if (EntityVoidHerrscher.hpBarRect == null) {
            EntityVoidHerrscher.hpBarRect = new Rectangle(0, EntityVoidHerrscher.barRect.y + EntityVoidHerrscher.barRect.height, 181, 7);
        }
        return EntityVoidHerrscher.hpBarRect;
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
                final float grainIntensity = (time > 20.0f) ? 1.0f : Math.max(0.0f, time / 20.0f);
                ARBShaderObjects.glUniform1fARB(grainIntensityUniform, grainIntensity);
                ARBShaderObjects.glUniform1fARB(hpFractUniform, this.func_110143_aJ() / this.func_110138_aP());
            });
        }
        return background ? null : this.shaderCallback;
    }
    
    public int getShield() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityVoidHerrscher.SHIELD);
    }
    
    public void setShield(final int shield) {
        this.field_70180_af.func_187227_b((DataParameter)EntityVoidHerrscher.SHIELD, (Object)shield);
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
    
    public UUID getBossInfoUuid() {
        return this.bossInfoUUID;
    }
    
    static {
        DAMAGE_TAKEN = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187193_c);
        INVUL_TIME = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187192_b);
        SHIELD = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187192_b);
        SHIELDS = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187192_b);
        PLAYER_COUNT = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187192_b);
        SOURCE = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187200_j);
        BOSSINFO_ID = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187203_m);
        RANKII = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187198_h);
        RANKIII = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187198_h);
        HARDCORE = EntityDataManager.func_187226_a((Class)EntityVoidHerrscher.class, DataSerializers.field_187198_h);
        PYLON_LOCATIONS = new BlockPos[] { new BlockPos(4, 1, 4), new BlockPos(4, 1, -4), new BlockPos(-4, 1, 4), new BlockPos(-4, 1, -4) };
        MINION_LOCATIONS = new BlockPos[] { new BlockPos(3, 1, 3), new BlockPos(3, 1, -3), new BlockPos(-3, 1, 3), new BlockPos(-3, 1, -3) };
        CHEATY_BLOCKS = Arrays.asList(new ResourceLocation("openblocks", "beartrap"), new ResourceLocation("thaumictinkerer", "magnet"));
        EntityVoidHerrscher.rot = -180;
        sources = ImmutableSet.of((Object)DamageSource.field_82728_o, (Object)DamageSource.field_76367_g, (Object)DamageSource.field_76369_e, (Object)DamageSource.field_76379_h, (Object)DamageSource.field_82729_p, (Object)DamageSource.field_76372_a, (Object[])new DamageSource[] { DamageSource.field_76371_c, DamageSource.field_76370_b, DamageSource.field_180137_b, DamageSource.field_76376_m, DamageSource.field_76380_i, DamageSource.field_82727_n });
    }
    
    @SideOnly(Side.CLIENT)
    private static class DopplegangerMusic extends MovingSound
    {
        private final EntityVoidHerrscher guardian;
        
        public DopplegangerMusic(final EntityVoidHerrscher guardian) {
            super(ModSounds.herrscherMusic, SoundCategory.RECORDS);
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
}

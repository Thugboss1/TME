// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import de.teamlapen.vampirism.potion.PotionSanguinare;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainerDummy;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.HashSet;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EntitySelectors;
import de.teamlapen.vampirism.world.villages.VampirismVillageHelper;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.init.Blocks;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.EntityList;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;
import de.teamlapen.vampirism.entity.hunter.EntityHunterBase;
import net.minecraft.entity.EntityLiving;
import java.util.ArrayList;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import de.teamlapen.vampirism.entity.vampire.EntityVampireFactionVillager;
import de.teamlapen.vampirism.entity.hunter.EntityHunterFactionVillager;
import de.teamlapen.vampirism.api.entity.IAggressiveVillager;
import de.teamlapen.vampirism.entity.converted.EntityConvertedVillager;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainer;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.network.NetworkManager;
import java.util.List;
import de.teamlapen.vampirism.entity.EntityFactionVillager;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.util.ModEventFactory;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import javax.annotation.Nonnull;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import de.teamlapen.vampirism.entity.hunter.EntityAggressiveVillager;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import de.teamlapen.vampirism.api.event.VampirismVillageEvent;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import de.teamlapen.vampirism.world.villages.VampirismVillage;
import net.minecraft.entity.passive.EntityVillager;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.BossInfo;
import net.minecraft.util.text.TextComponentTranslation;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.BossInfoServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import net.minecraft.util.IntHashMap;
import java.util.Random;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileTotem extends TileEntity implements ITickable
{
    private static final int NOTIFY_DISTANCE_SQ = 40000;
    private static final String TAG = "TileTotem";
    private static final int DURATION_PHASE_1 = 60;
    private final Random rng;
    private static final IntHashMap<HashMap<BlockPos, StructureBoundingBox>> vampireVillages;
    private final BossInfoServer captureInfo;
    private boolean force_village_update;
    private boolean isComplete;
    private int defenderMax;
    private boolean insideVillage;
    @SideOnly(Side.CLIENT)
    private long beamRenderCounter;
    @SideOnly(Side.CLIENT)
    private float beamRenderScale;
    private AxisAlignedBB affectedArea;
    private AxisAlignedBB affectedAreaReduced;
    @Nullable
    private IPlayableFaction controllingFaction;
    private float[] baseColors;
    private float[] capturingColors;
    @Nullable
    private IPlayableFaction forced_faction;
    private boolean forced_faction_check_trainer;
    private int forced_faction_timer;
    @Nullable
    private IPlayableFaction capturingFaction;
    private CAPTURE_PHASE capture_phase;
    private int capture_abort_timer;
    private int capture_remainingEnemies_cache;
    private int capture_timer;
    
    public TileTotem() {
        this.rng = new Random();
        this.captureInfo = new BossInfoServer((ITextComponent)new TextComponentTranslation("text.vampirism.village.bossinfo.capture", new Object[0]), BossInfo.Color.YELLOW, BossInfo.Overlay.PROGRESS);
        this.force_village_update = true;
        this.defenderMax = 0;
        this.affectedArea = null;
        this.affectedAreaReduced = null;
        this.baseColors = EnumDyeColor.WHITE.func_193349_f();
        this.capturingColors = EnumDyeColor.WHITE.func_193349_f();
        this.forced_faction_timer = 0;
        this.capture_phase = null;
    }
    
    public static boolean isInsideVampireAreaCached(final int dimension, final BlockPos pos) {
        final HashMap<BlockPos, StructureBoundingBox> map = (HashMap<BlockPos, StructureBoundingBox>)TileTotem.vampireVillages.func_76041_a(dimension);
        if (map != null) {
            for (final StructureBoundingBox bb : map.values()) {
                if (bb.func_175898_b((Vec3i)pos)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Nullable
    public static IVillageCaptureEntity makeAggressive(final EntityVillager villager, @Nullable final VampirismVillage v) {
        final VampirismVillageEvent.MakeAggressive event = new VampirismVillageEvent.MakeAggressive(v, villager);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            final IVillageCaptureEntity aggressive = event.getAggressiveVillager();
            if (aggressive != null) {
                villager.func_130014_f_().func_72838_d((Entity)aggressive);
                villager.func_70106_y();
            }
            return aggressive;
        }
        final EntityAggressiveVillager hunter = EntityAggressiveVillager.makeHunter(villager);
        villager.func_130014_f_().func_72838_d((Entity)hunter);
        villager.func_70106_y();
        return hunter;
    }
    
    public static void clearCacheForDimension(final int i) {
        final Map m = (Map)TileTotem.vampireVillages.func_76041_a(i);
        if (m != null) {
            m.clear();
        }
    }
    
    public boolean canPlayerRemoveBlock(final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d) {
            return true;
        }
        final IPlayableFaction faction = FactionPlayerHandler.get(player).getCurrentFaction();
        if (this.controllingFaction == null) {
            if (this.capturingFaction == null || this.capturingFaction.equals(faction)) {
                return true;
            }
            if (!this.field_145850_b.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.village.totem_destroy.fail_other_capturing", new Object[0]), false);
            }
            return false;
        }
        else {
            if (this.capturingFaction != null) {
                if (!this.field_145850_b.field_72995_K) {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.village.totem_destroy.fail_capture_in_progress", new Object[0]), false);
                }
                return false;
            }
            if (this.controllingFaction.equals(faction)) {
                return true;
            }
            if (!this.field_145850_b.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.village.totem_destroy.fail_other_faction", new Object[0]), false);
            }
            return false;
        }
    }
    
    public void setDefaultFaction(final IPlayableFaction newFaction, final boolean checkForHunterTrainer) {
        if (this.controllingFaction != null || this.capturingFaction != null) {
            return;
        }
        this.forced_faction = newFaction;
        this.forced_faction_check_trainer = checkForHunterTrainer;
        this.forced_faction_timer = 20;
    }
    
    @SideOnly(Side.CLIENT)
    public float[] getBaseColors() {
        return this.baseColors;
    }
    
    public int getCaptureProgress() {
        return (this.capturingFaction == null) ? 0 : ((this.capture_phase == CAPTURE_PHASE.PHASE_2) ? 80 : ((int)(this.capture_timer / 60.0f * 80.0f)));
    }
    
    @SideOnly(Side.CLIENT)
    public float[] getCapturingColors() {
        return this.capturingColors;
    }
    
    @Nullable
    public IPlayableFaction getCapturingFaction() {
        return this.capturingFaction;
    }
    
    private void setCapturingFaction(@Nullable final IPlayableFaction faction) {
        this.capturingFaction = faction;
        this.capturingColors = ((faction != null) ? UtilLib.getColorComponents(faction.getColor()) : EnumDyeColor.WHITE.func_193349_f());
    }
    
    @Nullable
    public IPlayableFaction getControllingFaction() {
        return this.controllingFaction;
    }
    
    private void setControllingFaction(@Nullable final IPlayableFaction faction) {
        this.controllingFaction = faction;
        this.baseColors = ((faction != null) ? UtilLib.getColorComponents(faction.getColor()) : EnumDyeColor.WHITE.func_193349_f());
    }
    
    @Nullable
    public ITextComponent func_145748_c_() {
        if (this.capturingFaction != null) {
            return (ITextComponent)new TextComponentTranslation("text.vampirism.village.faction_capturing", new Object[] { new TextComponentTranslation(this.capturingFaction.getUnlocalizedNamePlural(), new Object[0]) });
        }
        if (this.controllingFaction != null) {
            return (ITextComponent)new TextComponentTranslation("text.vampirism.village.faction_controlling", new Object[] { new TextComponentTranslation(this.controllingFaction.getUnlocalizedNamePlural(), new Object[0]) });
        }
        return (ITextComponent)new TextComponentTranslation("text.vampirism.village.neutral", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileTotem.INFINITE_EXTENT_AABB;
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.func_189515_b(nbt);
        nbt.func_74783_a("village_bb", UtilLib.bbToInt(this.getAffectedArea()));
        return nbt;
    }
    
    public void handleUpdateTag(@Nonnull final NBTTagCompound tag) {
        this.func_145839_a(tag);
        if (tag.func_74764_b("village_bb")) {
            final StructureBoundingBox bb = new StructureBoundingBox(tag.func_74759_k("village_bb"));
            ModEventFactory.fireUpdateBoundingBoxEvent(this.getVillage(), bb);
            if (this.controllingFaction == VReference.VAMPIRE_FACTION) {
                this.registerVampireArea(bb);
            }
            else {
                this.unregisterVampireArea();
            }
        }
        this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
    }
    
    public void initiateCapture(@Nonnull final IPlayableFaction faction, final EntityPlayer player) {
        if (this.capturingFaction != null) {
            return;
        }
        if (faction.equals(this.controllingFaction)) {
            return;
        }
        this.updateTotem();
        if (!this.insideVillage) {
            if (this.controllingFaction != null) {
                this.capturingFaction = null;
                this.controllingFaction = null;
                this.capture_timer = 0;
                this.func_70296_d();
            }
            player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.village.no_near_village", new Object[0]));
            return;
        }
        this.capture_abort_timer = 0;
        this.capturingFaction = faction;
        this.captureInfo.func_186739_a((ITextComponent)new TextComponentTranslation("text.vampirism.village.bossinfo.capture", new Object[0]));
        this.captureInfo.func_186745_a(BossInfo.Color.YELLOW);
        this.captureInfo.func_186735_a(0.0f);
        this.defenderMax = 0;
        if (this.controllingFaction == null) {
            this.capture_phase = CAPTURE_PHASE.PHASE_1_NEUTRAL;
            this.notifyNearbyPlayers((ITextComponent)new TextComponentTranslation("text.vampirism.village.neutral_village_under_attack", new Object[] { new TextComponentTranslation(faction.getUnlocalizedNamePlural(), new Object[0]) }));
        }
        else {
            this.capture_phase = CAPTURE_PHASE.PHASE_1_OPPOSITE;
            this.notifyNearbyPlayers((ITextComponent)new TextComponentTranslation("text.vampirism.village.faction_village_under_attack", new Object[] { new TextComponentTranslation(this.controllingFaction.getUnlocalizedName(), new Object[0]), new TextComponentTranslation(faction.getUnlocalizedNamePlural(), new Object[0]) }));
        }
        this.capture_timer = 0;
        this.force_village_update = true;
        this.func_70296_d();
        if (this.getVillage() != null && ModEventFactory.fireInitiateCaptureEvent(this.getVillage(), this.field_145850_b, this.controllingFaction, this.capturingFaction) && !this.field_145850_b.field_72995_K && this.capturingFaction == VReference.VAMPIRE_FACTION) {
            final List<EntityVillager> villager = this.field_145850_b.func_72872_a((Class)EntityVillager.class, this.getAffectedArea());
            for (final EntityVillager v : villager) {
                if (v instanceof EntityFactionVillager) {
                    continue;
                }
                if (v.func_70681_au().nextInt(3) != 0) {
                    continue;
                }
                makeAggressive(v, this.getVillage());
            }
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.unregisterVampireArea();
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        final StructureBoundingBox bb = new StructureBoundingBox(UtilLib.bbToInt(this.getAffectedArea()));
        ModEventFactory.fireUpdateBoundingBoxEvent(this.getVillage(), bb);
        if (this.controllingFaction == VReference.VAMPIRE_FACTION) {
            this.registerVampireArea(bb);
        }
        else {
            this.unregisterVampireArea();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.handleUpdateTag(pkt.func_148857_g());
    }
    
    public void onTileRemoved() {
        final VampirismVillage v = this.getVillage();
        if (v != null) {
            v.removeTotemAndReset(this.field_174879_c);
        }
        if (this.capturingFaction != null) {
            this.abortCapture(false);
        }
        else {
            this.updateBossinfoPlayers(null);
        }
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        final String controlling = compound.func_74779_i("controlling");
        final String capturing = compound.func_74779_i("capturing");
        IPlayableFaction controllingFaction = null;
        IPlayableFaction capturingFaction = null;
        if (!"".equals(controlling)) {
            final IFaction f = VampirismAPI.factionRegistry().getFactionByName(controlling);
            if (!(f instanceof IPlayableFaction)) {
                VampirismMod.log.w("TileTotem", "Stored faction %s does not exist or is not playable", controlling);
            }
            else {
                controllingFaction = (IPlayableFaction)f;
            }
        }
        if (!"".equals(capturing)) {
            final IFaction f = VampirismAPI.factionRegistry().getFactionByName(capturing);
            if (!(f instanceof IPlayableFaction)) {
                VampirismMod.log.w("TileTotem", "Stored faction %s does not exist or is not playable", capturing);
            }
            else {
                capturingFaction = (IPlayableFaction)f;
            }
        }
        this.setControllingFaction(controllingFaction);
        this.setCapturingFaction(capturingFaction);
        if (capturingFaction != null) {
            this.capture_timer = compound.func_74762_e("timer");
            this.capture_abort_timer = compound.func_74762_e("abort_timer");
            this.capture_remainingEnemies_cache = compound.func_74762_e("rem_enem");
            this.capture_phase = CAPTURE_PHASE.valueOf(compound.func_74779_i("phase"));
        }
        this.force_village_update = true;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 1) {
            this.updateTotem();
            return true;
        }
        return super.func_145842_c(id, type);
    }
    
    @SideOnly(Side.CLIENT)
    public float shouldBeamRender() {
        if (!this.isComplete) {
            return 0.0f;
        }
        final int i = (int)(this.field_145850_b.func_82737_E() - this.beamRenderCounter);
        this.beamRenderCounter = this.field_145850_b.func_82737_E();
        if (i > 1) {
            this.beamRenderScale -= i / 40.0f;
            if (this.beamRenderScale < 0.0f) {
                this.beamRenderScale = 0.0f;
            }
        }
        this.beamRenderScale += 0.025f;
        if (this.beamRenderScale > 1.0f) {
            this.beamRenderScale = 1.0f;
        }
        return this.beamRenderScale;
    }
    
    public void func_73660_a() {
        final int time = (int)this.field_145850_b.func_82737_E();
        if (this.field_145850_b.field_72995_K) {
            if (time % 10 == 4) {
                this.updateTotem();
            }
            if (this.capturingFaction != null && time % 40 == 9) {
                ++this.capture_timer;
            }
            if (this.controllingFaction != null && time % 10 == 7) {
                VampLib.proxy.getParticleHandler().spawnParticles(this.field_145850_b, ModParticles.GENERIC_PARTICLE, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), 3, 30.0, this.field_145850_b.field_73012_v, 4, 20, this.controllingFaction.getColor());
            }
            return;
        }
        if (this.forced_faction != null) {
            if (this.forced_faction_timer > 0) {
                --this.forced_faction_timer;
            }
            else {
                if (this.forced_faction != VReference.HUNTER_FACTION && this.forced_faction_check_trainer) {
                    final List<EntityHunterTrainer> t = this.field_145850_b.func_72872_a((Class)EntityHunterTrainer.class, this.getAffectedArea());
                    if (t.size() > 0) {
                        this.forced_faction = VReference.HUNTER_FACTION;
                    }
                }
                if (this.getVillage() == null) {
                    VampirismMod.log.w("TileTotem", "Freshly generated totem cannot find village", new Object[0]);
                }
                else {
                    this.capturingFaction = this.forced_faction;
                    this.completeCapture(false);
                }
                this.forced_faction = null;
            }
        }
        if (this.force_village_update || time % 80 == 0L) {
            this.updateTotem();
            this.force_village_update = false;
        }
        if (time % 1000 == 0) {
            this.updateAffectedArea();
        }
        if (this.capturingFaction != null) {
            if (time % 40 == 9) {
                final List<Entity> entities = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, this.getAffectedArea());
                this.updateBossinfoPlayers(entities);
                int attacker = 0;
                int attackerPlayer = 0;
                int defender = 0;
                int defenderPlayer = 0;
                int neutral = 0;
                float attackStrength = 0.0f;
                float defenseStrength = 0.0f;
                for (final Entity e : entities) {
                    final IFaction f = VampirismAPI.factionRegistry().getFaction(e);
                    if (f == null) {
                        continue;
                    }
                    if (e instanceof EntityHunterTrainer) {
                        continue;
                    }
                    if (this.capturingFaction.equals(f)) {
                        ++attacker;
                        ++attackStrength;
                        if (!(e instanceof EntityPlayer)) {
                            continue;
                        }
                        ++attackerPlayer;
                        attackStrength += FactionPlayerHandler.get((EntityPlayer)e).getCurrentLevelRelative();
                    }
                    else if (this.controllingFaction != null && this.controllingFaction.equals(f)) {
                        ++defender;
                        if (e instanceof EntityPlayer) {
                            ++defenderPlayer;
                            defenseStrength += FactionPlayerHandler.get((EntityPlayer)e).getCurrentLevelRelative();
                        }
                        if (e instanceof EntityConvertedVillager) {
                            defenseStrength += 0.5f;
                        }
                        else if (e instanceof IAggressiveVillager) {
                            defenseStrength += 0.7f;
                        }
                        else if (e instanceof EntityVillager) {
                            defenseStrength += 0.4f;
                        }
                        else {
                            ++defenseStrength;
                        }
                    }
                    else {
                        ++neutral;
                    }
                }
                if (attackerPlayer == 0) {
                    ++this.capture_abort_timer;
                }
                else {
                    this.capture_abort_timer = 0;
                    ++this.capture_timer;
                }
                if (this.capture_abort_timer > 7) {
                    this.abortCapture(true);
                }
                else {
                    switch (this.capture_phase) {
                        case PHASE_1_NEUTRAL: {
                            if (this.capture_timer >= 60) {
                                this.capture_timer = 1;
                                this.capture_phase = CAPTURE_PHASE.PHASE_2;
                                this.func_70296_d();
                                break;
                            }
                            break;
                        }
                        case PHASE_1_OPPOSITE: {
                            if (this.capture_timer >= 60) {
                                this.capture_timer = 1;
                                this.capture_phase = CAPTURE_PHASE.PHASE_2;
                                this.func_70296_d();
                                this.notifyNearbyPlayers((ITextComponent)new TextComponentTranslation("text.vampirism.village.almost_captured", new Object[] { defender }));
                                break;
                            }
                            if (this.capture_timer % 2 != 0) {
                                break;
                            }
                            if (attackStrength * 1.1f > defenseStrength) {
                                this.spawnCaptureCreature(false);
                                break;
                            }
                            if (attackStrength < defenseStrength * 1.1f) {
                                this.spawnCaptureCreature(true);
                                break;
                            }
                            break;
                        }
                        case PHASE_2: {
                            if (defender != 0) {
                                this.capture_timer = 1;
                                break;
                            }
                            ++this.capture_timer;
                            if (this.capture_timer > 4) {
                                this.completeCapture(true);
                                break;
                            }
                            break;
                        }
                    }
                    this.handleBossBar(this.capture_phase, defender);
                }
            }
        }
        else {
            if (this.controllingFaction != null && time % 512 == 0) {
                final VampirismVillage village = this.getVillage();
                if (village != null) {
                    final List<EntityVillager> l = this.field_145850_b.func_72872_a((Class)EntityVillager.class, this.getAffectedArea());
                    if (l.size() > 0) {
                        final EntityVillager seed = l.get(l.get(0).func_70681_au().nextInt(l.size()));
                        final int max = (int)Math.min(village.getVillage().func_75567_c() * 1.5f, 30.0f);
                        if (l.size() < max) {
                            if (seed.func_70681_au().nextInt(15) == 0) {
                                if (this.controllingFaction.equals(VReference.HUNTER_FACTION)) {
                                    this.spawnVillagerInVillage(new EntityHunterFactionVillager(this.field_145850_b), (Entity)seed, true, false);
                                }
                                else if (this.controllingFaction.equals(VReference.VAMPIRE_FACTION)) {
                                    this.spawnVillagerInVillage(new EntityVampireFactionVillager(this.field_145850_b), (Entity)seed, false, false);
                                }
                                else {
                                    final VampirismVillageEvent.SpawnFactionVillager event = ModEventFactory.fireSpawnFactionVillagerEvent(village, seed, this.controllingFaction);
                                    this.spawnVillagerInVillage(event.getVillager(), (Entity)seed, event.hasPoisonousBlood(), false);
                                }
                            }
                            else {
                                final boolean isConverted = this.controllingFaction != VReference.HUNTER_FACTION && seed.func_70681_au().nextBoolean();
                                final VampirismVillageEvent.SpawnNewVillager event2 = ModEventFactory.fireSpawnNewVillagerEvent(village, seed, isConverted, this.controllingFaction);
                                if (event2.getResult() != Event.Result.DENY) {
                                    EntityVillager newVillager;
                                    if (event2.getResult() == Event.Result.ALLOW && event2.getNewVillager() != null) {
                                        newVillager = event2.getNewVillager();
                                    }
                                    else {
                                        newVillager = new EntityVillager(this.field_145850_b);
                                        newVillager.func_82149_j((Entity)seed);
                                        newVillager.func_70873_a(seed.func_70874_b());
                                    }
                                    if (event2.isWillBeConverted()) {
                                        ExtendedCreature.get((EntityCreature)newVillager).makeVampire();
                                    }
                                    else {
                                        this.spawnVillagerInVillage(newVillager, (Entity)seed, this.controllingFaction == VReference.HUNTER_FACTION, false);
                                    }
                                }
                            }
                        }
                        final int defenderNumMax = Math.min(6, village.getVillage().func_75567_c() / 5);
                        List<EntityLiving> guards = new ArrayList<EntityLiving>();
                        ResourceLocation entityId = null;
                        if (this.controllingFaction.equals(VReference.HUNTER_FACTION)) {
                            guards = this.field_145850_b.func_72872_a((Class)EntityHunterBase.class, this.getAffectedArea());
                            entityId = this.getEntityForFaction(this.controllingFaction);
                        }
                        else if (this.controllingFaction.equals(VReference.VAMPIRE_FACTION)) {
                            guards = this.field_145850_b.func_72872_a((Class)EntityVampireBase.class, this.getAffectedArea());
                            entityId = this.getEntityForFaction(this.controllingFaction);
                        }
                        if (entityId != null && defenderNumMax > guards.size()) {
                            final Entity e2 = EntityList.func_188429_b(entityId, this.field_145850_b);
                            if (e2 != null && !this.spawnEntityInVillage(e2, null, false)) {
                                e2.func_70106_y();
                            }
                        }
                    }
                }
            }
            if (this.controllingFaction != null && Balance.village.REPLACE_BLOCKS && time % 20 == 0) {
                this.getAffectedArea();
                final int x = (int)(this.affectedArea.field_72340_a + this.rng.nextInt((int)(this.affectedArea.field_72336_d - this.affectedArea.field_72340_a)));
                final int z = (int)(this.affectedArea.field_72339_c + this.rng.nextInt((int)(this.affectedArea.field_72334_f - this.affectedArea.field_72339_c)));
                final BlockPos pos = new BlockPos(x, this.field_145850_b.func_189649_b(x, z) - 1, z);
                final IBlockState b = this.field_145850_b.func_180495_p(pos);
                boolean flag = false;
                if (this.controllingFaction == VReference.VAMPIRE_FACTION) {
                    if (b.func_177230_c() == this.field_145850_b.func_180494_b(pos).field_76752_A.func_177230_c() && b.func_177230_c() != Blocks.field_150354_m) {
                        this.field_145850_b.func_175656_a(pos, ModBlocks.cursed_earth.func_176223_P());
                        if (this.field_145850_b.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150329_H) {
                            this.field_145850_b.func_175698_g(pos.func_177984_a());
                            flag = true;
                        }
                    }
                }
                else if (this.controllingFaction == VReference.HUNTER_FACTION && b.func_177230_c() == ModBlocks.cursed_earth) {
                    this.field_145850_b.func_175656_a(pos, this.field_145850_b.func_180494_b(pos).field_76752_A);
                    flag = true;
                }
                if (!flag) {
                    ModEventFactory.fireReplaceVillageBlockEvent(this.getVillage(), this.field_145850_b, b, pos, this.controllingFaction);
                }
            }
        }
    }
    
    public void updateTotem() {
        final boolean complete = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c().equals(ModBlocks.totem_base);
        if (complete != this.isComplete) {}
        this.isComplete = complete;
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.isComplete) {
            final VampirismVillage village = this.getVillage();
            final boolean insideVillageNew = village != null;
            if (insideVillageNew != this.insideVillage && !insideVillageNew) {
                this.capturingFaction = null;
                this.capture_timer = 0;
                this.func_70296_d();
            }
            this.insideVillage = insideVillageNew;
            if (this.insideVillage) {
                if (!this.updateVillage(village)) {
                    this.field_145850_b.func_175655_b(this.func_174877_v(), true);
                    return;
                }
                final int x = this.field_174879_c.func_177958_n();
                final int y = this.field_174879_c.func_177956_o() + 1;
                final int z = this.field_174879_c.func_177952_p();
                final BlockPos.MutableBlockPos pos1 = new BlockPos.MutableBlockPos();
                for (int i = y; i < 256; ++i) {
                    final IBlockState blockState = this.field_145850_b.func_180495_p((BlockPos)pos1.func_181079_c(x, i, z));
                    if (!blockState.func_177230_c().isAir(blockState, (IBlockAccess)this.field_145850_b, (BlockPos)pos1) && blockState.func_185904_a() != Material.field_151592_s && blockState.func_185887_b(this.field_145850_b, (BlockPos)pos1) != -1.0f) {
                        this.field_145850_b.func_175655_b((BlockPos)pos1, false);
                    }
                }
            }
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74778_a("controlling", (this.controllingFaction == null) ? "" : this.controllingFaction.name());
        compound.func_74778_a("capturing", (this.capturingFaction == null) ? "" : this.capturingFaction.name());
        if (this.capturingFaction != null) {
            compound.func_74768_a("timer", this.capture_timer);
            compound.func_74768_a("abort_timer", this.capture_abort_timer);
            compound.func_74778_a("phase", this.capture_phase.name());
            compound.func_74768_a("rem_enem", this.capture_remainingEnemies_cache);
        }
        return super.func_189515_b(compound);
    }
    
    private void abortCapture(final boolean notifyPlayer) {
        this.setCapturingFaction(null);
        this.force_village_update = true;
        this.func_70296_d();
        this.informEntitiesAboutCaptureStop();
        if (notifyPlayer) {
            this.notifyNearbyPlayers((ITextComponent)new TextComponentTranslation("text.vampirism.village.village_capture_aborted", new Object[0]));
        }
        this.updateBossinfoPlayers(null);
        this.defenderMax = 0;
    }
    
    private void completeCapture(final boolean notifyPlayer) {
        this.informEntitiesAboutCaptureStop();
        if (!this.field_145850_b.field_72995_K) {
            this.updateCreaturesOnCapture();
        }
        if (this.capturingFaction == null) {
            VampirismMod.log.w("TileTotem", "Completing null capture. That should not happen", new Object[0]);
            return;
        }
        this.setControllingFaction(this.capturingFaction);
        this.setCapturingFaction(null);
        this.force_village_update = true;
        this.func_70296_d();
        if (notifyPlayer) {
            this.notifyNearbyPlayers((ITextComponent)new TextComponentTranslation("text.vampirism.village.village_captured_by", new Object[] { new TextComponentTranslation(this.controllingFaction.getUnlocalizedNamePlural(), new Object[0]) }));
        }
        this.updateBossinfoPlayers(null);
    }
    
    @Nonnull
    private AxisAlignedBB getAffectedArea() {
        if (this.affectedArea == null) {
            this.updateAffectedArea();
        }
        return this.affectedArea;
    }
    
    @Nonnull
    private AxisAlignedBB getAffectedAreaReduced() {
        if (this.affectedAreaReduced == null) {
            this.updateAffectedArea();
        }
        return this.affectedAreaReduced;
    }
    
    @Nullable
    private ResourceLocation getEntityForFaction(@Nonnull final IFaction f) {
        if (f == VReference.HUNTER_FACTION) {
            return new ResourceLocation("vampirism:vampire_hunter");
        }
        if (f == VReference.VAMPIRE_FACTION) {
            return new ResourceLocation("vampirism:vampire");
        }
        return ModEventFactory.fireSpawnCaptureEntityEvent(this.getVillage(), f);
    }
    
    @Nullable
    private VampirismVillage getVillage() {
        return this.field_145850_b.field_72995_K ? null : VampirismVillageHelper.getNearestVillage(this.field_145850_b, this.field_174879_c, 10);
    }
    
    private void handleBossBar(final CAPTURE_PHASE phase, final int defenderLeft) {
        if (phase == CAPTURE_PHASE.PHASE_1_NEUTRAL || phase == CAPTURE_PHASE.PHASE_1_OPPOSITE) {
            this.captureInfo.func_186735_a(this.capture_timer / 60.0f);
        }
        else if (phase == CAPTURE_PHASE.PHASE_2) {
            if (this.defenderMax != 0) {
                if (defenderLeft > this.defenderMax) {
                    this.defenderMax = defenderLeft;
                }
                this.captureInfo.func_186735_a(defenderLeft / (float)this.defenderMax);
            }
            else {
                this.defenderMax = defenderLeft;
                this.captureInfo.func_186739_a((ITextComponent)new TextComponentTranslation("text.vampirism.village.defender_remaining", new Object[0]));
                this.captureInfo.func_186745_a(BossInfo.Color.WHITE);
            }
        }
    }
    
    private void informEntitiesAboutCaptureStop() {
        final List<EntityCreature> list = this.field_145850_b.func_72872_a((Class)EntityCreature.class, this.getAffectedArea());
        for (final EntityCreature e : list) {
            if (e instanceof IVillageCaptureEntity) {
                ((IVillageCaptureEntity)e).stopVillageAttackDefense();
            }
        }
    }
    
    private void notifyNearbyPlayers(final ITextComponent msg) {
        final BlockPos pos = this.func_174877_v();
        for (final EntityPlayer p : this.field_145850_b.func_175661_b((Class)EntityPlayer.class, input -> input != null && input.func_174818_b(pos) < 40000.0)) {
            p.func_146105_b(msg, true);
        }
    }
    
    private void registerVampireArea(final StructureBoundingBox box) {
        HashMap<BlockPos, StructureBoundingBox> map = (HashMap<BlockPos, StructureBoundingBox>)TileTotem.vampireVillages.func_76041_a(this.field_145850_b.field_73011_w.getDimension());
        if (map == null) {
            map = new HashMap<BlockPos, StructureBoundingBox>();
            TileTotem.vampireVillages.func_76038_a(this.field_145850_b.field_73011_w.getDimension(), (Object)map);
        }
        map.put(this.func_174877_v(), box);
    }
    
    private void spawnCaptureCreature(final boolean attack) {
        ResourceLocation id;
        if (attack) {
            if (this.capturingFaction == null) {
                return;
            }
            id = this.getEntityForFaction(this.capturingFaction);
        }
        else {
            if (this.controllingFaction == null) {
                return;
            }
            id = this.getEntityForFaction(this.controllingFaction);
        }
        if (id == null) {
            VampirismMod.log.w("TileTotem", "No village capture entity registered for %s", attack ? this.capturingFaction : this.controllingFaction);
            return;
        }
        Entity e = EntityList.func_188429_b(id, this.field_145850_b);
        if (e instanceof EntityVampireBase) {
            ((EntityVampireBase)e).setSpawnRestriction(EntityVampireBase.SpawnRestriction.SIMPLE);
        }
        if (e != null && !UtilLib.spawnEntityInWorld(this.field_145850_b, this.getAffectedAreaReduced(), e, 50, this.field_145850_b.func_175661_b((Class)EntityPlayer.class, EntitySelectors.field_180132_d))) {
            e.func_70106_y();
            e = null;
        }
        if (e instanceof IVillageCaptureEntity) {
            if (attack) {
                ((IVillageCaptureEntity)e).attackVillage(this.getAffectedArea());
            }
            else {
                ((IVillageCaptureEntity)e).defendVillage(this.getAffectedArea());
            }
        }
        else if (e != null) {
            VampirismMod.log.w("TileTotem", "Creature registered for village capture does not implement IVillageCaptureEntity", new Object[0]);
        }
        else {
            VampirismMod.log.t("Failed to spawn creature", new Object[0]);
        }
    }
    
    private boolean spawnEntityInVillage(@Nonnull final Entity newEntity, @Nullable final Entity entityToReplace, final boolean removeEntityToReplace) {
        if (entityToReplace != null) {
            newEntity.func_82149_j(entityToReplace);
        }
        else {
            final VampirismVillage village = this.getVillage();
            if (village == null) {
                return false;
            }
            Vec3d vec = village.getVillage().func_179862_a(village.getVillage().func_180608_a(), 2, 3, 2);
            if (vec == null) {
                return false;
            }
            if (!this.field_145850_b.func_175623_d(new BlockPos(vec))) {
                vec = vec.func_72441_c(0.0, 1.0, 0.0);
            }
            newEntity.func_70107_b(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
        }
        if (entityToReplace != null && removeEntityToReplace) {
            this.field_145850_b.func_72900_e(entityToReplace);
        }
        this.field_145850_b.func_72838_d(newEntity);
        return true;
    }
    
    private boolean spawnVillagerInVillage(final EntityVillager newVillager, @Nullable final Entity entityToReplace, final boolean poisonousBlood, final boolean removeEntityToReplace) {
        if (newVillager == null) {
            return false;
        }
        if (!this.spawnEntityInVillage((Entity)newVillager, entityToReplace, removeEntityToReplace)) {
            return false;
        }
        if (entityToReplace instanceof EntityVillager) {
            newVillager.func_175449_a(((EntityVillager)entityToReplace).func_180486_cf(), (int)((EntityVillager)entityToReplace).func_110174_bM());
        }
        else {
            final VampirismVillage village = this.getVillage();
            if (village == null) {
                return false;
            }
            newVillager.func_175449_a(village.getVillage().func_180608_a(), village.getVillage().func_75568_b());
        }
        newVillager.func_180482_a(this.field_145850_b.func_175649_E(new BlockPos((Entity)newVillager)), (IEntityLivingData)null);
        ExtendedCreature.get((EntityCreature)newVillager).setPoisonousBlood(poisonousBlood);
        return true;
    }
    
    private void unregisterVampireArea() {
        final HashMap<BlockPos, StructureBoundingBox> map = (HashMap<BlockPos, StructureBoundingBox>)TileTotem.vampireVillages.func_76041_a(this.field_145850_b.field_73011_w.getDimension());
        if (map != null) {
            map.remove(this.func_174877_v());
        }
    }
    
    private void updateAffectedArea() {
        final VampirismVillage v = this.getVillage();
        final BlockPos b = (v == null) ? this.field_174879_c : v.getVillage().func_180608_a();
        final int r = (v == null) ? 30 : (v.getVillage().func_75568_b() + 15);
        final AxisAlignedBB box = new AxisAlignedBB((double)(b.func_177958_n() - r), (double)(b.func_177956_o() - 10), (double)(b.func_177952_p() - r), (double)(b.func_177958_n() + r), (double)(b.func_177956_o() + 30), (double)(b.func_177952_p() + r));
        if (!box.func_72318_a(new Vec3d((Vec3i)this.field_174879_c))) {
            VampirismMod.log.d("TileTotem", "Totem outside of calculated village bb %s %s", box, this.field_174879_c);
        }
        final double xLength = box.field_72336_d - box.field_72340_a;
        final double zLength = box.field_72334_f - box.field_72339_c;
        double cX = 0.0;
        double cZ = 0.0;
        if (xLength > 100.0) {
            cX = 100.0 - xLength;
        }
        else if (xLength < 20.0) {
            cX = 20.0 - xLength;
        }
        if (zLength > 100.0) {
            cZ = 100.0 - zLength;
        }
        else if (zLength < 20.0) {
            cZ = 20.0 - zLength;
        }
        this.affectedArea = box.func_72314_b(cX / 2.0, 0.0, cZ / 2.0);
        this.affectedAreaReduced = this.affectedArea.func_72314_b(-10.0, 0.0, -10.0);
        if (!this.field_145850_b.field_72995_K) {
            this.func_70296_d();
        }
    }
    
    private void updateBossinfoPlayers(@Nullable final List<Entity> includedPlayerEntities) {
        final Collection<EntityPlayerMP> bossbar = new HashSet<EntityPlayerMP>(this.captureInfo.func_186757_c());
        if (includedPlayerEntities != null) {
            for (final Entity e : includedPlayerEntities) {
                if (e instanceof EntityPlayerMP && !bossbar.remove(e)) {
                    this.captureInfo.func_186760_a((EntityPlayerMP)e);
                }
            }
        }
        for (final EntityPlayerMP p : bossbar) {
            this.captureInfo.func_186761_b(p);
        }
    }
    
    private void updateCreaturesOnCapture() {
        final List<EntityVillager> villager = this.field_145850_b.func_72872_a((Class)EntityVillager.class, this.getAffectedArea());
        if (this.getVillage() != null) {
            if (ModEventFactory.fireVillagerCaptureEvent(this.getVillage(), villager, this.controllingFaction, this.capturingFaction, this.getAffectedArea())) {
                return;
            }
            if (this.capturingFaction == VReference.HUNTER_FACTION) {
                final List<EntityHunterBase> hunter = this.field_145850_b.func_72872_a((Class)EntityHunterBase.class, this.getAffectedArea());
                if (this.controllingFaction == VReference.VAMPIRE_FACTION) {
                    int i = Math.max(2, hunter.size() / 2);
                    if (hunter.size() > 0) {
                        for (final EntityHunterBase e : hunter) {
                            if (i-- > 0) {
                                this.spawnVillagerInVillage(new EntityVillager(this.field_145850_b), (Entity)e, true, true);
                            }
                        }
                    }
                    for (int o = i; o > 0; --o) {
                        this.spawnVillagerInVillage(new EntityVillager(this.field_145850_b), null, true, true);
                    }
                }
                else {
                    for (final EntityVillager e2 : villager) {
                        ExtendedCreature.get((EntityCreature)e2).setPoisonousBlood(true);
                    }
                }
                final List<EntityHunterTrainerDummy> huntertrainerdummy = this.field_145850_b.func_72872_a((Class)EntityHunterTrainerDummy.class, this.getAffectedArea());
                for (final EntityHunterTrainerDummy e3 : huntertrainerdummy) {
                    final EntityHunterTrainer trainer = new EntityHunterTrainer(this.field_145850_b);
                    trainer.func_82149_j((Entity)e3);
                    trainer.setHome(e3.getHome());
                    this.field_145850_b.func_72900_e((Entity)e3);
                    this.field_145850_b.func_72838_d((Entity)trainer);
                }
                this.spawnVillagerInVillage(new EntityHunterFactionVillager(this.field_145850_b), null, false, true);
            }
            else if (this.capturingFaction == VReference.VAMPIRE_FACTION) {
                for (final EntityVillager e4 : villager) {
                    ExtendedCreature.get((EntityCreature)e4).setPoisonousBlood(false);
                    if (e4.func_70681_au().nextInt(2) == 1) {
                        continue;
                    }
                    PotionSanguinare.addRandom((EntityLivingBase)e4, false);
                }
                final List<EntityHunterTrainer> huntertrainer = this.field_145850_b.func_72872_a((Class)EntityHunterTrainer.class, this.getAffectedArea());
                for (final EntityHunterTrainer e5 : huntertrainer) {
                    final EntityHunterTrainerDummy dummy = new EntityHunterTrainerDummy(this.field_145850_b);
                    dummy.func_82149_j((Entity)e5);
                    dummy.setHome(e5.getHome());
                    this.field_145850_b.func_72900_e((Entity)e5);
                    this.field_145850_b.func_72838_d((Entity)dummy);
                }
                this.spawnVillagerInVillage(new EntityVampireFactionVillager(this.field_145850_b), null, false, true);
            }
        }
    }
    
    private boolean updateVillage(@Nonnull final VampirismVillage village) {
        final BlockPos totemLoc = village.getTotemLocation();
        if (totemLoc != null && !totemLoc.equals((Object)this.func_174877_v())) {
            return false;
        }
        village.registerTotem(this.field_174879_c);
        village.setControllingFaction(this.controllingFaction);
        village.setUnderAttack(this.capturingFaction != null);
        return true;
    }
    
    static {
        vampireVillages = new IntHashMap();
    }
    
    private enum CAPTURE_PHASE
    {
        PHASE_1_NEUTRAL, 
        PHASE_1_OPPOSITE, 
        PHASE_2;
    }
}

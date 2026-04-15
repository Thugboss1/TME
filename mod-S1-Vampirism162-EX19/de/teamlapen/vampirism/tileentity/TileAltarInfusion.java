// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Arrays;
import de.teamlapen.lib.lib.util.ValuedObject;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.lib.lib.inventory.InventoryHelper;
import de.teamlapen.vampirism.player.vampire.VampireLevelingConf;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import de.teamlapen.vampirism.advancements.VampireActionTrigger;
import de.teamlapen.vampirism.core.ModAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import java.util.Random;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.VampirismMod;
import java.util.UUID;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockAltarPillar;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.text.TextComponentString;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.ITickable;
import de.teamlapen.lib.lib.tile.InventoryTileEntity;

public class TileAltarInfusion extends InventoryTileEntity implements ITickable
{
    private static final String TAG = "TEAltarInfusion";
    private static final Item[] items;
    private final int DURATION_TICK = 450;
    private EntityPlayer player;
    private BlockPos[] tips;
    private int runningTick;
    private int targetLevel;
    
    public TileAltarInfusion() {
        super(new InventorySlot[] { new InventorySlot(TileAltarInfusion.items[0], 44, 34), new InventorySlot(TileAltarInfusion.items[1], 80, 34), new InventorySlot(TileAltarInfusion.items[2], 116, 34) });
    }
    
    public int canActivate(final EntityPlayer player, final boolean messagePlayer) {
        if (this.runningTick > 0) {
            if (messagePlayer) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.ritual_still_running", new Object[0]));
            }
            return 0;
        }
        this.player = null;
        if (player.func_130014_f_().func_72935_r()) {
            if (messagePlayer) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.ritual_night_only", new Object[0]));
            }
            return -2;
        }
        this.targetLevel = VampirePlayer.get(player).getLevel() + 1;
        int requiredLevel = this.checkRequiredLevel();
        if (this.targetLevel == 15 && !this.checkCloak(player)) {
            requiredLevel = -1;
        }
        if (requiredLevel == -1) {
            if (messagePlayer) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.ritual_level_wrong", new Object[0]));
            }
            return -1;
        }
        if (!this.checkStructureLevel(requiredLevel)) {
            if (messagePlayer) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.ritual_structure_wrong", new Object[0]));
            }
            this.tips = null;
            return -3;
        }
        if (this.targetLevel == 15 && !this.checkAllEndStone()) {
            player.func_145747_a((ITextComponent)new TextComponentString("These pillars look pretty boring"));
            return -3;
        }
        if (!this.checkItemRequirements(player, messagePlayer)) {
            this.tips = null;
            return -4;
        }
        return 1;
    }
    
    private boolean checkAllEndStone() {
        final BlockPos[] tips2;
        final BlockPos[] tips = tips2 = this.findTips();
        for (final BlockPos pPos : tips2) {
            IBlockState temp;
            for (int j = 0; (temp = this.func_145831_w().func_180495_p(pPos.func_177982_a(0, -j - 1, 0))).func_177230_c().equals(ModBlocks.altar_pillar); ++j) {
                final BlockAltarPillar.EnumPillarType t = (BlockAltarPillar.EnumPillarType)temp.func_177229_b((IProperty)BlockAltarPillar.typeProperty);
                if (t != BlockAltarPillar.EnumPillarType.ENDBRICK) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public PHASE getCurrentPhase() {
        if (this.runningTick < 1) {
            return PHASE.NOT_RUNNING;
        }
        if (this.runningTick == 1) {
            return PHASE.CLEAN_UP;
        }
        if (this.runningTick > 350) {
            return PHASE.PARTICLE_SPREAD;
        }
        if (this.runningTick < 290 && this.runningTick >= 250) {
            return PHASE.BEAM1;
        }
        if (this.runningTick < 250 && this.runningTick > 50) {
            return PHASE.BEAM2;
        }
        if (this.runningTick == 50) {
            return PHASE.LEVELUP;
        }
        if (this.runningTick < 50) {
            return PHASE.ENDING;
        }
        return PHASE.WAITING;
    }
    
    public String func_70005_c_() {
        return "tile.vampirism.altar_infusion.name";
    }
    
    public EntityPlayer getPlayer() {
        if (this.runningTick <= 1) {
            return null;
        }
        return this.player;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileAltarInfusion.INFINITE_EXTENT_AABB;
    }
    
    public int getRunningTick() {
        return this.runningTick;
    }
    
    public BlockPos[] getTips() {
        if (this.runningTick <= 1) {
            return null;
        }
        return this.tips;
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.func_145839_a(pkt.func_148857_g());
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound tagCompound) {
        super.func_145839_a(tagCompound);
        final int tick = tagCompound.func_74762_e("tick");
        if (tick > 0 && this.player == null) {
            try {
                this.player = this.func_145831_w().func_152378_a(UUID.fromString(tagCompound.func_74779_i("playerUUID")));
                this.runningTick = tick;
                this.targetLevel = VampirePlayer.get(this.player).getLevel() + 1;
            }
            catch (final NullPointerException e) {
                VampirismMod.log.w("TEAltarInfusion", "Failed to find player %d", tagCompound.func_74762_e("playerUUID"));
            }
        }
        if (this.player == null) {
            this.runningTick = 0;
            this.tips = null;
        }
        else {
            this.checkStructureLevel(this.checkRequiredLevel());
        }
    }
    
    public void startRitual(final EntityPlayer player) {
        VampirismMod.log.d("TEAltarInfusion", "Starting ritual for %s", player);
        this.player = player;
        this.runningTick = 450;
        this.func_70296_d();
        if (!this.func_145831_w().field_72995_K) {
            final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
            this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
        }
        player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 450, 10));
        this.func_70296_d();
    }
    
    public void func_73660_a() {
        if (this.runningTick == 450 && !this.field_145850_b.field_72995_K) {
            VampirismMod.log.d("TEAltarInfusion", "Ritual started", new Object[0]);
            this.consumeItems();
            this.func_70296_d();
        }
        --this.runningTick;
        if (this.runningTick <= 0) {
            return;
        }
        if (this.player == null || this.player.field_70128_L) {
            this.runningTick = 1;
        }
        else {
            this.player.field_70159_w = 0.0;
            if (this.player.field_70181_x >= 0.0) {
                this.player.field_70181_x = 0.0;
            }
            else {
                this.player.field_70181_x /= 2.0;
            }
            this.player.field_70179_y = 0.0;
        }
        final PHASE phase = this.getCurrentPhase();
        if (this.field_145850_b.field_72995_K) {
            if (phase.equals(PHASE.PARTICLE_SPREAD) && this.runningTick % 15 == 0) {
                final BlockPos pos = this.func_174877_v();
                for (final BlockPos pTip : this.tips) {
                    VampLib.proxy.getParticleHandler().spawnParticles(this.field_145850_b, ModParticles.FLYING_BLOOD, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 5, 0.1, new Random(), pTip.func_177958_n() + 0.5, pTip.func_177956_o() + 0.3, pTip.func_177952_p() + 0.5, 60);
                }
            }
            if (this.runningTick == 250 && this.getPlayer().func_175144_cb()) {
                VampirismMod.proxy.renderScreenFullColor(200, 50, 16711680);
            }
        }
        if (phase.equals(PHASE.CLEAN_UP)) {
            this.player = null;
            this.tips = null;
            this.func_70296_d();
        }
        if (phase.equals(PHASE.LEVELUP)) {
            if (!this.field_145850_b.field_72995_K) {
                final IFactionPlayerHandler handler = FactionPlayerHandler.get(this.player);
                if (handler.getCurrentLevel(VReference.VAMPIRE_FACTION) != this.targetLevel - 1) {
                    VampirismMod.log.w("TEAltarInfusion", "Player %s changed level while the ritual was running. Cannot levelup.", this.player);
                    return;
                }
                handler.setFactionLevel(VReference.VAMPIRE_FACTION, handler.getCurrentLevel(VReference.VAMPIRE_FACTION) + 1);
                VampirePlayer.get(this.player).drinkBlood(Integer.MAX_VALUE, 0.0f, false);
                if (this.player instanceof EntityPlayerMP) {
                    ModAdvancements.TRIGGER_VAMPIRE_ACTION.trigger((EntityPlayerMP)this.player, VampireActionTrigger.Action.PERFORM_RITUAL_INFUSION);
                }
            }
            else {
                this.field_145850_b.func_184134_a(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 4.0f, (1.0f + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.2f) * 0.7f, true);
                this.field_145850_b.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
            }
            this.player.func_70690_d(new PotionEffect(ModPotions.saturation, 400, 2));
            this.player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 400, 2));
            this.player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 400, 2));
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.func_189515_b(compound);
        nbt.func_74768_a("tick", this.runningTick);
        if (this.player != null) {
            nbt.func_74778_a("playerUUID", this.player.func_110124_au().toString());
        }
        return nbt;
    }
    
    private boolean checkItemRequirements(final EntityPlayer player, final boolean messagePlayer) {
        final int newLevel = this.targetLevel;
        final VampireLevelingConf.AltarInfusionRequirements requirements = VampireLevelingConf.getInstance().getAltarInfusionRequirements(newLevel);
        final ItemStack missing = InventoryHelper.checkItems(this, TileAltarInfusion.items, new int[] { requirements.blood, requirements.heart, requirements.vampireBook }, new int[] { requirements.getBloodMetaForCheck(), 32767, 32767 });
        if (!missing.func_190926_b()) {
            if (messagePlayer) {
                final ITextComponent item = (ITextComponent)(missing.func_77973_b().equals(ModItems.pure_blood) ? ModItems.pure_blood.getDisplayName(missing) : new TextComponentTranslation(missing.func_77977_a() + ".name", new Object[0]));
                final ITextComponent main = (ITextComponent)new TextComponentTranslation("text.vampirism.ritual_missing_items", new Object[] { missing.func_190916_E(), item });
                player.func_145747_a(main);
            }
            return false;
        }
        return true;
    }
    
    private int checkRequiredLevel() {
        final int newLevel = this.targetLevel;
        if (!VampireLevelingConf.getInstance().isLevelValidForAltarInfusion(newLevel)) {
            return -1;
        }
        return VampireLevelingConf.getInstance().getRequiredStructureLevelAltarInfusion(newLevel);
    }
    
    private boolean checkStructureLevel(final int required) {
        final BlockPos[] tips = this.findTips();
        ValuedObject<BlockPos>[] valuedTips = new ValuedObject[tips.length];
        for (int i = 0; i < tips.length; ++i) {
            final BlockPos pPos = tips[i];
            int j = 0;
            BlockAltarPillar.EnumPillarType type = null;
            IBlockState temp;
            while ((temp = this.func_145831_w().func_180495_p(pPos.func_177982_a(0, -j - 1, 0))).func_177230_c().equals(ModBlocks.altar_pillar)) {
                final BlockAltarPillar.EnumPillarType t = (BlockAltarPillar.EnumPillarType)temp.func_177229_b((IProperty)BlockAltarPillar.typeProperty);
                if (type == null) {
                    type = t;
                    ++j;
                }
                else {
                    if (!type.equals(t)) {
                        break;
                    }
                    ++j;
                }
            }
            final int value = (int)(10 * Math.min(j, 3) * ((type == null) ? 0.0f : type.getValue()));
            valuedTips[i] = new ValuedObject<BlockPos>(tips[i], value);
        }
        Arrays.sort(valuedTips, (Comparator<? super ValuedObject<BlockPos>>)ValuedObject.getInvertedComparator());
        int found;
        int k;
        int v;
        for (found = 0, k = 0; found < required * 10 && k < valuedTips.length && k < 9; found += v, ++k) {
            v = valuedTips[k].value;
            if (v == 0) {
                break;
            }
        }
        valuedTips = Arrays.copyOfRange(valuedTips, 0, k);
        this.tips = ValuedObject.extract(BlockPos.class, valuedTips);
        return found >= required * 10;
    }
    
    private boolean checkCloak(final EntityPlayer player) {
        for (final ItemStack stack : player.func_184193_aE()) {
            if (ModItems.vampire_cloak.equals(stack.func_77973_b())) {
                return true;
            }
        }
        return false;
    }
    
    private void consumeItems() {
        final VampireLevelingConf.AltarInfusionRequirements requirements = VampireLevelingConf.getInstance().getAltarInfusionRequirements(this.targetLevel);
        InventoryHelper.removeItems(this, new int[] { requirements.blood, requirements.heart, requirements.vampireBook });
    }
    
    private BlockPos[] findTips() {
        final List<BlockPos> list = new ArrayList<BlockPos>();
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = this.func_174877_v().func_177958_n() - 4; x < this.func_174877_v().func_177958_n() + 5; ++x) {
            for (int y = this.func_174877_v().func_177956_o() + 1; y < this.func_174877_v().func_177956_o() + 4; ++y) {
                for (int z = this.func_174877_v().func_177952_p() - 4; z < this.func_174877_v().func_177952_p() + 5; ++z) {
                    if (this.func_145831_w().func_180495_p((BlockPos)pos.func_181079_c(x, y, z)).func_177230_c().equals(ModBlocks.altar_tip)) {
                        list.add(new BlockPos(x, y, z));
                    }
                }
            }
        }
        return list.toArray(new BlockPos[list.size()]);
    }
    
    static {
        items = new Item[] { ModItems.pure_blood, (Item)ModItems.human_heart, ModItems.vampire_book };
    }
    
    public enum PHASE
    {
        NOT_RUNNING, 
        PARTICLE_SPREAD, 
        BEAM1, 
        BEAM2, 
        WAITING, 
        LEVELUP, 
        ENDING, 
        CLEAN_UP;
    }
}

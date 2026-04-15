// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.world.World;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSelfSacrifice;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("feathered_knife")
public class RitualFeatheredKnife extends Ritual
{
    public static final String ALTAR_RANGE = "altar";
    public static final String DAMAGE_RANGE = "damage";
    public static double rawWillDrain;
    public static double destructiveWillDrain;
    public static double corrosiveWillThreshold;
    public static double steadfastWillThreshold;
    public static double vengefulWillThreshold;
    public static int defaultRefreshTime;
    public int refreshTime;
    public BlockPos altarOffsetPos;
    
    public RitualFeatheredKnife() {
        super("ritualFeatheredKnife", 0, 25000, "ritual.bloodmagic.featheredKnifeRitual");
        this.refreshTime = 20;
        this.altarOffsetPos = new BlockPos(0, 0, 0);
        this.addBlockRange("altar", new AreaDescriptor.Rectangle(new BlockPos(-5, -10, -5), 11, 21, 11));
        this.addBlockRange("damage", new AreaDescriptor.Rectangle(new BlockPos(-15, -20, -15), 31, 41, 31));
        this.setMaximumVolumeAndDistanceOfRange("altar", 0, 10, 15);
        this.setMaximumVolumeAndDistanceOfRange("damage", 0, 25, 15);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        final double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        final double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        final double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        this.refreshTime = this.getRefreshTimeForRawWill(rawWill);
        final boolean consumeRawWill = rawWill >= RitualFeatheredKnife.rawWillDrain && this.refreshTime != RitualFeatheredKnife.defaultRefreshTime;
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final BlockPos altarPos = pos.func_177971_a((Vec3i)this.altarOffsetPos);
        TileEntity tile = world.func_175625_s(altarPos);
        final AreaDescriptor altarRange = masterRitualStone.getBlockRange("altar");
        if (!altarRange.isWithinArea(this.altarOffsetPos) || !(tile instanceof IBloodAltar)) {
            for (final BlockPos newPos : altarRange.getContainedPositions(pos)) {
                final TileEntity nextTile = world.func_175625_s(newPos);
                if (nextTile instanceof IBloodAltar) {
                    tile = nextTile;
                    this.altarOffsetPos = newPos.func_177973_b((Vec3i)pos);
                    altarRange.resetCache();
                    break;
                }
            }
        }
        final boolean useIncense = corrosiveWill >= RitualFeatheredKnife.corrosiveWillThreshold;
        if (tile instanceof IBloodAltar) {
            final IBloodAltar tileAltar = (IBloodAltar)tile;
            final AreaDescriptor damageRange = masterRitualStone.getBlockRange("damage");
            final AxisAlignedBB range = damageRange.getAABB(pos);
            double destructiveDrain = 0.0;
            final List<EntityPlayer> entities = world.func_72872_a((Class)EntityPlayer.class, range);
            for (final EntityPlayer player : entities) {
                float healthThreshold = (steadfastWill >= RitualFeatheredKnife.steadfastWillThreshold) ? 0.7f : 0.3f;
                if (vengefulWill >= RitualFeatheredKnife.vengefulWillThreshold && !player.func_146103_bH().getId().equals(masterRitualStone.getOwner())) {
                    healthThreshold = 0.1f;
                }
                final float health = player.func_110143_aJ();
                final float maxHealth = player.func_110138_aP();
                float sacrificedHealth = 1.0f;
                double lpModifier = 1.0;
                if (health / player.func_110138_aP() > healthThreshold && (!useIncense || !player.func_70644_a(RegistrarBloodMagic.SOUL_FRAY))) {
                    if (useIncense) {
                        final double incenseAmount = PlayerSacrificeHelper.getPlayerIncense(player);
                        sacrificedHealth = health - maxHealth * healthThreshold;
                        lpModifier *= PlayerSacrificeHelper.getModifier(incenseAmount);
                        PlayerSacrificeHelper.setPlayerIncense(player, 0.0);
                        player.func_70690_d(new PotionEffect(RegistrarBloodMagic.SOUL_FRAY, PlayerSacrificeHelper.soulFrayDuration));
                    }
                    if (destructiveWill >= RitualFeatheredKnife.destructiveWillDrain * sacrificedHealth) {
                        lpModifier *= this.getLPModifierForWill(destructiveWill);
                        destructiveWill -= RitualFeatheredKnife.destructiveWillDrain * sacrificedHealth;
                        destructiveDrain += RitualFeatheredKnife.destructiveWillDrain * sacrificedHealth;
                    }
                    if (LivingArmour.hasFullSet(player)) {
                        final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                        final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                        if (armour != null) {
                            final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.selfSacrifice", chestStack);
                            if (upgrade instanceof LivingArmourUpgradeSelfSacrifice) {
                                final double modifier = ((LivingArmourUpgradeSelfSacrifice)upgrade).getSacrificeModifier();
                                lpModifier *= 1.0 + modifier;
                            }
                        }
                    }
                    player.func_70606_j(health - sacrificedHealth);
                    tileAltar.sacrificialDaggerCall((int)(ConfigHandler.values.sacrificialDaggerConversion * lpModifier * sacrificedHealth), false);
                    if (++totalEffects >= maxEffects) {
                        break;
                    }
                    continue;
                }
            }
            if (destructiveDrain > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, destructiveDrain, true);
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
        if (totalEffects > 0 && consumeRawWill) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, RitualFeatheredKnife.rawWillDrain, true);
        }
    }
    
    @Override
    public int getRefreshTime() {
        return this.refreshTime;
    }
    
    @Override
    public int getRefreshCost() {
        return 20;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 1, 0, EnumRuneType.DUSK);
        this.addParallelRunes(components, 2, -1, EnumRuneType.WATER);
        this.addCornerRunes(components, 1, -1, EnumRuneType.AIR);
        this.addOffsetRunes(components, 2, 4, -1, EnumRuneType.FIRE);
        this.addOffsetRunes(components, 2, 4, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 4, 3, 0, EnumRuneType.EARTH);
        this.addCornerRunes(components, 3, 0, EnumRuneType.AIR);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualFeatheredKnife();
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    public double getLPModifierForWill(final double destructiveWill) {
        return 1.0 + destructiveWill * 0.2 / 100.0;
    }
    
    public int getRefreshTimeForRawWill(final double rawWill) {
        if (rawWill >= RitualFeatheredKnife.rawWillDrain) {
            return 10;
        }
        return RitualFeatheredKnife.defaultRefreshTime;
    }
    
    static {
        RitualFeatheredKnife.rawWillDrain = 0.05;
        RitualFeatheredKnife.destructiveWillDrain = 0.05;
        RitualFeatheredKnife.corrosiveWillThreshold = 10.0;
        RitualFeatheredKnife.steadfastWillThreshold = 10.0;
        RitualFeatheredKnife.vengefulWillThreshold = 10.0;
        RitualFeatheredKnife.defaultRefreshTime = 20;
    }
}

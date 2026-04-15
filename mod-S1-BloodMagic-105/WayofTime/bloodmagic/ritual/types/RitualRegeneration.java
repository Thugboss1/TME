// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import java.util.List;
import java.util.Collections;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("regeneration")
public class RitualRegeneration extends Ritual
{
    public static final String HEAL_RANGE = "heal";
    public static final String VAMPIRE_RANGE = "vampire";
    public static final int SACRIFICE_AMOUNT = 100;
    public static final double corrosiveWillDrain = 0.04;
    
    public RitualRegeneration() {
        super("ritualRegeneration", 0, 25000, "ritual.bloodmagic.regenerationRitual");
        this.addBlockRange("heal", new AreaDescriptor.Rectangle(new BlockPos(-15, -15, -15), 31));
        this.addBlockRange("vampire", new AreaDescriptor.Rectangle(new BlockPos(-15, -15, -15), 31));
        this.setMaximumVolumeAndDistanceOfRange("heal", 0, 20, 20);
        this.setMaximumVolumeAndDistanceOfRange("vampire", 0, 20, 20);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        int totalCost = 0;
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        final double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        final double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        final double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        final double vengefulDrain = 0.0;
        final double steadfastDrain = 0.0;
        final double destructiveDrain = 0.0;
        double corrosiveDrain = 0.0;
        final boolean syphonHealth = corrosiveWill >= 0.04;
        final boolean applyAbsorption = false;
        final float absorptionRate = 1.0f;
        final int maxAbsorption = 20;
        final AreaDescriptor healArea = masterRitualStone.getBlockRange("heal");
        final AxisAlignedBB healRange = healArea.getAABB(pos);
        final AreaDescriptor damageArea = masterRitualStone.getBlockRange("vampire");
        final AxisAlignedBB damageRange = damageArea.getAABB(pos);
        final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, healRange);
        final List<EntityPlayer> players = world.func_72872_a((Class)EntityPlayer.class, healRange);
        final List<EntityLivingBase> damagedEntities = world.func_72872_a((Class)EntityLivingBase.class, damageRange);
        if (syphonHealth) {
            for (final EntityPlayer player : players) {
                if (player.func_110143_aJ() <= player.func_110138_aP() - 1.0f) {
                    final float syphonedHealthAmount = this.getSyphonAmountForWill(corrosiveWill);
                    Collections.shuffle(damagedEntities);
                    for (final EntityLivingBase damagedEntity : damagedEntities) {
                        if (damagedEntity instanceof EntityPlayer) {
                            continue;
                        }
                        final float currentHealth = damagedEntity.func_110143_aJ();
                        damagedEntity.func_70097_a((DamageSource)DamageSourceBloodMagic.INSTANCE, Math.min(player.func_110138_aP() - player.func_110143_aJ(), syphonedHealthAmount));
                        final float healthDifference = currentHealth - damagedEntity.func_110143_aJ();
                        if (healthDifference > 0.0f) {
                            corrosiveDrain += 0.04;
                            corrosiveWill -= 0.04;
                            player.func_70691_i(healthDifference);
                            break;
                        }
                        break;
                    }
                }
            }
        }
        for (final EntityLivingBase entity : entities) {
            final float health = entity.func_110143_aJ();
            if (health <= entity.func_110138_aP() - 1.0f && entity.func_70687_e(new PotionEffect(MobEffects.field_76428_l))) {
                if (entity instanceof EntityPlayer) {
                    totalCost += this.getRefreshCost();
                    currentEssence -= this.getRefreshCost();
                }
                else {
                    totalCost += this.getRefreshCost() / 10;
                    currentEssence -= this.getRefreshCost() / 10;
                }
                entity.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 50, 0, false, false));
                if (++totalEffects >= maxEffects) {
                    break;
                }
            }
            if (applyAbsorption && entity instanceof EntityPlayer && applyAbsorption) {
                Utils.addAbsorptionToMaximum(entity, absorptionRate, maxAbsorption, 1000);
            }
        }
        if (corrosiveDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.CORROSIVE, corrosiveDrain, true);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(totalCost));
    }
    
    @Override
    public int getRefreshTime() {
        return 50;
    }
    
    @Override
    public int getRefreshCost() {
        return 100;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        components.accept(new RitualComponent(new BlockPos(4, 0, 0), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(5, 0, -1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(5, 0, 1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(-4, 0, 0), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(-5, 0, -1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(-5, 0, 1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(0, 0, 4), EnumRuneType.FIRE));
        components.accept(new RitualComponent(new BlockPos(1, 0, 5), EnumRuneType.FIRE));
        components.accept(new RitualComponent(new BlockPos(-1, 0, 5), EnumRuneType.FIRE));
        components.accept(new RitualComponent(new BlockPos(0, 0, -4), EnumRuneType.FIRE));
        components.accept(new RitualComponent(new BlockPos(1, 0, -5), EnumRuneType.FIRE));
        components.accept(new RitualComponent(new BlockPos(-1, 0, -5), EnumRuneType.FIRE));
        this.addOffsetRunes(components, 3, 5, 0, EnumRuneType.WATER);
        this.addCornerRunes(components, 3, 0, EnumRuneType.DUSK);
        this.addOffsetRunes(components, 4, 5, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 4, 5, -1, EnumRuneType.EARTH);
        this.addCornerRunes(components, 5, 0, EnumRuneType.EARTH);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualRegeneration();
    }
    
    public float getSyphonAmountForWill(final double corrosiveWill) {
        return 1.0f;
    }
}

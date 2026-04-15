// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("lava")
public class RitualLava extends Ritual
{
    public static final String LAVA_RANGE = "lavaRange";
    public static final String FIRE_FUSE_RANGE = "fireFuse";
    public static final String FIRE_RESIST_RANGE = "fireResist";
    public static final String FIRE_DAMAGE_RANGE = "fireDamage";
    public static final String LAVA_TANK_RANGE = "lavaTank";
    public static final double vengefulWillDrain = 1.0;
    public static final double steadfastWillDrain = 0.5;
    public static final double corrosiveWillDrain = 0.2;
    public static final int corrosiveRefreshTime = 20;
    public int timer;
    
    public RitualLava() {
        super("ritualLava", 0, 10000, "ritual.bloodmagic.lavaRitual");
        this.timer = 0;
        this.addBlockRange("lavaRange", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.addBlockRange("fireFuse", new AreaDescriptor.Rectangle(new BlockPos(-2, -2, -2), 5));
        this.addBlockRange("fireResist", new AreaDescriptor.Rectangle(new BlockPos(0, 0, 0), 1));
        this.addBlockRange("fireDamage", new AreaDescriptor.Rectangle(new BlockPos(0, 0, 0), 1));
        this.addBlockRange("lavaTank", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("lavaRange", 9, 3, 3);
        this.setMaximumVolumeAndDistanceOfRange("fireFuse", 0, 10, 10);
        this.setMaximumVolumeAndDistanceOfRange("fireResist", 0, 10, 10);
        this.setMaximumVolumeAndDistanceOfRange("fireDamage", 0, 10, 10);
        this.setMaximumVolumeAndDistanceOfRange("lavaTank", 1, 10, 10);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        ++this.timer;
        final World world = masterRitualStone.getWorldObj();
        int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        int lpDrain = 0;
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        double rawDrained = 0.0;
        final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(world, pos);
        final AreaDescriptor lavaRange = masterRitualStone.getBlockRange("lavaRange");
        final int maxLavaVolume = this.getMaxVolumeForRange("lavaRange", willConfig, holder);
        if (!lavaRange.isWithinRange(this.getMaxVerticalRadiusForRange("lavaRange", willConfig, holder), this.getMaxHorizontalRadiusForRange("lavaRange", willConfig, holder)) || (maxLavaVolume != 0 && lavaRange.getVolume() > maxLavaVolume)) {
            return;
        }
        for (final BlockPos newPos : lavaRange.getContainedPositions(pos)) {
            final IBlockState state = world.func_180495_p(newPos);
            if (world.func_175623_d(newPos) || Utils.isFlowingLiquid(state)) {
                final int lpCost = this.getLPCostForRawWill(rawWill);
                if (currentEssence < lpCost) {
                    break;
                }
                world.func_175656_a(newPos, Blocks.field_150356_k.func_176223_P());
                currentEssence -= lpCost;
                lpDrain += lpCost;
                if (rawWill <= 0.0) {
                    continue;
                }
                final double drain = this.getWillCostForRawWill(rawWill);
                rawWill -= drain;
                rawDrained += drain;
            }
        }
        if (rawWill > 0.0) {
            final AreaDescriptor chestRange = masterRitualStone.getBlockRange("lavaTank");
            final TileEntity tile = world.func_175625_s((BlockPos)chestRange.getContainedPositions(pos).get(0));
            final double drain2 = this.getWillCostForRawWill(rawWill);
            final int lpCost2 = this.getLPCostForRawWill(rawWill);
            if (rawWill >= drain2 && currentEssence >= lpCost2 && tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                final double filled = handler.fill(new FluidStack(FluidRegistry.LAVA, 1000), true);
                final double ratio = filled / 1000.0;
                rawWill -= drain2 * ratio;
                rawDrained += drain2 * ratio;
                currentEssence -= (int)Math.ceil(lpCost2 * ratio);
                lpDrain += (int)Math.ceil(lpCost2 * ratio);
            }
        }
        double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        if (vengefulWill >= 1.0) {
            double vengefulDrained = 0.0;
            final AreaDescriptor fuseRange = masterRitualStone.getBlockRange("fireFuse");
            final AxisAlignedBB fuseArea = fuseRange.getAABB(pos);
            final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, fuseArea);
            for (final EntityLivingBase entity : entities) {
                if (vengefulWill < 1.0) {
                    break;
                }
                if (entity instanceof EntityPlayer) {
                    continue;
                }
                if (entity.func_70644_a(RegistrarBloodMagic.FIRE_FUSE)) {
                    continue;
                }
                entity.func_70690_d(new PotionEffect(RegistrarBloodMagic.FIRE_FUSE, 100, 0));
                ++vengefulDrained;
                --vengefulWill;
            }
            if (vengefulDrained > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.VENGEFUL, vengefulDrained, true);
            }
        }
        if (steadfastWill >= 0.5) {
            double steadfastDrained = 0.0;
            final AreaDescriptor resistRange = masterRitualStone.getBlockRange("fireResist");
            final int duration = this.getFireResistForWill(steadfastWill);
            final AxisAlignedBB resistArea = resistRange.getAABB(pos);
            final List<EntityPlayer> entities2 = world.func_72872_a((Class)EntityPlayer.class, resistArea);
            for (final EntityPlayer entity2 : entities2) {
                if (steadfastWill < 0.5) {
                    break;
                }
                if (entity2.func_70644_a(MobEffects.field_76426_n) && entity2.func_70660_b(MobEffects.field_76426_n).func_76459_b() >= 2) {
                    continue;
                }
                entity2.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 100, 0));
                steadfastDrained += 0.5;
                steadfastWill -= 0.5;
            }
            if (steadfastDrained > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, steadfastDrained, true);
            }
        }
        if (this.timer % 20 == 0 && corrosiveWill >= 0.2) {
            double corrosiveDrained = 0.0;
            final AreaDescriptor resistRange = masterRitualStone.getBlockRange("fireDamage");
            final float damage = this.getCorrosiveDamageForWill(corrosiveWill);
            final AxisAlignedBB damageArea = resistRange.getAABB(pos);
            final List<EntityLivingBase> entities3 = world.func_72872_a((Class)EntityLivingBase.class, damageArea);
            for (final EntityLivingBase entity3 : entities3) {
                if (corrosiveWill < 0.2) {
                    break;
                }
                if (entity3.field_70128_L || entity3.field_70737_aN > 0 || !Utils.isImmuneToFireDamage(entity3) || !entity3.func_70097_a((DamageSource)DamageSourceBloodMagic.INSTANCE, damage)) {
                    continue;
                }
                corrosiveDrained += 0.2;
                corrosiveWill -= 0.2;
            }
            if (corrosiveDrained > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.CORROSIVE, corrosiveDrained, true);
            }
        }
        if (rawDrained > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, rawDrained, true);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(lpDrain));
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 500;
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 1, 0, EnumRuneType.FIRE);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualLava();
    }
    
    @Override
    public int getMaxVolumeForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("lavaRange".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return 9 + (int)Math.pow(destructiveWill / 10.0, 1.5);
            }
        }
        return this.volumeRangeMap.get(range);
    }
    
    @Override
    public int getMaxVerticalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("lavaRange".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return (int)(3.0 + destructiveWill / 10.0);
            }
        }
        return this.verticalRangeMap.get(range);
    }
    
    @Override
    public int getMaxHorizontalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("lavaRange".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return (int)(3.0 + destructiveWill / 10.0);
            }
        }
        return this.horizontalRangeMap.get(range);
    }
    
    public int getFireResistForWill(final double steadfastWill) {
        return (int)(200.0 + steadfastWill * 3.0);
    }
    
    public float getCorrosiveDamageForWill(final double corrosiveWill) {
        return (float)(1.0 + corrosiveWill * 0.05);
    }
    
    public int getLPCostForRawWill(final double raw) {
        return Math.max((int)(500.0 - raw), 0);
    }
    
    public double getWillCostForRawWill(final double raw) {
        return Math.min(1.0, raw / 500.0);
    }
}

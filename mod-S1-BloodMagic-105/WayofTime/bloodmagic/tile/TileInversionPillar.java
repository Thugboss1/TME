// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import java.util.Collections;
import net.minecraft.world.World;
import net.minecraftforge.common.model.animation.CapabilityAnimation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.animation.Event;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import java.util.Locale;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.util.BMLog;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.inversion.InversionPillarHandler;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import WayofTime.bloodmagic.tile.base.TileTicking;

public class TileInversionPillar extends TileTicking
{
    public static final double maxWillForChunk = 1000.0;
    public static double willPerOperation;
    public static double inversionPerOperation;
    public static double addedInversionPerFailedCheck;
    public static double inversionToIncreaseRadius;
    public static double inversionToAddPillar;
    public static double operationThreshold;
    public static double inversionToSpreadWill;
    public static double willPushRate;
    public static double inversionCostPerWillSpread;
    public static double minimumWillForChunkWhenSpreading;
    private final IAnimationStateMachine asm;
    private final TimeValues.VariableValue animationOffset;
    private final TimeValues.VariableValue cycleLength;
    public EnumDemonWillType type;
    public double currentInversion;
    public int consecutiveFailedChecks;
    public int consecutiveFailedAirChecks;
    public int currentInfectionRadius;
    public int counter;
    public boolean isRegistered;
    private float animationOffsetValue;
    
    public TileInversionPillar() {
        this(EnumDemonWillType.DEFAULT);
    }
    
    public TileInversionPillar(final EnumDemonWillType type) {
        this.animationOffset = new TimeValues.VariableValue(0.0f);
        this.cycleLength = new TimeValues.VariableValue(4.0f);
        this.currentInversion = 0.0;
        this.consecutiveFailedChecks = 0;
        this.consecutiveFailedAirChecks = 0;
        this.currentInfectionRadius = 1;
        this.counter = 0;
        this.isRegistered = false;
        this.animationOffsetValue = 0.0f;
        this.type = type;
        this.asm = BloodMagic.proxy.load(new ResourceLocation("bloodmagic".toLowerCase(), "asms/block/inversion_pillar.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"offset", (Object)this.animationOffset, (Object)"cycle_length", (Object)this.cycleLength));
        this.animationOffsetValue = -1.0f;
    }
    
    @Override
    public void onUpdate() {
        if (this.animationOffsetValue < 0.0f) {
            this.animationOffsetValue = this.func_145831_w().func_82737_E() * this.func_145831_w().field_73012_v.nextFloat();
            this.animationOffset.setValue(this.animationOffsetValue);
        }
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        if (!this.isRegistered) {
            this.isRegistered = InversionPillarHandler.addPillarToMap(this.func_145831_w(), this.getType(), this.func_174877_v());
        }
        ++this.counter;
        final double currentWill = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, this.type);
        if (this.counter % 1 == 0) {
            final List<BlockPos> pillarList = this.getNearbyPillarsExcludingThis();
            this.generateWillForNearbyPillars(currentWill, pillarList);
            this.generateInversionForNearbyPillars(currentWill, pillarList);
            final int pollute = this.polluteNearbyBlocks(currentWill);
            if (pollute == 1) {
                this.currentInversion += TileInversionPillar.addedInversionPerFailedCheck;
                ++this.consecutiveFailedChecks;
            }
            else if (pollute == 3) {
                this.currentInversion += TileInversionPillar.addedInversionPerFailedCheck;
                ++this.consecutiveFailedAirChecks;
            }
            else if (pollute == 0) {
                this.consecutiveFailedChecks = 0;
                this.consecutiveFailedAirChecks = 0;
            }
            if (this.consecutiveFailedAirChecks > 100) {
                this.createObstructionsInAir();
            }
            if (this.currentInversion >= TileInversionPillar.inversionToSpreadWill) {
                this.spreadWillToSurroundingChunks();
            }
            if (this.consecutiveFailedChecks > 5 * this.currentInfectionRadius && this.currentInversion >= TileInversionPillar.inversionToIncreaseRadius) {
                ++this.currentInfectionRadius;
                this.consecutiveFailedChecks = 0;
                this.currentInversion -= TileInversionPillar.inversionToIncreaseRadius;
                BMLog.DEBUG.info("Increasing radius!", new Object[0]);
            }
            else if (this.consecutiveFailedAirChecks > 25 * this.currentInfectionRadius) {
                ++this.currentInfectionRadius;
                this.consecutiveFailedChecks = 0;
                this.currentInversion -= TileInversionPillar.inversionToIncreaseRadius;
                BMLog.DEBUG.info("Increasing radius due to being in the air!", new Object[0]);
            }
            if (this.currentInfectionRadius >= 8 && this.currentInversion >= TileInversionPillar.inversionToAddPillar) {
                final List<BlockPos> allConnectedPos = InversionPillarHandler.getAllConnectedPillars(this.func_145831_w(), this.type, this.field_174879_c);
                final BlockPos candidatePos = findCandidatePositionForPillar(this.func_145831_w(), this.type, this.field_174879_c, allConnectedPos, 5.0, 10.0);
                if (!candidatePos.equals((Object)BlockPos.field_177992_a)) {
                    this.currentInversion = 0.0;
                    final IBlockState pillarState = RegistrarBloodMagicBlocks.INVERSION_PILLAR.func_176203_a(this.type.ordinal());
                    final IBlockState bottomState = RegistrarBloodMagicBlocks.INVERSION_PILLAR_END.func_176203_a(this.type.ordinal() * 2);
                    final IBlockState topState = RegistrarBloodMagicBlocks.INVERSION_PILLAR_END.func_176203_a(this.type.ordinal() * 2 + 1);
                    this.func_145831_w().func_175656_a(candidatePos, pillarState);
                    this.func_145831_w().func_175656_a(candidatePos.func_177977_b(), bottomState);
                    this.func_145831_w().func_175656_a(candidatePos.func_177984_a(), topState);
                }
            }
        }
    }
    
    public void createObstructionsInAir() {
        if (this.currentInversion > 1000.0) {
            final Vec3d vec = new Vec3d(this.func_145831_w().field_73012_v.nextDouble() * 2.0 - 1.0, this.func_145831_w().field_73012_v.nextDouble() * 2.0 - 1.0, this.func_145831_w().field_73012_v.nextDouble() * 2.0 - 1.0).func_72432_b().func_186678_a((double)(2 * this.currentInfectionRadius));
            final BlockPos centralPos = this.field_174879_c.func_177963_a(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
            this.func_145831_w().func_175656_a(centralPos, RegistrarBloodMagicBlocks.DEMON_EXTRAS.func_176203_a(0));
            this.currentInversion -= 1000.0;
        }
    }
    
    public void spreadWillToSurroundingChunks() {
        final double currentAmount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, this.type);
        if (currentAmount <= TileInversionPillar.minimumWillForChunkWhenSpreading) {
            return;
        }
        for (final EnumFacing side : EnumFacing.field_176754_o) {
            final BlockPos offsetPos = this.field_174879_c.func_177967_a(side, 16);
            final double sideAmount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), offsetPos, this.type);
            if (currentAmount > sideAmount) {
                final double drainAmount = Math.min((currentAmount - sideAmount) / 2.0, TileInversionPillar.willPushRate);
                if (drainAmount >= TileInversionPillar.willPushRate / 2.0) {
                    double drain = WorldDemonWillHandler.drainWill(this.func_145831_w(), this.field_174879_c, this.type, drainAmount, true);
                    drain = WorldDemonWillHandler.fillWillToMaximum(this.func_145831_w(), offsetPos, this.type, drain, 1000.0, true);
                    this.currentInversion -= drain * TileInversionPillar.inversionCostPerWillSpread;
                }
            }
        }
    }
    
    public void removePillarFromMap() {
        if (!this.func_145831_w().field_72995_K) {
            InversionPillarHandler.removePillarFromMap(this.func_145831_w(), this.type, this.field_174879_c);
        }
    }
    
    public List<BlockPos> getNearbyPillarsExcludingThis() {
        return InversionPillarHandler.getNearbyPillars(this.func_145831_w(), this.type, this.field_174879_c);
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        if (!tag.func_74764_b("demonWillType")) {
            this.type = EnumDemonWillType.DEFAULT;
        }
        this.type = EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH));
        this.currentInversion = tag.func_74769_h("currentInversion");
        this.currentInfectionRadius = tag.func_74762_e("currentInfectionRadius");
        this.consecutiveFailedChecks = tag.func_74762_e("consecutiveFailedChecks");
        this.animationOffsetValue = tag.func_74760_g("animationOffset");
        this.animationOffset.setValue(this.animationOffsetValue);
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74778_a("demonWillType", this.type.toString());
        tag.func_74780_a("currentInversion", this.currentInversion);
        tag.func_74768_a("currentInfectionRadius", this.currentInfectionRadius);
        tag.func_74768_a("consecutiveFailedChecks", this.consecutiveFailedChecks);
        tag.func_74776_a("animationOffset", this.animationOffsetValue);
        return tag;
    }
    
    public void generateWillForNearbyPillars(final double currentWillInChunk, final List<BlockPos> offsetPositions) {
        double totalGeneratedWill = 0.0;
        final double willFactor = currentWillInChunk / 1000.0;
        for (final BlockPos offsetPos : offsetPositions) {
            final double distanceSquared = offsetPos.func_177951_i((Vec3i)this.field_174879_c);
            totalGeneratedWill += willFactor * 343.0 / (343.0 + Math.pow(distanceSquared, 1.0));
        }
        if (totalGeneratedWill > 0.0) {
            WorldDemonWillHandler.fillWillToMaximum(this.func_145831_w(), this.field_174879_c, this.type, totalGeneratedWill, 1000.0, true);
        }
    }
    
    public void generateInversionForNearbyPillars(final double currentWillInChunk, final List<BlockPos> offsetPositions) {
        double totalGeneratedInversion;
        final double willFactor = totalGeneratedInversion = currentWillInChunk / 400.0;
        for (final BlockPos offsetPos : offsetPositions) {
            final double distanceSquared = offsetPos.func_177951_i((Vec3i)this.field_174879_c);
            totalGeneratedInversion += 3125.0 / (3125.0 + Math.pow(distanceSquared, 2.0));
        }
        this.currentInversion = Math.max(0.0, this.currentInversion + totalGeneratedInversion);
    }
    
    public int polluteNearbyBlocks(final double currentWillInChunk) {
        if (currentWillInChunk < TileInversionPillar.operationThreshold || this.currentInversion < TileInversionPillar.inversionPerOperation) {
            return 2;
        }
        int i = 0;
        while (i < this.currentInfectionRadius) {
            double xOff = (this.func_145831_w().field_73012_v.nextBoolean() ? 1 : -1) * (this.func_145831_w().field_73012_v.nextGaussian() + 1.0) * this.currentInfectionRadius;
            double yOff = (this.func_145831_w().field_73012_v.nextBoolean() ? 1 : -1) * (this.func_145831_w().field_73012_v.nextGaussian() + 1.0) * this.currentInfectionRadius;
            double zOff = (this.func_145831_w().field_73012_v.nextBoolean() ? 1 : -1) * (this.func_145831_w().field_73012_v.nextGaussian() + 1.0) * this.currentInfectionRadius;
            final double r2 = xOff * xOff + yOff * yOff + zOff * zOff;
            final int maxInfectionRadius2 = 9 * this.currentInfectionRadius * this.currentInfectionRadius;
            if (r2 > maxInfectionRadius2) {
                final double factor = Math.sqrt(maxInfectionRadius2 / r2);
                xOff *= factor;
                yOff *= factor;
                zOff *= factor;
            }
            final BlockPos offsetPos = this.field_174879_c.func_177963_a(xOff + 0.5, yOff + 0.5, zOff + 0.5);
            if (offsetPos.equals((Object)this.field_174879_c)) {
                return 1;
            }
            final IBlockState state = this.func_145831_w().func_180495_p(offsetPos);
            if (!state.func_177230_c().isAir(state, (IBlockAccess)this.func_145831_w(), offsetPos)) {
                final Block block = state.func_177230_c();
                if ((block == Blocks.field_150346_d || block == Blocks.field_150348_b || block == Blocks.field_150349_c) && this.func_145831_w().func_175656_a(offsetPos, RegistrarBloodMagicBlocks.DEMON_EXTRAS.func_176203_a(0))) {
                    WorldDemonWillHandler.drainWill(this.func_145831_w(), this.field_174879_c, this.type, TileInversionPillar.willPerOperation, true);
                    this.currentInversion -= TileInversionPillar.inversionPerOperation;
                    return 0;
                }
                return 1;
            }
            else {
                ++i;
            }
        }
        return 3;
    }
    
    public void handleEvents(final float time, final Iterable<Event> pastEvents) {
        for (final Event event : pastEvents) {
            BMLog.DEBUG.info("Event: " + event.event() + " " + event.offset() + " " + this.func_174877_v() + " " + time, new Object[0]);
        }
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing side) {
        if (capability == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public IAnimationStateMachine getAsm() {
        return this.asm;
    }
    
    public float getAnimationOffsetValue() {
        return this.animationOffsetValue;
    }
    
    public void setAnimationOffsetValue(final float animationOffsetValue) {
        this.animationOffsetValue = animationOffsetValue;
    }
    
    public TimeValues.VariableValue getAnimationOffset() {
        return this.animationOffset;
    }
    
    public TimeValues.VariableValue getCycleLength() {
        return this.cycleLength;
    }
    
    public EnumDemonWillType getType() {
        return this.type;
    }
    
    public void setType(final EnumDemonWillType type) {
        this.type = type;
    }
    
    public double getCurrentInversion() {
        return this.currentInversion;
    }
    
    public void setCurrentInversion(final double currentInversion) {
        this.currentInversion = currentInversion;
    }
    
    public int getConsecutiveFailedChecks() {
        return this.consecutiveFailedChecks;
    }
    
    public void setConsecutiveFailedChecks(final int consecutiveFailedChecks) {
        this.consecutiveFailedChecks = consecutiveFailedChecks;
    }
    
    public int getConsecutiveFailedAirChecks() {
        return this.consecutiveFailedAirChecks;
    }
    
    public void setConsecutiveFailedAirChecks(final int consecutiveFailedAirChecks) {
        this.consecutiveFailedAirChecks = consecutiveFailedAirChecks;
    }
    
    public int getCurrentInfectionRadius() {
        return this.currentInfectionRadius;
    }
    
    public void setCurrentInfectionRadius(final int currentInfectionRadius) {
        this.currentInfectionRadius = currentInfectionRadius;
    }
    
    public int getCounter() {
        return this.counter;
    }
    
    public void setCounter(final int counter) {
        this.counter = counter;
    }
    
    public boolean isRegistered() {
        return this.isRegistered;
    }
    
    public void setRegistered(final boolean registered) {
        this.isRegistered = registered;
    }
    
    public static BlockPos findCandidatePositionForPillar(final World world, final EnumDemonWillType type, final BlockPos pos, final List<BlockPos> posList, final double tooCloseDistance, final double wantedAverageDistance) {
        final int maxIterations = 100;
        final int heightCheckRange = 3;
        for (int i = 0; i < maxIterations; ++i) {
            Collections.shuffle(posList);
            final BlockPos pillarPos = posList.get(0);
            final Vec3d vec = new Vec3d(world.field_73012_v.nextDouble() * 2.0 - 1.0, world.field_73012_v.nextDouble() * 2.0 - 1.0, world.field_73012_v.nextDouble() * 2.0 - 1.0).func_72432_b().func_186678_a(wantedAverageDistance);
            final BlockPos centralPos = pillarPos.func_177963_a(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
            BlockPos testPos = null;
        Label_0224:
            for (int h = 0; h <= heightCheckRange; ++h) {
                for (int sig = -1; sig <= 1; sig += ((h > 0) ? 2 : 3)) {
                    final BlockPos candidatePos = centralPos.func_177982_a(0, sig * h, 0);
                    if (world.func_175623_d(candidatePos) && world.func_175623_d(candidatePos.func_177984_a()) && world.func_175623_d(candidatePos.func_177977_b()) && !world.func_175623_d(candidatePos.func_177979_c(2))) {
                        testPos = candidatePos;
                        break Label_0224;
                    }
                }
            }
            if (testPos != null) {
                boolean isValid = true;
                for (final BlockPos pillarTestPos : posList) {
                    if (pillarTestPos.func_177951_i((Vec3i)testPos) <= tooCloseDistance * tooCloseDistance) {
                        isValid = false;
                        break;
                    }
                }
                if (isValid) {
                    return testPos;
                }
            }
        }
        return BlockPos.field_177992_a;
    }
    
    public static double getWillPerOperation() {
        return TileInversionPillar.willPerOperation;
    }
    
    public static void setWillPerOperation(final double willPerOperation) {
        TileInversionPillar.willPerOperation = willPerOperation;
    }
    
    public static double getInversionPerOperation() {
        return TileInversionPillar.inversionPerOperation;
    }
    
    public static void setInversionPerOperation(final double inversionPerOperation) {
        TileInversionPillar.inversionPerOperation = inversionPerOperation;
    }
    
    public static double getAddedInversionPerFailedCheck() {
        return TileInversionPillar.addedInversionPerFailedCheck;
    }
    
    public static void setAddedInversionPerFailedCheck(final double addedInversionPerFailedCheck) {
        TileInversionPillar.addedInversionPerFailedCheck = addedInversionPerFailedCheck;
    }
    
    public static double getInversionToIncreaseRadius() {
        return TileInversionPillar.inversionToIncreaseRadius;
    }
    
    public static void setInversionToIncreaseRadius(final double inversionToIncreaseRadius) {
        TileInversionPillar.inversionToIncreaseRadius = inversionToIncreaseRadius;
    }
    
    public static double getInversionToAddPillar() {
        return TileInversionPillar.inversionToAddPillar;
    }
    
    public static void setInversionToAddPillar(final double inversionToAddPillar) {
        TileInversionPillar.inversionToAddPillar = inversionToAddPillar;
    }
    
    public static double getOperationThreshold() {
        return TileInversionPillar.operationThreshold;
    }
    
    public static void setOperationThreshold(final double operationThreshold) {
        TileInversionPillar.operationThreshold = operationThreshold;
    }
    
    public static double getInversionToSpreadWill() {
        return TileInversionPillar.inversionToSpreadWill;
    }
    
    public static void setInversionToSpreadWill(final double inversionToSpreadWill) {
        TileInversionPillar.inversionToSpreadWill = inversionToSpreadWill;
    }
    
    public static double getWillPushRate() {
        return TileInversionPillar.willPushRate;
    }
    
    public static void setWillPushRate(final double willPushRate) {
        TileInversionPillar.willPushRate = willPushRate;
    }
    
    public static double getInversionCostPerWillSpread() {
        return TileInversionPillar.inversionCostPerWillSpread;
    }
    
    public static void setInversionCostPerWillSpread(final double inversionCostPerWillSpread) {
        TileInversionPillar.inversionCostPerWillSpread = inversionCostPerWillSpread;
    }
    
    public static double getMinimumWillForChunkWhenSpreading() {
        return TileInversionPillar.minimumWillForChunkWhenSpreading;
    }
    
    public static void setMinimumWillForChunkWhenSpreading(final double minimumWillForChunkWhenSpreading) {
        TileInversionPillar.minimumWillForChunkWhenSpreading = minimumWillForChunkWhenSpreading;
    }
    
    public static double getMaxWillForChunk() {
        return 1000.0;
    }
    
    static {
        TileInversionPillar.willPerOperation = 0.5;
        TileInversionPillar.inversionPerOperation = 4.0;
        TileInversionPillar.addedInversionPerFailedCheck = 1.0;
        TileInversionPillar.inversionToIncreaseRadius = 100.0;
        TileInversionPillar.inversionToAddPillar = 200.0;
        TileInversionPillar.operationThreshold = 20.0;
        TileInversionPillar.inversionToSpreadWill = 200.0;
        TileInversionPillar.willPushRate = 1.0;
        TileInversionPillar.inversionCostPerWillSpread = 4.0;
        TileInversionPillar.minimumWillForChunkWhenSpreading = 100.0;
    }
}

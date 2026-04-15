// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual;

import net.minecraftforge.fluids.FluidRegistry;
import com.google.common.collect.Sets;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import com.google.common.collect.Iterables;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import java.util.ArrayList;
import arcaratus.bloodarsenal.block.BlockStasisPlate;
import net.minecraft.block.BlockFire;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.core.data.SoulTicket;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import WayofTime.bloodmagic.tile.TileBloodTank;
import java.util.List;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.Collection;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import arcaratus.bloodarsenal.util.TriFunction;
import java.util.function.BiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import java.util.Set;
import WayofTime.bloodmagic.ritual.RitualRegister;

@RitualRegister("blood_burner")
public class RitualBloodBurner extends RitualBloodArsenal
{
    public static Set<Item> IGNITERS;
    public static Set<Fluid> ACCEPTABLE_FLUIDS;
    private static final Set<BlockPos> FIRE_POS;
    private static final Set<BlockPos> GLOWSTONE_POS;
    private static final Set<BlockPos> LAVA_POS;
    private static final Set<BlockPos> LIFE_ESSENCE_POS;
    private static final Set<BlockPos> FIRING_POS;
    private static final BiFunction<Integer, Integer, BiFunction<Integer, Integer, Integer>> TOTAL_RF;
    private static final TriFunction<Integer, Integer, Integer, Integer> TIME;
    private boolean active;
    private int secondsLeft;
    private int rateRF;
    
    public RitualBloodBurner() {
        super("blood_burner", 0, ConfigHandler.rituals.bloodBurnerRitualActivationCost, 1, ConfigHandler.rituals.bloodBurnerRitualRefreshCost);
        this.active = false;
        this.secondsLeft = 0;
        this.rateRF = 0;
    }
    
    @Override
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (!this.checkStructure(world, pos)) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.configuration", true);
            return false;
        }
        final List<TileBloodTank> lavaTanks = this.getTanks(world, pos, RitualBloodBurner.LAVA_POS);
        final int lavaAmount = this.getFluidNumber(lavaTanks, true);
        if (lavaAmount < 1000) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.not_enough_lava", true);
            return false;
        }
        final List<TileBloodTank> lifeEssenceTanks = this.getTanks(world, pos, RitualBloodBurner.LIFE_ESSENCE_POS);
        final int lifeEssenceAmount = this.getFluidNumber(lifeEssenceTanks, false);
        if (lifeEssenceAmount < 1000) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.not_enough_life_essence", true);
            return false;
        }
        final List<TileStasisPlate> stasisPlates = this.getStasisPlates(world, pos);
        if (stasisPlates.stream().noneMatch(stasisPlate -> {
            final ItemStack plateStack = stasisPlate.func_70301_a(0);
            final boolean b;
            if (!plateStack.func_190926_b()) {
                if (ItemStack.func_179545_c(plateStack, new ItemStack(Items.field_151114_aO)) || ItemStack.func_179545_c(plateStack, EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack())) {
                    return b;
                }
            }
            return b;
        })) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.no_glowstone", true);
            return false;
        }
        final ItemStack igniter = ((TileStasisPlate)world.func_175625_s(pos.func_177982_a(0, 1, 0))).func_70301_a(0);
        if (igniter.func_190926_b() || RitualBloodBurner.IGNITERS.stream().noneMatch(item -> ItemStack.func_179545_c(igniter, new ItemStack(item)))) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.no_igniter", true);
            return false;
        }
        return true;
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (this.checkStructure(world, pos)) {
            final List<TileBloodTank> lavaTanks = this.getTanks(world, pos, RitualBloodBurner.LAVA_POS);
            final List<TileBloodTank> lifeEssenceTanks = this.getTanks(world, pos, RitualBloodBurner.LIFE_ESSENCE_POS);
            final int lavaAmount = this.getFluidNumber(lavaTanks, true);
            final int lifeEssenceAmount = this.getFluidNumber(lifeEssenceTanks, false);
            final int dustAmount = this.getTotalDustAmount(this.getStasisPlates(world, pos));
            if (this.active) {
                if (this.secondsLeft > 0 && this.rateRF > 0) {
                    final TileEntity energyHandler = world.func_175625_s(pos.func_177982_a(0, 2, 0));
                    if (energyHandler != null && energyHandler.hasCapability(CapabilityEnergy.ENERGY, EnumFacing.DOWN)) {
                        world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, pos.func_177956_o() + 4.5, pos.func_177952_p() + 0.5, 0.0, 0.0, 0.0, new int[] { 0 });
                        ((IEnergyStorage)energyHandler.getCapability(CapabilityEnergy.ENERGY, EnumFacing.DOWN)).receiveEnergy(this.rateRF, false);
                        --this.secondsLeft;
                        if (world.func_72820_D() % 4L == 0L) {
                            network.syphon(SoulTicket.block(world, pos, (int)(ConfigHandler.rituals.bloodBurnerRitualNetworkCost * Math.log10(this.rateRF))));
                            if (world instanceof WorldServer) {
                                final WorldServer server = (WorldServer)world;
                                server.func_175739_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 5, 0.2, 0.0, 0.2, 0.2, new int[0]);
                                server.func_175739_a(EnumParticleTypes.FLAME, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 10, 0.2, 0.0, 0.2, 0.2, new int[0]);
                            }
                        }
                    }
                    for (BlockPos firingPos : RitualBloodBurner.FIRING_POS) {
                        firingPos = pos.func_177971_a((Vec3i)firingPos);
                        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)firingPos.func_177958_n(), (double)firingPos.func_177956_o(), (double)firingPos.func_177952_p(), false));
                        if (world.func_180495_p(firingPos) == Blocks.field_150350_a) {
                            world.func_180501_a(firingPos, Blocks.field_150480_ab.func_176223_P(), 11);
                        }
                    }
                }
                else if (this.secondsLeft <= 0) {
                    if (lifeEssenceAmount >= 1000 && lavaAmount >= 1000 && dustAmount > 0) {
                        this.startBurn(world, pos, lavaAmount, lifeEssenceAmount, lavaTanks, lifeEssenceTanks);
                    }
                    else {
                        this.endRitual(world, pos, masterRitualStone);
                    }
                }
            }
            else if (lifeEssenceAmount >= 1000 && lavaAmount >= 1000 && dustAmount > 0) {
                this.startBurn(world, pos, lavaAmount, lifeEssenceAmount, lavaTanks, lifeEssenceTanks);
            }
            else {
                this.endRitual(world, pos, masterRitualStone);
            }
        }
        else {
            this.endRitual(world, pos, masterRitualStone);
        }
    }
    
    private void startBurn(final World world, final BlockPos pos, final int lavaAmount, final int lifeEssenceAmount, final List<TileBloodTank> lavaTanks, final List<TileBloodTank> lifeEssenceTanks) {
        final TileStasisPlate stasisPlate = (TileStasisPlate)world.func_175625_s(pos.func_177982_a(0, 1, 0));
        final ItemStack igniter = stasisPlate.func_70301_a(0);
        final int u = ItemStack.func_179545_c(igniter, new ItemStack(RegistrarBloodArsenalItems.BOUND_IGNITER)) ? 2 : 1;
        final int g = (int)Math.pow(this.getTotalDustAmount(this.getStasisPlates(world, pos)), 2.0);
        final int time = RitualBloodBurner.TIME.apply(lifeEssenceAmount, g, lavaAmount);
        final int totalRF = RitualBloodBurner.TOTAL_RF.apply(lifeEssenceAmount, g).apply(u, lavaAmount);
        final int rate = totalRF / time;
        this.active = true;
        this.secondsLeft = time;
        this.rateRF = rate;
        for (final TileStasisPlate plate : this.getStasisPlates(world, pos)) {
            plate.setStasis(true);
        }
        this.shrinkInputs(world, pos, lifeEssenceTanks, lavaTanks);
        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)(pos.func_177958_n() + 6), (double)(pos.func_177956_o() + 5), (double)(pos.func_177952_p() + 6), false));
        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)(pos.func_177958_n() + 6), (double)(pos.func_177956_o() + 5), (double)(pos.func_177952_p() - 6), false));
        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)(pos.func_177958_n() - 6), (double)(pos.func_177956_o() + 5), (double)(pos.func_177952_p() + 6), false));
        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)(pos.func_177958_n() - 6), (double)(pos.func_177956_o() + 5), (double)(pos.func_177952_p() - 6), false));
    }
    
    private void endRitual(final World world, final BlockPos pos, final IMasterRitualStone mrs) {
        world.func_72876_a((Entity)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 0.0f, false);
        for (final TileStasisPlate plate : this.getStasisPlates(world, pos)) {
            plate.setStasis(false);
        }
        this.active = false;
        this.secondsLeft = 0;
        this.rateRF = 0;
        mrs.setActive(false);
    }
    
    private boolean checkStructure(final World world, final BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos.func_177982_a(0, 2, 0));
        if (tile == null || !tile.hasCapability(CapabilityEnergy.ENERGY, EnumFacing.DOWN)) {
            return false;
        }
        tile = world.func_175625_s(pos.func_177982_a(0, 1, 0));
        if (!(tile instanceof TileStasisPlate)) {
            return false;
        }
        for (final BlockPos firePos : RitualBloodBurner.FIRE_POS) {
            if (!(world.func_180495_p(pos.func_177971_a((Vec3i)firePos)).func_177230_c() instanceof BlockFire)) {
                return false;
            }
        }
        for (final BlockPos glowstonePos : RitualBloodBurner.GLOWSTONE_POS) {
            if (!(world.func_180495_p(pos.func_177971_a((Vec3i)glowstonePos)).func_177230_c() instanceof BlockStasisPlate)) {
                return false;
            }
        }
        return true;
    }
    
    private List<TileBloodTank> getTanks(final World world, final BlockPos pos, final Collection<BlockPos> tankPositions) {
        final List<TileBloodTank> tanks = new ArrayList<TileBloodTank>();
        for (final BlockPos tankPos : tankPositions) {
            final BlockPos actualPos = pos.func_177971_a((Vec3i)tankPos);
            final TileEntity tank = world.func_175625_s(actualPos);
            if (tank instanceof TileBloodTank) {
                world.markAndNotifyBlock(actualPos, world.func_175726_f(actualPos), world.func_180495_p(actualPos), world.func_180495_p(actualPos), 3);
                if (((TileBloodTank)tank).getTank().getFluidAmount() <= 0 || !RitualBloodBurner.ACCEPTABLE_FLUIDS.contains(((TileBloodTank)tank).getTank().getFluid().getFluid())) {
                    continue;
                }
                tanks.add((TileBloodTank)tank);
            }
        }
        return tanks;
    }
    
    private int getFluidNumber(final List<TileBloodTank> tanks, final boolean lava) {
        if (lava) {
            return 1000 * tanks.stream().mapToInt(t -> Math.min(t.getTank().getFluidAmount(), 1000) / 1000).sum();
        }
        return tanks.stream().mapToInt(t -> ((t.getTank().getFluid().getFluid() == RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE) ? 4 : 1) * Math.min(t.getTank().getFluidAmount(), 1000)).sum();
    }
    
    private List<TileStasisPlate> getStasisPlates(final World world, final BlockPos pos) {
        final List<TileStasisPlate> plates = new ArrayList<TileStasisPlate>();
        for (final BlockPos platePos : RitualBloodBurner.GLOWSTONE_POS) {
            if (world.func_175625_s(pos.func_177971_a((Vec3i)platePos)) instanceof TileStasisPlate) {
                plates.add((TileStasisPlate)world.func_175625_s(pos.func_177971_a((Vec3i)platePos)));
            }
        }
        return plates;
    }
    
    private int getTotalDustAmount(final List<TileStasisPlate> stasisPlates) {
        int amount = 0;
        for (final TileStasisPlate stasisPlate : stasisPlates) {
            if (!stasisPlate.func_70301_a(0).func_190926_b()) {
                if (stasisPlate.func_70301_a(0).func_77973_b() == Items.field_151114_aO) {
                    ++amount;
                }
                else {
                    if (stasisPlate.func_70301_a(0).func_77973_b() != EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getItem()) {
                        continue;
                    }
                    amount += 2;
                }
            }
        }
        return amount;
    }
    
    private void shrinkInputs(final World world, final BlockPos pos, final List<TileBloodTank> lifeEssenceTanks, final List<TileBloodTank> lavaTanks) {
        for (final TileBloodTank tank : Iterables.concat((Iterable)lifeEssenceTanks, (Iterable)lavaTanks)) {
            tank.getTank().drain((tank.getTank().getFluid().getFluid() == RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE) ? 250 : 1000, true);
        }
        for (final TileStasisPlate stasisPlate : this.getStasisPlates(world, pos)) {
            final ItemStack plateStack = stasisPlate.func_70301_a(0);
            if (!plateStack.func_190926_b() && (ItemStack.func_179545_c(plateStack, new ItemStack(Items.field_151114_aO)) || ItemStack.func_179545_c(plateStack, EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack()))) {
                plateStack.func_190918_g(1);
                stasisPlate.func_70299_a(0, plateStack);
            }
        }
    }
    
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune((Consumer)components, 0, -1, 0, EnumRuneType.FIRE);
        this.addParallelRunes((Consumer)components, 2, -1, EnumRuneType.FIRE);
        this.addOffsetRunes((Consumer)components, 1, 2, -1, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 2, -1, EnumRuneType.BLANK);
        this.addParallelRunes((Consumer)components, 2, 0, EnumRuneType.AIR);
        this.addOffsetRunes((Consumer)components, 1, 2, 0, EnumRuneType.AIR);
        this.addCornerRunes((Consumer)components, 2, 0, EnumRuneType.AIR);
        this.addParallelRunes((Consumer)components, 3, 0, EnumRuneType.DUSK);
        this.addOffsetRunes((Consumer)components, 3, 1, 0, EnumRuneType.FIRE);
        this.addOffsetRunes((Consumer)components, 3, 2, 0, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 3, 0, EnumRuneType.BLANK);
        this.addParallelRunes((Consumer)components, 4, 0, EnumRuneType.WATER);
        this.addOffsetRunes((Consumer)components, 4, 1, 0, EnumRuneType.EARTH);
        this.addOffsetRunes((Consumer)components, 4, 2, 0, EnumRuneType.WATER);
        this.addOffsetRunes((Consumer)components, 4, 3, 0, EnumRuneType.EARTH);
        this.addCornerRunes((Consumer)components, 4, 0, EnumRuneType.WATER);
        this.addOffsetRunes((Consumer)components, 6, 5, -1, EnumRuneType.DUSK);
        this.addCornerRunes((Consumer)components, 6, -1, EnumRuneType.DUSK);
        this.addCornerRunes((Consumer)components, 5, -1, EnumRuneType.DUSK);
        for (int y = 0; y < 6; ++y) {
            if (y % 2 == 0) {
                this.addOffsetRunes((Consumer)components, 6, 5, y, EnumRuneType.FIRE);
            }
            this.addCornerRunes((Consumer)components, 6, y, EnumRuneType.FIRE);
        }
    }
    
    public Ritual getNewCopy() {
        return new RitualBloodBurner();
    }
    
    static {
        RitualBloodBurner.IGNITERS = Sets.newHashSet((Object[])new Item[] { Items.field_151033_d });
        RitualBloodBurner.ACCEPTABLE_FLUIDS = Sets.newHashSet((Object[])new Fluid[] { FluidRegistry.LAVA, FluidRegistry.getFluid("lifeEssence") });
        FIRE_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 0, 1), new BlockPos(-1, 0, 1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, -1) });
        GLOWSTONE_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(2, 1, 0), new BlockPos(-2, 1, 0), new BlockPos(0, 1, 2), new BlockPos(0, 1, -2), new BlockPos(2, 1, 1), new BlockPos(2, 1, -1), new BlockPos(-2, 1, 1), new BlockPos(-2, 1, -1), new BlockPos(1, 1, 2), new BlockPos(1, 1, -2), new BlockPos(-1, 1, 2), new BlockPos(-1, 1, -2), new BlockPos(2, 1, 2), new BlockPos(2, 1, -2), new BlockPos(-2, 1, 2), new BlockPos(-2, 1, -2) });
        LAVA_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(3, 1, 1), new BlockPos(3, 1, -1), new BlockPos(-3, 1, 1), new BlockPos(-3, 1, -1), new BlockPos(3, 1, 2), new BlockPos(-3, 1, 2), new BlockPos(3, 1, -2), new BlockPos(-3, 1, -2), new BlockPos(1, 1, 3), new BlockPos(-1, 1, 3), new BlockPos(1, 1, -3), new BlockPos(-1, 1, -3), new BlockPos(2, 1, 3), new BlockPos(-2, 1, 3), new BlockPos(2, 1, -3), new BlockPos(-2, 1, -3) });
        LIFE_ESSENCE_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(4, 1, 0), new BlockPos(-4, 1, 0), new BlockPos(0, 1, 4), new BlockPos(0, 1, -4), new BlockPos(4, 1, 2), new BlockPos(-4, 1, 2), new BlockPos(4, 1, -2), new BlockPos(-4, 1, -2), new BlockPos(2, 1, 4), new BlockPos(-2, 1, 4), new BlockPos(2, 1, -4), new BlockPos(-2, 1, -4), new BlockPos(4, 1, 4), new BlockPos(-4, 1, 4), new BlockPos(4, 1, -4), new BlockPos(-4, 1, -4) });
        FIRING_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(6, 6, 6), new BlockPos(-6, 6, 6), new BlockPos(6, 6, -6), new BlockPos(-6, 6, -6), new BlockPos(5, 5, 6), new BlockPos(-5, 5, 6), new BlockPos(5, 5, -6), new BlockPos(-5, 5, -6), new BlockPos(6, 5, 5), new BlockPos(6, 5, -5), new BlockPos(-6, 5, 5), new BlockPos(-6, 5, -5), new BlockPos(5, 3, 6), new BlockPos(-5, 3, 6), new BlockPos(5, 3, -6), new BlockPos(-5, 3, -6), new BlockPos(6, 3, 5), new BlockPos(6, 3, -5), new BlockPos(-6, 3, 5), new BlockPos(-6, 3, -5), new BlockPos(5, 1, 6), new BlockPos(-5, 1, 6), new BlockPos(5, 1, -6), new BlockPos(-5, 1, -6), new BlockPos(6, 1, 5), new BlockPos(6, 1, -5), new BlockPos(-6, 1, 5), new BlockPos(-6, 1, -5) });
        TOTAL_RF = ((a, g) -> (u, l) -> Integer.valueOf((int)(u * 0.5 * (Math.pow(a, 1.5) / 100.0 * (g + 1.0) + 2 * l - 2000.0))));
        TIME = ((a, g, l) -> Integer.valueOf((int)(400.0 * (a * g + 2.0 * Math.pow(a, 1.1)) / (132.0 * Math.pow(l, 1.3)))));
    }
}

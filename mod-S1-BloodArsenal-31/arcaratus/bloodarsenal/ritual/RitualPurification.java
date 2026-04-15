// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual;

import com.google.common.collect.Sets;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import arcaratus.bloodarsenal.block.BlockStasisPlate;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import java.util.List;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.core.data.SoulTicket;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import arcaratus.bloodarsenal.registry.ModRecipes;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.tile.TileBloodTank;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import WayofTime.bloodmagic.ritual.RitualRegister;

@RitualRegister("purification")
public class RitualPurification extends RitualBloodArsenal
{
    private static final Set<BlockPos> STASIS_PLATE_POS;
    private static final BlockPos INPUT_TANK_POS;
    private static final BlockPos OUTPUT_TANK_POS;
    private boolean active;
    private int fluidLeft;
    
    public RitualPurification() {
        super("purification", 0, ConfigHandler.rituals.purificationtRitualActivationCost, 1, ConfigHandler.rituals.purificationRitualRefreshCost);
        this.active = false;
        this.fluidLeft = 0;
    }
    
    @Override
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (!this.checkStructure(world, pos)) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.configuration", true);
            return false;
        }
        final TileBloodTank inputTank = (TileBloodTank)world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.INPUT_TANK_POS));
        final TileBloodTank outputTank = (TileBloodTank)world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS));
        if (outputTank.getTank().getFluidAmount() != 0 && outputTank.getTank().getFluid().getFluid() != RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.output_tank_wrong", true);
            return false;
        }
        if (inputTank.getTank().getFluidAmount() == 0 || inputTank.getTank().getFluid().getFluid() != BlockLifeEssence.getLifeEssence() || inputTank.getTank().getFluidAmount() < ConfigHandler.rituals.purificationRitualMinLP) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.input_tank_empty", true);
            return false;
        }
        if (!this.hasInputs(world, pos, ModRecipes.PURIFICATION_1)) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.input_error", true);
            return false;
        }
        return true;
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (this.active && world.field_72995_K) {
            world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5 + world.field_73012_v.nextGaussian() / 8.0, pos.func_177956_o() + 1.5 + world.field_73012_v.nextGaussian() / 8.0, pos.func_177952_p() + 0.5 + world.field_73012_v.nextGaussian() / 8.0, 0.0, 0.0, 0.0, new int[] { 0 });
        }
        if (this.checkStructure(world, pos)) {
            final TileBloodTank inputTank = (TileBloodTank)world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.INPUT_TANK_POS));
            final TileBloodTank outputTank = (TileBloodTank)world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS));
            if (this.active) {
                if (this.fluidLeft > 0) {
                    this.tickRitual(world, pos, network, inputTank, outputTank);
                }
                else if (this.hasInputs(world, pos, ModRecipes.PURIFICATION_1) && inputTank.getTank().getFluidAmount() != 0 && inputTank.getTank().getFluid().getFluid() == BlockLifeEssence.getLifeEssence() && inputTank.getTank().getFluidAmount() >= ConfigHandler.rituals.purificationRitualMinLP) {
                    this.fluidLeft = ConfigHandler.rituals.purificationRitualMinLP;
                    this.shrinkItemStackInputs(world, pos, ModRecipes.PURIFICATION_1);
                }
                else {
                    this.endRitual(world, pos, masterRitualStone);
                }
                return;
            }
            if (outputTank.getTank().getFluidAmount() != 0 && outputTank.getTank().getFluid().getFluid() != RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE) {
                this.endRitual(world, pos, masterRitualStone);
                return;
            }
            if (inputTank.getTank().getFluidAmount() == 0 || inputTank.getTank().getFluid().getFluid() != BlockLifeEssence.getLifeEssence() || inputTank.getTank().getFluidAmount() < ConfigHandler.rituals.purificationRitualMinLP) {
                this.endRitual(world, pos, masterRitualStone);
                return;
            }
            if (!this.hasInputs(world, pos, ModRecipes.PURIFICATION_1)) {
                this.endRitual(world, pos, masterRitualStone);
                return;
            }
            this.shrinkItemStackInputs(world, pos, ModRecipes.PURIFICATION_1);
            this.active = true;
            this.fluidLeft = ConfigHandler.rituals.purificationRitualMinLP;
        }
        else {
            this.endRitual(world, pos, masterRitualStone);
        }
    }
    
    private void tickRitual(final World world, final BlockPos pos, final SoulNetwork network, final TileBloodTank inputTank, final TileBloodTank outputTank) {
        if (!this.active) {
            return;
        }
        final int conversion = ConfigHandler.rituals.refinedLifeEssenceConversion;
        inputTank.getTank().drain(conversion, true);
        outputTank.getTank().fill(new FluidStack(RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE, 1), true);
        world.func_184138_a(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS), world.func_180495_p(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS)), world.func_180495_p(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS)), 3);
        world.func_184138_a(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS), world.func_180495_p(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS)), world.func_180495_p(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS)), 3);
        this.fluidLeft -= conversion;
        network.syphon(SoulTicket.block(world, pos, this.getRefreshCost()));
        if (world instanceof WorldServer && world.func_72820_D() % 4L == 0L) {
            final WorldServer server = (WorldServer)world;
            for (int i = 0; i < 4; ++i) {
                server.func_175739_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5 + i, pos.func_177952_p() + 0.5, 3, 0.2, 0.2, 0.2, 0.1, new int[0]);
            }
        }
    }
    
    private void endRitual(final World world, final BlockPos pos, final IMasterRitualStone mrs) {
        final List<TileStasisPlate> stasisPlates = this.getStasisPlates(world, pos);
        this.setStasisPlates(world, stasisPlates, false);
        mrs.setActive(false);
    }
    
    private boolean checkStructure(final World world, final BlockPos pos) {
        if (!(world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.OUTPUT_TANK_POS)) instanceof TileBloodTank) || !(world.func_175625_s(pos.func_177971_a((Vec3i)RitualPurification.INPUT_TANK_POS)) instanceof TileBloodTank)) {
            return false;
        }
        for (final BlockPos stasisPlatePos : RitualPurification.STASIS_PLATE_POS) {
            if (!(world.func_180495_p(pos.func_177971_a((Vec3i)stasisPlatePos)).func_177230_c() instanceof BlockStasisPlate)) {
                return false;
            }
        }
        return true;
    }
    
    private List<TileStasisPlate> getStasisPlates(final World world, final BlockPos pos) {
        final List<TileStasisPlate> stasisPlates = new ArrayList<TileStasisPlate>();
        for (final BlockPos stasisPlatePos : RitualPurification.STASIS_PLATE_POS) {
            if (world.func_175625_s(pos.func_177971_a((Vec3i)stasisPlatePos)) instanceof TileStasisPlate) {
                stasisPlates.add((TileStasisPlate)world.func_175625_s(pos.func_177971_a((Vec3i)stasisPlatePos)));
            }
        }
        return stasisPlates;
    }
    
    private void setStasisPlates(final World world, final List<TileStasisPlate> stasisPlates, final boolean stasis) {
        for (final TileStasisPlate plate : stasisPlates) {
            plate.setStasis(stasis);
            world.func_184138_a(plate.func_174877_v(), world.func_180495_p(plate.func_174877_v()), world.func_180495_p(plate.func_174877_v()), 3);
        }
    }
    
    private List<ItemStack> getItemStackInputs(final World world, final BlockPos pos) {
        final List<ItemStack> stackList = new ArrayList<ItemStack>();
        for (final BlockPos stasisPlatePos : RitualPurification.STASIS_PLATE_POS) {
            final BlockPos actualPos = pos.func_177971_a((Vec3i)stasisPlatePos);
            if (world.func_175625_s(actualPos) instanceof TileStasisPlate) {
                final TileStasisPlate plate = (TileStasisPlate)world.func_175625_s(actualPos);
                if (plate.func_70301_a(0).func_190926_b()) {
                    continue;
                }
                stackList.add(plate.func_70301_a(0));
            }
        }
        return stackList;
    }
    
    private boolean hasInputs(final World world, final BlockPos pos, final Collection<ItemStack> ingredients) {
        final List<ItemStack> inputs = this.getItemStackInputs(world, pos);
        for (final ItemStack ing : ingredients) {
            boolean found = false;
            for (final ItemStack inputStack : inputs) {
                if (ItemStack.func_179545_c(ing, inputStack)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
    
    private void shrinkItemStackInputs(final World world, final BlockPos pos, final Collection<ItemStack> recipeInputs) {
        for (final BlockPos stasisPlatePos : RitualPurification.STASIS_PLATE_POS) {
            final BlockPos platePosition = pos.func_177971_a((Vec3i)stasisPlatePos);
            if (world.func_175625_s(platePosition) instanceof TileStasisPlate) {
                final TileStasisPlate plate = (TileStasisPlate)world.func_175625_s(platePosition);
                final ItemStack plateStack = plate.func_70301_a(0);
                if (plateStack.func_190926_b()) {
                    continue;
                }
                for (final ItemStack recipeInput : recipeInputs) {
                    if (ItemStack.func_179545_c(recipeInput, plateStack)) {
                        plateStack.func_190918_g(recipeInput.func_190916_E());
                        plate.func_70299_a(0, plateStack);
                    }
                }
            }
        }
    }
    
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes((Consumer)components, 1, 0, EnumRuneType.BLANK);
        this.addCornerRunes((Consumer)components, 1, 0, EnumRuneType.EARTH);
        this.addParallelRunes((Consumer)components, 2, 0, EnumRuneType.FIRE);
        this.addOffsetRunes((Consumer)components, 2, 1, 0, EnumRuneType.AIR);
        this.addCornerRunes((Consumer)components, 2, 0, EnumRuneType.EARTH);
        this.addParallelRunes((Consumer)components, 3, 0, EnumRuneType.BLANK);
        this.addOffsetRunes((Consumer)components, 3, 1, 0, EnumRuneType.AIR);
        this.addOffsetRunes((Consumer)components, 3, 2, 0, EnumRuneType.WATER);
        this.addCornerRunes((Consumer)components, 4, 0, EnumRuneType.EARTH);
        this.addCornerRunes((Consumer)components, 4, 1, EnumRuneType.EARTH);
        this.addCornerRunes((Consumer)components, 4, 2, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 4, 3, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 4, 4, EnumRuneType.DUSK);
    }
    
    public Ritual getNewCopy() {
        return new RitualPurification();
    }
    
    static {
        STASIS_PLATE_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(2, 1, 0), new BlockPos(-2, 1, 0), new BlockPos(0, 1, 2), new BlockPos(0, 1, -2) });
        INPUT_TANK_POS = new BlockPos(0, 3, 0);
        OUTPUT_TANK_POS = new BlockPos(0, 2, 0);
    }
}

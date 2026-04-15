// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.capability.wrappers.FluidBlockWrapper;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraftforge.fluids.capability.wrappers.BlockLiquidWrapper;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("pump")
public class RitualPump extends Ritual
{
    public static final String PUMP_RANGE = "pumpRange";
    private List<Pair<BlockPos, FluidStack>> liquidsCache;
    private Iterator<Pair<BlockPos, FluidStack>> blockPosIterator;
    
    public RitualPump() {
        super("ritualPump", 0, 500, "ritual.bloodmagic.pumpRitual");
        this.addBlockRange("pumpRange", new AreaDescriptor.Rectangle(new BlockPos(-16, -16, -16), new BlockPos(17, 17, 17)));
        this.setMaximumVolumeAndDistanceOfRange("pumpRange", 0, 16, 16);
        this.liquidsCache = Lists.newArrayList();
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final TileEntity tileEntity = world.func_175625_s(masterRitualStone.getBlockPos().func_177984_a());
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        if (tileEntity != null && tileEntity.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
            final IFluidHandler fluidHandler = (IFluidHandler)tileEntity.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.DOWN);
            final IBlockState tankState = world.func_180495_p(masterRitualStone.getBlockPos().func_177984_a());
            final int maxDrain = fluidHandler.getTankProperties()[0].getCapacity();
            if (fluidHandler.getTankProperties()[0].getContents() != null && fluidHandler.getTankProperties()[0].getContents().amount >= maxDrain) {
                return;
            }
            for (final BlockPos pos : masterRitualStone.getBlockRange("pumpRange").getContainedPositions(masterRitualStone.getBlockPos())) {
                final IBlockState state = world.func_180495_p(pos);
                IFluidHandler blockHandler = null;
                if (state.func_177230_c() instanceof BlockLiquid) {
                    blockHandler = (IFluidHandler)new BlockLiquidWrapper((BlockLiquid)state.func_177230_c(), world, pos);
                }
                else if (state.func_177230_c() instanceof IFluidHandler) {
                    blockHandler = (IFluidHandler)new FluidBlockWrapper((IFluidBlock)state.func_177230_c(), world, pos);
                }
                if (blockHandler != null) {
                    final FluidStack blockDrain = blockHandler.drain(maxDrain, false);
                    if (blockDrain == null || fluidHandler.fill(blockDrain, false) != blockDrain.amount) {
                        continue;
                    }
                    final Pair<BlockPos, FluidStack> posInfo = (Pair<BlockPos, FluidStack>)Pair.of((Object)pos, (Object)blockHandler.drain(maxDrain, false));
                    if (this.liquidsCache.contains(posInfo)) {
                        continue;
                    }
                    this.liquidsCache.add(posInfo);
                }
            }
            this.blockPosIterator = this.liquidsCache.iterator();
            if (this.blockPosIterator.hasNext()) {
                final Pair<BlockPos, FluidStack> posInfo2 = this.blockPosIterator.next();
                masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                fluidHandler.fill((FluidStack)posInfo2.getRight(), true);
                world.func_175656_a((BlockPos)posInfo2.getLeft(), Blocks.field_150348_b.func_176223_P());
                world.func_184138_a((BlockPos)posInfo2.getLeft(), Blocks.field_150348_b.func_176223_P(), Blocks.field_150348_b.func_176223_P(), 3);
                world.func_184138_a(tileEntity.func_174877_v(), tankState, tankState, 3);
                this.blockPosIterator.remove();
            }
        }
    }
    
    @Override
    public int getRefreshCost() {
        return 25;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune(components, 1, 0, 1, EnumRuneType.WATER);
        this.addRune(components, 1, 0, -1, EnumRuneType.EARTH);
        this.addRune(components, -1, 0, -1, EnumRuneType.AIR);
        this.addRune(components, -1, 0, 1, EnumRuneType.FIRE);
        this.addCornerRunes(components, 1, 1, EnumRuneType.DUSK);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualPump();
    }
}

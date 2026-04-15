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
import WayofTime.bloodmagic.tile.TileDemonCrystal;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("crystal_harvest")
public class RitualCrystalHarvest extends Ritual
{
    public static final String CRYSTAL_RANGE = "crystal";
    
    public RitualCrystalHarvest() {
        super("ritualCrystalHarvest", 0, 40000, "ritual.bloodmagic.crystalHarvestRitual");
        this.addBlockRange("crystal", new AreaDescriptor.Rectangle(new BlockPos(-3, 2, -3), 7, 5, 7));
        this.setMaximumVolumeAndDistanceOfRange("crystal", 250, 5, 7);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxEffects = 1;
        int totalEffects = 0;
        final AreaDescriptor crystalRange = masterRitualStone.getBlockRange("crystal");
        crystalRange.resetIterator();
        while (crystalRange.hasNext()) {
            final BlockPos nextPos = crystalRange.next().func_177971_a((Vec3i)pos);
            final TileEntity tile = world.func_175625_s(nextPos);
            if (tile instanceof TileDemonCrystal) {
                final TileDemonCrystal demonCrystal = (TileDemonCrystal)tile;
                if (!demonCrystal.dropSingleCrystal()) {
                    continue;
                }
                final IBlockState state = world.func_180495_p(nextPos);
                world.func_184138_a(nextPos, state, state, 3);
                if (++totalEffects >= maxEffects) {
                    break;
                }
                continue;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    @Override
    public int getRefreshTime() {
        return 25;
    }
    
    @Override
    public int getRefreshCost() {
        return 50;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.AIR);
        this.addParallelRunes(components, 1, 1, EnumRuneType.DUSK);
        this.addParallelRunes(components, 1, -1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 2, -1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 3, -1, EnumRuneType.FIRE);
        this.addOffsetRunes(components, 3, 1, -1, EnumRuneType.FIRE);
        this.addCornerRunes(components, 3, -1, EnumRuneType.EARTH);
        this.addCornerRunes(components, 3, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 2, 0, EnumRuneType.DUSK);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualCrystalHarvest();
    }
}

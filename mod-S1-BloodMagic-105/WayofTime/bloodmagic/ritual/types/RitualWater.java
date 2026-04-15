// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("water")
public class RitualWater extends Ritual
{
    public static final String WATER_RANGE = "waterRange";
    
    public RitualWater() {
        super("ritualWater", 0, 500, "ritual.bloodmagic.waterRitual");
        this.addBlockRange("waterRange", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("waterRange", 9, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final AreaDescriptor waterRange = masterRitualStone.getBlockRange("waterRange");
        for (final BlockPos newPos : waterRange.getContainedPositions(masterRitualStone.getBlockPos())) {
            if (world.func_175623_d(newPos)) {
                world.func_175656_a(newPos, Blocks.field_150358_i.func_176223_P());
                ++totalEffects;
            }
            if (totalEffects >= maxEffects) {
                break;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 25;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualWater();
    }
}

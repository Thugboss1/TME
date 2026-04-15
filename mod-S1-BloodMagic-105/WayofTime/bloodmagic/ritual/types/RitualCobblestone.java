// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("cobblestone")
public class RitualCobblestone extends Ritual
{
    public static final String COBBLESTONE_RANGE = "cobblestoneRange";
    
    public RitualCobblestone() {
        super("ritualCobblestone", 0, 500, "ritual.bloodmagic.cobblestoneRitual");
        this.addBlockRange("cobblestoneRange", new AreaDescriptor.Cross(new BlockPos(0, 1, 0), 1));
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final TileEntity tileEntity = world.func_175625_s(masterRitualStone.getBlockPos().func_177984_a());
        Block block = Blocks.field_150347_e;
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final AreaDescriptor cobblestoneRange = masterRitualStone.getBlockRange("cobblestoneRange");
        if (tileEntity != null && tileEntity instanceof TileAlchemyArray) {
            final TileAlchemyArray alchemyArray = (TileAlchemyArray)tileEntity;
            if (!alchemyArray.func_70301_a(0).func_190926_b() && alchemyArray.func_70301_a(0).func_77973_b() == RegistrarBloodMagicItems.COMPONENT) {
                switch (alchemyArray.func_70301_a(0).func_77952_i()) {
                    case 0: {
                        block = Blocks.field_150343_Z;
                        alchemyArray.func_70298_a(0, 1);
                        world.func_175698_g(alchemyArray.func_174877_v());
                        break;
                    }
                    case 1: {
                        block = Blocks.field_150424_aL;
                        alchemyArray.func_70298_a(0, 1);
                        world.func_175698_g(alchemyArray.func_174877_v());
                        break;
                    }
                }
            }
        }
        for (final BlockPos blockPos : cobblestoneRange.getContainedPositions(masterRitualStone.getBlockPos())) {
            if (world.func_175623_d(blockPos)) {
                world.func_175656_a(blockPos, block.func_176223_P());
                ++totalEffects;
            }
            if (totalEffects >= maxEffects) {
                break;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    @Override
    public int getRefreshCost() {
        return 25;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 1, 0, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualCobblestone();
    }
}

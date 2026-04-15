// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import java.util.List;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.ritual.harvest.IHarvestHandler;
import WayofTime.bloodmagic.ritual.harvest.HarvestRegistry;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("harvest")
public class RitualHarvest extends Ritual
{
    public static final String HARVEST_RANGE = "harvestRange";
    
    public RitualHarvest() {
        super("ritualHarvest", 0, 20000, "ritual.bloodmagic.harvestRitual");
        this.addBlockRange("harvestRange", new AreaDescriptor.Rectangle(new BlockPos(-4, 1, -4), 9, 5, 9));
        this.setMaximumVolumeAndDistanceOfRange("harvestRange", 0, 15, 15);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (masterRitualStone.getOwnerNetwork().getCurrentEssence() < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        int harvested = 0;
        final AreaDescriptor harvestArea = masterRitualStone.getBlockRange("harvestRange");
        harvestArea.resetIterator();
        while (harvestArea.hasNext()) {
            final BlockPos nextPos = harvestArea.next().func_177971_a((Vec3i)pos);
            if (harvestBlock(world, nextPos, masterRitualStone.getBlockPos())) {
                ++harvested;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * harvested));
    }
    
    @Override
    public int getRefreshCost() {
        return 20;
    }
    
    @Override
    public int getRefreshTime() {
        return 5;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.DUSK);
        this.addParallelRunes(components, 2, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 1, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 2, 0, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualHarvest();
    }
    
    public static boolean harvestBlock(final World world, final BlockPos cropPos, final BlockPos controllerPos) {
        final IBlockState harvestState = world.func_180495_p(cropPos);
        final TileEntity potentialInventory = world.func_175625_s(controllerPos.func_177984_a());
        IItemHandler itemHandler = null;
        if (potentialInventory != null && potentialInventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
            itemHandler = (IItemHandler)potentialInventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
        }
        for (final IHarvestHandler handler : HarvestRegistry.getHarvestHandlers()) {
            if (handler.test(world, cropPos, harvestState)) {
                final List<ItemStack> drops = Lists.newArrayList();
                if (handler.harvest(world, cropPos, harvestState, drops)) {
                    for (final ItemStack stack : drops) {
                        if (stack.func_190926_b()) {
                            continue;
                        }
                        if (itemHandler != null) {}
                        InventoryHelper.func_180173_a(world, (double)cropPos.func_177958_n(), (double)cropPos.func_177956_o(), (double)cropPos.func_177952_p(), stack);
                    }
                    return true;
                }
                continue;
            }
        }
        return false;
    }
}

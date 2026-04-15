// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("zephyr")
public class RitualZephyr extends Ritual
{
    public static final String ZEPHYR_RANGE = "zephyrRange";
    public static final String CHEST_RANGE = "chest";
    
    public RitualZephyr() {
        super("ritualZephyr", 0, 1000, "ritual.bloodmagic.zephyrRitual");
        this.addBlockRange("zephyrRange", new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("zephyrRange", 0, 10, 10);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos masterPos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tileInventory = world.func_175625_s((BlockPos)chestRange.getContainedPositions(masterPos).get(0));
        if (!masterRitualStone.getWorldObj().field_72995_K && tileInventory != null) {
            if (currentEssence < this.getRefreshCost()) {
                masterRitualStone.getOwnerNetwork().causeNausea();
                return;
            }
            final AreaDescriptor zephyrRange = masterRitualStone.getBlockRange("zephyrRange");
            final List<EntityItem> itemList = world.func_72872_a((Class)EntityItem.class, zephyrRange.getAABB(masterRitualStone.getBlockPos()));
            int count = 0;
            for (final EntityItem entityItem : itemList) {
                if (entityItem.field_70128_L) {
                    continue;
                }
                final ItemStack copyStack = entityItem.func_92059_d().func_77946_l();
                final int originalAmount = copyStack.func_190916_E();
                final ItemStack newStack = Utils.insertStackIntoTile(copyStack, tileInventory, EnumFacing.DOWN);
                if (!newStack.func_190926_b() && newStack.func_190916_E() < originalAmount) {
                    ++count;
                    if (newStack.func_190926_b()) {
                        entityItem.func_70106_y();
                    }
                    entityItem.func_92059_d().func_190920_e(newStack.func_190916_E());
                }
                if (!newStack.func_190926_b()) {
                    continue;
                }
                entityItem.func_70106_y();
            }
            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * Math.min(count, 100)));
        }
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 1;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 2, 0, EnumRuneType.AIR);
        this.addCornerRunes(components, 1, 1, EnumRuneType.AIR);
        this.addParallelRunes(components, 1, -1, EnumRuneType.AIR);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualZephyr();
    }
}

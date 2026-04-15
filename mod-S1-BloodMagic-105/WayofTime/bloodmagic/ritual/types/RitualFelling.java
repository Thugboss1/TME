// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("felling")
public class RitualFelling extends Ritual
{
    public static final String FELLING_RANGE = "fellingRange";
    public static final String CHEST_RANGE = "chest";
    private ArrayList<BlockPos> treePartsCache;
    private Iterator<BlockPos> blockPosIterator;
    private boolean cached;
    private BlockPos currentPos;
    
    public RitualFelling() {
        super("ritualFelling", 0, 20000, "ritual.bloodmagic.fellingRitual");
        this.cached = false;
        this.addBlockRange("fellingRange", new AreaDescriptor.Rectangle(new BlockPos(-10, -3, -10), new BlockPos(11, 27, 11)));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("fellingRange", 14000, 15, 30);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
        this.treePartsCache = new ArrayList<BlockPos>();
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos masterPos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tileInventory = world.func_175625_s((BlockPos)chestRange.getContainedPositions(masterPos).get(0));
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        if (!this.cached || this.treePartsCache.isEmpty()) {
            for (final BlockPos blockPos : masterRitualStone.getBlockRange("fellingRange").getContainedPositions(masterRitualStone.getBlockPos())) {
                if (!this.treePartsCache.contains(blockPos) && !world.func_175623_d(blockPos) && (world.func_180495_p(blockPos).func_177230_c().isWood((IBlockAccess)world, blockPos) || world.func_180495_p(blockPos).func_177230_c().isLeaves(world.func_180495_p(blockPos), (IBlockAccess)world, blockPos))) {
                    this.treePartsCache.add(blockPos);
                }
            }
            this.cached = true;
            this.blockPosIterator = this.treePartsCache.iterator();
        }
        if (this.blockPosIterator.hasNext() && tileInventory != null) {
            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
            this.currentPos = this.blockPosIterator.next();
            final IItemHandler inventory = Utils.getInventory(tileInventory, EnumFacing.DOWN);
            this.placeInInventory(world.func_180495_p(this.currentPos), world, this.currentPos, inventory);
            world.func_175698_g(this.currentPos);
            this.blockPosIterator.remove();
        }
    }
    
    @Override
    public int getRefreshCost() {
        return 10;
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.EARTH);
        this.addCornerRunes(components, 1, 1, EnumRuneType.EARTH);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualFelling();
    }
    
    private void placeInInventory(final IBlockState choppedState, final World world, final BlockPos choppedPos, @Nullable final IItemHandler inventory) {
        if (inventory == null) {
            return;
        }
        for (final ItemStack stack : choppedState.func_177230_c().getDrops((IBlockAccess)world, choppedPos, world.func_180495_p(choppedPos), 0)) {
            final ItemStack remainder = ItemHandlerHelper.insertItem(inventory, stack, false);
            if (!remainder.func_190926_b()) {
                world.func_72838_d((Entity)new EntityItem(world, choppedPos.func_177958_n() + 0.4, (double)(choppedPos.func_177956_o() + 2), choppedPos.func_177952_p() + 0.4, remainder));
            }
        }
    }
}

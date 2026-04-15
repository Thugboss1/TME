// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("placer")
public class RitualPlacer extends Ritual
{
    public static final String PLACER_RANGE = "placerRange";
    public static final String CHEST_RANGE = "chest";
    
    public RitualPlacer() {
        super("ritualPlacer", 0, 5000, "ritual.bloodmagic.placerRitual");
        this.addBlockRange("placerRange", new AreaDescriptor.Rectangle(new BlockPos(-2, 0, -2), 5, 1, 5));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("placerRange", 300, 7, 7);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final BlockPos masterPos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tileEntity = world.func_175625_s((BlockPos)chestRange.getContainedPositions(masterPos).get(0));
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final AreaDescriptor areaDescriptor = masterRitualStone.getBlockRange("placerRange");
        Label_0334: {
            if (tileEntity != null && tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
                final IItemHandler itemHandler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
                if (itemHandler.getSlots() <= 0) {
                    return;
                }
                for (final BlockPos blockPos : areaDescriptor.getContainedPositions(masterRitualStone.getBlockPos())) {
                    if (!world.func_180495_p(blockPos).func_177230_c().func_176200_f((IBlockAccess)world, blockPos)) {
                        continue;
                    }
                    for (int invSlot = 0; invSlot < itemHandler.getSlots(); ++invSlot) {
                        final ItemStack stack = itemHandler.extractItem(invSlot, 1, true);
                        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBlock) {
                            final IBlockState placeState = Block.func_149634_a(itemHandler.getStackInSlot(invSlot).func_77973_b()).func_176203_a(itemHandler.getStackInSlot(invSlot).func_77952_i());
                            world.func_175656_a(blockPos, placeState);
                            itemHandler.extractItem(invSlot, 1, false);
                            tileEntity.func_70296_d();
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            break Label_0334;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public int getRefreshCost() {
        return 50;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune(components, 3, 0, 3, EnumRuneType.EARTH);
        this.addRune(components, 3, 0, -3, EnumRuneType.EARTH);
        this.addRune(components, -3, 0, 3, EnumRuneType.EARTH);
        this.addRune(components, -3, 0, -3, EnumRuneType.EARTH);
        this.addRune(components, 3, 0, 2, EnumRuneType.WATER);
        this.addRune(components, 3, 0, -2, EnumRuneType.WATER);
        this.addRune(components, 2, 0, 3, EnumRuneType.WATER);
        this.addRune(components, 2, 0, -3, EnumRuneType.WATER);
        this.addRune(components, -2, 0, 3, EnumRuneType.WATER);
        this.addRune(components, -2, 0, -3, EnumRuneType.WATER);
        this.addRune(components, -3, 0, 2, EnumRuneType.WATER);
        this.addRune(components, -3, 0, -2, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualPlacer();
    }
}

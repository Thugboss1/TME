// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import forestry.api.arboriculture.TreeManager;
import forestry.modules.ModuleHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import forestry.core.utils.GeneticsUtil;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import forestry.core.tiles.TileAnalyzer;

public class InventoryAnalyzer extends InventoryAdapterTile<TileAnalyzer>
{
    public static final short SLOT_ANALYZE = 0;
    public static final short SLOT_CAN = 1;
    public static final short SLOT_INPUT_1 = 2;
    public static final short SLOT_INPUT_COUNT = 6;
    public static final short SLOT_OUTPUT_1 = 8;
    public static final short SLOT_OUTPUT_COUNT = 4;
    
    public InventoryAnalyzer(final TileAnalyzer analyzer) {
        super(analyzer, 12, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (SlotUtil.isSlotInRange(slotIndex, 2, 6)) {
            return AlleleManager.alleleRegistry.isIndividual(itemStack) || GeneticsUtil.getGeneticEquivalent(itemStack) != null;
        }
        if (slotIndex == 1) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileAnalyzer)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 8, 4);
    }
    
    @Override
    public void func_70299_a(final int slotId, ItemStack itemStack) {
        if (ModuleHelper.isEnabled("arboriculture") && !TreeManager.treeRoot.isMember(itemStack)) {
            itemStack = GeneticsUtil.convertToGeneticEquivalent(itemStack);
        }
        super.func_70299_a(slotId, itemStack);
    }
}

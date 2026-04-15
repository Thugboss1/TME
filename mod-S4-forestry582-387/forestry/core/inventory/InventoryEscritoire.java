// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import forestry.core.tiles.EscritoireGame;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import forestry.core.utils.SlotUtil;
import forestry.api.genetics.IIndividual;
import forestry.core.utils.GeneticsUtil;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import forestry.core.tiles.TileEscritoire;

public class InventoryEscritoire extends InventoryAdapterTile<TileEscritoire>
{
    public static final short SLOT_ANALYZE = 0;
    public static final short SLOT_RESULTS_1 = 1;
    public static final short SLOTS_RESULTS_COUNT = 6;
    public static final short SLOT_INPUT_1 = 7;
    public static final short SLOTS_INPUT_COUNT = 5;
    
    public InventoryEscritoire(final TileEscritoire escritoire) {
        super(escritoire, 12, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex < 7 || slotIndex >= 7 + ((TileEscritoire)this.tile).getGame().getSampleSize(5)) {
            return slotIndex == 0 && (AlleleManager.alleleRegistry.isIndividual(itemStack) || GeneticsUtil.getGeneticEquivalent(itemStack) != null);
        }
        final ItemStack specimen = this.func_70301_a(0);
        if (specimen.func_190926_b()) {
            return false;
        }
        final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(specimen);
        return individual != null && individual.getGenome().getPrimary().getResearchSuitability(itemStack) > 0.0f;
    }
    
    @Override
    public boolean isLocked(final int slotIndex) {
        return slotIndex != 0 && (this.func_70301_a(0).func_190926_b() || (SlotUtil.isSlotInRange(slotIndex, 7, 5) && slotIndex >= 7 + ((TileEscritoire)this.tile).getGame().getSampleSize(5)));
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 1, 6);
    }
    
    @Override
    public void func_70299_a(final int slotIndex, final ItemStack itemstack) {
        super.func_70299_a(slotIndex, itemstack);
        if (slotIndex == 0) {
            if (!AlleleManager.alleleRegistry.isIndividual(this.func_70301_a(0)) && !this.func_70301_a(0).func_190926_b()) {
                final ItemStack ersatz = GeneticsUtil.convertToGeneticEquivalent(this.func_70301_a(0));
                if (AlleleManager.alleleRegistry.isIndividual(ersatz)) {
                    super.func_70299_a(0, ersatz);
                }
            }
            final World world = ((TileEscritoire)this.tile).func_145831_w();
            if (world != null && !world.field_72995_K) {
                final EscritoireGame game = ((TileEscritoire)this.tile).getGame();
                game.initialize(this.func_70301_a(0));
            }
        }
    }
}

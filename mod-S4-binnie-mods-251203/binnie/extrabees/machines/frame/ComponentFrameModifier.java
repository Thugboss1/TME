// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.frame;

import forestry.api.apiculture.IBeeGenome;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBee;
import net.minecraft.item.ItemStack;
import forestry.api.multiblock.IAlvearyController;
import forestry.api.multiblock.IMultiblockLogicAlveary;
import forestry.api.apiculture.IBeeRoot;
import net.minecraft.world.World;
import forestry.api.apiculture.IHiveFrame;
import forestry.api.apiculture.IBeeHousing;
import binnie.extrabees.machines.TileExtraBeeAlveary;
import binnie.extrabees.utils.Utils;
import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentFrameModifier extends ComponentBeeModifier implements IBeeModifier, IBeeListener
{
    public ComponentFrameModifier(final Machine machine) {
        super(machine);
    }
    
    @Override
    public void wearOutEquipment(final int amount) {
        final IHiveFrame hiveFrame = this.getHiveFrame();
        if (hiveFrame != null) {
            final World world = this.getMachine().getTileEntity().func_145831_w();
            final IBeeRoot beeRoot = Utils.getBeeRoot();
            final IMultiblockLogicAlveary multiblockLogic = ((TileExtraBeeAlveary)this.getMachine().getTileEntity()).getMultiblockLogic();
            final IAlvearyController alvearyController = multiblockLogic.getController();
            final ItemStack queenStack = alvearyController.getBeeInventory().getQueen();
            final IBee queen = beeRoot.getMember(queenStack);
            if (queen != null) {
                final int wear = Math.round(amount * 5 * beeRoot.getBeekeepingMode(world).getWearModifier());
                final ItemStack frame = this.getInventory().func_70301_a(0);
                final ItemStack frameUsed = hiveFrame.frameUsed((IBeeHousing)alvearyController, frame, queen, wear);
                this.getInventory().func_70299_a(0, frameUsed);
            }
        }
    }
    
    @Nullable
    public IHiveFrame getHiveFrame() {
        final ItemStack stackInSlot = this.getInventory().func_70301_a(0);
        if (!stackInSlot.func_190926_b()) {
            return (IHiveFrame)stackInSlot.func_77973_b();
        }
        return null;
    }
    
    @Override
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return (this.getHiveFrame() == null) ? 1.0f : this.getHiveFrame().getBeeModifier().getTerritoryModifier(genome, currentModifier);
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return (this.getHiveFrame() == null) ? 1.0f : this.getHiveFrame().getBeeModifier().getMutationModifier(genome, mate, currentModifier);
    }
    
    @Override
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return (this.getHiveFrame() == null) ? 1.0f : this.getHiveFrame().getBeeModifier().getLifespanModifier(genome, mate, currentModifier);
    }
    
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return (this.getHiveFrame() == null) ? 1.0f : this.getHiveFrame().getBeeModifier().getProductionModifier(genome, currentModifier);
    }
    
    @Override
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return (this.getHiveFrame() == null) ? 1.0f : this.getHiveFrame().getBeeModifier().getFloweringModifier(genome, currentModifier);
    }
}

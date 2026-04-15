// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.hatchery;

import forestry.api.apiculture.IBee;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.machines.transfer.TransferRequest;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import binnie.extrabees.utils.Utils;
import binnie.extrabees.machines.TileExtraBeeAlveary;
import java.util.Random;
import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentFrameModifier extends ComponentBeeModifier implements IBeeModifier, IBeeListener
{
    public ComponentFrameModifier(final Machine machine) {
        super(machine);
    }
    
    public void onUpdate() {
        if (new Random().nextInt(2400) == 0) {
            final TileEntity tile = this.getMachine().getTileEntity();
            if (tile instanceof TileExtraBeeAlveary) {
                final IBeeHousing house = (IBeeHousing)((TileExtraBeeAlveary)tile).getMultiblockLogic().getController();
                if (house != null && !house.getErrorLogic().hasErrors()) {
                    final ItemStack queenStack = house.getBeeInventory().getQueen();
                    final IBee queen = queenStack.func_190926_b() ? null : Utils.getBeeRoot().getMember(queenStack);
                    if (queen != null) {
                        final ItemStack larvae = Utils.getBeeRoot().getMemberStack((IIndividual)Utils.getBeeRoot().getBee(queen.getGenome()), (ISpeciesType)EnumBeeType.LARVAE);
                        new TransferRequest(larvae, this.getInventory()).transfer(null, true);
                    }
                }
            }
        }
    }
}

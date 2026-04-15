// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.AlleleManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;

public class PickupHandlerCore implements IPickupHandler
{
    @Override
    public boolean onItemPickup(final EntityPlayer entityPlayer, final EntityItem entityitem) {
        final ItemStack itemstack = entityitem.func_92059_d();
        if (itemstack.func_190926_b()) {
            return false;
        }
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(itemstack);
        if (root != null) {
            final IIndividual individual = root.getMember(itemstack);
            if (individual != null) {
                final IBreedingTracker tracker = root.getBreedingTracker(entityitem.field_70170_p, entityPlayer.func_146103_bH());
                tracker.registerPickup(individual);
            }
        }
        return false;
    }
}

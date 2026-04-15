// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory;

import net.modcrafters.mclib.ingredients._magicKt;
import net.modcrafters.mclib.ingredients.implementations.EnergyWrapperIngredient;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b" }, d2 = { "Lnet/modcrafters/mclib/inventory/IEnergyInventory;", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "slots", "", "getSlots", "()I", "getIngredient", "Lnet/modcrafters/mclib/ingredients/implementations/EnergyWrapperIngredient;", "slot", "getStoredEnergy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "tesla-core-lib" })
public interface IEnergyInventory extends IMachineInventory
{
    @NotNull
    IGenericEnergyStorage getStoredEnergy();
    
    int getSlots();
    
    @NotNull
    EnergyWrapperIngredient getIngredient(final int p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static int getSlots(final IEnergyInventory $this) {
            return 1;
        }
        
        @NotNull
        public static EnergyWrapperIngredient getIngredient(final IEnergyInventory $this, final int slot) {
            return _magicKt.asIngredient($this.getStoredEnergy());
        }
    }
}

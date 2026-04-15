// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.base.Mods;
import net.minecraft.nbt.NBTTagCompound;

public class CopyHandlerHelper
{
    public static HybridTank copyTank(final HybridTank tank) {
        final NBTTagCompound cmp = new NBTTagCompound();
        tank.writeToNBT(cmp);
        if (Mods.MEKANISM.isPresent()) {
            writeGasTag(tank, cmp);
        }
        HybridTank newTank = new HybridTank(tank.getCapacity());
        if (Mods.MEKANISM.isPresent()) {
            newTank = buildMekGasTank(tank.getCapacity());
        }
        newTank.readFromNBT(cmp);
        if (Mods.MEKANISM.isPresent()) {
            readGasTag(newTank, cmp);
        }
        return newTank;
    }
    
    @Optional.Method(modid = "mekanism")
    private static HybridTank buildMekGasTank(final int capacity) {
        return new HybridGasTank(capacity);
    }
    
    @Optional.Method(modid = "mekanism")
    private static void writeGasTag(final HybridTank tank, final NBTTagCompound compound) {
        if (tank instanceof HybridGasTank) {
            ((HybridGasTank)tank).writeGasToNBT(compound);
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private static void readGasTag(final HybridTank tank, final NBTTagCompound compound) {
        if (tank instanceof HybridGasTank) {
            ((HybridGasTank)tank).readGasFromNBT(compound);
        }
    }
    
    public static IOInventory copyInventory(final IOInventory inventory) {
        return IOInventory.deserialize(inventory.getOwner(), inventory.writeNBT());
    }
}

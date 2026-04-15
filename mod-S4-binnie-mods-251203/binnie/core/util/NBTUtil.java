// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.util.function.BiFunction;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTTagCompound;

public class NBTUtil
{
    private NBTUtil() {
    }
    
    public static void readFromList(final NBTTagCompound compound, final String listKey, final Consumer<NBTTagCompound> consumer) {
        if (!compound.func_150297_b(listKey, 9)) {
            return;
        }
        final NBTTagList tagList = compound.func_150295_c(listKey, 10);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            consumer.accept(tagList.func_150305_b(i));
        }
    }
    
    public static <K, V> void writeToList(final NBTTagCompound compound, final String listKey, final Map<K, V> content, final BiFunction<K, V, NBTTagCompound> consumer) {
        final NBTTagList tagList = new NBTTagList();
        for (final Map.Entry<K, V> entry : content.entrySet()) {
            tagList.func_74742_a((NBTBase)consumer.apply(entry.getKey(), entry.getValue()));
        }
        compound.func_74782_a(listKey, (NBTBase)tagList);
    }
    
    public static void readFromNBT(final IEnergyStorage storage, final String key, final NBTTagCompound nbt) {
        if (nbt.func_74764_b(key)) {
            CapabilityEnergy.ENERGY.readNBT((Object)storage, (EnumFacing)null, nbt.func_74781_a(key));
        }
    }
    
    public static void writeToNBT(final IEnergyStorage storage, final String key, final NBTTagCompound nbt) {
        final NBTBase nbtBase = CapabilityEnergy.ENERGY.writeNBT((Object)storage, (EnumFacing)null);
        if (nbtBase != null) {
            nbt.func_74782_a(key, nbtBase);
        }
    }
}

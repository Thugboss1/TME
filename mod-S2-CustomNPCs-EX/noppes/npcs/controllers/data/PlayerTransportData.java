// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;

public class PlayerTransportData
{
    public HashSet<Integer> transports;
    
    public PlayerTransportData() {
        this.transports = new HashSet<Integer>();
    }
    
    public void loadNBTData(final NBTTagCompound compound) {
        final HashSet<Integer> dialogsRead = new HashSet<Integer>();
        if (compound == null) {
            return;
        }
        final NBTTagList list = compound.func_150295_c("TransportData", 10);
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = list.func_150305_b(i);
            dialogsRead.add(nbttagcompound.func_74762_e("Transport"));
        }
        this.transports = dialogsRead;
    }
    
    public void saveNBTData(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final int dia : this.transports) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Transport", dia);
            list.func_74742_a((NBTBase)nbttagcompound);
        }
        compound.func_74782_a("TransportData", (NBTBase)list);
    }
}

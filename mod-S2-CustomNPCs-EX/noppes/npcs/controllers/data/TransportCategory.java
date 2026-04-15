// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.Vector;
import java.util.HashMap;

public class TransportCategory
{
    public int id;
    public String title;
    public HashMap<Integer, TransportLocation> locations;
    
    public TransportCategory() {
        this.id = -1;
        this.title = "";
        this.locations = new HashMap<Integer, TransportLocation>();
    }
    
    public Vector<TransportLocation> getDefaultLocations() {
        final Vector<TransportLocation> list = new Vector<TransportLocation>();
        for (final TransportLocation loc : this.locations.values()) {
            if (loc.isDefault()) {
                list.add(loc);
            }
        }
        return list;
    }
    
    public void readNBT(final NBTTagCompound compound) {
        this.id = compound.func_74762_e("CategoryId");
        this.title = compound.func_74779_i("CategoryTitle");
        final NBTTagList locs = compound.func_150295_c("CategoryLocations", 10);
        if (locs == null || locs.func_74745_c() == 0) {
            return;
        }
        for (int ii = 0; ii < locs.func_74745_c(); ++ii) {
            final TransportLocation location = new TransportLocation();
            location.readNBT(locs.func_150305_b(ii));
            location.category = this;
            this.locations.put(location.id, location);
        }
    }
    
    public void writeNBT(final NBTTagCompound compound) {
        compound.func_74768_a("CategoryId", this.id);
        compound.func_74778_a("CategoryTitle", this.title);
        final NBTTagList locs = new NBTTagList();
        for (final TransportLocation location : this.locations.values()) {
            locs.func_74742_a((NBTBase)location.writeNBT());
        }
        compound.func_74782_a("CategoryLocations", (NBTBase)locs);
    }
}

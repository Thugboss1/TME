// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import javax.annotation.Nonnull;
import net.minecraft.util.text.translation.I18n;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;

public class ClientDCInternalInv implements Comparable<ClientDCInternalInv>
{
    private final String unlocalizedName;
    private final AppEngInternalInventory inventory;
    private final long id;
    private final long sortBy;
    
    public ClientDCInternalInv(final int size, final long id, final long sortBy, final String unlocalizedName) {
        this.inventory = new AppEngInternalInventory(null, size);
        this.unlocalizedName = unlocalizedName;
        this.id = id;
        this.sortBy = sortBy;
    }
    
    public String getName() {
        final String s = I18n.func_74838_a(this.unlocalizedName + ".name");
        if (s.equals(this.unlocalizedName + ".name")) {
            return I18n.func_74838_a(this.unlocalizedName);
        }
        return s;
    }
    
    @Override
    public int compareTo(@Nonnull final ClientDCInternalInv o) {
        return Long.compare(this.sortBy, o.sortBy);
    }
    
    public AppEngInternalInventory getInventory() {
        return this.inventory;
    }
    
    public long getId() {
        return this.id;
    }
}

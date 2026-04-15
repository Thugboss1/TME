// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.client;

import cofh.core.util.helpers.StringHelper;
import com.google.common.base.Strings;
import cofh.core.network.PacketBase;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import cofh.core.network.PacketTileInfo;
import net.minecraft.item.ItemStack;

public final class DirectoryEntry
{
    public final String name;
    public final int x;
    public final int y;
    public final int z;
    public final ItemStack icon;
    
    public static void addDirectoryEntry(final PacketTileInfo myPayload, final DuctUnitTransport endPoint) {
        myPayload.addString(endPoint.data.name);
        myPayload.addInt(endPoint.x());
        myPayload.addInt(endPoint.y());
        myPayload.addInt(endPoint.z());
        myPayload.addItemStack(endPoint.data.item);
    }
    
    public DirectoryEntry(final PacketBase packet) {
        this(packet.getString(), packet.getInt(), packet.getInt(), packet.getInt(), packet.getItemStack());
    }
    
    public DirectoryEntry(final String name, final int x, final int y, final int z, final ItemStack icon) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        this.icon = icon;
    }
    
    @Override
    public String toString() {
        return "DirectoryEntry{name='" + this.name + '\'' + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", icon=" + this.icon + '}';
    }
    
    public String getName() {
        if (Strings.isNullOrEmpty(this.name)) {
            return StringHelper.localize("gui.thermaldynamics.transport.unnamed");
        }
        return this.name;
    }
}

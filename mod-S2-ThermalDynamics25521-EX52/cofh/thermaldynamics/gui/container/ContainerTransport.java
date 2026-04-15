// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import cofh.core.network.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Comparator;
import java.util.ArrayList;
import cofh.thermaldynamics.multiblock.RouteCache;
import cofh.thermaldynamics.gui.client.DirectoryEntry;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import net.minecraft.inventory.Container;

public class ContainerTransport extends Container
{
    public final DuctUnitTransport transportDuct;
    public DirectoryEntry directoryEntry;
    RouteCache cache;
    public ArrayList<DirectoryEntry> directory;
    public Comparator<DirectoryEntry> blockDist;
    boolean needsResort;
    
    public ContainerTransport(final DuctUnitTransport transportDuct) {
        this.blockDist = ((o1, o2) -> this.compareStrings(o1.name, o2.name));
        this.needsResort = false;
        this.transportDuct = transportDuct;
    }
    
    public boolean func_75145_c(final EntityPlayer p_75145_1_) {
        return !this.transportDuct.parent.func_145837_r() && (this.transportDuct.isOutput() || this.transportDuct.world().field_72995_K);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        if (listener instanceof EntityPlayerMP) {
            PacketHandler.sendTo(this.transportDuct.getDirectoryPacket(), (EntityPlayerMP)listener);
            this.cache = this.transportDuct.getCache();
        }
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (!this.field_75149_d.isEmpty() && (this.cache == null || this.cache.invalid)) {
            if (this.transportDuct.getGrid() == null) {
                this.cache = null;
            }
            else {
                this.cache = this.transportDuct.getCache();
                for (final IContainerListener listener : this.field_75149_d) {
                    if (listener instanceof EntityPlayerMP) {
                        PacketHandler.sendTo(this.transportDuct.getDirectoryPacket(), (EntityPlayerMP)listener);
                    }
                }
            }
        }
    }
    
    public int compareStrings(final String name1, final String name2) {
        return (name1 == null) ? ((name2 == null) ? 0 : -1) : ((name2 == null) ? 1 : name1.compareTo(name2));
    }
    
    public void setDirectory(final ArrayList<DirectoryEntry> entries) {
        (this.directory = entries).sort(this.blockDist);
        this.needsResort = true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer p_82846_1_, final int p_82846_2_) {
        return ItemStack.field_190927_a;
    }
    
    public void setEntry(final DirectoryEntry directoryEntry) {
        this.directoryEntry = directoryEntry;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import com.mojang.authlib.GameProfile;
import appeng.core.worlddata.WorldData;
import com.google.common.base.Preconditions;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGridStorage;
import java.util.Iterator;
import appeng.me.GridNode;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.events.MENetworkEventSubscribe;
import java.util.Map;
import appeng.api.networking.events.MENetworkSecurityChange;
import java.util.ArrayList;
import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import java.util.HashMap;
import appeng.api.networking.security.ISecurityProvider;
import java.util.List;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.ISecurityGrid;

public class SecurityCache implements ISecurityGrid
{
    private final IGrid myGrid;
    private final List<ISecurityProvider> securityProvider;
    private final HashMap<Integer, EnumSet<SecurityPermissions>> playerPerms;
    private long securityKey;
    
    public SecurityCache(final IGrid g) {
        this.securityProvider = new ArrayList<ISecurityProvider>();
        this.playerPerms = new HashMap<Integer, EnumSet<SecurityPermissions>>();
        this.securityKey = -1L;
        this.myGrid = g;
    }
    
    @MENetworkEventSubscribe
    public void updatePermissions(final MENetworkSecurityChange ev) {
        this.playerPerms.clear();
        if (this.securityProvider.isEmpty()) {
            return;
        }
        this.securityProvider.get(0).readPermissions(this.playerPerms);
    }
    
    public long getSecurityKey() {
        return this.securityKey;
    }
    
    @Override
    public void onUpdateTick() {
    }
    
    @Override
    public void removeNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof ISecurityProvider) {
            this.securityProvider.remove(machine);
            this.updateSecurityKey();
        }
    }
    
    private void updateSecurityKey() {
        final long lastCode = this.securityKey;
        if (this.securityProvider.size() == 1) {
            this.securityKey = this.securityProvider.get(0).getSecurityKey();
        }
        else {
            this.securityKey = -1L;
        }
        if (lastCode != this.securityKey) {
            this.getGrid().postEvent(new MENetworkSecurityChange());
            for (final IGridNode n : this.getGrid().getNodes()) {
                ((GridNode)n).setLastSecurityKey(this.securityKey);
            }
        }
    }
    
    @Override
    public void addNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof ISecurityProvider) {
            this.securityProvider.add((ISecurityProvider)machine);
            this.updateSecurityKey();
        }
        else {
            ((GridNode)gridNode).setLastSecurityKey(this.securityKey);
        }
    }
    
    @Override
    public void onSplit(final IGridStorage destinationStorage) {
    }
    
    @Override
    public void onJoin(final IGridStorage sourceStorage) {
    }
    
    @Override
    public void populateGridStorage(final IGridStorage destinationStorage) {
    }
    
    @Override
    public boolean isAvailable() {
        return this.securityProvider.size() == 1 && this.securityProvider.get(0).isSecurityEnabled();
    }
    
    @Override
    public boolean hasPermission(final EntityPlayer player, final SecurityPermissions perm) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)perm);
        final GameProfile profile = player.func_146103_bH();
        final int playerID = WorldData.instance().playerData().getPlayerID(profile);
        return this.hasPermission(playerID, perm);
    }
    
    @Override
    public boolean hasPermission(final int playerID, final SecurityPermissions perm) {
        if (!this.isAvailable()) {
            return true;
        }
        final EnumSet<SecurityPermissions> perms = this.playerPerms.get(playerID);
        if (perms == null) {
            return playerID != -1 && this.hasPermission(-1, perm);
        }
        return perms.contains(perm);
    }
    
    @Override
    public int getOwner() {
        if (this.isAvailable()) {
            return this.securityProvider.get(0).getOwner();
        }
        return -1;
    }
    
    public IGrid getGrid() {
        return this.myGrid;
    }
}

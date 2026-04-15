// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import java.util.Collections;
import java.util.Collection;
import java.util.EnumSet;
import forestry.api.mail.EnumTradeStationState;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketLetterInfoResponse;
import net.minecraft.inventory.IContainerListener;
import forestry.api.mail.EnumAddressee;
import java.util.Iterator;
import forestry.api.mail.IMailAddress;
import java.util.Map;
import forestry.api.mail.IPostOffice;
import forestry.api.mail.PostManager;
import java.util.ArrayList;
import forestry.api.mail.IPostalState;
import java.util.Set;
import javax.annotation.Nullable;
import forestry.api.mail.ITradeStationInfo;
import forestry.api.mail.ITradeStation;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.IGuiSelectable;
import net.minecraft.inventory.Container;

public class ContainerCatalogue extends Container implements IGuiSelectable, ILetterInfoReceiver
{
    private final EntityPlayer player;
    private final List<ITradeStation> stations;
    @Nullable
    private ITradeStationInfo currentTrade;
    private int stationIndex;
    private int stationCount;
    private boolean needsSync;
    private int currentFilter;
    private static final String[] FILTER_NAMES;
    private static final List<Set<IPostalState>> FILTERS;
    
    public ContainerCatalogue(final EntityPlayer player) {
        this.stations = new ArrayList<ITradeStation>();
        this.currentTrade = null;
        this.stationIndex = 0;
        this.needsSync = true;
        this.currentFilter = 1;
        this.player = player;
        if (!player.field_70170_p.field_72995_K) {
            this.rebuildStationsList();
        }
    }
    
    public int getPageCount() {
        return Math.max(this.stationCount, 1);
    }
    
    public int getPageNumber() {
        return this.stationIndex + 1;
    }
    
    public String getFilterIdent() {
        return ContainerCatalogue.FILTER_NAMES[this.currentFilter];
    }
    
    private void rebuildStationsList() {
        this.stations.clear();
        final IPostOffice postOffice = PostManager.postRegistry.getPostOffice(this.player.field_70170_p);
        final Map<IMailAddress, ITradeStation> tradeStations = postOffice.getActiveTradeStations(this.player.field_70170_p);
        for (final ITradeStation station : tradeStations.values()) {
            final ITradeStationInfo info = station.getTradeInfo();
            if (ContainerCatalogue.FILTERS.get(this.currentFilter).contains(info.getState())) {
                this.stations.add(station);
            }
        }
        this.stationIndex = 0;
        this.updateTradeInfo();
    }
    
    public void nextPage() {
        if (!this.stations.isEmpty()) {
            this.stationIndex = (this.stationIndex + 1) % this.stations.size();
            this.updateTradeInfo();
        }
    }
    
    public void previousPage() {
        if (!this.stations.isEmpty()) {
            this.stationIndex = (this.stationIndex - 1 + this.stations.size()) % this.stations.size();
            this.updateTradeInfo();
        }
    }
    
    public void cycleFilter() {
        this.currentFilter = (this.currentFilter + 1) % ContainerCatalogue.FILTERS.size();
        this.rebuildStationsList();
    }
    
    private void updateTradeInfo() {
        if (this.player.field_70170_p.field_72995_K) {
            return;
        }
        if (!this.stations.isEmpty()) {
            final ITradeStation station = this.stations.get(this.stationIndex);
            this.setTradeInfo(station.getTradeInfo());
        }
        else {
            this.setTradeInfo(null);
        }
        this.needsSync = true;
    }
    
    public void handleLetterInfoUpdate(final EnumAddressee type, @Nullable final IMailAddress address, @Nullable final ITradeStationInfo tradeInfo) {
        this.setTradeInfo(tradeInfo);
    }
    
    @Nullable
    public ITradeStationInfo getTradeInfo() {
        return this.currentTrade;
    }
    
    private void setTradeInfo(@Nullable final ITradeStationInfo info) {
        this.currentTrade = info;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.needsSync) {
            for (final IContainerListener crafter : this.field_75149_d) {
                crafter.func_71112_a((Container)this, 0, this.stationIndex);
                crafter.func_71112_a((Container)this, 1, this.stations.size());
                crafter.func_71112_a((Container)this, 2, this.currentFilter);
            }
            NetworkUtil.sendToPlayer(new PacketLetterInfoResponse(EnumAddressee.TRADER, this.currentTrade, null), this.player);
            this.needsSync = false;
        }
    }
    
    public void func_75137_b(final int i, final int j) {
        switch (i) {
            case 0: {
                this.stationIndex = j;
                break;
            }
            case 1: {
                this.stationCount = j;
                break;
            }
            case 2: {
                this.currentFilter = j;
                break;
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer p_75145_1_) {
        return true;
    }
    
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        switch (primary) {
            case 0: {
                this.nextPage();
                break;
            }
            case 1: {
                this.previousPage();
                break;
            }
            case 2: {
                this.cycleFilter();
                break;
            }
        }
        this.needsSync = true;
    }
    
    static {
        FILTER_NAMES = new String[] { "all", "online", "offline" };
        FILTERS = new ArrayList<Set<IPostalState>>();
        final EnumSet<EnumTradeStationState> all = EnumSet.allOf(EnumTradeStationState.class);
        final EnumSet<EnumTradeStationState> online = EnumSet.of(EnumTradeStationState.OK);
        final EnumSet<EnumTradeStationState> offline = EnumSet.copyOf(all);
        offline.removeAll(online);
        ContainerCatalogue.FILTERS.add(Collections.unmodifiableSet((Set<? extends IPostalState>)all));
        ContainerCatalogue.FILTERS.add(Collections.unmodifiableSet((Set<? extends IPostalState>)online));
        ContainerCatalogue.FILTERS.add(Collections.unmodifiableSet((Set<? extends IPostalState>)offline));
    }
}

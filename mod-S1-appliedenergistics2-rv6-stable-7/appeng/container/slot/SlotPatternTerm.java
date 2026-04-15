// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import java.io.IOException;
import appeng.core.sync.packets.PacketPatternSlot;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import appeng.core.sync.AppEngPacket;
import appeng.helpers.IContainerCraftingPacket;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.security.IActionSource;
import net.minecraft.entity.player.EntityPlayer;

public class SlotPatternTerm extends SlotCraftingTerm
{
    private final int groupNum;
    private final IOptionalSlotHost host;
    
    public SlotPatternTerm(final EntityPlayer player, final IActionSource mySrc, final IEnergySource energySrc, final IStorageMonitorable storage, final IItemHandler cMatrix, final IItemHandler secondMatrix, final IItemHandler output, final int x, final int y, final IOptionalSlotHost h, final int groupNumber, final IContainerCraftingPacket c) {
        super(player, mySrc, energySrc, storage, cMatrix, secondMatrix, output, x, y, c);
        this.host = h;
        this.groupNum = groupNumber;
    }
    
    public AppEngPacket getRequest(final boolean shift) throws IOException {
        return new PacketPatternSlot(this.getPattern(), AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(this.func_75211_c()), shift);
    }
    
    @Override
    public ItemStack func_75211_c() {
        if (!this.isSlotEnabled() && !this.getDisplayStack().func_190926_b()) {
            this.clearStack();
        }
        return super.func_75211_c();
    }
    
    @Override
    public boolean isSlotEnabled() {
        return this.host != null && this.host.isSlotEnabled(this.groupNum);
    }
}

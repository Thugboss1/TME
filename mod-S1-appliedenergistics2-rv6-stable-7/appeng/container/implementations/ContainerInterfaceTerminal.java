// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.items.misc.ItemEncodedPattern;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.InventoryAdaptor;
import appeng.util.inv.IInventoryDestination;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.WrapperRangeItemHandler;
import net.minecraftforge.items.IItemHandler;
import appeng.util.inv.AdaptorItemHandler;
import appeng.util.inv.WrapperCursorItemHandler;
import appeng.helpers.InventoryAction;
import appeng.helpers.DualityInterface;
import java.util.Iterator;
import appeng.api.networking.security.IActionHost;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.packets.PacketCompressedNBT;
import appeng.core.sync.network.NetworkHandler;
import appeng.parts.misc.PartInterface;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridHost;
import appeng.tile.misc.TileInterface;
import appeng.util.Platform;
import java.util.HashMap;
import appeng.parts.reporting.PartInterfaceTerminal;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.IGrid;
import appeng.helpers.IInterfaceHost;
import java.util.Map;
import appeng.container.AEBaseContainer;

public final class ContainerInterfaceTerminal extends AEBaseContainer
{
    private static long autoBase;
    private final Map<IInterfaceHost, InvTracker> diList;
    private final Map<Long, InvTracker> byId;
    private IGrid grid;
    private NBTTagCompound data;
    
    public ContainerInterfaceTerminal(final InventoryPlayer ip, final PartInterfaceTerminal anchor) {
        super(ip, anchor);
        this.diList = new HashMap<IInterfaceHost, InvTracker>();
        this.byId = new HashMap<Long, InvTracker>();
        this.data = new NBTTagCompound();
        if (Platform.isServer()) {
            this.grid = anchor.getActionableNode().getGrid();
        }
        this.bindPlayerInventory(ip, 0, 140);
    }
    
    @Override
    public void func_75142_b() {
        if (Platform.isClient()) {
            return;
        }
        super.func_75142_b();
        if (this.grid == null) {
            return;
        }
        int total = 0;
        boolean missing = false;
        final IActionHost host = this.getActionHost();
        if (host != null) {
            final IGridNode agn = host.getActionableNode();
            if (agn != null && agn.isActive()) {
                for (final IGridNode gn : this.grid.getMachines(TileInterface.class)) {
                    if (gn.isActive()) {
                        final IInterfaceHost ih = (IInterfaceHost)gn.getMachine();
                        if (ih.getInterfaceDuality().getConfigManager().getSetting(Settings.INTERFACE_TERMINAL) == YesNo.NO) {
                            continue;
                        }
                        final InvTracker t = this.diList.get(ih);
                        if (t == null) {
                            missing = true;
                        }
                        else {
                            final DualityInterface dual = ih.getInterfaceDuality();
                            if (!t.unlocalizedName.equals(dual.getTermName())) {
                                missing = true;
                            }
                        }
                        ++total;
                    }
                }
                for (final IGridNode gn : this.grid.getMachines(PartInterface.class)) {
                    if (gn.isActive()) {
                        final IInterfaceHost ih = (IInterfaceHost)gn.getMachine();
                        if (ih.getInterfaceDuality().getConfigManager().getSetting(Settings.INTERFACE_TERMINAL) == YesNo.NO) {
                            continue;
                        }
                        final InvTracker t = this.diList.get(ih);
                        if (t == null) {
                            missing = true;
                        }
                        else {
                            final DualityInterface dual = ih.getInterfaceDuality();
                            if (!t.unlocalizedName.equals(dual.getTermName())) {
                                missing = true;
                            }
                        }
                        ++total;
                    }
                }
            }
        }
        if (total != this.diList.size() || missing) {
            this.regenList(this.data);
        }
        else {
            for (final Map.Entry<IInterfaceHost, InvTracker> en : this.diList.entrySet()) {
                final InvTracker inv = en.getValue();
                for (int x = 0; x < inv.server.getSlots(); ++x) {
                    if (this.isDifferent(inv.server.getStackInSlot(x), inv.client.getStackInSlot(x))) {
                        this.addItems(this.data, inv, x, 1);
                    }
                }
            }
        }
        if (!this.data.func_82582_d()) {
            try {
                NetworkHandler.instance().sendTo(new PacketCompressedNBT(this.data), (EntityPlayerMP)this.getPlayerInv().field_70458_d);
            }
            catch (final IOException ex) {}
            this.data = new NBTTagCompound();
        }
    }
    
    @Override
    public void doAction(final EntityPlayerMP player, final InventoryAction action, final int slot, final long id) {
        final InvTracker inv = this.byId.get(id);
        if (inv != null) {
            final ItemStack is = inv.server.getStackInSlot(slot);
            final boolean hasItemInHand = !player.field_71071_by.func_70445_o().func_190926_b();
            final InventoryAdaptor playerHand = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(player.field_71071_by));
            final IItemHandler theSlot = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)new WrapperRangeItemHandler(inv.server, slot, slot + 1), new PatternSlotFilter());
            final InventoryAdaptor interfaceSlot = new AdaptorItemHandler(theSlot);
            switch (action) {
                case PICKUP_OR_SET_DOWN: {
                    if (hasItemInHand) {
                        ItemStack inSlot = theSlot.getStackInSlot(0);
                        if (inSlot.func_190926_b()) {
                            player.field_71071_by.func_70437_b(interfaceSlot.addItems(player.field_71071_by.func_70445_o()));
                        }
                        else {
                            inSlot = inSlot.func_77946_l();
                            final ItemStack inHand = player.field_71071_by.func_70445_o().func_77946_l();
                            ItemHandlerUtil.setStackInSlot(theSlot, 0, ItemStack.field_190927_a);
                            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                            player.field_71071_by.func_70437_b(interfaceSlot.addItems(inHand.func_77946_l()));
                            if (player.field_71071_by.func_70445_o().func_190926_b()) {
                                player.field_71071_by.func_70437_b(inSlot);
                            }
                            else {
                                player.field_71071_by.func_70437_b(inHand);
                                ItemHandlerUtil.setStackInSlot(theSlot, 0, inSlot);
                            }
                        }
                        break;
                    }
                    ItemHandlerUtil.setStackInSlot(theSlot, 0, playerHand.addItems(theSlot.getStackInSlot(0)));
                    break;
                }
                case SPLIT_OR_PLACE_SINGLE: {
                    if (hasItemInHand) {
                        ItemStack extra = playerHand.removeItems(1, ItemStack.field_190927_a, null);
                        if (!extra.func_190926_b()) {
                            extra = interfaceSlot.addItems(extra);
                        }
                        if (!extra.func_190926_b()) {
                            playerHand.addItems(extra);
                        }
                        break;
                    }
                    if (!is.func_190926_b()) {
                        ItemStack extra = interfaceSlot.removeItems((is.func_190916_E() + 1) / 2, ItemStack.field_190927_a, null);
                        if (!extra.func_190926_b()) {
                            extra = playerHand.addItems(extra);
                        }
                        if (!extra.func_190926_b()) {
                            interfaceSlot.addItems(extra);
                        }
                        break;
                    }
                    break;
                }
                case SHIFT_CLICK: {
                    final InventoryAdaptor playerInv = InventoryAdaptor.getAdaptor((EntityPlayer)player);
                    ItemHandlerUtil.setStackInSlot(theSlot, 0, playerInv.addItems(theSlot.getStackInSlot(0)));
                    break;
                }
                case MOVE_REGION: {
                    final InventoryAdaptor playerInvAd = InventoryAdaptor.getAdaptor((EntityPlayer)player);
                    for (int x = 0; x < inv.server.getSlots(); ++x) {
                        ItemHandlerUtil.setStackInSlot(inv.server, x, playerInvAd.addItems(inv.server.getStackInSlot(x)));
                    }
                    break;
                }
                case CREATIVE_DUPLICATE: {
                    if (player.field_71075_bZ.field_75098_d && !hasItemInHand) {
                        player.field_71071_by.func_70437_b(is.func_190926_b() ? ItemStack.field_190927_a : is.func_77946_l());
                        break;
                    }
                    break;
                }
                default: {
                    return;
                }
            }
            this.updateHeld(player);
        }
    }
    
    private void regenList(final NBTTagCompound data) {
        this.byId.clear();
        this.diList.clear();
        final IActionHost host = this.getActionHost();
        if (host != null) {
            final IGridNode agn = host.getActionableNode();
            if (agn != null && agn.isActive()) {
                for (final IGridNode gn : this.grid.getMachines(TileInterface.class)) {
                    final IInterfaceHost ih = (IInterfaceHost)gn.getMachine();
                    final DualityInterface dual = ih.getInterfaceDuality();
                    if (gn.isActive() && dual.getConfigManager().getSetting(Settings.INTERFACE_TERMINAL) == YesNo.YES) {
                        this.diList.put(ih, new InvTracker(dual, dual.getPatterns(), dual.getTermName()));
                    }
                }
                for (final IGridNode gn : this.grid.getMachines(PartInterface.class)) {
                    final IInterfaceHost ih = (IInterfaceHost)gn.getMachine();
                    final DualityInterface dual = ih.getInterfaceDuality();
                    if (gn.isActive() && dual.getConfigManager().getSetting(Settings.INTERFACE_TERMINAL) == YesNo.YES) {
                        this.diList.put(ih, new InvTracker(dual, dual.getPatterns(), dual.getTermName()));
                    }
                }
            }
        }
        data.func_74757_a("clear", true);
        for (final Map.Entry<IInterfaceHost, InvTracker> en : this.diList.entrySet()) {
            final InvTracker inv = en.getValue();
            this.byId.put(inv.which, inv);
            this.addItems(data, inv, 0, inv.server.getSlots());
        }
    }
    
    private boolean isDifferent(final ItemStack a, final ItemStack b) {
        return (!a.func_190926_b() || !b.func_190926_b()) && (a.func_190926_b() || b.func_190926_b() || !ItemStack.func_77989_b(a, b));
    }
    
    private void addItems(final NBTTagCompound data, final InvTracker inv, final int offset, final int length) {
        final String name = '=' + Long.toString(inv.which, 36);
        final NBTTagCompound tag = data.func_74775_l(name);
        if (tag.func_82582_d()) {
            tag.func_74772_a("sortBy", inv.sortBy);
            tag.func_74778_a("un", inv.unlocalizedName);
        }
        for (int x = 0; x < length; ++x) {
            final NBTTagCompound itemNBT = new NBTTagCompound();
            final ItemStack is = inv.server.getStackInSlot(x + offset);
            ItemHandlerUtil.setStackInSlot(inv.client, x + offset, is.func_190926_b() ? ItemStack.field_190927_a : is.func_77946_l());
            if (!is.func_190926_b()) {
                is.func_77955_b(itemNBT);
            }
            tag.func_74782_a(Integer.toString(x + offset), (NBTBase)itemNBT);
        }
        data.func_74782_a(name, (NBTBase)tag);
    }
    
    static {
        ContainerInterfaceTerminal.autoBase = Long.MIN_VALUE;
    }
    
    private static class InvTracker
    {
        private final long sortBy;
        private final long which;
        private final String unlocalizedName;
        private final IItemHandler client;
        private final IItemHandler server;
        
        public InvTracker(final DualityInterface dual, final IItemHandler patterns, final String unlocalizedName) {
            this.which = ContainerInterfaceTerminal.autoBase++;
            this.server = patterns;
            this.client = (IItemHandler)new AppEngInternalInventory(null, this.server.getSlots());
            this.unlocalizedName = unlocalizedName;
            this.sortBy = dual.getSortValue();
        }
    }
    
    private static class PatternSlotFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemEncodedPattern;
        }
    }
}

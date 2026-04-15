// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.nbt.NBTBase;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import com.zuxelus.energycontrol.utils.StringUtils;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IMEInventoryHandler;
import appeng.me.helpers.MEMonitorHandler;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.IGridHost;
import java.util.Iterator;
import appeng.api.util.IReadOnlyCollection;
import appeng.me.helpers.AENetworkProxy;
import appeng.api.parts.IPart;
import appeng.parts.CableBusContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import appeng.tile.storage.TileDrive;
import appeng.tile.storage.TileChest;
import appeng.api.networking.IGridNode;
import appeng.parts.reporting.PartStorageMonitor;
import appeng.api.util.AEPartLocation;
import appeng.tile.networking.TileCableBus;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.api.ITouchAction;

public class ItemCardAppEngInv extends ItemCardBase implements ITouchAction
{
    public ItemCardAppEngInv() {
        super(27, "card_app_eng_inv");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final ArrayList<ItemStack> stacks = reader.getItemStackList(true);
        if (stacks.size() < 1) {
            return CardState.OK;
        }
        final TileEntity te = world.func_175625_s(target);
        if (te instanceof TileCableBus) {
            final CableBusContainer cb = ((TileCableBus)te).getCableBus();
            if (cb != null) {
                for (final AEPartLocation side : AEPartLocation.SIDE_LOCATIONS) {
                    final IPart part = cb.getPart(side);
                    if (part instanceof PartStorageMonitor) {
                        final PartStorageMonitor monitor = (PartStorageMonitor)part;
                        final AENetworkProxy proxy = monitor.getProxy();
                        if (proxy != null && proxy.getNode() != null && proxy.getNode().getGrid() != null) {
                            final IReadOnlyCollection<IGridNode> gridList = (IReadOnlyCollection<IGridNode>)proxy.getNode().getGrid().getNodes();
                            if (gridList != null) {
                                for (final IGridNode node : gridList) {
                                    final IGridHost host = node.getMachine();
                                    if (host instanceof TileChest) {
                                        final ItemStack stack = ((TileChest)host).getCell();
                                        this.updateValues(stack, stacks);
                                    }
                                    else {
                                        if (!(host instanceof TileDrive)) {
                                            continue;
                                        }
                                        for (int i = 0; i < ((TileDrive)host).getInternalInventory().getSlots(); ++i) {
                                            final ItemStack stack2 = ((TileDrive)host).getInternalInventory().getStackInSlot(i);
                                            this.updateValues(stack2, stacks);
                                        }
                                    }
                                }
                            }
                        }
                        reader.setItemStackList(stacks);
                        return CardState.OK;
                    }
                }
            }
        }
        reader.setItemStackList(stacks);
        return CardState.NO_TARGET;
    }
    
    private void updateValues(final ItemStack cell, final ArrayList<ItemStack> stacks) {
        for (final IStorageChannel<? extends IAEStack<?>> channel : AEApi.instance().storage().storageChannels()) {
            final ICellInventoryHandler<? extends IAEStack<?>> handler = (ICellInventoryHandler<? extends IAEStack<?>>)AEApi.instance().registries().cell().getCellInventory(cell, (ISaveProvider)null, (IStorageChannel)channel);
            if (handler != null) {
                final MEMonitorHandler<?> monitor = (MEMonitorHandler<?>)new MEMonitorHandler((IMEInventoryHandler)handler);
                for (final IAEStack<?> st : monitor.getStorageList()) {
                    if (st != null && st.isItem()) {
                        for (final ItemStack stack : stacks) {
                            if (st.asItemStackRepresentation().func_77969_a(stack)) {
                                stack.func_190920_e(stack.func_190916_E() + (int)st.getStackSize());
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        final NBTTagList list = reader.getTagList("Items", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound stackTag = list.func_150305_b(i);
            final ItemStack stack = new ItemStack(stackTag);
            result.add(new PanelString(String.format("%s %d", StringUtils.getItemName(stack), stack.func_190916_E() - 1)));
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return null;
    }
    
    @Override
    public boolean enableTouch(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean runTouchAction(final World world, final ICardReader reader, final ItemStack current) {
        final NBTTagList list = reader.getTagList("Items", 10);
        if (!current.func_190926_b()) {
            final ArrayList<ItemStack> stacks = reader.getItemStackList(true);
            for (final ItemStack stack : stacks) {
                if (stack.func_77969_a(current)) {
                    return false;
                }
            }
            final ItemStack item = current.func_77946_l();
            item.func_190920_e(1);
            list.func_74742_a((NBTBase)item.func_77955_b(new NBTTagCompound()));
            reader.setTag("Items", (NBTBase)list);
            return true;
        }
        if (list.func_74745_c() > 0) {
            list.func_74744_a(list.func_74745_c() - 1);
            reader.setTag("Items", (NBTBase)list);
            return true;
        }
        return false;
    }
    
    @Override
    public void renderImage(final TextureManager manager, final ICardReader reader) {
    }
}

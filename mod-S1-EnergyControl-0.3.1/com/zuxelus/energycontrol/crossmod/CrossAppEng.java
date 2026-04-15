// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardAppEngInv;
import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardAppEng;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitAppEng;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import appeng.api.storage.ICellInventory;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import appeng.api.networking.IGridHost;
import java.util.Iterator;
import appeng.api.networking.IGrid;
import appeng.api.util.IReadOnlyCollection;
import appeng.tile.storage.TileDrive;
import appeng.tile.storage.TileChest;
import appeng.api.networking.IGridNode;
import appeng.me.helpers.IGridProxyable;
import com.zuxelus.energycontrol.EnergyControl;
import appeng.tile.crafting.TileCraftingMonitorTile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.api.networking.energy.IAEPowerStorage;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossAppEng extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        if (te instanceof IAEPowerStorage) {
            final NBTTagCompound tag = new NBTTagCompound();
            final IAEPowerStorage storage = (IAEPowerStorage)te;
            tag.func_74778_a("euType", "AE");
            tag.func_74780_a("energy", storage.getAECurrentPower());
            tag.func_74780_a("capacity", storage.getAEMaxPower());
            return tag;
        }
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        final int[] values = { 0, 0, 0, 0, 0 };
        IReadOnlyCollection<IGridNode> list = null;
        final NBTTagCompound tag = new NBTTagCompound();
        if (te instanceof TileCraftingMonitorTile) {
            final TileCraftingMonitorTile tile = (TileCraftingMonitorTile)te;
            tag.func_74768_a("type", 0);
            if (tile.getJobProgress() != null) {
                tag.func_74768_a("type", 2);
                tag.func_74778_a("name", EnergyControl.proxy.getItemName(tile.getJobProgress().createItemStack()));
                tag.func_74768_a("size", (int)tile.getJobProgress().getStackSize());
            }
            return tag;
        }
        if (te instanceof IGridProxyable) {
            final IGridProxyable proxy = (IGridProxyable)te;
            if (proxy.getProxy() != null) {
                final IGridNode node = proxy.getProxy().getNode();
                if (node != null) {
                    final IGrid grid = node.getGrid();
                    if (grid != null) {
                        list = (IReadOnlyCollection<IGridNode>)grid.getNodes();
                    }
                }
            }
        }
        if (list == null) {
            return null;
        }
        int cells = 0;
        for (final IGridNode node2 : list) {
            final IGridHost host = node2.getMachine();
            if (host instanceof TileChest) {
                final ItemStack stack = ((TileChest)host).getCell();
                cells += this.calcValues(stack, values);
            }
            else {
                if (!(host instanceof TileDrive)) {
                    continue;
                }
                for (int i = 0; i < ((TileDrive)host).getInternalInventory().getSlots(); ++i) {
                    final ItemStack stack2 = ((TileDrive)host).getInternalInventory().getStackInSlot(i);
                    cells += this.calcValues(stack2, values);
                }
            }
        }
        tag.func_74768_a("type", 1);
        tag.func_74768_a("nodes", list.size());
        tag.func_74768_a("cells", cells);
        tag.func_74768_a("bytesTotal", values[0]);
        tag.func_74768_a("bytesUsed", values[1]);
        tag.func_74768_a("typesTotal", values[2]);
        tag.func_74768_a("typesUsed", values[3]);
        tag.func_74768_a("items", values[4]);
        return tag;
    }
    
    private int calcValues(final ItemStack stack, final int[] values) {
        if (stack == null) {
            return 0;
        }
        int cells = 0;
        for (final IStorageChannel<?> channel : AEApi.instance().storage().storageChannels()) {
            final ICellInventoryHandler<?> handler = (ICellInventoryHandler<?>)AEApi.instance().registries().cell().getCellInventory(stack, (ISaveProvider)null, (IStorageChannel)channel);
            if (handler != null) {
                final ICellInventory<?> inv = (ICellInventory<?>)handler.getCellInv();
                if (inv == null) {
                    continue;
                }
                final int n = 0;
                values[n] += (int)inv.getTotalBytes();
                final int n2 = 1;
                values[n2] += (int)inv.getUsedBytes();
                final int n3 = 2;
                values[n3] += (int)inv.getTotalItemTypes();
                final int n4 = 3;
                values[n4] += (int)inv.getStoredItemTypes();
                final int n5 = 4;
                values[n5] += (int)inv.getStoredItemCount();
                ++cells;
            }
        }
        return cells;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitAppEng::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardAppEng::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardAppEngInv::new);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.world.World;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemDarkCrystal extends XUItemFlatMetadata
{
    WeakHashMap<World, List<BlockPos>> positions;
    
    public ItemDarkCrystal() {
        super(new String[] { "dark_crystal" });
        this.positions = new WeakHashMap<World, List<BlockPos>>();
        this.func_77625_d(1);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.WorldTickEvent event) {
        if (event.world.func_82737_E() % 512L == 0L) {
            final ArrayList<BlockPos> tickers = new ArrayList<BlockPos>();
            for (final TileEntity tileEntity : event.world.field_147482_g) {
                final IItemHandler itemHandler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                if (itemHandler != null) {
                    for (int i = 0; i < itemHandler.getSlots(); ++i) {
                        final ItemStack stackInSlot = itemHandler.getStackInSlot(i);
                        if (stackInSlot.func_77973_b() == this) {
                            tickers.add(tileEntity.func_174877_v());
                            break;
                        }
                    }
                }
            }
            if (!tickers.isEmpty()) {
                this.positions.put(event.world, tickers);
            }
            else {
                this.positions.remove(event.world);
            }
        }
    }
}

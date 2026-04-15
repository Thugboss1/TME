// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging;

import com.zeitheron.hammercore.utils.charging.fluid.FluidChargeHandler;
import com.zeitheron.hammercore.utils.charging.fluid.FluidCharge;
import com.zeitheron.hammercore.utils.charging.fe.FEChargeHandler;
import com.zeitheron.hammercore.utils.charging.fe.FECharge;
import java.util.HashMap;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.mod.ModuleLister;
import com.zeitheron.hammercore.utils.charging.modules.IChargeModule;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.function.Predicate;
import java.util.List;
import java.util.Map;

public class ItemChargeHelper
{
    private static final Map<Class<? extends AbstractCharge>, IChargeHandler> CHARGE_HANDLERS;
    private static final Map<String, IChargeHandler> CHARGE_HANDLERS_BY_ID;
    public static final List<IPlayerInventoryLister> playerInvListers;
    private static final Predicate<Integer> I_TRUE;
    
    public static void preInit(final ASMDataTable table) {
        final List<IChargeModule> modules = ModuleLister.createModules(IChargeModule.class, null, table);
        modules.forEach(d -> d.registerListers(ItemChargeHelper.playerInvListers));
        ItemChargeHelper.playerInvListers.add(new VanillaPlayerInvLister());
    }
    
    public static <T extends AbstractCharge> void handle(final Class<T> chargeType, final IChargeHandler<T> handler) {
        ItemChargeHelper.CHARGE_HANDLERS.put(chargeType, handler);
        ItemChargeHelper.CHARGE_HANDLERS_BY_ID.put(handler.getId(), handler);
    }
    
    public static <T extends AbstractCharge> IChargeHandler<T> getHandler(final String id) {
        return ItemChargeHelper.CHARGE_HANDLERS_BY_ID.get(id);
    }
    
    public static <T extends AbstractCharge> IChargeHandler<T> getHandler(final T charge) {
        return ItemChargeHelper.CHARGE_HANDLERS.get(charge.getClass());
    }
    
    public static <T extends AbstractCharge> T charge(final ItemStack stack, final T charge, final boolean simulate) {
        final IChargeHandler<T> h = getHandler(charge);
        if (h == null) {
            return charge;
        }
        return h.charge(stack, charge, simulate);
    }
    
    public static <T extends AbstractCharge> T chargeInventory(final IInventory inv, final T charge, final boolean simulate) {
        return chargeInventory(inv, ItemChargeHelper.I_TRUE, charge, simulate);
    }
    
    public static <T extends AbstractCharge> T chargePlayer(final EntityPlayer player, T charge, final boolean simulate) {
        final IChargeHandler<T> h = getHandler(charge);
        if (h == null) {
            return charge;
        }
        final List<IItemHandlerModifiable> handlers = new ArrayList<IItemHandlerModifiable>();
        ItemChargeHelper.playerInvListers.forEach(pil -> pil.listItemHandlers(player, handlers));
        for (int j = 0; j < handlers.size() && charge.containsCharge(); ++j) {
            final IItemHandlerModifiable handler = handlers.get(j);
            for (int i = 0; i < handler.getSlots() && charge.containsCharge(); ++i) {
                if (h.canCharge(handler.getStackInSlot(i), charge)) {
                    final ItemStack stack = handler.getStackInSlot(i).func_77946_l();
                    charge = h.charge(stack, charge, simulate);
                    handler.setStackInSlot(i, stack);
                }
            }
        }
        return charge;
    }
    
    public static <T extends AbstractCharge> T chargeInventory(final IInventory inv, final Predicate<Integer> chargeSlot, T charge, final boolean simulate) {
        final IChargeHandler<T> h = getHandler(charge);
        if (h == null) {
            return charge;
        }
        for (int i = 0; i < inv.func_70302_i_() && charge.containsCharge(); ++i) {
            if (chargeSlot.test(i) && h.canCharge(inv.func_70301_a(i), charge)) {
                charge = h.charge(inv.func_70301_a(i), charge, simulate);
            }
        }
        return charge;
    }
    
    static {
        CHARGE_HANDLERS = new HashMap<Class<? extends AbstractCharge>, IChargeHandler>();
        CHARGE_HANDLERS_BY_ID = new HashMap<String, IChargeHandler>();
        playerInvListers = new ArrayList<IPlayerInventoryLister>();
        handle(FECharge.class, new FEChargeHandler());
        handle(FluidCharge.class, new FluidChargeHandler());
        I_TRUE = (i -> true);
    }
}

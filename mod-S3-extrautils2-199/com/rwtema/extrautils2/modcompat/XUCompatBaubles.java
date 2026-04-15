// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import java.util.function.Function;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import java.util.List;
import baubles.api.cap.IBaublesItemHandler;
import java.util.ArrayList;
import baubles.api.BaublesApi;
import java.util.stream.Stream;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.cap.BaublesCapabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import baubles.api.IBauble;
import baubles.api.BaubleType;
import java.util.EnumMap;

@ModCompatibility(mod = "baubles")
public class XUCompatBaubles
{
    static {
        PlayerHelper.getPlayerInventories.add(player -> {
            final IBaublesItemHandler itemHandler = BaublesApi.getBaublesHandler(player);
            if (itemHandler != null) {
                final List<ItemStack> stackList = new ArrayList<ItemStack>(itemHandler.getSlots());
                for (int i = 0; i < itemHandler.getSlots(); ++i) {
                    stackList.add(itemHandler.getStackInSlot(i));
                }
                return stackList.stream();
            }
            else {
                return (Stream<Object>)Stream.of(new ItemStack[0]);
            }
        });
        ItemStackHelper.capGetter = (() -> BaublesCapabilities.CAPABILITY_ITEM_BAUBLE);
        final EnumMap<BaubleType, IBauble> simpleBaubles = new EnumMap<BaubleType, IBauble>(BaubleType.class);
        ItemStackHelper.getBauble = (Function<String, Object>)(s -> {
            final BaubleType baubleType = BaubleType.valueOf(s);
            return simpleBaubles.computeIfAbsent(baubleType, t -> stack -> t);
        });
    }
}

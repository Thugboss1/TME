// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IAlloyInteraction;

public class DefaultAlloyInteraction implements IAlloyInteraction
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IAlloyInteraction.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultAlloyInteraction::new);
    }
    
    @Override
    public void onAlloyInteraction(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final int tierOrdinal) {
    }
}

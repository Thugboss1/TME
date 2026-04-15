// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.jaquadro.minecraft.storagedrawers.network.BoolConfigUpdateMessage;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import com.jaquadro.minecraft.chameleon.resources.IconRegistry;
import com.jaquadro.minecraft.chameleon.Chameleon;

public class ClientProxy extends CommonProxy
{
    @Override
    public void registerRenderers() {
        final IconRegistry iconRegistry = Chameleon.instance.iconRegistry;
        iconRegistry.registerIcon(this.iconConcealmentOverlayResource);
        iconRegistry.registerIcon(this.iconIndicatorCompOnResource);
        iconRegistry.registerIcon(this.iconIndicatorCompOffResource);
        for (int i = 0; i < 5; ++i) {
            if (this.iconIndicatorOffResource[i] != null) {
                iconRegistry.registerIcon(this.iconIndicatorOffResource[i]);
            }
            if (this.iconIndicatorOnResource[i] != null) {
                iconRegistry.registerIcon(this.iconIndicatorOnResource[i]);
            }
        }
    }
    
    @SubscribeEvent
    public void onEntityJoinWorldEvent(final EntityJoinWorldEvent event) {
        if (!event.getEntity().func_130014_f_().field_72995_K || !(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        if (event.getEntity().func_145782_y() == FMLClientHandler.instance().getClientPlayerEntity().func_145782_y()) {
            StorageDrawers.network.sendToServer((IMessage)new BoolConfigUpdateMessage(FMLClientHandler.instance().getClientPlayerEntity().func_110124_au().toString(), "invertShift", StorageDrawers.config.cache.invertShift));
        }
    }
}

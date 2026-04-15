// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan.net;

import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.research.ScanningManager;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class HandlerScanSelf implements IMessageHandler<MessageScanSelf, IMessage>
{
    public IMessage onMessage(final MessageScanSelf message, final MessageContext ctx) {
        final EntityPlayer entityPlayer = (EntityPlayer)ctx.getServerHandler().field_147369_b;
        ScanningManager.scanTheThing(entityPlayer, (Object)entityPlayer);
        return null;
    }
}

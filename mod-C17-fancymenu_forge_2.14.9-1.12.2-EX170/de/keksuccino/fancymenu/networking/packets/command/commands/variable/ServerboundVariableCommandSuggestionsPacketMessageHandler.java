// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking.packets.command.commands.variable;

import net.minecraft.entity.player.EntityPlayerMP;
import de.keksuccino.fancymenu.commands.server.ServerVariableCommand;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class ServerboundVariableCommandSuggestionsPacketMessageHandler implements IMessageHandler<VariableCommandSuggestionsPacketMessage, IMessage>
{
    public IMessage onMessage(final VariableCommandSuggestionsPacketMessage msg, final MessageContext ctx) {
        final EntityPlayerMP sender = ctx.getServerHandler().field_147369_b;
        if (sender != null) {
            sender.func_71121_q().func_152344_a(() -> {
                final String uuid = sender.func_110124_au().toString();
                ServerVariableCommand.cachedVariableArguments.put(uuid, msg.variableNameSuggestions);
                return;
            });
        }
        return null;
    }
}

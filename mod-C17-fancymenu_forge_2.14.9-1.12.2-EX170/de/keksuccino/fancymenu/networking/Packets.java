// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking;

import de.keksuccino.fancymenu.networking.packets.command.commands.variable.VariableCommandSuggestionsPacketMessage;
import de.keksuccino.fancymenu.networking.packets.command.commands.variable.ServerboundVariableCommandSuggestionsPacketMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import de.keksuccino.fancymenu.networking.packets.command.execute.ExecuteCommandPacketMessage;
import de.keksuccino.fancymenu.networking.packets.command.execute.ClientboundExecuteCommandPacketMessageHandler;

public class Packets
{
    public static void registerAll() {
        PacketHandler.registerMessage((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<ExecuteCommandPacketMessage, IMessage>>)ClientboundExecuteCommandPacketMessageHandler.class, ExecuteCommandPacketMessage.class, Side.CLIENT);
        PacketHandler.registerMessage((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<VariableCommandSuggestionsPacketMessage, IMessage>>)ServerboundVariableCommandSuggestionsPacketMessageHandler.class, VariableCommandSuggestionsPacketMessage.class, Side.SERVER);
        PacketHandler.registerMessage((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<VariableCommandSuggestionsPacketMessage, IMessage>>)ServerboundVariableCommandSuggestionsPacketMessageHandler.class, VariableCommandSuggestionsPacketMessage.class, Side.CLIENT);
    }
}

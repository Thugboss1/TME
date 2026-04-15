// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.command;

import java.util.Iterator;
import java.util.Hashtable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.brandonscore.network.PacketTickTime;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.command.CommandException;
import net.minecraft.server.management.PlayerList;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.command.CommandBase;

public class CommandTickTime extends CommandBase
{
    private Map<String, TickSenderProcess> listeners;
    
    public CommandTickTime() {
        this.listeners = new HashMap<String, TickSenderProcess>();
    }
    
    public String func_71517_b() {
        return "bcore_ticktime";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/bcore_ticktime";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String name = sender.func_70005_c_();
        if (this.listeners.containsKey(name)) {
            if (!this.listeners.get(name).isDead()) {
                this.listeners.get(name).setDead();
                this.listeners.remove(name);
                sender.func_145747_a((ITextComponent)new TextComponentString("Stopped sending tick time to client. (Display will go away after a few seconds)"));
                return;
            }
            this.listeners.remove(name);
        }
        final PlayerList list = server.func_184103_al();
        final TickSenderProcess process = new TickSenderProcess(sender.func_70005_c_(), list);
        this.listeners.put(sender.func_70005_c_(), process);
        ProcessHandler.addProcess(process);
        sender.func_145747_a((ITextComponent)new TextComponentString("Started sending tick time to client."));
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    private class TickSenderProcess implements IProcess
    {
        private boolean isDead;
        private String username;
        private PlayerList playerList;
        private MinecraftServer server;
        private int timeout;
        
        public TickSenderProcess(final String listener, final PlayerList playerList) {
            this.isDead = false;
            this.timeout = 0;
            this.username = listener;
            this.playerList = playerList;
            this.server = playerList.func_72365_p();
        }
        
        @Override
        public void updateProcess() {
            final EntityPlayerMP player = this.playerList.func_152612_a(this.username);
            if (player == null) {
                ++this.timeout;
                if (this.timeout > 100) {
                    this.setDead();
                }
                return;
            }
            this.timeout = 0;
            final int overallTick = (int)(this.server.field_71311_j[this.server.func_71259_af() % 100] / 10000L);
            final Map<Integer, Integer> dimTimes = new HashMap<Integer, Integer>();
            final Hashtable<Integer, long[]> worldTickTimes = this.server.worldTickTimes;
            for (final Integer dim : worldTickTimes.keySet()) {
                dimTimes.put(dim, (int)(worldTickTimes.get(dim)[this.server.func_71259_af() % 100] / 10000L));
            }
            BrandonsCore.network.sendTo((IMessage)new PacketTickTime(dimTimes, overallTick), player);
        }
        
        @Override
        public boolean isDead() {
            return this.isDead;
        }
        
        public void setDead() {
            this.isDead = true;
        }
    }
}

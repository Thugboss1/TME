// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.data.IPlayerMail;
import noppes.npcs.api.entity.data.role.IRoleTransporter;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.entity.ICustomNpc;

public class RoleEvent extends CustomNPCsEvent
{
    public final ICustomNpc npc;
    public final IPlayer player;
    
    public RoleEvent(final EntityPlayer player, final ICustomNpc npc) {
        this.npc = npc;
        this.player = (IPlayer)NpcAPI.Instance().getIEntity((Entity)player);
    }
    
    @Cancelable
    public static class TransporterUseEvent extends RoleEvent
    {
        public final IRoleTransporter.ITransportLocation location;
        
        public TransporterUseEvent(final EntityPlayer player, final ICustomNpc npc, final IRoleTransporter.ITransportLocation location) {
            super(player, npc);
            this.location = location;
        }
    }
    
    @Cancelable
    public static class TransporterUnlockedEvent extends RoleEvent
    {
        public TransporterUnlockedEvent(final EntityPlayer player, final ICustomNpc npc) {
            super(player, npc);
        }
    }
    
    @Cancelable
    public static class MailmanEvent extends RoleEvent
    {
        public final IPlayerMail mail;
        
        public MailmanEvent(final EntityPlayer player, final ICustomNpc npc, final IPlayerMail mail) {
            super(player, npc);
            this.mail = mail;
        }
    }
    
    @Cancelable
    public static class FollowerHireEvent extends RoleEvent
    {
        public int days;
        
        public FollowerHireEvent(final EntityPlayer player, final ICustomNpc npc, final int days) {
            super(player, npc);
            this.days = days;
        }
    }
    
    public static class FollowerFinishedEvent extends RoleEvent
    {
        public FollowerFinishedEvent(final EntityPlayer player, final ICustomNpc npc) {
            super(player, npc);
        }
    }
    
    @Cancelable
    public static class TraderEvent extends RoleEvent
    {
        public IItemStack sold;
        public IItemStack currency1;
        public IItemStack currency2;
        
        public TraderEvent(final EntityPlayer player, final ICustomNpc npc, final ItemStack sold, final ItemStack currency1, final ItemStack currency2) {
            super(player, npc);
            this.currency1 = (currency1.func_190926_b() ? null : NpcAPI.Instance().getIItemStack(currency1.func_77946_l()));
            this.currency2 = (currency2.func_190926_b() ? null : NpcAPI.Instance().getIItemStack(currency2.func_77946_l()));
            this.sold = NpcAPI.Instance().getIItemStack(sold.func_77946_l());
        }
    }
    
    public static class TradeFailedEvent extends RoleEvent
    {
        public final IItemStack sold;
        public final IItemStack currency1;
        public final IItemStack currency2;
        public IItemStack receiving;
        
        public TradeFailedEvent(final EntityPlayer player, final ICustomNpc npc, final ItemStack sold, final ItemStack currency1, final ItemStack currency2) {
            super(player, npc);
            this.currency1 = (currency1.func_190926_b() ? null : NpcAPI.Instance().getIItemStack(currency1.func_77946_l()));
            this.currency2 = (currency2.func_190926_b() ? null : NpcAPI.Instance().getIItemStack(currency2.func_77946_l()));
            this.sold = NpcAPI.Instance().getIItemStack(sold.func_77946_l());
        }
    }
    
    public static class BankUnlockedEvent extends RoleEvent
    {
        public final int slot;
        
        public BankUnlockedEvent(final EntityPlayer player, final ICustomNpc npc, final int slot) {
            super(player, npc);
            this.slot = slot;
        }
    }
    
    public static class BankUpgradedEvent extends RoleEvent
    {
        public final int slot;
        
        public BankUpgradedEvent(final EntityPlayer player, final ICustomNpc npc, final int slot) {
            super(player, npc);
            this.slot = slot;
        }
    }
}

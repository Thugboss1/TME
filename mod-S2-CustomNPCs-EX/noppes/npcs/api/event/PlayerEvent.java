// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.handler.data.IFaction;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.api.entity.IEntityLivingBase;
import noppes.npcs.api.NpcAPI;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.IDamageSource;
import noppes.npcs.api.IContainer;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.block.IBlock;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import noppes.npcs.api.entity.IPlayer;

public class PlayerEvent extends CustomNPCsEvent
{
    public final IPlayer player;
    
    public PlayerEvent(final IPlayer player) {
        this.player = player;
    }
    
    public static class InitEvent extends PlayerEvent
    {
        public InitEvent(final IPlayer player) {
            super(player);
        }
    }
    
    public static class UpdateEvent extends PlayerEvent
    {
        public UpdateEvent(final IPlayer player) {
            super(player);
        }
    }
    
    @Cancelable
    public static class InteractEvent extends PlayerEvent
    {
        public final int type;
        public final Object target;
        
        public InteractEvent(final IPlayer player, final int type, final Object target) {
            super(player);
            this.type = type;
            this.target = target;
        }
    }
    
    @Cancelable
    public static class AttackEvent extends PlayerEvent
    {
        public final int type;
        public final Object target;
        
        public AttackEvent(final IPlayer player, final int type, final Object target) {
            super(player);
            this.type = type;
            this.target = target;
        }
    }
    
    @Cancelable
    public static class BreakEvent extends PlayerEvent
    {
        public final IBlock block;
        public int exp;
        
        public BreakEvent(final IPlayer player, final IBlock block, final int exp) {
            super(player);
            this.block = block;
            this.exp = exp;
        }
    }
    
    @Cancelable
    public static class TossEvent extends PlayerEvent
    {
        public final IItemStack item;
        
        public TossEvent(final IPlayer player, final IItemStack item) {
            super(player);
            this.item = item;
        }
    }
    
    @Cancelable
    public static class PickUpEvent extends PlayerEvent
    {
        public final IItemStack item;
        
        public PickUpEvent(final IPlayer player, final IItemStack item) {
            super(player);
            this.item = item;
        }
    }
    
    public static class ContainerOpen extends PlayerEvent
    {
        public final IContainer container;
        
        public ContainerOpen(final IPlayer player, final IContainer container) {
            super(player);
            this.container = container;
        }
    }
    
    public static class ContainerClosed extends PlayerEvent
    {
        public final IContainer container;
        
        public ContainerClosed(final IPlayer player, final IContainer container) {
            super(player);
            this.container = container;
        }
    }
    
    @Cancelable
    public static class DamagedEntityEvent extends PlayerEvent
    {
        public final IDamageSource damageSource;
        public final IEntity target;
        public float damage;
        
        public DamagedEntityEvent(final IPlayer player, final Entity target, final float damage, final DamageSource damagesource) {
            super(player);
            this.target = NpcAPI.Instance().getIEntity(target);
            this.damage = damage;
            this.damageSource = NpcAPI.Instance().getIDamageSource(damagesource);
        }
    }
    
    @Cancelable
    public static class RangedLaunchedEvent extends PlayerEvent
    {
        public RangedLaunchedEvent(final IPlayer player) {
            super(player);
        }
    }
    
    @Cancelable
    public static class DiedEvent extends PlayerEvent
    {
        public final IDamageSource damageSource;
        public final String type;
        public final IEntity source;
        
        public DiedEvent(final IPlayer player, final DamageSource damagesource, final Entity entity) {
            super(player);
            this.damageSource = NpcAPI.Instance().getIDamageSource(damagesource);
            this.type = damagesource.field_76373_n;
            this.source = NpcAPI.Instance().getIEntity(entity);
        }
    }
    
    public static class KilledEntityEvent extends PlayerEvent
    {
        public final IEntityLivingBase entity;
        
        public KilledEntityEvent(final IPlayer player, final EntityLivingBase entity) {
            super(player);
            this.entity = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)entity);
        }
    }
    
    @Cancelable
    public static class DamagedEvent extends PlayerEvent
    {
        public final IDamageSource damageSource;
        public final IEntity source;
        public float damage;
        public boolean clearTarget;
        
        public DamagedEvent(final IPlayer player, final Entity source, final float damage, final DamageSource damagesource) {
            super(player);
            this.clearTarget = false;
            this.source = NpcAPI.Instance().getIEntity(source);
            this.damage = damage;
            this.damageSource = NpcAPI.Instance().getIDamageSource(damagesource);
        }
    }
    
    public static class TimerEvent extends PlayerEvent
    {
        public final int id;
        
        public TimerEvent(final IPlayer player, final int id) {
            super(player);
            this.id = id;
        }
    }
    
    public static class LoginEvent extends PlayerEvent
    {
        public LoginEvent(final IPlayer player) {
            super(player);
        }
    }
    
    public static class LogoutEvent extends PlayerEvent
    {
        public LogoutEvent(final IPlayer player) {
            super(player);
        }
    }
    
    public static class LevelUpEvent extends PlayerEvent
    {
        public final int change;
        
        public LevelUpEvent(final IPlayer player, final int change) {
            super(player);
            this.change = change;
        }
    }
    
    public static class KeyPressedEvent extends PlayerEvent
    {
        public final int key;
        public final boolean isCtrlPressed;
        public final boolean isAltPressed;
        public final boolean isShiftPressed;
        public final boolean isMetaPressed;
        
        public KeyPressedEvent(final IPlayer player, final int key, final boolean isCtrlPressed, final boolean isAltPressed, final boolean isShiftPressed, final boolean isMetaPressed) {
            super(player);
            this.key = key;
            this.isCtrlPressed = isCtrlPressed;
            this.isAltPressed = isAltPressed;
            this.isShiftPressed = isShiftPressed;
            this.isMetaPressed = isMetaPressed;
        }
    }
    
    @Cancelable
    public static class ChatEvent extends PlayerEvent
    {
        public String message;
        
        public ChatEvent(final IPlayer player, final String message) {
            super(player);
            this.message = message;
        }
    }
    
    public static class FactionUpdateEvent extends PlayerEvent
    {
        public final IFaction faction;
        public int points;
        public boolean init;
        
        public FactionUpdateEvent(final IPlayer player, final IFaction faction, final int points, final boolean init) {
            super(player);
            this.faction = faction;
            this.points = points;
            this.init = init;
        }
    }
}

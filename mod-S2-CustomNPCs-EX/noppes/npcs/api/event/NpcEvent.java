// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import java.util.ArrayList;
import noppes.npcs.api.entity.IProjectile;
import java.util.List;
import net.minecraft.util.DamageSource;
import noppes.npcs.api.entity.data.ILine;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.IDamageSource;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.entity.IPlayer;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.api.entity.IEntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import noppes.npcs.api.entity.ICustomNpc;

public class NpcEvent extends CustomNPCsEvent
{
    public final ICustomNpc npc;
    
    public NpcEvent(final ICustomNpc npc) {
        this.npc = npc;
    }
    
    public static class InitEvent extends NpcEvent
    {
        public InitEvent(final ICustomNpc npc) {
            super(npc);
        }
    }
    
    public static class UpdateEvent extends NpcEvent
    {
        public UpdateEvent(final ICustomNpc npc) {
            super(npc);
        }
    }
    
    @Cancelable
    public static class TargetEvent extends NpcEvent
    {
        public IEntityLivingBase entity;
        
        public TargetEvent(final ICustomNpc npc, final EntityLivingBase entity) {
            super(npc);
            this.entity = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)entity);
        }
    }
    
    @Cancelable
    public static class TargetLostEvent extends NpcEvent
    {
        public final IEntityLivingBase entity;
        
        public TargetLostEvent(final ICustomNpc npc, final EntityLivingBase entity) {
            super(npc);
            this.entity = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)entity);
        }
    }
    
    @Cancelable
    public static class InteractEvent extends NpcEvent
    {
        public final IPlayer player;
        
        public InteractEvent(final ICustomNpc npc, final EntityPlayer player) {
            super(npc);
            this.player = (IPlayer)NpcAPI.Instance().getIEntity((Entity)player);
        }
    }
    
    public static class DiedEvent extends NpcEvent
    {
        public final IDamageSource damageSource;
        public final String type;
        public final IEntity source;
        public IItemStack[] droppedItems;
        public int expDropped;
        public ILine line;
        
        public DiedEvent(final ICustomNpc npc, final DamageSource damagesource, final Entity entity) {
            super(npc);
            this.damageSource = NpcAPI.Instance().getIDamageSource(damagesource);
            this.type = damagesource.field_76373_n;
            this.source = NpcAPI.Instance().getIEntity(entity);
        }
    }
    
    public static class KilledEntityEvent extends NpcEvent
    {
        public final IEntityLivingBase entity;
        
        public KilledEntityEvent(final ICustomNpc npc, final EntityLivingBase entity) {
            super(npc);
            this.entity = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)entity);
        }
    }
    
    @Cancelable
    public static class MeleeAttackEvent extends NpcEvent
    {
        public final IEntityLivingBase target;
        public float damage;
        
        public MeleeAttackEvent(final ICustomNpc npc, final EntityLivingBase target, final float damage) {
            super(npc);
            this.target = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)target);
            this.damage = damage;
        }
    }
    
    public static class RangedLaunchedEvent extends NpcEvent
    {
        public final IEntityLivingBase target;
        public float damage;
        public List<IProjectile> projectiles;
        
        public RangedLaunchedEvent(final ICustomNpc npc, final EntityLivingBase target, final float damage) {
            super(npc);
            this.projectiles = new ArrayList<IProjectile>();
            this.target = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)target);
            this.damage = damage;
        }
    }
    
    @Cancelable
    public static class DamagedEvent extends NpcEvent
    {
        public final IDamageSource damageSource;
        public final IEntity source;
        public float damage;
        public boolean clearTarget;
        
        public DamagedEvent(final ICustomNpc npc, final Entity source, final float damage, final DamageSource damagesource) {
            super(npc);
            this.clearTarget = false;
            this.source = NpcAPI.Instance().getIEntity(source);
            this.damage = damage;
            this.damageSource = NpcAPI.Instance().getIDamageSource(damagesource);
        }
    }
    
    public static class CollideEvent extends NpcEvent
    {
        public final IEntity entity;
        
        public CollideEvent(final ICustomNpc npc, final Entity entity) {
            super(npc);
            this.entity = NpcAPI.Instance().getIEntity(entity);
        }
    }
    
    public static class TimerEvent extends NpcEvent
    {
        public final int id;
        
        public TimerEvent(final ICustomNpc npc, final int id) {
            super(npc);
            this.id = id;
        }
    }
}

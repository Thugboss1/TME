// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.constants.AiMutex;
import net.minecraft.entity.Entity;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAILook extends EntityAIBase
{
    private final EntityNPCInterface npc;
    private int idle;
    private double lookX;
    private double lookZ;
    boolean rotatebody;
    private boolean forced;
    private Entity forcedEntity;
    
    public EntityAILook(final EntityNPCInterface npc) {
        this.idle = 0;
        this.forced = false;
        this.forcedEntity = null;
        this.npc = npc;
        this.func_75248_a((int)AiMutex.LOOK);
    }
    
    public boolean func_75250_a() {
        return !this.npc.isAttacking() && this.npc.func_70661_as().func_75500_f() && !this.npc.func_70608_bn() && this.npc.func_70089_S();
    }
    
    public void func_75249_e() {
        this.rotatebody = (this.npc.ais.getStandingType() == 0 || this.npc.ais.getStandingType() == 3);
    }
    
    public void rotate(final Entity entity) {
        this.forced = true;
        this.forcedEntity = entity;
    }
    
    public void rotate(final int degrees) {
        this.forced = true;
        final EntityNPCInterface npc = this.npc;
        final EntityNPCInterface npc2 = this.npc;
        final EntityNPCInterface npc3 = this.npc;
        final float field_70759_as = (float)degrees;
        npc3.field_70761_aq = field_70759_as;
        npc2.field_70177_z = field_70759_as;
        npc.field_70759_as = field_70759_as;
    }
    
    public void func_75251_c() {
        this.rotatebody = false;
        this.forced = false;
        this.forcedEntity = null;
    }
    
    public void func_75246_d() {
        Entity lookat = null;
        if (this.forced && this.forcedEntity != null) {
            lookat = this.forcedEntity;
        }
        else if (this.npc.isInteracting()) {
            final Iterator<EntityLivingBase> ita = this.npc.interactingEntities.iterator();
            double closestDistance = 12.0;
            while (ita.hasNext()) {
                final EntityLivingBase entity = ita.next();
                final double distance = entity.func_70068_e((Entity)this.npc);
                if (distance < closestDistance) {
                    closestDistance = entity.func_70068_e((Entity)this.npc);
                    lookat = (Entity)entity;
                }
                else {
                    if (distance <= 12.0) {
                        continue;
                    }
                    ita.remove();
                }
            }
        }
        else if (this.npc.ais.getStandingType() == 2) {
            lookat = (Entity)this.npc.field_70170_p.func_72890_a((Entity)this.npc, 16.0);
        }
        if (lookat != null) {
            this.npc.func_70671_ap().func_75651_a(lookat, 10.0f, (float)this.npc.func_70646_bf());
            return;
        }
        if (this.rotatebody) {
            if (this.idle == 0 && this.npc.func_70681_au().nextFloat() < 0.004f) {
                double var1 = 6.283185307179586 * this.npc.func_70681_au().nextDouble();
                if (this.npc.ais.getStandingType() == 3) {
                    var1 = 0.017453292519943295 * this.npc.ais.orientation + 0.6283185307179586 + 1.8849555921538759 * this.npc.func_70681_au().nextDouble();
                }
                this.lookX = Math.cos(var1);
                this.lookZ = Math.sin(var1);
                this.idle = 20 + this.npc.func_70681_au().nextInt(20);
            }
            if (this.idle > 0) {
                --this.idle;
                this.npc.func_70671_ap().func_75650_a(this.npc.field_70165_t + this.lookX, this.npc.field_70163_u + this.npc.func_70047_e(), this.npc.field_70161_v + this.lookZ, 10.0f, (float)this.npc.func_70646_bf());
            }
        }
        if (this.npc.ais.getStandingType() == 1 && !this.forced) {
            final EntityNPCInterface npc = this.npc;
            final EntityNPCInterface npc2 = this.npc;
            final EntityNPCInterface npc3 = this.npc;
            final float field_70759_as = (float)this.npc.ais.orientation;
            npc3.field_70761_aq = field_70759_as;
            npc2.field_70177_z = field_70759_as;
            npc.field_70759_as = field_70759_as;
        }
    }
}

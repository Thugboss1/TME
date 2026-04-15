// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.entity.IProjectile;

public class ProjectileEvent extends CustomNPCsEvent
{
    public IProjectile projectile;
    
    public ProjectileEvent(final IProjectile projectile) {
        this.projectile = projectile;
    }
    
    public static class UpdateEvent extends ProjectileEvent
    {
        public UpdateEvent(final IProjectile projectile) {
            super(projectile);
        }
    }
    
    public static class ImpactEvent extends ProjectileEvent
    {
        public final int type;
        public final Object target;
        
        public ImpactEvent(final IProjectile projectile, final int type, final Object target) {
            super(projectile);
            this.type = type;
            this.target = target;
        }
    }
}

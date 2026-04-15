// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.render;

import net.minecraft.entity.EntityLivingBase;

public interface IMobRenderHook<T extends EntityLivingBase>
{
    RenderInfo transform(final RenderInfo p0, final T p1);
    
    public static class RenderInfo
    {
        public int x;
        public int y;
        public float scale;
        public float yaw;
        public float pitch;
        
        public RenderInfo(final int x, final int y, final float scale, final float yaw, final float pitch) {
            this.x = x;
            this.y = y;
            this.scale = scale;
            this.yaw = yaw;
            this.pitch = pitch;
        }
    }
}

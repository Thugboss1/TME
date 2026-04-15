// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.hitbox;

import net.minecraft.entity.player.EntityPlayer;

public interface ICustomHitBox
{
    boolean shouldRenderCustomHitBox(final int p0, final EntityPlayer p1);
    
    CustomHitBox getCustomHitBox(final int p0, final EntityPlayer p1);
}

// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.Entity;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.common.entity.EntitySpark;

public class RenderSpark extends RenderSparkBase<EntitySpark>
{
    public RenderSpark(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public TextureAtlasSprite getSpinningIcon(final EntitySpark entity) {
        final int upgrade = entity.getUpgrade().ordinal() - 1;
        return (upgrade >= 0 && upgrade < MiscellaneousIcons.INSTANCE.sparkUpgradeIcons.length) ? MiscellaneousIcons.INSTANCE.sparkUpgradeIcons[upgrade] : null;
    }
}

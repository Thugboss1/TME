// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.core.render.ShaderHelper;
import cofh.thermalfoundation.render.shader.ShaderStarfield;
import net.minecraftforge.client.event.RenderLivingEvent;

public class RenderTest
{
    @SubscribeEvent
    public void renderStart(final RenderLivingEvent.Pre event) {
        ShaderHelper.useShader(ShaderStarfield.starfieldShader, (ShaderHelper.ShaderCallback)null);
    }
    
    @SubscribeEvent
    public void renderStop(final RenderLivingEvent.Post event) {
        ShaderHelper.releaseShader();
    }
}

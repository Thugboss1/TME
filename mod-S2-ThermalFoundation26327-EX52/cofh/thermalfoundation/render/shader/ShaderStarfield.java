// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.render.shader;

import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.ARBShaderObjects;
import cofh.core.render.ShaderHelper;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.util.helpers.HolidayHelper;
import cofh.core.init.CoreProps;
import net.minecraft.util.ResourceLocation;

public class ShaderStarfield
{
    public static final ResourceLocation starsTexture;
    public static EnderCallBack callback;
    public static int starfieldShader;
    public static float prevAlpha;
    public static float alpha;
    
    static {
        starsTexture = new ResourceLocation(((CoreProps.holidayAprilFools && HolidayHelper.isAprilFools()) || TFProps.renderStarfieldCage) ? "thermalfoundation:textures/cage_starfield.png" : "textures/entity/end_portal.png");
        if (ShaderHelper.useShaders()) {
            ShaderStarfield.starfieldShader = ShaderHelper.createProgram("/assets/thermalfoundation/shaders/starfield.vert", "/assets/thermalfoundation/shaders/starfield.frag");
        }
        ShaderStarfield.callback = new EnderCallBack();
        ShaderStarfield.prevAlpha = -1.0f;
        ShaderStarfield.alpha = 0.0f;
    }
    
    public static class EnderCallBack extends ShaderHelper.ShaderCallback
    {
        public void call(final int shader, final boolean newFrame) {
            if (ShaderStarfield.alpha != ShaderStarfield.prevAlpha) {
                final int alpha = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"alpha");
                ARBShaderObjects.glUniform1fARB(alpha, ShaderStarfield.alpha);
                ShaderStarfield.prevAlpha = ShaderStarfield.alpha;
            }
            final Minecraft mc = Minecraft.func_71410_x();
            final int x = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"yaw");
            ARBShaderObjects.glUniform1fARB(x, (float)(mc.field_71439_g.field_70177_z * 2.0f * 3.141592653589793 / 360.0));
            final int z = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"pitch");
            ARBShaderObjects.glUniform1fARB(z, -(float)(mc.field_71439_g.field_70125_A * 2.0f * 3.141592653589793 / 360.0));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.shader;

import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.ARBShaderObjects;
import java.util.function.Consumer;

public class TAShaders
{
    public static TAShaderManager.Shader FRACTURE;
    public static TAShaderManager.Shader EMPTINESS_SKY;
    public static TAShaderManager.Shader FLUX_RIFT;
    public static TAShaderManager.Shader MIRROR;
    public static TAShaderManager.Shader FLUX_RIFT_HUD;
    public static final Consumer<TAShaderManager.Shader> SHADER_CALLBACK_GENERIC_SPHERE;
    public static final Consumer<TAShaderManager.Shader> SHADER_CALLBACK_CONSTANT_SPHERE;
    public static final Consumer<TAShaderManager.Shader> SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_5;
    public static final Consumer<TAShaderManager.Shader> SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_20;
    
    static {
        SHADER_CALLBACK_GENERIC_SPHERE = (shader -> {
            final Minecraft mc = Minecraft.func_71410_x();
            final Object view = (mc.func_175606_aa() != null) ? mc.func_175606_aa() : mc.field_71439_g;
            final float yaw = ((Entity)view).field_70177_z;
            float pitch = -((Entity)view).field_70125_A;
            if (mc.field_71474_y.field_74320_O == 2) {
                pitch *= -1.0f;
            }
            final int x = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"yaw");
            ARBShaderObjects.glUniform1fARB(x, (float)(yaw * 2.0f * 3.141592653589793 / 360.0));
            final int z = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"pitch");
            ARBShaderObjects.glUniform1fARB(z, (float)(pitch * 2.0f * 3.141592653589793 / 360.0));
            final int zoom = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"zoom");
            ARBShaderObjects.glUniform1fARB(zoom, 1.0f);
            return;
        });
        SHADER_CALLBACK_CONSTANT_SPHERE = (shader -> {
            final int x2 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"yaw");
            ARBShaderObjects.glUniform1fARB(x2, 0.0f);
            final int z2 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"pitch");
            ARBShaderObjects.glUniform1fARB(z2, 0.0f);
            final int zoom2 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"zoom");
            ARBShaderObjects.glUniform1fARB(zoom2, 1.0f);
            return;
        });
        SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_5 = (shader -> {
            final int x3 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"yaw");
            ARBShaderObjects.glUniform1fARB(x3, 0.0f);
            final int z3 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"pitch");
            ARBShaderObjects.glUniform1fARB(z3, 0.0f);
            final int zoom3 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"zoom");
            ARBShaderObjects.glUniform1fARB(zoom3, 5.0f);
            return;
        });
        SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_20 = (shader -> {
            final int x4 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"yaw");
            ARBShaderObjects.glUniform1fARB(x4, 0.0f);
            final int z4 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"pitch");
            ARBShaderObjects.glUniform1fARB(z4, 0.0f);
            final int zoom4 = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"zoom");
            ARBShaderObjects.glUniform1fARB(zoom4, 20.0f);
        });
    }
}

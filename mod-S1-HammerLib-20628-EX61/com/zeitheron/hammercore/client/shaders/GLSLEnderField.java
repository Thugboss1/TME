// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.shaders;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.HammerCore;
import java.util.function.Consumer;
import com.zeitheron.hammercore.client.utils.gl.shading.ShaderSource;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.client.utils.gl.shading.InitializeShadersEvent;
import com.zeitheron.hammercore.client.utils.gl.shading.VariableShaderProgram;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber({ Side.CLIENT })
public class GLSLEnderField
{
    private static VariableShaderProgram shader;
    
    @SubscribeEvent
    public static void init(final InitializeShadersEvent e) {
        GLSLEnderField.shader = new VariableShaderProgram().id(new ResourceLocation("hammercore", "ender")).linkFragmentSource(new ShaderSource(new ResourceLocation("hammercore", "shaders/ender.fsh"))).linkVertexSource(new ShaderSource(new ResourceLocation("hammercore", "shaders/ender.vsh"))).onCompilationFailed(VariableShaderProgram.ToastCompilationErrorHandler.INSTANCE).onBind(GLSLEnderField::uniforms).doGLLog(false).subscribe4Events();
        HammerCore.LOG.info("Created Ender Field GLSL Shader.");
    }
    
    public static VariableShaderProgram getShader() {
        return GLSLEnderField.shader;
    }
    
    private static void uniforms(final VariableShaderProgram program) {
        program.setUniform("time", (float)((Minecraft.func_71410_x().field_71441_e != null) ? (Minecraft.func_71410_x().field_71441_e.func_82737_E() / 10600.0) : (Minecraft.func_71386_F() / 530000.0)));
        program.setUniform("yaw", 0.0f);
        program.setUniform("pitch", 0.0f);
        program.setUniform("color", 0.044f, 0.036f, 0.063f, 1.0f);
    }
}

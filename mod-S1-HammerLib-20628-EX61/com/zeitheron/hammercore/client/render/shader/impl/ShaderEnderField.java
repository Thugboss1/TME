// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader.impl;

import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.hammercore.client.render.shader.IShaderOperation;
import com.zeitheron.hammercore.client.render.shader.HCShaderPipeline;
import com.zeitheron.hammercore.client.render.shader.ShaderProgram;

@Deprecated
public class ShaderEnderField
{
    public static ShaderProgram endShader;
    public static EnderFieldOperation operation;
    
    public static void reloadShader() {
        try {
            if (ShaderEnderField.endShader != null) {
                ShaderEnderField.endShader.cleanup();
            }
            (ShaderEnderField.endShader = new ShaderProgram()).attachFrag("/assets/hammercore/shaders/ender.fsh");
            ShaderEnderField.endShader.attachVert("/assets/hammercore/shaders/ender.vsh");
            ShaderEnderField.endShader.attachShaderOperation(ShaderEnderField.operation = new EnderFieldOperation(HCShaderPipeline.registerOperation()));
            ShaderEnderField.endShader.validate();
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
    }
    
    public static void renderIntoGui(final double xCoord, final double yCoord, final double widthIn, final double heightIn) {
        if (useShaders() && ShaderEnderField.endShader == null) {
            reloadShader();
        }
        if (useShaders() && ShaderEnderField.endShader != null) {
            ShaderEnderField.endShader.freeBindShader();
        }
        UtilsFX.bindTexture("minecraft", "textures/entity/end_portal.png");
        RenderUtil.drawTexturedModalRect(xCoord, yCoord, TextureAtlasSpriteFull.sprite, widthIn, heightIn);
        if (useShaders()) {
            ShaderProgram.unbindShader();
        }
    }
    
    public static void finishDrawWithShaders(final Tessellator tess) {
        if (useShaders() && ShaderEnderField.endShader == null) {
            reloadShader();
        }
        if (useShaders() && ShaderEnderField.endShader != null) {
            ShaderEnderField.endShader.freeBindShader();
        }
        UtilsFX.bindTexture("minecraft", "textures/entity/end_portal.png");
        tess.func_78381_a();
        if (useShaders()) {
            ShaderProgram.unbindShader();
        }
    }
    
    public static boolean useShaders() {
        return OpenGlHelper.field_148824_g;
    }
    
    public static class EnderFieldOperation implements IShaderOperation
    {
        public final int op;
        
        public EnderFieldOperation(final int op) {
            this.op = op;
        }
        
        @Override
        public boolean load(final ShaderProgram program) {
            return true;
        }
        
        @Override
        public void operate(final ShaderProgram program) {
            ARBShaderObjects.glUniform1fARB(program.getUniformLoc("time"), (float)((Minecraft.func_71410_x().field_71441_e != null) ? (Minecraft.func_71410_x().field_71441_e.func_82737_E() / 10600.0) : (Minecraft.func_71386_F() / 530000.0)));
            ARBShaderObjects.glUniform1fARB(program.getUniformLoc("yaw"), 0.0f);
            ARBShaderObjects.glUniform1fARB(program.getUniformLoc("pitch"), 0.0f);
            ARBShaderObjects.glUniform4fARB(program.getUniformLoc("color"), 0.044f, 0.036f, 0.063f, 1.0f);
        }
        
        @Override
        public int operationID() {
            return this.op;
        }
    }
}

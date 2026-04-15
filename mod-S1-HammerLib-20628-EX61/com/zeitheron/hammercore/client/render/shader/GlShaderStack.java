// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL11;
import it.unimi.dsi.fastutil.ints.IntStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GlShaderStack
{
    private static final IntStack shaders;
    public static final IShaderStack pop;
    
    public static int glsActiveProgram() {
        return GL11.glGetInteger(35725);
    }
    
    public static int glsGetActiveUniformLoc(final String name) {
        return GL20.glGetUniformLocation(glsActiveProgram(), (CharSequence)name);
    }
    
    public static IShaderStack glsPushShader() {
        GlShaderStack.shaders.push(glsActiveProgram());
        return GlShaderStack.pop;
    }
    
    public static void glsPopShader() {
        if (!GlShaderStack.shaders.isEmpty()) {
            GL20.glUseProgram(GlShaderStack.shaders.popInt());
        }
        else {
            GL20.glUseProgram(0);
            System.out.println("GLShaderStack underflow!");
        }
    }
    
    static {
        shaders = (IntStack)new IntArrayList();
        pop = GlShaderStack::glsPopShader;
    }
    
    @FunctionalInterface
    public interface IShaderStack extends AutoCloseable
    {
        void close();
        
        default int id() {
            return GlShaderStack.glsActiveProgram();
        }
    }
}

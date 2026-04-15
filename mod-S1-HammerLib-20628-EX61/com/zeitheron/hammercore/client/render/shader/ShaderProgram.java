// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

import org.lwjgl.util.vector.Matrix4f;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.ARBShaderObjects;
import java.util.function.Function;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import java.util.ArrayList;

@Deprecated
public class ShaderProgram
{
    private int programID;
    private final ArrayList<IShaderOperation> ops;
    Object2IntArrayMap<String> uniforms;
    Object2IntArrayMap<String> attribs;
    Function<String, Integer> getUniform;
    Function<String, Integer> getAttrib;
    
    public ShaderProgram() {
        this.ops = new ArrayList<IShaderOperation>();
        this.uniforms = (Object2IntArrayMap<String>)new Object2IntArrayMap();
        this.attribs = (Object2IntArrayMap<String>)new Object2IntArrayMap();
        this.getUniform = (Function<String, Integer>)(name -> ARBShaderObjects.glGetUniformLocationARB(this.programID, (CharSequence)name));
        this.getAttrib = (Function<String, Integer>)(name -> ARBVertexShader.glGetAttribLocationARB(this.programID, (CharSequence)name));
        this.programID = ARBShaderObjects.glCreateProgramObjectARB();
        if (this.programID == 0) {
            throw new RuntimeException("Unable to allocate shader program object.");
        }
    }
    
    public void attachShaderOperation(final IShaderOperation operation) {
        this.ops.add(operation);
    }
    
    public void bindShader() {
        ARBShaderObjects.glUseProgramObjectARB(this.programID);
    }
    
    public void freeBindShader() {
        ARBShaderObjects.glUseProgramObjectARB(this.programID);
        for (final IShaderOperation op : this.ops) {
            op.operate(this);
        }
    }
    
    public static void unbindShader() {
        ARBShaderObjects.glUseProgramObjectARB(0);
    }
    
    public ShaderProgram attachVert(final String resource) {
        return this.attach(35633, resource);
    }
    
    public ShaderProgram attachFrag(final String resource) {
        return this.attach(35632, resource);
    }
    
    public ShaderProgram attach(final int shaderType, final String resource) {
        final InputStream stream = ShaderProgram.class.getResourceAsStream(resource);
        if (stream == null) {
            throw new RuntimeException("Unable to locate resource: " + resource);
        }
        return this.attach(shaderType, stream);
    }
    
    public ShaderProgram attach(final int shaderType, final InputStream stream) {
        if (stream == null) {
            throw new RuntimeException("Invalid shader inputstream");
        }
        int shaderID = 0;
        try {
            shaderID = ARBShaderObjects.glCreateShaderObjectARB(shaderType);
            if (shaderID == 0) {
                throw new RuntimeException("Unable to allocate shader object.");
            }
            try {
                ARBShaderObjects.glShaderSourceARB(shaderID, (CharSequence)asString(stream));
            }
            catch (final IOException e) {
                throw new RuntimeException("Error reading inputstream.", e);
            }
            ARBShaderObjects.glCompileShaderARB(shaderID);
            if (ARBShaderObjects.glGetObjectParameteriARB(shaderID, 35713) == 0) {
                throw new RuntimeException("Error compiling shader: " + getInfoLog(shaderID));
            }
            ARBShaderObjects.glAttachObjectARB(this.programID, shaderID);
        }
        catch (final RuntimeException e2) {
            ARBShaderObjects.glDeleteObjectARB(shaderID);
            throw e2;
        }
        return this;
    }
    
    public ShaderProgram validate() {
        ARBShaderObjects.glLinkProgramARB(this.programID);
        if (ARBShaderObjects.glGetObjectParameteriARB(this.programID, 35714) == 0) {
            throw new RuntimeException("Error linking program: " + getInfoLog(this.programID));
        }
        ARBShaderObjects.glValidateProgramARB(this.programID);
        if (ARBShaderObjects.glGetObjectParameteriARB(this.programID, 35715) == 0) {
            throw new RuntimeException("Error validating program: " + getInfoLog(this.programID));
        }
        return this;
    }
    
    public static String asString(final InputStream stream) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final BufferedReader bin = new BufferedReader(new InputStreamReader(stream));
        String line;
        while ((line = bin.readLine()) != null) {
            sb.append(line).append('\n');
        }
        stream.close();
        return sb.toString();
    }
    
    private static String getInfoLog(final int shaderID) {
        return ARBShaderObjects.glGetInfoLogARB(shaderID, ARBShaderObjects.glGetObjectParameteriARB(shaderID, 35716));
    }
    
    public int getUniformLoc(final String name) {
        return (int)this.uniforms.computeIfAbsent((Object)name, (Function)this.getUniform);
    }
    
    public int getAttribLoc(final String name) {
        return (int)this.attribs.computeIfAbsent((Object)name, (Function)this.getAttrib);
    }
    
    public void uniformTexture(final String name, final int textureIndex) {
        ARBShaderObjects.glUniform1iARB(this.getUniformLoc(name), textureIndex);
    }
    
    public void glVertexAttributeMat4(final int loc, final Matrix4f matrix) {
        ARBVertexShader.glVertexAttrib4fARB(loc, matrix.m00, matrix.m01, matrix.m02, matrix.m03);
        ARBVertexShader.glVertexAttrib4fARB(loc + 1, matrix.m10, matrix.m11, matrix.m12, matrix.m13);
        ARBVertexShader.glVertexAttrib4fARB(loc + 2, matrix.m20, matrix.m21, matrix.m22, matrix.m23);
        ARBVertexShader.glVertexAttrib4fARB(loc + 3, matrix.m30, matrix.m31, matrix.m32, matrix.m33);
    }
    
    public void cleanup() {
        this.ops.clear();
        ARBShaderObjects.glDeleteObjectARB(this.programID);
    }
    
    @Override
    protected void finalize() throws Throwable {
        this.cleanup();
        super.finalize();
    }
}

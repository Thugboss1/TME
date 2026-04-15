// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl.shading;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.toasts.GuiToast;
import javax.annotation.Nullable;
import net.minecraft.client.gui.toasts.IToast;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.HashMap;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.utils.base.EvtBus;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.client.render.shader.GlShaderStack;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.client.resource.VanillaResourceType;
import com.zeitheron.hammercore.api.events.ResourceManagerReloadEvent;
import com.zeitheron.hammercore.client.utils.gl.GLBuffer;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntList;
import com.zeitheron.hammercore.HammerCore;
import org.lwjgl.opengl.ARBShaderObjects;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import org.lwjgl.opengl.GL20;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.OnetimeCaller;
import java.util.function.Consumer;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber({ Side.CLIENT })
public class VariableShaderProgram
{
    private static final List<VariableShaderProgram> PROGRAMS;
    private static final Map<ResourceLocation, VariableShaderProgram> PROGRAM_REGISTRY;
    private final Int2ObjectArrayMap<ShaderSource> sources;
    private final List<ShaderVar> variables;
    private final Object2IntArrayMap<String> uniformCache;
    private final List<Consumer<VariableShaderProgram>> onBind;
    private final List<Consumer<VariableShaderProgram>> onCompilationFailed;
    private Integer program;
    private ResourceLocation id;
    private boolean doGLLog;
    private boolean hasCompiled;
    private boolean compilationFailed;
    private final List<Throwable> compilationErrors;
    private static final OnetimeCaller initShaders;
    
    public VariableShaderProgram() {
        this.sources = (Int2ObjectArrayMap<ShaderSource>)new Int2ObjectArrayMap();
        this.variables = new ArrayList<ShaderVar>();
        this.uniformCache = (Object2IntArrayMap<String>)new Object2IntArrayMap();
        this.onBind = new ArrayList<Consumer<VariableShaderProgram>>();
        this.onCompilationFailed = new ArrayList<Consumer<VariableShaderProgram>>();
        this.doGLLog = true;
        this.compilationErrors = new ArrayList<Throwable>();
    }
    
    public VariableShaderProgram id(final ResourceLocation id) {
        if (this.id != null) {
            throw new RuntimeException("ID already assigned to shader pipe: " + this.id + " (tried to override to " + id + ")");
        }
        if (VariableShaderProgram.PROGRAM_REGISTRY.containsKey(id)) {
            throw new RuntimeException("Duplicate shader pipeline id: " + id);
        }
        this.id = id;
        VariableShaderProgram.PROGRAM_REGISTRY.put(id, this);
        return this;
    }
    
    public VariableShaderProgram doGLLog(final boolean flag) {
        this.doGLLog = flag;
        return this;
    }
    
    public VariableShaderProgram subscribe4Events() {
        if (!VariableShaderProgram.PROGRAMS.contains(this)) {
            VariableShaderProgram.PROGRAMS.add(this);
        }
        return this;
    }
    
    public VariableShaderProgram addVariable(final ShaderVar var) {
        var.setProgram(this);
        this.variables.add(var);
        return this;
    }
    
    public VariableShaderProgram onBind(final Consumer<VariableShaderProgram> onBind) {
        this.onBind.add(onBind);
        return this;
    }
    
    public VariableShaderProgram linkGeometrySource(final ShaderSource src) {
        return this.linkSource(36313, src);
    }
    
    public VariableShaderProgram linkVertexSource(final ShaderSource src) {
        return this.linkSource(35633, src);
    }
    
    public VariableShaderProgram linkFragmentSource(final ShaderSource src) {
        return this.linkSource(35632, src);
    }
    
    public VariableShaderProgram linkSource(final int type, final ShaderSource src) {
        this.sources.put(type, (Object)src);
        return this;
    }
    
    public VariableShaderProgram onCompilationFailed(final Consumer<VariableShaderProgram> errorHandler) {
        this.onCompilationFailed.add(errorHandler);
        return this;
    }
    
    protected void createProgram() {
        this.hasCompiled = false;
        this.compilationFailed = false;
        this.compilationErrors.clear();
        RuntimeException err = null;
        try {
            if (this.program != null) {
                GL20.glDeleteProgram((int)this.program);
            }
            this.uniformCache.clear();
            this.program = GL20.glCreateProgram();
            final IntList shaders = (IntList)new IntArrayList();
            for (final int key : this.sources.keySet()) {
                final int shader = GL20.glCreateShader(key);
                if (shader == 0) {
                    continue;
                }
                GL20.glShaderSource(shader, (CharSequence)((ShaderSource)this.sources.get(key)).read(this.variables));
                GL20.glCompileShader(shader);
                if (GL20.glGetShaderi(shader, 35713) == 0) {
                    final String gl = GL20.glGetProgramInfoLog(shader, ARBShaderObjects.glGetObjectParameteriARB(shader, 35716));
                    err = new RuntimeException("Failed to load shader(" + Integer.toHexString(key) + ") source " + this.sources.get(key) + ":\n" + gl);
                    this.compilationErrors.add(err);
                    GL20.glDeleteShader(shader);
                }
                else {
                    GL20.glAttachShader((int)this.program, shader);
                    shaders.add(shader);
                }
            }
            GL20.glLinkProgram((int)this.program);
            final String s = GL20.glGetProgramInfoLog((int)this.program, ARBShaderObjects.glGetObjectParameteriARB((int)this.program, 35716));
            if (!s.isEmpty() && this.doGLLog) {
                System.out.println("GL LOG: " + s.trim());
            }
            for (final int i : shaders) {
                GL20.glDeleteShader(i);
            }
            this.hasCompiled = true;
            this.compilationFailed = false;
        }
        catch (final Throwable err2) {
            this.compilationErrors.add(err2);
        }
        if (!this.compilationErrors.isEmpty()) {
            if (this.program != null) {
                GL20.glDeleteProgram((int)this.program);
            }
            this.program = null;
            this.hasCompiled = false;
            this.compilationFailed = true;
            this.compilationErrors.forEach(err -> HammerCore.LOG.error("Shader " + this.getId() + " error:", err));
            this.onCompilationFailed.forEach(c -> c.accept(this));
        }
    }
    
    public void update() {
        if (this.program == null && this.variables.stream().peek(ShaderVar::update).anyMatch(v -> v.hasChanged)) {
            this.createProgram();
            this.variables.forEach(v -> v.hasChanged = false);
        }
    }
    
    public void onReload() {
        this.createProgram();
    }
    
    public boolean hasCompiled() {
        return this.hasCompiled;
    }
    
    public boolean hasCompilationFailed() {
        return this.compilationFailed;
    }
    
    public List<Throwable> getCompilationErrors() {
        return this.compilationErrors;
    }
    
    public final ResourceLocation getId() {
        return this.id;
    }
    
    public int getUniformLocation(final String location) {
        if (this.program == null) {
            return 0;
        }
        if (!this.uniformCache.containsKey((Object)location)) {
            this.uniformCache.put((Object)location, GL20.glGetUniformLocation((int)this.program, (CharSequence)location));
        }
        return this.uniformCache.getInt((Object)location);
    }
    
    public void setUniform(final String uniform, final int value) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform1i(this.getUniformLocation(uniform), value);
    }
    
    public void setUniform(final String uniform, final boolean value) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform1i(this.getUniformLocation(uniform), (int)(value ? 1 : 0));
    }
    
    public void setUniform(final String uniform, final float value) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform1f(this.getUniformLocation(uniform), value);
    }
    
    public void setUniform(final String uniform, final int v1, final int v2) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform2i(this.getUniformLocation(uniform), v1, v2);
    }
    
    public void setUniform(final String uniform, final int v1, final int v2, final int v3) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform3i(this.getUniformLocation(uniform), v1, v2, v3);
    }
    
    public void setUniform(final String uniform, final float v1, final float v2) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform2f(this.getUniformLocation(uniform), v1, v2);
    }
    
    public void setUniform(final String uniform, final float v1, final float v2, final float v3) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform3f(this.getUniformLocation(uniform), v1, v2, v3);
    }
    
    public void setUniform(final String uniform, final float v1, final float v2, final float v3, final float v4) {
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUniform4f(this.getUniformLocation(uniform), v1, v2, v3, v4);
    }
    
    public void setBuffer(final String blockName, final GLBuffer buffer) {
        if (!this.hasCompiled) {
            return;
        }
        buffer.bindToShader(this.program, 0, blockName);
    }
    
    public void bindShader() {
        if (this.compilationFailed) {
            return;
        }
        if (this.program == null) {
            this.createProgram();
        }
        if (!this.hasCompiled) {
            return;
        }
        GL20.glUseProgram((int)this.program);
        if (!this.onBind.isEmpty()) {
            this.onBind.forEach(c -> c.accept(this));
        }
    }
    
    public void unbindShader() {
        GL20.glUseProgram(0);
    }
    
    @SubscribeEvent
    public static void reloadShaders(final ResourceManagerReloadEvent e) {
        VariableShaderProgram.initShaders.call();
        if (e.isType((IResourceType)VanillaResourceType.SHADERS)) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                HammerCore.LOG.info("Reloading " + VariableShaderProgram.PROGRAMS.size() + " variable shader programs.");
                VariableShaderProgram.PROGRAMS.forEach(VariableShaderProgram::onReload);
            });
        }
    }
    
    @SubscribeEvent
    public static void tickShader(final TickEvent.ClientTickEvent e) {
        if (e.phase == TickEvent.Phase.START) {
            VariableShaderProgram.PROGRAMS.forEach(VariableShaderProgram::update);
        }
    }
    
    public static VariableShaderProgram byId(final ResourceLocation id) {
        return VariableShaderProgram.PROGRAM_REGISTRY.get(id);
    }
    
    public boolean isActive() {
        return this.hasCompiled && this.program != null && this.program.equals(GlShaderStack.glsActiveProgram());
    }
    
    static {
        PROGRAMS = new ArrayList<VariableShaderProgram>();
        PROGRAM_REGISTRY = new HashMap<ResourceLocation, VariableShaderProgram>();
        initShaders = OnetimeCaller.of(() -> EvtBus.post(MinecraftForge.EVENT_BUS, new InitializeShadersEvent()));
    }
    
    public enum ToastCompilationErrorHandler implements Consumer<VariableShaderProgram>
    {
        INSTANCE;
        
        @Override
        public void accept(final VariableShaderProgram program) {
            if (program.hasCompilationFailed()) {
                final int errors = program.getCompilationErrors().size();
                final ShaderErrorToast toast = new ShaderErrorToast((ITextComponent)new TextComponentString(errors + " Shader Error" + ((errors > 1) ? "s" : "")), (ITextComponent)new TextComponentString(program.getId() + " failed. :<"));
                Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)toast);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class ShaderErrorToast implements IToast
    {
        private String title;
        private String subtitle;
        private long firstDrawTime;
        private boolean newDisplay;
        
        public ShaderErrorToast(final ITextComponent titleComponent, @Nullable final ITextComponent subtitleComponent) {
            this.title = titleComponent.func_150260_c();
            this.subtitle = ((subtitleComponent == null) ? null : subtitleComponent.func_150260_c());
        }
        
        public IToast.Visibility func_193653_a(final GuiToast toastGui, final long delta) {
            if (this.newDisplay) {
                this.firstDrawTime = delta;
                this.newDisplay = false;
            }
            toastGui.func_192989_b().func_110434_K().func_110577_a(ShaderErrorToast.field_193654_a);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            toastGui.func_73729_b(0, 0, 0, 64, 160, 32);
            if (this.subtitle == null) {
                toastGui.func_192989_b().field_71466_p.func_78276_b(this.title, 18, 12, -256);
            }
            else {
                toastGui.func_192989_b().field_71466_p.func_78276_b(this.title, 18, 7, -256);
                toastGui.func_192989_b().field_71466_p.func_78276_b(this.subtitle, 18, 18, -1);
            }
            return (delta - this.firstDrawTime < 5000L) ? IToast.Visibility.SHOW : IToast.Visibility.HIDE;
        }
        
        public void setDisplayedText(final ITextComponent titleComponent, @Nullable final ITextComponent subtitleComponent) {
            this.title = titleComponent.func_150260_c();
            this.subtitle = ((subtitleComponent == null) ? null : subtitleComponent.func_150260_c());
            this.newDisplay = true;
        }
    }
}

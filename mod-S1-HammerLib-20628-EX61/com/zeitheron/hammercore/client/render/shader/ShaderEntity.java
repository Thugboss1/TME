// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.client.resource.VanillaResourceType;
import com.zeitheron.hammercore.api.events.ResourceManagerReloadEvent;
import net.minecraft.client.resources.IResourceManager;
import java.util.List;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber({ Side.CLIENT })
public abstract class ShaderEntity
{
    private static final List<ShaderEntity> ENTITIES;
    protected ShaderProgram currentProgram;
    
    public ShaderEntity() {
        ShaderEntity.ENTITIES.add(this);
    }
    
    protected abstract ShaderProgram createShader(final IResourceManager p0);
    
    protected void onReloaded() {
    }
    
    public final void reloadShaderEntity(final IResourceManager manager) {
        if (this.currentProgram != null) {
            this.currentProgram.cleanup();
        }
        this.currentProgram = null;
        this.currentProgram = this.createShader(manager);
        this.onReloaded();
    }
    
    @SubscribeEvent
    public static void reloadShaders(final ResourceManagerReloadEvent e) {
        if (e.isType((IResourceType)VanillaResourceType.SHADERS)) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                HammerCore.LOG.info("Reloading " + ShaderEntity.ENTITIES.size() + " shader entities.");
                ShaderEntity.ENTITIES.forEach(se -> se.reloadShaderEntity(e.getManager()));
            });
        }
    }
    
    static {
        ENTITIES = new ArrayList<ShaderEntity>();
    }
}

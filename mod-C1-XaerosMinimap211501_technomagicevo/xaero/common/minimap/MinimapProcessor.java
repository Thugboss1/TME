// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap;

import net.minecraft.entity.Entity;
import xaero.common.misc.Misc;
import xaero.common.settings.ModSettings;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GLContext;
import xaero.common.anim.OldAnimation;
import net.minecraft.world.World;
import xaero.common.minimap.write.MinimapWriter;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class MinimapProcessor
{
    public static final boolean DEBUG = false;
    public static final int FRAME = 9;
    private static final double log128;
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    private MinimapWriter minimapWriter;
    private MinimapRadar entityRadar;
    private MinimapInterface minimapInterface;
    private double minimapZoom;
    private boolean toResetImage;
    private boolean enlargedMap;
    public final Object mainStuffSync;
    public World mainWorld;
    public double mainPlayerX;
    public double mainPlayerY;
    public double mainPlayerZ;
    
    public MinimapProcessor(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final MinimapWriter minimapWriter, final MinimapRadar entityRadar) {
        this.enlargedMap = false;
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.minimapWriter = minimapWriter;
        this.entityRadar = entityRadar;
        this.minimapZoom = 1.0;
        this.toResetImage = true;
        this.mainStuffSync = new Object();
        this.minimapInterface = modMain.getInterfaces().getMinimapInterface();
    }
    
    public int getMinimapSize(final double scale) {
        return this.enlargedMap ? 500 : (this.modMain.getSettings().getMinimapSize(scale) * 2);
    }
    
    public int getMinimapBufferSize(final int minimapSize) {
        final double diagonal = Math.sqrt(2.0) * minimapSize;
        final int bufferSize = (int)Math.pow(128.0, Math.ceil(Math.log(diagonal) / MinimapProcessor.log128));
        if (bufferSize > 512) {
            return 512;
        }
        return bufferSize;
    }
    
    public boolean isEnlargedMap() {
        return this.enlargedMap;
    }
    
    public void setEnlargedMap(final boolean enlargedMap) {
        this.enlargedMap = enlargedMap;
    }
    
    public double getMinimapZoom() {
        return this.minimapZoom;
    }
    
    private double getTargetZoom() {
        float settingsZoom = this.modMain.getSettings().zooms[this.modMain.getSettings().zoom];
        if (this.enlargedMap && this.modMain.getSettings().zoomedOutEnlarged) {
            settingsZoom = 1.0f;
        }
        float target = settingsZoom * ((this.modMain.getSettings().caveZoom > 0 && this.minimapWriter.getLoadedCaving() != -1) ? ((float)(1 + this.modMain.getSettings().caveZoom)) : 1.0f);
        if (target > this.modMain.getSettings().zooms[this.modMain.getSettings().zooms.length - 1]) {
            target = this.modMain.getSettings().zooms[this.modMain.getSettings().zooms.length - 1];
        }
        return target;
    }
    
    public void instantZoom() {
        this.minimapZoom = this.getTargetZoom();
    }
    
    public void updateZoom() {
        final double target = this.getTargetZoom();
        double off = target - this.minimapZoom;
        if (off > 0.01 || off < -0.01) {
            off = (float)OldAnimation.animate(off, 0.8);
        }
        else {
            off = 0.0;
        }
        this.minimapZoom = target - off;
    }
    
    public MinimapWriter getMinimapWriter() {
        return this.minimapWriter;
    }
    
    public boolean canUseFrameBuffer() {
        return GLContext.getCapabilities().OpenGL14 && (GLContext.getCapabilities().GL_ARB_framebuffer_object || GLContext.getCapabilities().GL_EXT_framebuffer_object || GLContext.getCapabilities().OpenGL30) && (GLContext.getCapabilities().OpenGL15 || GLContext.getCapabilities().GL_ARB_vertex_buffer_object) && (GLContext.getCapabilities().OpenGL21 || GLContext.getCapabilities().GL_EXT_pixel_buffer_object || GLContext.getCapabilities().GL_ARB_pixel_buffer_object);
    }
    
    public int getFBOBufferSize() {
        return 512;
    }
    
    public void onClientTick() {
        WorldClient world = null;
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player != null && player.field_70170_p instanceof WorldClient) {
            world = (WorldClient)player.field_70170_p;
        }
        if (this.modMain.getSettings().getMinimap()) {
            this.entityRadar.updateRadar(world, (EntityPlayer)player, Minecraft.func_71410_x().func_175606_aa(), this);
        }
    }
    
    public void onPlayerTick() {
        if (this.minimapSession.getWaypointsManager().getCurrentContainerID() != null && this.minimapSession.getWaypointsManager().getCurrentWorldID() != null) {
            this.minimapWriter.setSeedForLoading(this.modMain.getSettings().getSlimeChunksSeed(this.minimapSession.getWaypointsManager().getCurrentContainerAndWorldID()));
        }
    }
    
    public void onRender(int x, int y, final int width, final int height, final int scale, final int size, final int boxSize, final float partial) {
        try {
            if (this.minimapInterface.getMinimapFBORenderer().isLoadedFBO() && !this.canUseFrameBuffer()) {
                this.minimapInterface.getMinimapFBORenderer().setLoadedFBO(false);
                this.minimapInterface.getMinimapFBORenderer().deleteFramebuffers();
                this.toResetImage = true;
            }
            if (!this.minimapInterface.getMinimapFBORenderer().isLoadedFBO() && !this.modMain.getSettings().mapSafeMode && !this.minimapInterface.getMinimapFBORenderer().isTriedFBO()) {
                this.minimapInterface.getMinimapFBORenderer().loadFrameBuffer(this);
            }
            if (this.enlargedMap && this.modMain.getSettings().centeredEnlarged) {
                x = (width - boxSize) / 2;
                y = (height - boxSize) / 2;
            }
            if (this.minimapInterface.usingFBO()) {
                this.minimapInterface.getMinimapFBORenderer().renderMinimap(this.minimapSession, this, x, y, width, height, scale, size, partial);
            }
            else {
                this.minimapInterface.getMinimapSafeModeRenderer().renderMinimap(this.minimapSession, this, x, y, width, height, scale, size, partial);
            }
        }
        catch (final Throwable e) {
            this.minimapInterface.setCrashedWith(e);
            this.minimapInterface.checkCrashes();
        }
    }
    
    public static boolean hasMinimapItem(final EntityPlayer player) {
        return Misc.hasItem(player, ModSettings.minimapItem);
    }
    
    public boolean isToResetImage() {
        return this.toResetImage;
    }
    
    public void setToResetImage(final boolean toResetImage) {
        this.toResetImage = toResetImage;
    }
    
    public MinimapRadar getEntityRadar() {
        return this.entityRadar;
    }
    
    public void setMainValues() {
        synchronized (this.mainStuffSync) {
            final Entity player = Minecraft.func_71410_x().func_175606_aa();
            if (player != null) {
                this.mainWorld = player.field_70170_p;
                this.mainPlayerX = player.field_70165_t;
                this.mainPlayerY = player.field_70163_u;
                this.mainPlayerZ = player.field_70161_v;
            }
            else {
                this.mainWorld = null;
            }
        }
    }
    
    public void cleanup() {
        this.minimapWriter.cleanup();
    }
    
    static {
        log128 = Math.log(128.0);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.panorama;

import net.minecraft.client.renderer.BufferBuilder;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.util.glu.Project;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import net.minecraft.client.gui.Gui;

public class ExternalTexturePanoramaRenderer extends Gui
{
    private ExternalTextureResourceLocation overlay_texture;
    private float time;
    private String name;
    public String dir;
    private boolean prepared;
    private List<ExternalTextureResourceLocation> pano;
    private float speed;
    private float fov;
    private float angle;
    public float opacity;
    
    public ExternalTexturePanoramaRenderer(final String panoDir) {
        this.name = null;
        this.prepared = false;
        this.pano = new ArrayList<ExternalTextureResourceLocation>();
        this.speed = 1.0f;
        this.fov = 85.0f;
        this.angle = 25.0f;
        this.opacity = 1.0f;
        this.dir = panoDir;
        final File props = new File(this.dir + "/properties.txt");
        if (props.exists()) {
            final PropertiesSet s = PropertiesSerializer.getProperties(props.getPath());
            if (s != null) {
                final List<PropertiesSection> l = s.getPropertiesOfType("panorama-meta");
                if (l != null && !l.isEmpty()) {
                    this.name = l.get(0).getEntryValue("name");
                    if (this.name == null) {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Missing 'name' value in properties file for panorama cube: " + this.dir);
                        System.out.println("###############################################");
                    }
                    final String sp = l.get(0).getEntryValue("speed");
                    if (sp != null && MathUtils.isFloat(sp)) {
                        this.speed = Float.parseFloat(sp);
                    }
                    final String fo = l.get(0).getEntryValue("fov");
                    if (fo != null && MathUtils.isFloat(fo)) {
                        this.fov = Float.parseFloat(fo);
                    }
                    final String an = l.get(0).getEntryValue("angle");
                    if (an != null && MathUtils.isFloat(an)) {
                        this.angle = Float.parseFloat(an);
                    }
                }
                else {
                    System.out.println("############## ERROR [FANCYMENU] ##############");
                    System.out.println("Missing 'panorama-meta' section in properties file for panorama cube: " + this.dir);
                    System.out.println("###############################################");
                }
            }
            else {
                System.out.println("############## ERROR [FANCYMENU] ##############");
                System.out.println("An error happened while trying to get properties for panorama cube: " + this.dir);
                System.out.println("###############################################");
            }
        }
        else {
            System.out.println("############## ERROR [FANCYMENU] ##############");
            System.out.println("Properties file not found for panorama cube: " + this.dir);
            System.out.println("###############################################");
        }
    }
    
    public void preparePanorama() {
        if (!this.prepared && this.name != null) {
            final File imagesDir = new File(this.dir + "/panorama");
            if (imagesDir.exists() && imagesDir.isDirectory()) {
                for (int i = 0; i < 6; ++i) {
                    final File f = new File(this.dir + "/panorama/panorama_" + i + ".png");
                    if (!f.exists() || !f.isFile()) {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Missing panorama image 'panorama_" + i + ".png' for panorama cube: " + this.name);
                        System.out.println("###############################################");
                        return;
                    }
                    final ExternalTextureResourceLocation r = new ExternalTextureResourceLocation(f.getPath());
                    this.pano.add(r);
                }
                final File overlay = new File(this.dir + "/overlay.png");
                if (overlay.exists()) {
                    this.overlay_texture = new ExternalTextureResourceLocation(overlay.getPath());
                }
                this.prepared = true;
            }
        }
    }
    
    public void render() {
        try {
            this.renderRaw(this.opacity);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void renderRaw(final float panoramaAlpha) {
        if (this.prepared) {
            this.time += Minecraft.func_71410_x().func_184121_ak() * this.speed;
            final float pitch = MathHelper.func_76126_a(this.time * 0.001f) * 5.0f + this.angle;
            final float yaw = -this.time * 0.1f;
            final Minecraft mc = Minecraft.func_71410_x();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferbuilder = tessellator.func_178180_c();
            GlStateManager.func_179128_n(5889);
            GlStateManager.func_179094_E();
            GlStateManager.func_179096_D();
            Project.gluPerspective(this.fov, mc.func_147110_a().field_147621_c / (float)mc.func_147110_a().field_147618_d, 0.05f, 10.0f);
            GlStateManager.func_179128_n(5888);
            GlStateManager.func_179094_E();
            GlStateManager.func_179096_D();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
            GlStateManager.func_179129_p();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            for (int j = 0; j < 4; ++j) {
                GlStateManager.func_179094_E();
                final float f = (j % 2 / 2.0f - 0.5f) / 256.0f;
                final float f2 = (j / 2 / 2.0f - 0.5f) / 256.0f;
                GlStateManager.func_179109_b(f, f2, 0.0f);
                GlStateManager.func_179114_b(pitch, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(yaw, 0.0f, 1.0f, 0.0f);
                for (int k = 0; k < 6; ++k) {
                    final ExternalTextureResourceLocation r = this.pano.get(k);
                    if (r != null) {
                        if (!r.isReady()) {
                            r.loadTexture();
                        }
                        mc.func_110434_K().func_110577_a(r.getResourceLocation());
                        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                        final int l = Math.round(255.0f * panoramaAlpha) / (j + 1);
                        if (k == 0) {
                            bufferbuilder.func_181662_b(-1.0, -1.0, 1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, 1.0, 1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, 1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, -1.0, 1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        if (k == 1) {
                            bufferbuilder.func_181662_b(1.0, -1.0, 1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, 1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, -1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, -1.0, -1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        if (k == 2) {
                            bufferbuilder.func_181662_b(1.0, -1.0, -1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, -1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, 1.0, -1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, -1.0, -1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        if (k == 3) {
                            bufferbuilder.func_181662_b(-1.0, -1.0, -1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, 1.0, -1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, 1.0, 1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, -1.0, 1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        if (k == 4) {
                            bufferbuilder.func_181662_b(-1.0, -1.0, -1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, -1.0, 1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, -1.0, 1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, -1.0, -1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        if (k == 5) {
                            bufferbuilder.func_181662_b(-1.0, 1.0, 1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(-1.0, 1.0, -1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, -1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                            bufferbuilder.func_181662_b(1.0, 1.0, 1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                        }
                        tessellator.func_78381_a();
                    }
                }
                GlStateManager.func_179121_F();
                GlStateManager.func_179135_a(true, true, true, false);
            }
            GlStateManager.func_179135_a(true, true, true, true);
            GlStateManager.func_179128_n(5889);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
            GlStateManager.func_179121_F();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179089_o();
            GlStateManager.func_179126_j();
            if (this.overlay_texture != null) {
                if (!this.overlay_texture.isReady()) {
                    this.overlay_texture.loadTexture();
                }
                Minecraft.func_71410_x().func_110434_K().func_110577_a(this.overlay_texture.getResourceLocation());
                RenderSystem.color4f(1.0f, 1.0f, 1.0f, this.opacity);
                func_146110_a(0, 0, 0.0f, 0.0f, Minecraft.func_71410_x().field_71462_r.field_146294_l, Minecraft.func_71410_x().field_71462_r.field_146295_m, (float)Minecraft.func_71410_x().field_71462_r.field_146294_l, (float)Minecraft.func_71410_x().field_71462_r.field_146295_m);
            }
        }
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setSpeed(float speed) {
        if (speed < 0.0f) {
            speed = 0.0f;
        }
        this.speed = speed;
    }
    
    public void setFov(float fov) {
        if (fov > 179.0f) {
            fov = 179.0f;
        }
        this.fov = fov;
    }
    
    public void setAngle(final float angle) {
        this.angle = angle;
    }
}

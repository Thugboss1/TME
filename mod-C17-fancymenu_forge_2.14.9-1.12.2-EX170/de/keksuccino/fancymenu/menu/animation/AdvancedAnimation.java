// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.animation;

import java.lang.reflect.Field;
import net.minecraft.client.resources.IResource;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import java.util.List;
import de.keksuccino.konkrete.rendering.animation.ExternalTextureAnimationRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.File;
import de.keksuccino.konkrete.sound.SoundHandler;
import de.keksuccino.fancymenu.menu.animation.exceptions.AnimationNotFoundException;
import javax.annotation.Nullable;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;

public class AdvancedAnimation implements IAnimationRenderer
{
    private IAnimationRenderer introRenderer;
    private IAnimationRenderer animationRenderer;
    private boolean started;
    private String mainAudioPath;
    private String introAudioPath;
    private boolean muted;
    private boolean replayIntro;
    public String propertiesPath;
    protected boolean prepared;
    
    public AdvancedAnimation(@Nullable final IAnimationRenderer introAnimation, final IAnimationRenderer mainAnimation, @Nullable final String introAudioPath, @Nullable final String mainAudioPath, final boolean replayIntro) throws AnimationNotFoundException {
        this.started = false;
        this.muted = false;
        this.replayIntro = false;
        this.propertiesPath = null;
        this.prepared = false;
        if (mainAnimation != null) {
            this.animationRenderer = mainAnimation;
            this.introRenderer = introAnimation;
            this.mainAudioPath = mainAudioPath;
            this.introAudioPath = introAudioPath;
            this.replayIntro = replayIntro;
            return;
        }
        throw new AnimationNotFoundException("Animation cannot be null!");
    }
    
    public boolean hasIntro() {
        return this.introRenderer != null;
    }
    
    public boolean isReady() {
        if (this.animationRenderer != null && this.hasIntro()) {
            if (this.animationRenderer.isReady() && this.introRenderer.isReady()) {
                return true;
            }
        }
        else if (this.animationRenderer != null) {
            return this.animationRenderer.isReady();
        }
        return false;
    }
    
    public void prepareAnimation() {
        if (!this.prepared) {
            if (this.mainAudioPath != null) {
                SoundHandler.registerSound(this.mainAudioPath, this.mainAudioPath);
            }
            if (this.introAudioPath != null && this.hasIntro()) {
                SoundHandler.registerSound(this.introAudioPath, this.introAudioPath);
            }
            if (this.animationRenderer != null) {
                this.animationRenderer.prepareAnimation();
            }
            if (this.hasIntro()) {
                this.introRenderer.prepareAnimation();
            }
            this.prepared = true;
        }
    }
    
    public void resetAnimation() {
        if (this.animationRenderer != null) {
            this.animationRenderer.resetAnimation();
        }
        if (this.hasIntro()) {
            this.introRenderer.resetAnimation();
        }
        this.started = false;
    }
    
    public boolean hasStarted() {
        return this.started;
    }
    
    public void render() {
        if (this.isReady()) {
            this.started = true;
            if (!this.muted) {
                if (this.hasIntroAudio() && !this.introRenderer.isFinished() && (this.introRenderer.currentFrame() == 1 || (this.introRenderer.currentFrame() > 1 && !SoundHandler.isPlaying(this.introAudioPath)))) {
                    SoundHandler.stopSound(this.mainAudioPath);
                    SoundHandler.resetSound(this.introAudioPath);
                    SoundHandler.playSound(this.introAudioPath);
                }
                if (this.hasIntroAudio() && this.introRenderer.isFinished()) {
                    SoundHandler.stopSound(this.introAudioPath);
                }
                if (this.hasMainAudio() && !this.animationRenderer.isFinished() && (this.animationRenderer.currentFrame() == 1 || (this.animationRenderer.currentFrame() > 1 && !SoundHandler.isPlaying(this.mainAudioPath)))) {
                    if (this.hasIntroAudio()) {
                        SoundHandler.stopSound(this.introAudioPath);
                    }
                    SoundHandler.resetSound(this.mainAudioPath);
                    SoundHandler.playSound(this.mainAudioPath);
                    SoundHandler.setLooped(this.mainAudioPath, true);
                }
            }
            if (this.hasIntro()) {
                this.introRenderer.setFPS(this.animationRenderer.getFPS());
                this.introRenderer.setWidth(this.animationRenderer.getWidth());
                this.introRenderer.setHeight(this.animationRenderer.getHeight());
                this.introRenderer.setPosX(this.animationRenderer.getPosX());
                this.introRenderer.setPosY(this.animationRenderer.getPosY());
                this.introRenderer.setLooped(false);
                if (!this.introRenderer.isFinished()) {
                    if (canRenderFrameOf(this.introRenderer, this.introRenderer.currentFrame())) {
                        this.introRenderer.render();
                    }
                }
                else if (canRenderFrameOf(this.animationRenderer, this.animationRenderer.currentFrame())) {
                    this.animationRenderer.render();
                }
            }
            else if (canRenderFrameOf(this.animationRenderer, this.animationRenderer.currentFrame())) {
                this.animationRenderer.render();
            }
        }
        if (this.isFinished() || this.muted) {
            this.stopAudio();
        }
    }
    
    public void setStretchImageToScreensize(final boolean b) {
        if (this.hasIntro()) {
            this.introRenderer.setStretchImageToScreensize(b);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setStretchImageToScreensize(b);
        }
    }
    
    public void setHideAfterLastFrame(final boolean b) {
        if (this.hasIntro()) {
            this.introRenderer.setHideAfterLastFrame(b);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setHideAfterLastFrame(b);
        }
    }
    
    public boolean isFinished() {
        if (this.hasIntro() && this.animationRenderer != null) {
            if (this.introRenderer.isFinished() && this.animationRenderer.isFinished()) {
                return true;
            }
        }
        else if (this.animationRenderer != null) {
            return this.animationRenderer.isFinished();
        }
        return false;
    }
    
    public void setWidth(final int width) {
        if (this.hasIntro()) {
            this.introRenderer.setWidth(width);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setWidth(width);
        }
    }
    
    public void setHeight(final int height) {
        if (this.hasIntro()) {
            this.introRenderer.setHeight(height);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setHeight(height);
        }
    }
    
    public void setPosX(final int x) {
        if (this.hasIntro()) {
            this.introRenderer.setPosX(x);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setPosX(x);
        }
    }
    
    public void setPosY(final int y) {
        if (this.hasIntro()) {
            this.introRenderer.setPosY(y);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setPosY(y);
        }
    }
    
    public int currentFrame() {
        int i = 0;
        if (this.hasIntro()) {
            i = this.introRenderer.currentFrame();
        }
        if (this.animationRenderer != null) {
            i += this.animationRenderer.currentFrame();
        }
        return i;
    }
    
    public int animationFrames() {
        int i = 0;
        if (this.hasIntro()) {
            i = this.introRenderer.animationFrames();
        }
        if (this.animationRenderer != null) {
            i += this.animationRenderer.animationFrames();
        }
        return i;
    }
    
    public String getPath() {
        if (this.animationRenderer != null) {
            return new File(this.animationRenderer.getPath()).toPath().getParent().toString();
        }
        return null;
    }
    
    public void setFPS(final int fps) {
        if (this.hasIntro()) {
            this.introRenderer.setFPS(fps);
        }
        if (this.animationRenderer != null) {
            this.animationRenderer.setFPS(fps);
        }
    }
    
    public void setLooped(final boolean b) {
        if (this.animationRenderer != null) {
            this.animationRenderer.setLooped(b);
        }
    }
    
    public int getFPS() {
        if (this.animationRenderer != null) {
            return this.animationRenderer.getFPS();
        }
        return 0;
    }
    
    public boolean isGettingLooped() {
        return this.animationRenderer.isGettingLooped();
    }
    
    public boolean isStretchedToStreensize() {
        return this.animationRenderer != null && this.animationRenderer.isStretchedToStreensize();
    }
    
    public int getWidth() {
        return this.animationRenderer.getWidth();
    }
    
    public int getHeight() {
        return this.animationRenderer.getHeight();
    }
    
    public int getPosX() {
        return this.animationRenderer.getPosX();
    }
    
    public int getPosY() {
        return this.animationRenderer.getPosY();
    }
    
    public void setMuteAudio(final boolean b) {
        this.muted = b;
    }
    
    public boolean hasMainAudio() {
        return this.mainAudioPath != null && SoundHandler.soundExists(this.mainAudioPath);
    }
    
    public boolean hasIntroAudio() {
        return this.hasIntro() && this.introAudioPath != null && SoundHandler.soundExists(this.introAudioPath);
    }
    
    public void stopAudio() {
        SoundHandler.stopSound(this.mainAudioPath);
        if (this.hasIntro()) {
            SoundHandler.stopSound(this.introAudioPath);
        }
    }
    
    public void resetAudio() {
        SoundHandler.resetSound(this.mainAudioPath);
        if (this.hasIntro()) {
            SoundHandler.resetSound(this.introAudioPath);
        }
    }
    
    public IAnimationRenderer getMainAnimationRenderer() {
        return this.animationRenderer;
    }
    
    public IAnimationRenderer getIntroAnimationRenderer() {
        return this.introRenderer;
    }
    
    public boolean replayIntro() {
        return this.replayIntro;
    }
    
    public void setOpacity(final float opacity) {
        if (this.animationRenderer != null) {
            this.animationRenderer.setOpacity(opacity);
        }
        if (this.introRenderer != null) {
            this.introRenderer.setOpacity(opacity);
        }
    }
    
    public static boolean canRenderFrameOf(final IAnimationRenderer renderer, final int frame) {
        try {
            if (renderer.isReady()) {
                if (renderer instanceof ResourcePackAnimationRenderer) {
                    final List<ResourceLocation> l = ((ResourcePackAnimationRenderer)renderer).resources;
                    if (!l.isEmpty()) {
                        if (l.size() > frame) {
                            final ResourceLocation r = l.get(frame);
                            final IResource res = Minecraft.func_71410_x().func_110442_L().func_110536_a(r);
                            return res != null;
                        }
                        return true;
                    }
                }
                else {
                    if (!(renderer instanceof ExternalTextureAnimationRenderer)) {
                        return true;
                    }
                    final Field f = ExternalTextureAnimationRenderer.class.getDeclaredField("resources");
                    f.setAccessible(true);
                    final List<ExternalTextureResourceLocation> i = (List<ExternalTextureResourceLocation>)f.get(renderer);
                    if (i == null || i.size() <= frame) {
                        return true;
                    }
                    final ResourceLocation r2 = i.get(frame).getResourceLocation();
                    if (r2 != null) {
                        final IResource res2 = Minecraft.func_71410_x().func_110442_L().func_110536_a(r2);
                        return res2 != null;
                    }
                }
            }
        }
        catch (final Exception ex) {}
        return false;
    }
}

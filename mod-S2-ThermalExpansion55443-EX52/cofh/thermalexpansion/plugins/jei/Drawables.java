// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei;

import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;

public class Drawables
{
    @Nullable
    private static Drawables instance;
    public static final int SLOT = 0;
    public static final int SLOT_OUTPUT = 1;
    public static final int SLOT_DOUBLE = 2;
    public static final int TANK = 0;
    public static final int TANK_THIN = 1;
    public static final int TANK_SHORT = 2;
    public static final int PROGRESS_ARROW = 0;
    public static final int PROGRESS_ARROW_FLUID = 1;
    public static final int PROGRESS_DROP = 2;
    public static final int SCALE_ALCHEMY = 0;
    public static final int SCALE_BUBBLE = 1;
    public static final int SCALE_COMPACT = 2;
    public static final int SCALE_CRUSH = 3;
    public static final int SCALE_FLAME = 4;
    public static final int SCALE_FLAME_GREEN = 5;
    public static final int SCALE_FLUX = 6;
    public static final int SCALE_SAW = 7;
    public static final int SCALE_SPIN = 8;
    public static final int SCALE_SUN = 9;
    public static final int SCALE_SNOWFLAKE = 10;
    public static final int SCALE_BOOK = 11;
    public static final ResourceLocation JEI_TEXTURE;
    private final IDrawableStatic[] slot;
    private final IDrawableStatic[] tank;
    private final IDrawableStatic[] tankOverlay;
    private final IDrawableStatic[] progressRight;
    private final IDrawableStatic[] progressRightFill;
    private final IDrawableStatic[] progressLeft;
    private final IDrawableStatic[] progressLeftFill;
    private final IDrawableStatic[] scale;
    private final IDrawableStatic[] scaleFill;
    private final IDrawableStatic energyEmpty;
    private final IDrawableStatic energyFill;
    private final IDrawableStatic coolantEmpty;
    private final IDrawableStatic coolantFill;
    
    public static Drawables getDrawables(final IGuiHelper guiHelper) {
        if (Drawables.instance == null) {
            Drawables.instance = new Drawables(guiHelper);
        }
        return Drawables.instance;
    }
    
    private Drawables(final IGuiHelper guiHelper) {
        this.slot = new IDrawableStatic[3];
        this.tank = new IDrawableStatic[3];
        this.tankOverlay = new IDrawableStatic[6];
        this.progressRight = new IDrawableStatic[3];
        this.progressRightFill = new IDrawableStatic[3];
        this.progressLeft = new IDrawableStatic[3];
        this.progressLeftFill = new IDrawableStatic[3];
        this.scale = new IDrawableStatic[12];
        this.scaleFill = new IDrawableStatic[12];
        this.slot[0] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 0, 0, 18, 18);
        this.slot[1] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 32, 0, 26, 26);
        this.slot[2] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 64, 0, 44, 26);
        for (int i = 0; i < 3; ++i) {
            this.tank[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 64 * i, 192, 18, 62);
            this.tankOverlay[2 * i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 32 + 64 * i, 193, 16, 60);
            this.tankOverlay[2 * i + 1] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 48 + 64 * i, 193, 16, 60);
            this.progressLeft[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 176, 32 * i, 24, 16);
            this.progressLeftFill[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 200, 32 * i, 24, 16);
            this.progressRight[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 176, 16 + 32 * i, 24, 16);
            this.progressRightFill[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 200, 16 + 32 * i, 24, 16);
        }
        for (int i = 0; i < this.scale.length; ++i) {
            this.scale[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 224, i * 16, 16, 16);
            this.scaleFill[i] = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 240, i * 16, 16, 16);
        }
        this.energyEmpty = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 0, 144, 14, 42);
        this.energyFill = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 16, 144, 14, 42);
        this.coolantEmpty = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 32, 144, 14, 42);
        this.coolantFill = guiHelper.createDrawable(Drawables.JEI_TEXTURE, 48, 144, 14, 42);
    }
    
    public IDrawableStatic getSlot(final int type) {
        return this.slot[type];
    }
    
    public IDrawableStatic getTank(final int type) {
        return this.tank[type];
    }
    
    public IDrawableStatic getTankSmallOverlay(final int type) {
        return this.tankOverlay[type * 2];
    }
    
    public IDrawableStatic getTankLargeOverlay(final int type) {
        return this.tankOverlay[type * 2 + 1];
    }
    
    public IDrawableStatic getProgress(final int type) {
        return this.progressRight[type];
    }
    
    public IDrawableStatic getProgressFill(final int type) {
        return this.progressRightFill[type];
    }
    
    public IDrawableStatic getProgressLeft(final int type) {
        return this.progressLeft[type];
    }
    
    public IDrawableStatic getProgressLeftFill(final int type) {
        return this.progressLeftFill[type];
    }
    
    public IDrawableStatic getScale(final int type) {
        return this.scale[type];
    }
    
    public IDrawableStatic getScaleFill(final int type) {
        return this.scaleFill[type];
    }
    
    public IDrawableStatic getEnergyEmpty() {
        return this.energyEmpty;
    }
    
    public IDrawableStatic getEnergyFill() {
        return this.energyFill;
    }
    
    public IDrawableStatic getCoolantEmpty() {
        return this.coolantEmpty;
    }
    
    public IDrawableStatic getCoolantFill() {
        return this.coolantFill;
    }
    
    static {
        JEI_TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/jei_handler.png");
    }
}

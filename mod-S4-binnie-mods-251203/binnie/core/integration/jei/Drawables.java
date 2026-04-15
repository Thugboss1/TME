// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.integration.jei;

import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public class Drawables
{
    public static final ResourceLocation guiTank;
    public static final ResourceLocation guiArrow;
    @Nullable
    private static Drawables INSTANCE;
    private final IGuiHelper guiHelper;
    private final IDrawable tank;
    private final IDrawable tankOverlay;
    private final IDrawable arrow;
    private final IDrawableStatic arrowWhite;
    private final IDrawableAnimated arrowAnimated;
    
    private Drawables(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
        this.tank = (IDrawable)guiHelper.createDrawable(Drawables.guiTank, 8, 28, 18, 60, -1, -1, -1, -1);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(Drawables.guiTank, 33, 29, 16, 58);
        this.arrow = (IDrawable)guiHelper.createDrawable(Drawables.guiArrow, 191, 79, 14, 10);
        this.arrowWhite = guiHelper.createDrawable(Drawables.guiArrow, 207, 79, 14, 10);
        this.arrowAnimated = this.createArrowAnimated(60);
    }
    
    public static Drawables getDrawables(final IGuiHelper guiHelper) {
        if (Drawables.INSTANCE == null) {
            Drawables.INSTANCE = new Drawables(guiHelper);
        }
        return Drawables.INSTANCE;
    }
    
    public IDrawable getTank() {
        return this.tank;
    }
    
    public IDrawable getTankOverlay() {
        return this.tankOverlay;
    }
    
    public IDrawable getArrow() {
        return this.arrow;
    }
    
    public IDrawableStatic getArrowWhite() {
        return this.arrowWhite;
    }
    
    public IDrawableAnimated createArrowAnimated(final int ticksPerCycle) {
        return this.guiHelper.createAnimatedDrawable(this.arrowWhite, ticksPerCycle, IDrawableAnimated.StartDirection.LEFT, false);
    }
    
    public IDrawableAnimated getArrowAnimated() {
        return this.arrowAnimated;
    }
    
    static {
        guiTank = new ResourceLocation("binniecore:textures/gui/craftgui-slots.png");
        guiArrow = new ResourceLocation("binniecore:textures/gui/craftgui-panels.png");
    }
}

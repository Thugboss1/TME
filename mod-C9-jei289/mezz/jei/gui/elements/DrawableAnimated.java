// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.Minecraft;
import mezz.jei.gui.TickTimer;
import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawableAnimated;

public class DrawableAnimated implements IDrawableAnimated
{
    private final IDrawableStatic drawable;
    private final ITickTimer tickTimer;
    private final StartDirection startDirection;
    
    public DrawableAnimated(final IDrawableStatic drawable, final int ticksPerCycle, final StartDirection startDirection, final boolean inverted) {
        StartDirection animationStartDirection = startDirection;
        if (inverted) {
            if (startDirection == StartDirection.TOP) {
                animationStartDirection = StartDirection.BOTTOM;
            }
            else if (startDirection == StartDirection.BOTTOM) {
                animationStartDirection = StartDirection.TOP;
            }
            else if (startDirection == StartDirection.LEFT) {
                animationStartDirection = StartDirection.RIGHT;
            }
            else {
                animationStartDirection = StartDirection.LEFT;
            }
        }
        int tickTimerMaxValue;
        if (animationStartDirection == StartDirection.TOP || animationStartDirection == StartDirection.BOTTOM) {
            tickTimerMaxValue = drawable.getHeight();
        }
        else {
            tickTimerMaxValue = drawable.getWidth();
        }
        this.drawable = drawable;
        this.tickTimer = new TickTimer(ticksPerCycle, tickTimerMaxValue, !inverted);
        this.startDirection = animationStartDirection;
    }
    
    public DrawableAnimated(final IDrawableStatic drawable, final ITickTimer tickTimer, final StartDirection startDirection) {
        this.drawable = drawable;
        this.tickTimer = tickTimer;
        this.startDirection = startDirection;
    }
    
    @Override
    public int getWidth() {
        return this.drawable.getWidth();
    }
    
    @Override
    public int getHeight() {
        return this.drawable.getHeight();
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        int maskLeft = 0;
        int maskRight = 0;
        int maskTop = 0;
        int maskBottom = 0;
        final int animationValue = this.tickTimer.getValue();
        switch (this.startDirection) {
            case TOP: {
                maskBottom = animationValue;
                break;
            }
            case BOTTOM: {
                maskTop = animationValue;
                break;
            }
            case LEFT: {
                maskRight = animationValue;
                break;
            }
            case RIGHT: {
                maskLeft = animationValue;
                break;
            }
            default: {
                throw new IllegalStateException("Unknown startDirection " + this.startDirection);
            }
        }
        this.drawable.draw(minecraft, xOffset, yOffset, maskTop, maskBottom, maskLeft, maskRight);
    }
}

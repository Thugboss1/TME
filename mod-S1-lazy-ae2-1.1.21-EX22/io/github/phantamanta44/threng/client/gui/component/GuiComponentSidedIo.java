// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.component;

import java.util.List;
import java.util.Arrays;
import io.github.phantamanta44.threng.constant.LangConst;
import net.minecraft.util.text.TextFormatting;
import io.github.phantamanta44.libnine.util.render.GuiUtils;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.libnine.util.world.BlockSide;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentSidedIo extends GuiComponent
{
    private static final BlockSide[] FACE_SIDES;
    private static final int[] FACE_X_COORDS;
    private static final int[] FACE_Y_COORDS;
    private final IAllocableSides<SlotType.BasicIO> sides;
    
    public GuiComponentSidedIo(final IAllocableSides<SlotType.BasicIO> sides, final int x, final int y) {
        super(x, y, 17, 17);
        this.sides = sides;
    }
    
    public GuiComponentSidedIo(final IAllocableSides<SlotType.BasicIO> sides) {
        this(sides, 146, 7);
    }
    
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        ResConst.GUI_COMP_SIDE_IO_BG.draw(this.x, this.y);
        for (int i = 0; i < GuiComponentSidedIo.FACE_SIDES.length; ++i) {
            switch (this.sides.getFace(GuiComponentSidedIo.FACE_SIDES[i])) {
                case INPUT: {
                    ResConst.GUI_COMP_SIDE_IO_IN.draw(this.x + GuiComponentSidedIo.FACE_X_COORDS[i], this.y + GuiComponentSidedIo.FACE_Y_COORDS[i]);
                    break;
                }
                case OUTPUT: {
                    ResConst.GUI_COMP_SIDE_IO_OUT.draw(this.x + GuiComponentSidedIo.FACE_X_COORDS[i], this.y + GuiComponentSidedIo.FACE_Y_COORDS[i]);
                    break;
                }
                case OMNI: {
                    ResConst.GUI_COMP_SIDE_IO_OMNI.draw(this.x + GuiComponentSidedIo.FACE_X_COORDS[i], this.y + GuiComponentSidedIo.FACE_Y_COORDS[i]);
                    break;
                }
            }
        }
    }
    
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        for (int i = 0; i < GuiComponentSidedIo.FACE_SIDES.length; ++i) {
            if (GuiUtils.isMouseOver(this.x + GuiComponentSidedIo.FACE_X_COORDS[i], this.y + GuiComponentSidedIo.FACE_Y_COORDS[i], 5, 5, mX, mY)) {
                this.drawTooltip((List)Arrays.asList(TextFormatting.YELLOW + LangConst.getSideName(GuiComponentSidedIo.FACE_SIDES[i]), LangConst.getIoName((SlotType.BasicIO)this.sides.getFace(GuiComponentSidedIo.FACE_SIDES[i]))), mX, mY);
                break;
            }
        }
    }
    
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        if (button <= 1) {
            for (int i = 0; i < GuiComponentSidedIo.FACE_SIDES.length; ++i) {
                if (GuiUtils.isMouseOver(this.x + GuiComponentSidedIo.FACE_X_COORDS[i], this.y + GuiComponentSidedIo.FACE_Y_COORDS[i], 5, 5, mX, mY)) {
                    if (button == 0) {
                        this.sides.setFace(GuiComponentSidedIo.FACE_SIDES[i], (Enum)((SlotType.BasicIO)this.sides.getFace(GuiComponentSidedIo.FACE_SIDES[i])).next());
                    }
                    else if (button == 1) {
                        this.sides.setFace(GuiComponentSidedIo.FACE_SIDES[i], (Enum)((SlotType.BasicIO)this.sides.getFace(GuiComponentSidedIo.FACE_SIDES[i])).prev());
                    }
                    playClickSound();
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        FACE_SIDES = new BlockSide[] { BlockSide.UP, BlockSide.LEFT, BlockSide.FRONT, BlockSide.RIGHT, BlockSide.DOWN, BlockSide.BACK };
        FACE_X_COORDS = new int[] { 6, 1, 6, 11, 6, 11 };
        FACE_Y_COORDS = new int[] { 1, 6, 6, 6, 11, 11 };
    }
}

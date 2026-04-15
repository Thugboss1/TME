// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.gui.controls.scroll.IControlScrollable;
import binnie.core.gui.controls.scroll.ControlScrollBar;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.window.Panel;

public class AnalystPanel extends Panel
{
    public AnalystPanel(final WindowAnalyst window) {
        super(window, 16, 54, 280, 164, MinecraftGUI.PanelType.OUTLINE);
        this.setColor(4473924);
        final int sectionWidth = (this.getWidth() - 8 - 4) / 2;
        window.setLeftPage(new LeftPage(this, sectionWidth));
        new LeftPageScrollBar(this, sectionWidth, window);
        window.setRightPage(new RightPage(this, sectionWidth));
        new RightPageScrollBar(this, sectionWidth, window);
        window.setAnalystPageSize(new Area(1, 1, sectionWidth, this.getHeight() - 8));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawGradientRect(this.getArea(), 1157627903, 1728053247);
        super.onRenderBackground(guiWidth, guiHeight);
    }
    
    private static class LeftPage extends ControlScrollableContent<IWidget>
    {
        public LeftPage(final AnalystPanel analystPanel, final int sectionWidth) {
            super(analystPanel, 3, 3, sectionWidth + 2, analystPanel.getHeight() - 8 + 2, 0);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            if (this.getContent() == null) {
                return;
            }
            RenderUtil.setColour(this.getContent().getColor());
            CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea());
        }
    }
    
    private static class LeftPageScrollBar extends ControlScrollBar
    {
        private final WindowAnalyst window;
        
        public LeftPageScrollBar(final AnalystPanel analystPanel, final int sectionWidth, final WindowAnalyst window) {
            super(analystPanel, sectionWidth + 2 - 3, 6, 3, analystPanel.getHeight() - 8 + 2 - 6, window.getLeftPage());
            this.window = window;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            if (!this.isEnabled()) {
                return;
            }
            if (this.window.getLeftPage().getContent() == null) {
                return;
            }
            RenderUtil.drawGradientRect(this.getArea(), 1140850688 + this.window.getLeftPage().getContent().getColor(), 1140850688 + this.window.getLeftPage().getContent().getColor());
            RenderUtil.drawSolidRect(this.getRenderArea(), this.window.getLeftPage().getContent().getColor());
        }
    }
    
    private static class RightPage extends ControlScrollableContent<IWidget>
    {
        public RightPage(final AnalystPanel analystPanel, final int sectionWidth) {
            super(analystPanel, 3 + sectionWidth + 4, 3, sectionWidth + 2, analystPanel.getHeight() - 8 + 2, 0);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            if (this.getContent() == null) {
                return;
            }
            RenderUtil.setColour(this.getContent().getColor());
            CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea());
        }
    }
    
    private static class RightPageScrollBar extends ControlScrollBar
    {
        private final WindowAnalyst window;
        
        public RightPageScrollBar(final AnalystPanel analystPanel, final int sectionWidth, final WindowAnalyst window) {
            super(analystPanel, sectionWidth + 2 - 3 + sectionWidth + 4, 6, 3, analystPanel.getHeight() - 8 + 2 - 6, window.getRightPage());
            this.window = window;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            if (!this.isEnabled()) {
                return;
            }
            if (this.window.getRightPage().getContent() == null) {
                return;
            }
            RenderUtil.drawGradientRect(this.getArea(), 1140850688 + this.window.getRightPage().getContent().getColor(), 1140850688 + this.window.getRightPage().getContent().getColor());
            RenderUtil.drawSolidRect(this.getRenderArea(), this.window.getRightPage().getContent().getColor());
        }
    }
}

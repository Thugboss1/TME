// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.screens.config;

import mcp.mobius.waila.config.OverlayConfig;
import mcp.mobius.waila.gui.interfaces.Signal;
import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.widgets.buttons.ButtonScreenChange;
import mcp.mobius.waila.gui.widgets.buttons.ButtonLabel;
import mcp.mobius.waila.gui.widgets.LabelFixedFont;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.widgets.movable.PictureMovableRC;
import mcp.mobius.waila.gui.interfaces.RenderPriority;
import mcp.mobius.waila.gui.widgets.LayoutMargin;
import mcp.mobius.waila.api.impl.ConfigHandler;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.widgets.LayoutBase;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.client.gui.GuiScreen;
import mcp.mobius.waila.gui.screens.ScreenBase;

public class ScreenHUDConfig extends ScreenBase
{
    public ScreenHUDConfig(final GuiScreen parent) {
        super(parent);
        this.getRoot().addWidget("EventCanvas", new EventCanvas(this.getRoot(), parent));
    }
    
    private class EventCanvas extends LayoutBase
    {
        IWidget draggedWidget;
        float scale;
        
        public EventCanvas(final IWidget parent, final GuiScreen prevScreen) {
            super(parent);
            this.draggedWidget = null;
            this.setGeometry(new WidgetGeometry(0.0, 0.0, 100.0, 100.0, CType.RELXY, CType.RELXY));
            final double picX = ConfigHandler.instance().getConfig("general", "waila.cfg.posx", 0) / 100.0;
            final double picY = ConfigHandler.instance().getConfig("general", "waila.cfg.posy", 0) / 100.0;
            final float picAlpha = ConfigHandler.instance().getConfig("general", "waila.cfg.alpha", 0) / 100.0f;
            this.scale = ConfigHandler.instance().getConfig("general", "waila.cfg.scale", 0) / 100.0f;
            final int picSX = (int)(180 / this.rez.func_78325_e() * this.scale);
            final int picSY = (int)(62 / this.rez.func_78325_e() * this.scale);
            this.addWidget("Layout", new LayoutMargin(null), RenderPriority.HIGH);
            ((LayoutMargin)this.getWidget("Layout")).setMargins(picSX / 2, picSX / 2, picSY / 2, picSY / 2);
            this.getWidget("Layout").addWidget("Picture", new PictureMovableRC(null, "waila:textures/config_template_bg.png")).setGeometry(new WidgetGeometry(picX, picY, picSX, picSY, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            this.getWidget("Layout").getWidget("Picture").addWidget("Foreground", new PictureMovableRC(null, "waila:textures/config_template_fg.png")).setGeometry(new WidgetGeometry(picX, picY, picSX, picSY, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            final IWidget foreground = this.getWidget("Layout").getWidget("Picture").getWidget("Foreground");
            foreground.setPos(picSX - 40, picSY + 17);
            this.addWidget("TextTuto1", new LabelFixedFont(null, "screen.label.dragtuto")).setGeometry(new WidgetGeometry(50.0, 30.0, 20.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            final IWidget layoutX = this.addWidget("LayoutX", new LayoutBase(this));
            layoutX.setGeometry(new WidgetGeometry(35.0, 50.0, 20.0, 80.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            layoutX.addWidget("LabelX", new LabelFixedFont(null, "X")).setGeometry(new WidgetGeometry(50.0, 0.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutX.addWidget("ButtonXAdd", new ButtonLabel(null, "+")).setGeometry(new WidgetGeometry(0.0, 10.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            layoutX.addWidget("ValueDisplayX", new LabelFixedFont(null, "0")).setGeometry(new WidgetGeometry(50.0, 40.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutX.addWidget("ButtonXSub", new ButtonLabel(null, "-")).setGeometry(new WidgetGeometry(0.0, 60.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            final IWidget layoutY = this.addWidget("LayoutY", new LayoutBase(this));
            layoutY.setGeometry(new WidgetGeometry(45.0, 50.0, 20.0, 80.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            layoutY.addWidget("LabelY", new LabelFixedFont(null, "Y")).setGeometry(new WidgetGeometry(50.0, 0.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutY.addWidget("ButtonYAdd", new ButtonLabel(null, "+")).setGeometry(new WidgetGeometry(0.0, 10.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            layoutY.addWidget("ValueDisplayY", new LabelFixedFont(null, "0")).setGeometry(new WidgetGeometry(50.0, 40.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutY.addWidget("ButtonYSub", new ButtonLabel(null, "-")).setGeometry(new WidgetGeometry(0.0, 60.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            final IWidget layoutAlpha = this.addWidget("LayoutAlpha", new LayoutBase(this));
            layoutAlpha.setGeometry(new WidgetGeometry(55.0, 50.0, 20.0, 80.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            layoutAlpha.addWidget("LabelAlpha", new LabelFixedFont(null, "Alpha")).setGeometry(new WidgetGeometry(50.0, 0.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutAlpha.addWidget("ButtonAlphaAdd", new ButtonLabel(null, "+")).setGeometry(new WidgetGeometry(0.0, 10.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            layoutAlpha.addWidget("ValueDisplayAlpha", new LabelFixedFont(null, "0")).setGeometry(new WidgetGeometry(50.0, 40.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutAlpha.addWidget("ButtonAlphaSub", new ButtonLabel(null, "-")).setGeometry(new WidgetGeometry(0.0, 60.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            final IWidget layoutScale = this.addWidget("LayoutScale", new LayoutBase(this));
            layoutScale.setGeometry(new WidgetGeometry(65.0, 50.0, 20.0, 80.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
            layoutScale.addWidget("LabelScale", new LabelFixedFont(null, "screen.label.scale")).setGeometry(new WidgetGeometry(50.0, 0.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutScale.addWidget("ButtonScaleAdd", new ButtonLabel(null, "+")).setGeometry(new WidgetGeometry(0.0, 10.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            layoutScale.addWidget("ValueDisplayScale", new LabelFixedFont(null, "0")).setGeometry(new WidgetGeometry(50.0, 40.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
            layoutScale.addWidget("ButtonScaleSub", new ButtonLabel(null, "-")).setGeometry(new WidgetGeometry(0.0, 60.0, 20.0, 20.0, CType.REL_X, CType.ABSXY, WAlign.LEFT, WAlign.TOP));
            this.addWidget("ButtonCancel", new ButtonScreenChange(null, "screen.button.cancel", prevScreen)).setGeometry(new WidgetGeometry(70.0, 97.0, 75.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.BOTTOM));
            this.addWidget("ButtonOk", new ButtonScreenChange(null, "screen.button.ok", prevScreen)).setGeometry(new WidgetGeometry(30.0, 97.0, 75.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.BOTTOM));
            this.addWidget("ButtonDefault", new ButtonLabel(null, "screen.button.default")).setGeometry(new WidgetGeometry(50.0, 97.0, 75.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.BOTTOM));
            ((LabelFixedFont)this.getWidget("LayoutX").getWidget("ValueDisplayX")).setText(String.format("%.2f", picX));
            ((LabelFixedFont)this.getWidget("LayoutY").getWidget("ValueDisplayY")).setText(String.format("%.2f", picY));
            ((LabelFixedFont)this.getWidget("LayoutAlpha").getWidget("ValueDisplayAlpha")).setText(String.format("%.2f", picAlpha));
            ((LabelFixedFont)this.getWidget("LayoutScale").getWidget("ValueDisplayScale")).setText(String.format("%.2f", this.scale));
            this.getWidget("Layout").getWidget("Picture").setAlpha(picAlpha);
        }
        
        @Override
        public IWidget getWidgetAtCoordinates(final double posX, final double posY) {
            if (this.getWidget("Layout").getWidget("Picture").isWidgetAtCoordinates(posX, posY)) {
                return this.getWidget("Layout").getWidget("Picture");
            }
            return super.getWidgetAtCoordinates(posX, posY);
        }
        
        @Override
        public void onMouseClick(final MouseEvent event) {
            if (event.button == 0 && this.getWidget("Layout").getWidget("Picture").isWidgetAtCoordinates(event.x, event.y)) {
                this.getWidget("Layout").getWidget("Picture").onMouseClick(event);
                this.draggedWidget = this.getWidget("Layout").getWidget("Picture");
            }
            else {
                super.onMouseClick(event);
            }
        }
        
        @Override
        public void onMouseDrag(final MouseEvent event) {
            if (this.draggedWidget != null) {
                this.draggedWidget.onMouseDrag(event);
            }
            else {
                super.onMouseDrag(event);
            }
        }
        
        @Override
        public void onMouseRelease(final MouseEvent event) {
            if (event.button == 0) {
                this.draggedWidget = null;
            }
            super.onMouseRelease(event);
        }
        
        private void updateData() {
            ((LabelFixedFont)this.getWidget("LayoutX").getWidget("ValueDisplayX")).setText(String.format("%.2f", this.getWidget("Layout").getWidget("Picture").getGeometry().getRawPos().getX()));
            ((LabelFixedFont)this.getWidget("LayoutY").getWidget("ValueDisplayY")).setText(String.format("%.2f", this.getWidget("Layout").getWidget("Picture").getGeometry().getRawPos().getY()));
            ((LabelFixedFont)this.getWidget("LayoutAlpha").getWidget("ValueDisplayAlpha")).setText(String.format("%.2f", this.getWidget("Layout").getWidget("Picture").getAlpha()));
            ((LabelFixedFont)this.getWidget("LayoutScale").getWidget("ValueDisplayScale")).setText(String.format("%.2f", this.scale));
        }
        
        @Override
        public void onWidgetEvent(final IWidget srcwidget, final Signal signal, final Object... params) {
            if (this.getWidget("Layout") == null) {
                return;
            }
            if (srcwidget.equals(this.getWidget("Layout").getWidget("Picture")) && signal == Signal.DRAGGED) {
                this.draggedWidget = this.getWidget("Layout").getWidget("Picture");
                this.updateData();
            }
            if (signal == Signal.CLICKED) {
                final IWidget picture = this.getWidget("Layout").getWidget("Picture");
                final double pictureX = picture.getGeometry().getRawPos().getX();
                final double pictureY = picture.getGeometry().getRawPos().getY();
                final double pixelToPercentX = 100.0 / picture.getParent().getSize().getX();
                final double pixelToPercentY = 100.0 / picture.getParent().getSize().getY();
                if (srcwidget.equals(this.getWidget("LayoutX").getWidget("ButtonXAdd"))) {
                    final double newPos = Math.min(pictureX + pixelToPercentX, 100.0);
                    picture.setPos(newPos, pictureY);
                }
                if (srcwidget.equals(this.getWidget("LayoutX").getWidget("ButtonXSub"))) {
                    final double newPos = Math.max(pictureX - pixelToPercentX, 0.0);
                    picture.setPos(newPos, pictureY);
                }
                if (srcwidget.equals(this.getWidget("LayoutY").getWidget("ButtonYAdd"))) {
                    final double newPos = Math.min(pictureY + pixelToPercentY, 100.0);
                    picture.setPos(pictureX, newPos);
                }
                if (srcwidget.equals(this.getWidget("LayoutY").getWidget("ButtonYSub"))) {
                    final double newPos = Math.max(pictureY - pixelToPercentY, 0.0);
                    picture.setPos(pictureX, newPos);
                }
                if (srcwidget.equals(this.getWidget("LayoutAlpha").getWidget("ButtonAlphaAdd"))) {
                    picture.setAlpha(Math.min(picture.getAlpha() + 0.05f, 1.0f));
                }
                if (srcwidget.equals(this.getWidget("LayoutAlpha").getWidget("ButtonAlphaSub"))) {
                    picture.setAlpha(Math.max(picture.getAlpha() - 0.05f, 0.0f));
                }
                if (srcwidget.equals(this.getWidget("LayoutScale").getWidget("ButtonScaleAdd"))) {
                    this.scale += 0.05f;
                    this.scale = Math.max(0.1f, this.scale);
                    this.scale = Math.min(2.0f, this.scale);
                    final int picSX = (int)(180 / this.rez.func_78325_e() * this.scale);
                    final int picSY = (int)(62 / this.rez.func_78325_e() * this.scale);
                    picture.setSize(picSX, picSY);
                    picture.getWidget("Foreground").setSize(picSX, picSY);
                    ((LayoutMargin)this.getWidget("Layout")).setMargins(picSX / 2, picSX / 2, picSY / 2, picSY / 2);
                }
                if (srcwidget.equals(this.getWidget("LayoutScale").getWidget("ButtonScaleSub"))) {
                    this.scale -= 0.05f;
                    this.scale = Math.max(0.1f, this.scale);
                    this.scale = Math.min(2.0f, this.scale);
                    final int picSX = (int)(180 / this.rez.func_78325_e() * this.scale);
                    final int picSY = (int)(62 / this.rez.func_78325_e() * this.scale);
                    picture.setSize(picSX, picSY);
                    picture.getWidget("Foreground").setSize(picSX, picSY);
                    ((LayoutMargin)this.getWidget("Layout")).setMargins(picSX / 2, picSX / 2, picSY / 2, picSY / 2);
                }
                this.updateData();
            }
            if (srcwidget.equals(this.getWidget("ButtonOk")) && signal == Signal.CLICKED) {
                ConfigHandler.instance().setConfig("general", "waila.cfg.posx", (int)(this.getWidget("Layout").getWidget("Picture").getGeometry().getRawPos().getX() * 100.0));
                ConfigHandler.instance().setConfig("general", "waila.cfg.posy", (int)(this.getWidget("Layout").getWidget("Picture").getGeometry().getRawPos().getY() * 100.0));
                ConfigHandler.instance().setConfig("general", "waila.cfg.alpha", (int)(this.getWidget("Layout").getWidget("Picture").getAlpha() * 100.0));
                ConfigHandler.instance().setConfig("general", "waila.cfg.scale", (int)(this.scale * 100.0));
                OverlayConfig.alpha = ConfigHandler.instance().getConfig("general", "waila.cfg.alpha", 0);
                OverlayConfig.posX = ConfigHandler.instance().getConfig("general", "waila.cfg.posx", 0);
                OverlayConfig.posY = ConfigHandler.instance().getConfig("general", "waila.cfg.posy", 0);
                OverlayConfig.scale = ConfigHandler.instance().getConfig("general", "waila.cfg.scale", 0) / 100.0f;
                OverlayConfig.updateColors();
            }
            if (srcwidget.equals(this.getWidget("ButtonDefault")) && signal == Signal.CLICKED) {
                this.getWidget("Layout").getWidget("Picture").setPos(50.0, 1.0);
                this.getWidget("Layout").getWidget("Picture").setAlpha(0.8f);
                this.scale = 1.0f;
                final int picSX2 = (int)(180 / this.rez.func_78325_e() * this.scale);
                final int picSY2 = (int)(62 / this.rez.func_78325_e() * this.scale);
                this.getWidget("Layout").getWidget("Picture").setSize(picSX2, picSY2);
                this.getWidget("Layout").getWidget("Picture").getWidget("Foreground").setSize(picSX2, picSY2);
                ((LayoutMargin)this.getWidget("Layout")).setMargins(picSX2 / 2, picSX2 / 2, picSY2 / 2, picSY2 / 2);
                this.updateData();
            }
        }
    }
}

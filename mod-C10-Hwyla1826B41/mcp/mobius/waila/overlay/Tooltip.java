// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import net.minecraft.client.renderer.GlStateManager;
import mcp.mobius.waila.utils.WailaExceptionHandler;
import java.awt.Dimension;
import mcp.mobius.waila.config.OverlayConfig;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import java.util.regex.Matcher;
import mcp.mobius.waila.overlay.tooltiprenderers.TTRenderString;
import mcp.mobius.waila.api.IWailaTooltipRenderer;
import mcp.mobius.waila.overlay.tooltiprenderers.TTRenderIcon;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import mcp.mobius.waila.api.SpecialChars;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import mcp.mobius.waila.api.event.WailaTooltipEvent;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import mcp.mobius.waila.api.impl.ConfigHandler;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import net.minecraft.item.ItemStack;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Tooltip
{
    public static int TabSpacing;
    public static int IconSize;
    List<String> textData;
    ArrayList<ArrayList<String>> lines;
    ArrayList<ArrayList<Integer>> sizes;
    ArrayList<Integer> columnsWidth;
    ArrayList<Integer> columnsPos;
    ArrayList<Renderable> additionalHeights;
    ArrayList<Renderable> elements;
    ArrayList<Renderable> elements2nd;
    int w;
    int h;
    int x;
    int y;
    int ty;
    int offsetX;
    int maxStringW;
    Point pos;
    ItemStack stack;
    IWailaCommonAccessor accessor;
    private boolean hasIcon;
    
    public Tooltip(final List<String> textData, final ItemStack stack) {
        this(textData, ConfigHandler.instance().showItem());
        this.stack = stack;
    }
    
    public Tooltip(final List<String> textData, final boolean hasIcon) {
        this.textData = new ArrayList<String>();
        this.lines = new ArrayList<ArrayList<String>>();
        this.sizes = new ArrayList<ArrayList<Integer>>();
        this.columnsWidth = new ArrayList<Integer>();
        this.columnsPos = new ArrayList<Integer>();
        this.additionalHeights = new ArrayList<Renderable>();
        this.elements = new ArrayList<Renderable>();
        this.elements2nd = new ArrayList<Renderable>();
        this.accessor = DataAccessorCommon.instance;
        this.hasIcon = false;
        final WailaTooltipEvent event = new WailaTooltipEvent(textData, this.accessor);
        MinecraftForge.EVENT_BUS.post((Event)event);
        this.textData = event.getCurrentTip();
        this.computeSizes();
        this.computeRenderables();
        this.computePositionAndSize(hasIcon);
    }
    
    private void computeSizes() {
        this.columnsWidth.add(0);
        this.columnsPos.add(0);
        for (final String s : this.textData) {
            final ArrayList<String> line = new ArrayList<String>(Arrays.asList(SpecialChars.patternTab.split(s)));
            final ArrayList<Integer> size = new ArrayList<Integer>();
            for (final String ss : line) {
                size.add(DisplayUtil.getDisplayWidth(ss));
            }
            if (line.size() > 1) {
                while (this.columnsWidth.size() < line.size()) {
                    this.columnsWidth.add(0);
                    this.columnsPos.add(0);
                }
                for (int i = 0; i < line.size(); ++i) {
                    this.columnsWidth.set(i, Math.max(this.columnsWidth.get(i), size.get(i)));
                }
            }
            this.maxStringW = Math.max(this.maxStringW, DisplayUtil.getDisplayWidth(s));
            this.lines.add(line);
            this.sizes.add(size);
        }
        if (this.columnsWidth.size() == 1) {
            this.columnsWidth.set(0, this.maxStringW);
        }
        for (int j = 1; j < this.columnsWidth.size(); ++j) {
            this.columnsPos.set(j, this.columnsWidth.get(j - 1) + this.columnsPos.get(j - 1) + Tooltip.TabSpacing);
        }
    }
    
    private void computeRenderables() {
        int offsetY = 0;
        for (final ArrayList<String> line1 : this.lines) {
            int maxHeight = 0;
            for (int c = 0; c < line1.size(); ++c) {
                this.offsetX = this.columnsPos.get(c);
                final String currentLine = line1.get(c);
                final String[] split;
                final String[] lines = split = currentLine.split(SpecialChars.WailaSplitter);
                for (final String line2 : split) {
                    Renderable renderable = null;
                    final Matcher renderMatcher = SpecialChars.patternRender.matcher(line2);
                    final Matcher iconMatcher = SpecialChars.patternIcon.matcher(line2);
                    if (renderMatcher.find()) {
                        final String renderName = renderMatcher.group("name");
                        final IWailaTooltipRenderer renderer = ModuleRegistrar.instance().getTooltipRenderer(renderName);
                        if (renderer != null) {
                            renderable = new Renderable(renderer, new Point(this.offsetX, offsetY), renderMatcher.group("args").split("\\+,"));
                            this.elements2nd.add(renderable);
                            this.additionalHeights.add(renderable);
                        }
                    }
                    else if (iconMatcher.find()) {
                        renderable = new Renderable(new TTRenderIcon(iconMatcher.group("type")), new Point(this.offsetX, offsetY));
                        this.elements2nd.add(renderable);
                        this.additionalHeights.add(renderable);
                    }
                    else {
                        if (line2.startsWith(SpecialChars.ALIGNRIGHT)) {
                            this.offsetX += this.columnsWidth.get(c) - DisplayUtil.getDisplayWidth(line2);
                        }
                        if (line2.startsWith(SpecialChars.ALIGNCENTER)) {
                            this.offsetX += (this.columnsWidth.get(c) - DisplayUtil.getDisplayWidth(line2)) / 2;
                        }
                        renderable = new Renderable(new TTRenderString(DisplayUtil.stripWailaSymbols(line2)), new Point(this.offsetX, offsetY));
                        this.elements.add(renderable);
                    }
                    if (renderable != null) {
                        this.offsetX += renderable.getSize(this.accessor).width;
                        maxHeight = Math.max(maxHeight, renderable.getSize(this.accessor).height + 2);
                    }
                }
            }
            offsetY += maxHeight;
        }
    }
    
    private int getRenderableTotalHeight() {
        int result = 0;
        for (final Renderable r : this.elements) {
            result = Math.max(r.getPos().y + r.getSize(this.accessor).height + 2, result);
        }
        for (final Renderable r : this.additionalHeights) {
            result = Math.max(r.getPos().y + r.getSize(this.accessor).height + 2, result);
        }
        return result;
    }
    
    private void computePositionAndSize(final boolean hasIcon) {
        this.pos = new Point(ConfigHandler.instance().getConfig("general", "waila.cfg.posx", 0), ConfigHandler.instance().getConfig("general", "waila.cfg.posy", 0));
        this.hasIcon = hasIcon;
        final int paddingW = hasIcon ? 29 : 13;
        final int paddingH = hasIcon ? 24 : 0;
        this.offsetX = (hasIcon ? 24 : 6);
        this.w = this.maxStringW + paddingW;
        this.h = Math.max(paddingH, this.getRenderableTotalHeight() + 8);
        final ScaledResolution resolution = new ScaledResolution(Minecraft.func_71410_x());
        this.x = ((int)(resolution.func_78326_a() / OverlayConfig.scale) - this.w - 1) * this.pos.x / 10000;
        this.y = ((int)(resolution.func_78328_b() / OverlayConfig.scale) - this.h - 1) * this.pos.y / 10000;
        this.ty = (this.h - this.getRenderableTotalHeight()) / 2 + 1;
    }
    
    public void draw() {
        for (final Renderable r : this.elements) {
            r.draw(this.accessor, this.x + this.offsetX, this.y + this.ty);
        }
    }
    
    public void draw2nd() {
        for (final Renderable r : this.elements2nd) {
            r.draw(this.accessor, this.x + this.offsetX, this.y + this.ty);
        }
    }
    
    public boolean hasIcon() {
        return this.hasIcon && ConfigHandler.instance().showItem();
    }
    
    static {
        Tooltip.TabSpacing = 8;
        Tooltip.IconSize = 8;
    }
    
    private class Renderable
    {
        final IWailaTooltipRenderer renderer;
        final Point pos;
        final String[] params;
        
        public Renderable(final IWailaTooltipRenderer renderer, final Point pos, final String[] params) {
            this.renderer = renderer;
            this.pos = pos;
            this.params = params;
        }
        
        public Renderable(final Tooltip tooltip, final IWailaTooltipRenderer renderer, final Point pos) {
            this(tooltip, renderer, pos, new String[0]);
        }
        
        public Point getPos() {
            return this.pos;
        }
        
        public Dimension getSize(final IWailaCommonAccessor accessor) {
            Dimension dim = new Dimension(0, 0);
            try {
                dim = this.renderer.getSize(this.params, accessor);
            }
            catch (final Throwable e) {
                WailaExceptionHandler.handleErr(e, this.renderer.getClass().getName() + ".getSize()", null);
            }
            return dim;
        }
        
        public void draw(final IWailaCommonAccessor accessor, final int x, final int y) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(x + this.pos.x), (float)(y + this.pos.y), 0.0f);
            try {
                this.renderer.draw(this.params, accessor);
            }
            catch (final Throwable e) {
                WailaExceptionHandler.handleErr(e, this.renderer.getClass().getName() + ".draw()", null);
            }
            GlStateManager.func_179121_F();
        }
        
        @Override
        public String toString() {
            return String.format("Renderable@[%d,%d] | %s", this.pos.x, this.pos.y, this.renderer);
        }
    }
}

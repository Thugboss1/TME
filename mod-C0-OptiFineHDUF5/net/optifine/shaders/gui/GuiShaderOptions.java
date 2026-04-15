// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders.gui;

import java.util.Iterator;
import net.optifine.shaders.config.ShaderOptionProfile;
import net.optifine.Lang;
import net.optifine.shaders.config.ShaderOptionScreen;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.Shaders;
import net.optifine.gui.TooltipProvider;
import net.optifine.gui.TooltipProviderShaderOptions;
import net.optifine.gui.TooltipManager;
import net.optifine.gui.GuiScreenOF;

public class GuiShaderOptions extends GuiScreenOF
{
    private blk prevScreen;
    protected String title;
    private bid settings;
    private TooltipManager tooltipManager;
    private String screenName;
    private String screenText;
    private boolean changed;
    public static final String OPTION_PROFILE = "<profile>";
    public static final String OPTION_EMPTY = "<empty>";
    public static final String OPTION_REST = "*";
    
    public GuiShaderOptions(final blk guiscreen, final bid gamesettings) {
        this.tooltipManager = new TooltipManager(this, new TooltipProviderShaderOptions());
        this.screenName = null;
        this.screenText = null;
        this.changed = false;
        this.title = "Shader Options";
        this.prevScreen = guiscreen;
        this.settings = gamesettings;
    }
    
    public GuiShaderOptions(final blk guiscreen, final bid gamesettings, final String screenName) {
        this(guiscreen, gamesettings);
        this.screenName = screenName;
        if (screenName != null) {
            this.screenText = Shaders.translate("screen." + screenName, screenName);
        }
    }
    
    public void b() {
        this.title = cey.a("of.options.shaderOptionsTitle", new Object[0]);
        final int baseId = 100;
        int baseX = 0;
        final int baseY = 30;
        final int stepY = 20;
        final int btnWidth = 120;
        final int btnHeight = 20;
        int columns = Shaders.getShaderPackColumns(this.screenName, 2);
        final ShaderOption[] ops = Shaders.getShaderPackOptions(this.screenName);
        if (ops != null) {
            final int colsMin = rk.f(ops.length / 9.0);
            if (columns < colsMin) {
                columns = colsMin;
            }
            for (int i = 0; i < ops.length; ++i) {
                final ShaderOption so = ops[i];
                if (so != null) {
                    if (so.isVisible()) {
                        final int col = i % columns;
                        final int row = i / columns;
                        final int colWidth = Math.min(this.l / columns, 200);
                        baseX = (this.l - colWidth * columns) / 2;
                        final int x = col * colWidth + 5 + baseX;
                        final int y = baseY + row * stepY;
                        final int w = colWidth - 10;
                        final int h = btnHeight;
                        final String text = getButtonText(so, w);
                        GuiButtonShaderOption btn;
                        if (Shaders.isShaderPackOptionSlider(so.getName())) {
                            btn = new GuiSliderShaderOption(baseId + i, x, y, w, h, so, text);
                        }
                        else {
                            btn = new GuiButtonShaderOption(baseId + i, x, y, w, h, so, text);
                        }
                        btn.l = so.isEnabled();
                        this.n.add(btn);
                    }
                }
            }
        }
        this.n.add(new bja(201, this.l / 2 - btnWidth - 20, this.m / 6 + 168 + 11, btnWidth, btnHeight, cey.a("controls.reset", new Object[0])));
        this.n.add(new bja(200, this.l / 2 + 20, this.m / 6 + 168 + 11, btnWidth, btnHeight, cey.a("gui.done", new Object[0])));
    }
    
    public static String getButtonText(final ShaderOption so, final int btnWidth) {
        String labelName = so.getNameText();
        if (so instanceof ShaderOptionScreen) {
            final ShaderOptionScreen soScr = (ShaderOptionScreen)so;
            return labelName + "...";
        }
        final bip fr = Config.getMinecraft().k;
        for (int lenSuffix = fr.a(": " + Lang.getOff()) + 5; fr.a(labelName) + lenSuffix >= btnWidth && labelName.length() > 0; labelName = labelName.substring(0, labelName.length() - 1)) {}
        final String col = so.isChanged() ? so.getValueColor(so.getValue()) : "";
        final String labelValue = so.getValueText(so.getValue());
        return labelName + ": " + col + labelValue;
    }
    
    protected void a(final bja guibutton) {
        if (!guibutton.l) {
            return;
        }
        if (guibutton.k < 200 && guibutton instanceof GuiButtonShaderOption) {
            final GuiButtonShaderOption btnSo = (GuiButtonShaderOption)guibutton;
            final ShaderOption so = btnSo.getShaderOption();
            if (so instanceof ShaderOptionScreen) {
                final String screenName = so.getName();
                final GuiShaderOptions scr = new GuiShaderOptions(this, this.settings, screenName);
                this.j.a((blk)scr);
                return;
            }
            if (s()) {
                so.resetValue();
            }
            else if (btnSo.isSwitchable()) {
                so.nextValue();
            }
            this.updateAllButtons();
            this.changed = true;
        }
        if (guibutton.k == 201) {
            final ShaderOption[] opts = Shaders.getChangedOptions(Shaders.getShaderPackOptions());
            for (int i = 0; i < opts.length; ++i) {
                final ShaderOption opt = opts[i];
                opt.resetValue();
                this.changed = true;
            }
            this.updateAllButtons();
        }
        if (guibutton.k == 200) {
            if (this.changed) {
                Shaders.saveShaderPackOptions();
                this.changed = false;
                Shaders.uninit();
            }
            this.j.a(this.prevScreen);
        }
    }
    
    @Override
    protected void actionPerformedRightClick(final bja btn) {
        if (btn instanceof GuiButtonShaderOption) {
            final GuiButtonShaderOption btnSo = (GuiButtonShaderOption)btn;
            final ShaderOption so = btnSo.getShaderOption();
            if (s()) {
                so.resetValue();
            }
            else if (btnSo.isSwitchable()) {
                so.prevValue();
            }
            this.updateAllButtons();
            this.changed = true;
        }
    }
    
    public void m() {
        super.m();
        if (this.changed) {
            Shaders.saveShaderPackOptions();
            this.changed = false;
            Shaders.uninit();
        }
    }
    
    private void updateAllButtons() {
        for (final bja btn : this.n) {
            if (btn instanceof GuiButtonShaderOption) {
                final GuiButtonShaderOption gbso = (GuiButtonShaderOption)btn;
                final ShaderOption opt = gbso.getShaderOption();
                if (opt instanceof ShaderOptionProfile) {
                    final ShaderOptionProfile optProf = (ShaderOptionProfile)opt;
                    optProf.updateProfile();
                }
                gbso.j = getButtonText(opt, gbso.b());
                gbso.valueChanged();
            }
        }
    }
    
    public void a(final int x, final int y, final float f) {
        this.c();
        if (this.screenText != null) {
            this.a(this.q, this.screenText, this.l / 2, 15, 16777215);
        }
        else {
            this.a(this.q, this.title, this.l / 2, 15, 16777215);
        }
        super.a(x, y, f);
        this.tooltipManager.drawTooltips(x, y, this.n);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

public class GuiOtherSettingsOF extends blk implements bkp
{
    private blk prevScreen;
    protected String title;
    private bid settings;
    private static bid.a[] enumOptions;
    private TooltipManager tooltipManager;
    
    public GuiOtherSettingsOF(final blk guiscreen, final bid gamesettings) {
        this.tooltipManager = new TooltipManager(this, new TooltipProviderOptions());
        this.prevScreen = guiscreen;
        this.settings = gamesettings;
    }
    
    public void b() {
        this.title = cey.a("of.options.otherTitle", new Object[0]);
        this.n.clear();
        for (int i = 0; i < GuiOtherSettingsOF.enumOptions.length; ++i) {
            final bid.a enumoptions = GuiOtherSettingsOF.enumOptions[i];
            final int x = this.l / 2 - 155 + i % 2 * 160;
            final int y = this.m / 6 + 21 * (i / 2) - 12;
            if (!enumoptions.a()) {
                this.n.add(new GuiOptionButtonOF(enumoptions.c(), x, y, enumoptions, this.settings.c(enumoptions)));
            }
            else {
                this.n.add(new GuiOptionSliderOF(enumoptions.c(), x, y, enumoptions));
            }
        }
        this.n.add(new bja(210, this.l / 2 - 100, this.m / 6 + 168 + 11 - 44, cey.a("of.options.other.reset", new Object[0])));
        this.n.add(new bja(200, this.l / 2 - 100, this.m / 6 + 168 + 11, cey.a("gui.done", new Object[0])));
    }
    
    protected void a(final bja guibutton) {
        if (!guibutton.l) {
            return;
        }
        if (guibutton.k < 200 && guibutton instanceof bjn) {
            this.settings.a(((bjn)guibutton).c(), 1);
            guibutton.j = this.settings.c(bid.a.a(guibutton.k));
        }
        if (guibutton.k == 200) {
            this.j.t.b();
            this.j.a(this.prevScreen);
        }
        if (guibutton.k == 210) {
            this.j.t.b();
            final bkq guiyesno = new bkq((bkp)this, cey.a("of.message.other.reset", new Object[0]), "", 9999);
            this.j.a((blk)guiyesno);
        }
    }
    
    public void a(final boolean flag, final int i) {
        if (flag) {
            this.j.t.resetSettings();
        }
        this.j.a((blk)this);
    }
    
    public void a(final int x, final int y, final float f) {
        this.c();
        this.a(this.q, this.title, this.l / 2, 15, 16777215);
        super.a(x, y, f);
        this.tooltipManager.drawTooltips(x, y, this.n);
    }
    
    static {
        GuiOtherSettingsOF.enumOptions = new bid.a[] { bid.a.LAGOMETER, bid.a.PROFILER, bid.a.SHOW_FPS, bid.a.ADVANCED_TOOLTIPS, bid.a.WEATHER, bid.a.TIME, bid.a.v, bid.a.FULLSCREEN_MODE, bid.a.h, bid.a.AUTOSAVE_TICKS, bid.a.SCREENSHOT_SIZE, bid.a.SHOW_GL_ERRORS };
    }
}

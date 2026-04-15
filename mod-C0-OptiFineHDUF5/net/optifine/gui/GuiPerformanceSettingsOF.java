// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

public class GuiPerformanceSettingsOF extends blk
{
    private blk prevScreen;
    protected String title;
    private bid settings;
    private static bid.a[] enumOptions;
    private TooltipManager tooltipManager;
    
    public GuiPerformanceSettingsOF(final blk guiscreen, final bid gamesettings) {
        this.tooltipManager = new TooltipManager(this, new TooltipProviderOptions());
        this.prevScreen = guiscreen;
        this.settings = gamesettings;
    }
    
    public void b() {
        this.title = cey.a("of.options.performanceTitle", new Object[0]);
        this.n.clear();
        for (int i = 0; i < GuiPerformanceSettingsOF.enumOptions.length; ++i) {
            final bid.a enumoptions = GuiPerformanceSettingsOF.enumOptions[i];
            final int x = this.l / 2 - 155 + i % 2 * 160;
            final int y = this.m / 6 + 21 * (i / 2) - 12;
            if (!enumoptions.a()) {
                this.n.add(new GuiOptionButtonOF(enumoptions.c(), x, y, enumoptions, this.settings.c(enumoptions)));
            }
            else {
                this.n.add(new GuiOptionSliderOF(enumoptions.c(), x, y, enumoptions));
            }
        }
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
    }
    
    public void a(final int x, final int y, final float f) {
        this.c();
        this.a(this.q, this.title, this.l / 2, 15, 16777215);
        super.a(x, y, f);
        this.tooltipManager.drawTooltips(x, y, this.n);
    }
    
    static {
        GuiPerformanceSettingsOF.enumOptions = new bid.a[] { bid.a.SMOOTH_FPS, bid.a.SMOOTH_WORLD, bid.a.FAST_RENDER, bid.a.FAST_MATH, bid.a.CHUNK_UPDATES, bid.a.CHUNK_UPDATES_DYNAMIC, bid.a.RENDER_REGIONS, bid.a.LAZY_CHUNK_LOADING, bid.a.SMART_ANIMATIONS };
    }
}

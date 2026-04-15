// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

public class GuiDetailSettingsOF extends blk
{
    private blk prevScreen;
    protected String title;
    private bid settings;
    private static bid.a[] enumOptions;
    private TooltipManager tooltipManager;
    
    public GuiDetailSettingsOF(final blk guiscreen, final bid gamesettings) {
        this.tooltipManager = new TooltipManager(this, new TooltipProviderOptions());
        this.prevScreen = guiscreen;
        this.settings = gamesettings;
    }
    
    public void b() {
        this.title = cey.a("of.options.detailsTitle", new Object[0]);
        this.n.clear();
        for (int i = 0; i < GuiDetailSettingsOF.enumOptions.length; ++i) {
            final bid.a opt = GuiDetailSettingsOF.enumOptions[i];
            final int x = this.l / 2 - 155 + i % 2 * 160;
            final int y = this.m / 6 + 21 * (i / 2) - 12;
            if (!opt.a()) {
                this.n.add(new GuiOptionButtonOF(opt.c(), x, y, opt, this.settings.c(opt)));
            }
            else {
                this.n.add(new GuiOptionSliderOF(opt.c(), x, y, opt));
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
        GuiDetailSettingsOF.enumOptions = new bid.a[] { bid.a.CLOUDS, bid.a.CLOUD_HEIGHT, bid.a.TREES, bid.a.RAIN, bid.a.SKY, bid.a.STARS, bid.a.SUN_MOON, bid.a.SHOW_CAPES, bid.a.FOG_FANCY, bid.a.FOG_START, bid.a.TRANSLUCENT_BLOCKS, bid.a.HELD_ITEM_TOOLTIPS, bid.a.DROPPED_ITEMS, bid.a.G, bid.a.VIGNETTE, bid.a.ALTERNATE_BLOCKS, bid.a.SWAMP_COLORS, bid.a.SMOOTH_BIOMES };
    }
}

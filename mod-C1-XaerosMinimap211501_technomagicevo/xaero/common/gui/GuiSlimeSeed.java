// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import org.apache.commons.lang3.StringUtils;
import java.io.IOException;
import org.lwjgl.input.Keyboard;
import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiTextField;

public class GuiSlimeSeed extends GuiSettings
{
    public GuiTextField seedTextField;
    private final String fullWorldID;
    
    public GuiSlimeSeed(final IXaeroMinimap modMain, final WaypointsManager waypointsManager, final GuiScreen parent, final GuiScreen escape) {
        super(modMain, I18n.func_135052_a("gui.xaero_slime_chunks", new Object[0]), parent, escape);
        this.entries = GuiSettings.entriesFromOptions(new ModOptions[] { ModOptions.SLIME_CHUNKS, ModOptions.OPEN_SLIME_SETTINGS });
        this.fullWorldID = waypointsManager.getCurrentContainerAndWorldID();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.screenTitle = I18n.func_135052_a("gui.xaero_slime_chunks", new Object[0]);
        (this.seedTextField = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 2 - 100, this.field_146295_m / 7 + 68, 200, 20)).func_146180_a("" + ((this.modMain.getSettings().getSlimeChunksSeed(this.fullWorldID) == null) ? "" : this.modMain.getSettings().getSlimeChunksSeed(this.fullWorldID)));
        Keyboard.enableRepeatEvents(true);
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partial) {
        super.func_73863_a(mouseX, mouseY, partial);
        this.seedTextField.func_146194_f();
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_used_seed", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 7 + 55, 16777215);
    }
    
    @Override
    public void func_73876_c() {
        this.seedTextField.func_146178_a();
    }
    
    @Override
    public void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        this.seedTextField.func_146192_a(par1, par2, par3);
    }
    
    @Override
    public void func_73869_a(final char par1, final int par2) throws IOException {
        if (this.seedTextField.func_146206_l()) {
            this.seedTextField.func_146201_a(par1, par2);
        }
        if (par2 == 28) {
            this.goBack();
        }
        final String s = this.seedTextField.func_146179_b();
        if (!StringUtils.isEmpty((CharSequence)s)) {
            try {
                final long j = Long.parseLong(s);
                this.modMain.getSettings().setSlimeChunksSeed(j, this.fullWorldID);
            }
            catch (final NumberFormatException numberformatexception) {
                this.modMain.getSettings().setSlimeChunksSeed(s.hashCode(), this.fullWorldID);
            }
        }
        this.modMain.getSettings().saveSettings();
        super.func_73869_a(par1, par2);
    }
}

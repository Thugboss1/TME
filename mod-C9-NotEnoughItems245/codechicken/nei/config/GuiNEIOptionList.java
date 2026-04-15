// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.nei.util.LogHelper;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import codechicken.lib.gui.GuiWidget;
import net.minecraft.client.gui.GuiScreen;
import codechicken.lib.gui.GuiCCButton;
import net.minecraft.client.gui.GuiYesNoCallback;

public class GuiNEIOptionList extends GuiOptionList implements GuiYesNoCallback
{
    private GuiCCButton patreonButton;
    
    public GuiNEIOptionList(final GuiScreen parent, final OptionList optionList, final boolean world) {
        super(parent, optionList, world);
    }
    
    @Override
    public void resize() {
        super.resize();
        this.patreonButton.x = this.field_146294_l - 73;
        this.patreonButton.y = this.field_146295_m - 23;
    }
    
    @Override
    public void addWidgets() {
        super.addWidgets();
        this.add((GuiWidget)(this.patreonButton = new PatreonButton(0, 0, 70, 20).setActionCommand("patreon")));
    }
    
    @Override
    public void actionPerformed(final String ident, final Object... params) {
        if (ident.equals("patreon")) {
            final GuiConfirmOpenLink gui = new GuiConfirmOpenLink((GuiYesNoCallback)this, "patreon.com/cb", 0, true);
            gui.func_146358_g();
            this.field_146297_k.func_147108_a((GuiScreen)gui);
        }
        else {
            super.actionPerformed(ident, params);
        }
    }
    
    public void func_73878_a(final boolean yes, final int id) {
        if (yes && id == 0) {
            try {
                Desktop.getDesktop().browse(new URI("http://patreon.com/cb"));
            }
            catch (final Exception e) {
                LogHelper.errorError("Failed to open patreon page", e);
            }
        }
        this.field_146297_k.func_147108_a((GuiScreen)this);
    }
}

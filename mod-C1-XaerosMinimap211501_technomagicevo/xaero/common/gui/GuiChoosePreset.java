// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import java.util.Iterator;
import xaero.common.interfaces.Preset;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiChoosePreset extends ScreenBase
{
    protected String screenTitle;
    
    public GuiChoosePreset(final IXaeroMinimap modMain, final GuiScreen par1GuiScreen, final GuiScreen escape) {
        super(modMain, par1GuiScreen, escape);
    }
    
    @Override
    public void func_73866_w_() {
        this.screenTitle = I18n.func_135052_a("gui.xaero_choose_a_preset", new Object[0]);
        this.modMain.getInterfaces().setSelectedId(-1);
        this.modMain.getInterfaces().setDraggingId(-1);
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButton(200, this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        final Iterator<Preset> iterator = this.modMain.getInterfaces().getPresetsIterator();
        int i = 0;
        while (iterator.hasNext()) {
            final Preset var7 = iterator.next();
            this.field_146292_n.add(new MySmallButton(i, this.field_146294_l / 2 - 155 + i % 2 * 160, this.field_146295_m / 7 + 24 * (i >> 1), var7.getName()));
            ++i;
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146124_l) {
            final int var2 = this.field_146297_k.field_71474_y.field_74335_Z;
            if (par1GuiButton.field_146127_k < 100 && par1GuiButton instanceof MySmallButton) {
                ((GuiEditMode)this.parent).applyPreset(par1GuiButton.field_146127_k);
                this.goBack();
            }
            if (par1GuiButton.field_146127_k == 200) {
                this.goBack();
            }
            if (this.field_146297_k.field_71474_y.field_74335_Z != var2) {
                final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
                final int var4 = var3.func_78326_a();
                final int var5 = var3.func_78328_b();
                this.func_146280_a(this.field_146297_k, var4, var5);
            }
        }
    }
    
    public List getButtons() {
        return this.field_146292_n;
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 20, 16777215);
        super.func_73863_a(par1, par2, par3);
    }
}

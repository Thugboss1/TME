// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.interfaces.InterfaceManager;
import java.util.Iterator;
import xaero.common.interfaces.Interface;
import net.minecraft.client.Minecraft;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.settings.ModOptions;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiEditMode extends ScreenBase
{
    protected String screenTitle;
    private String message;
    private boolean instructions;
    
    public GuiEditMode(final IXaeroMinimap modMain, final GuiScreen par1GuiScreen, final GuiScreen escScreen, final String message, final boolean instructions) {
        super(modMain, par1GuiScreen, escScreen);
        this.message = message;
        this.instructions = instructions;
    }
    
    @Override
    public void func_73866_w_() {
        this.screenTitle = I18n.func_135052_a("gui.xaero_edit_mode", new Object[0]);
        this.modMain.getInterfaces().setSelectedId(-1);
        this.modMain.getInterfaces().setDraggingId(-1);
        this.field_146292_n.clear();
        this.field_146292_n.add(new MySmallButton(200, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 143, I18n.func_135052_a("gui.xaero_confirm", new Object[0])));
        this.field_146292_n.add(new MySmallButton(202, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 143, I18n.func_135052_a("gui.xaero_choose_a_preset", new Object[0])));
        if (this.instructions) {
            this.field_146292_n.add(new MySmallButton(201, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
            this.field_146292_n.add(new MySmallButton(203, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_instructions", new Object[0])));
        }
        else {
            this.field_146292_n.add(new GuiButton(201, this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146124_l) {
            final int var2 = this.field_146297_k.field_71474_y.field_74335_Z;
            if (par1GuiButton.field_146127_k < 100 && par1GuiButton instanceof MySmallButton) {
                try {
                    this.modMain.getSettings().setOptionValue(((MySmallButton)par1GuiButton).returnModOptions(), 1);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                par1GuiButton.field_146126_j = this.modMain.getSettings().getKeyBinding(ModOptions.getModOptions(par1GuiButton.field_146127_k));
            }
            if (par1GuiButton.field_146127_k == 200) {
                try {
                    this.confirm();
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                this.goBack();
            }
            if (par1GuiButton.field_146127_k == 201) {
                cancel(this.modMain.getInterfaces());
                this.goBack();
            }
            if (par1GuiButton.field_146127_k == 202) {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiChoosePreset(this.modMain, this, this.escape));
            }
            if (par1GuiButton.field_146127_k == 203) {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiInstructions(this.modMain, this, this.escape));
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
        if (this.modMain.getInterfaces().getDraggingId() == -1) {
            if (this.field_146297_k.field_71439_g == null) {
                this.func_146276_q_();
                this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_not_ingame", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 6 + 128, 16777215);
            }
            else {
                this.func_73732_a(this.field_146289_q, I18n.func_135052_a(this.message, new Object[0]), this.field_146294_l / 2, this.field_146295_m / 6 + 128, 16777215);
            }
            super.func_73863_a(par1, par2, par3);
        }
        if (this.field_146297_k.field_71439_g != null) {
            final ScaledResolution scaledresolution = new ScaledResolution(Minecraft.func_71410_x());
            final int width = scaledresolution.func_78326_a();
            final int height = scaledresolution.func_78328_b();
            final int scale = scaledresolution.func_78325_e();
            this.modMain.getInterfaceRenderer().renderBoxes(par1, par2, width, height, scale);
        }
    }
    
    public void confirm() {
        final Iterator<Interface> iter = this.modMain.getInterfaces().getInterfaceIterator();
        while (iter.hasNext()) {
            iter.next().backup();
        }
    }
    
    public static void cancel(final InterfaceManager interfaces) {
        final Iterator<Interface> iter = interfaces.getInterfaceIterator();
        while (iter.hasNext()) {
            iter.next().restore();
        }
    }
    
    public void applyPreset(final int id) {
        final Iterator<Interface> iter = this.modMain.getInterfaces().getInterfaceIterator();
        this.modMain.getInterfaces().setActionTimer(10);
        while (iter.hasNext()) {
            iter.next().applyPreset(this.modMain.getInterfaces().getPreset(id));
        }
    }
}

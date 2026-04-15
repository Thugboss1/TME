// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiButton;
import java.io.IOException;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiTextField;

public class GuiDefaultTpCommand extends ScreenBase
{
    public String screenTitle;
    private MySmallButton confirmButton;
    private GuiTextField commandTextField;
    private String command;
    
    public GuiDefaultTpCommand(final IXaeroMinimap modMain, final GuiScreen parent, final GuiScreen escape) {
        super(modMain, parent, escape);
    }
    
    @Override
    public void func_73866_w_() {
        this.field_146292_n.clear();
        this.field_146292_n.add(this.confirmButton = new MySmallButton(200, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_confirm", new Object[0])));
        this.field_146292_n.add(new MySmallButton(201, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        this.screenTitle = I18n.func_135052_a("gui.xaero_teleport_default_command", new Object[0]);
        this.commandTextField = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 2 - 100, this.field_146295_m / 7 + 68, 200, 20);
        if (this.command == null) {
            this.command = this.modMain.getSettings().waypointTPCommand;
        }
        this.commandTextField.func_146180_a(this.command);
        Keyboard.enableRepeatEvents(true);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partial) {
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 20, 16777215);
        super.func_73863_a(mouseX, mouseY, partial);
        this.commandTextField.func_146194_f();
    }
    
    public void func_73876_c() {
        this.commandTextField.func_146178_a();
        this.command = this.commandTextField.func_146179_b();
        this.confirmButton.field_146124_l = (this.command != null && this.command.length() > 0);
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        this.commandTextField.func_146192_a(par1, par2, par3);
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (this.commandTextField.func_146206_l()) {
            this.commandTextField.func_146201_a(par1, par2);
        }
        if (par2 == 28) {
            this.func_146284_a(this.field_146292_n.get(0));
        }
        super.func_73869_a(par1, par2);
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) throws IOException {
        if (par1GuiButton.field_146124_l) {
            if (par1GuiButton.field_146127_k == 200) {
                this.modMain.getSettings().waypointTPCommand = this.command;
                this.modMain.getSettings().saveSettings();
            }
            this.goBack();
        }
        super.func_146284_a(par1GuiButton);
    }
}

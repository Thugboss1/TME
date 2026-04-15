// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import org.lwjgl.input.Keyboard;
import xaero.common.settings.ModSettings;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import xaero.common.minimap.waypoints.WaypointWorld;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.minimap.waypoints.WaypointWorldRootContainer;
import net.minecraft.client.gui.GuiTextField;

public class GuiWorldTpCommand extends ScreenBase
{
    public String screenTitle;
    private MySmallButton confirmButton;
    private GuiTextField commandTextField;
    private boolean usingDefault;
    private String command;
    private WaypointWorldRootContainer rootContainer;
    
    public GuiWorldTpCommand(final IXaeroMinimap modMain, final GuiScreen parent, final GuiScreen escape, final WaypointWorld waypointWorld) {
        super(modMain, parent, escape);
        this.rootContainer = waypointWorld.getContainer().getRootContainer();
        this.command = ((this.rootContainer.getTeleportCommand() == null) ? modMain.getSettings().waypointTPCommand : this.rootContainer.getTeleportCommand());
        this.usingDefault = this.rootContainer.isUsingDefaultTeleportCommand();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.screenTitle = I18n.func_135052_a("gui.xaero_world_teleport_command", new Object[0]);
        this.parent.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        (this.commandTextField = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 2 - 100, this.field_146295_m / 7 + 68, 200, 20) {
            public void func_146191_b(final String textToWrite) {
                if (!GuiWorldTpCommand.this.usingDefault) {
                    super.func_146191_b(textToWrite);
                }
            }
            
            public boolean func_146192_a(final int p_mouseClicked_1_, final int p_mouseClicked_3_, final int p_mouseClicked_5_) {
                return !GuiWorldTpCommand.this.usingDefault && super.func_146192_a(p_mouseClicked_1_, p_mouseClicked_3_, p_mouseClicked_5_);
            }
        }).func_146180_a(this.command);
        this.func_189646_b((GuiButton)(this.confirmButton = new MySmallButton(200, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_confirm", new Object[0]))));
        this.func_189646_b((GuiButton)new MySmallButton(201, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        this.func_189646_b((GuiButton)new MySmallButton(202, this.field_146294_l / 2 - 75, this.field_146295_m / 7 + 28, I18n.func_135052_a("gui.xaero_use_default", new Object[0]) + ": " + ModSettings.getTranslation(this.usingDefault)));
        Keyboard.enableRepeatEvents(true);
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) throws IOException {
        if (par1GuiButton.field_146124_l) {
            if (par1GuiButton.field_146127_k == 200) {
                if (this.command.equals(this.modMain.getSettings().waypointTPCommand)) {
                    this.usingDefault = true;
                    this.command = null;
                }
                this.rootContainer.setUsingDefaultTeleportCommand(this.usingDefault);
                this.rootContainer.setTeleportCommand(this.command);
                this.rootContainer.saveConfig();
                this.goBack();
            }
            else if (par1GuiButton.field_146127_k == 201) {
                this.goBack();
            }
            else if (par1GuiButton.field_146127_k == 202) {
                this.usingDefault = !this.usingDefault;
                par1GuiButton.field_146126_j = I18n.func_135052_a("gui.xaero_use_default", new Object[0]) + ": " + ModSettings.getTranslation(this.usingDefault);
            }
        }
        super.func_146284_a(par1GuiButton);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partial) {
        if (this.parent instanceof GuiWaypointsOptions) {
            ((GuiWaypointsOptions)this.parent).parent.func_73863_a(0, 0, partial);
        }
        this.func_146276_q_();
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 20, 16777215);
        super.func_73863_a(mouseX, mouseY, partial);
        if (this.usingDefault) {
            this.commandTextField.func_146180_a("§8" + this.modMain.getSettings().waypointTPCommand);
        }
        this.commandTextField.func_146194_f();
        if (this.usingDefault) {
            this.commandTextField.func_146180_a(this.command);
        }
    }
    
    public void func_73876_c() {
        this.commandTextField.func_146178_a();
        this.command = this.commandTextField.func_146179_b();
        this.confirmButton.field_146124_l = (this.command != null && this.command.length() > 0);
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
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        this.commandTextField.func_146192_a(par1, par2, par3);
    }
}

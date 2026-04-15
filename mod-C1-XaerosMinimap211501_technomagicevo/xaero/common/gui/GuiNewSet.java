// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.ScaledResolution;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.gui.GuiTextField;

public class GuiNewSet extends ScreenBase
{
    protected String screenTitle;
    private GuiTextField nameTextField;
    private String nameText;
    private XaeroMinimapSession minimapSession;
    private WaypointsManager waypointsManager;
    private WaypointWorld waypointWorld;
    
    public GuiNewSet(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen par1GuiScreen, final WaypointWorld waypointWorld) {
        this(modMain, minimapSession, par1GuiScreen, null, waypointWorld);
    }
    
    public GuiNewSet(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen par1GuiScreen, final GuiScreen escapeScreen, final WaypointWorld waypointWorld) {
        super(modMain, par1GuiScreen, escapeScreen);
        this.nameText = "";
        this.minimapSession = minimapSession;
        this.waypointsManager = minimapSession.getWaypointsManager();
        this.waypointWorld = waypointWorld;
        this.canSkipWorldRender = true;
    }
    
    @Override
    public void func_73866_w_() {
        this.screenTitle = I18n.func_135052_a("gui.xaero_create_set", new Object[0]);
        this.field_146292_n.clear();
        this.field_146292_n.add(new MySmallButton(200, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_confirm", new Object[0])));
        this.field_146292_n.add(new MySmallButton(201, this.field_146294_l / 2 + 5, this.field_146295_m / 6 + 168, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        (this.nameTextField = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 2 - 100, 60, 200, 20)).func_146180_a(this.nameText);
        this.nameTextField.func_146195_b(true);
        Keyboard.enableRepeatEvents(true);
        this.updateConfirmButton();
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    private boolean canConfirm() {
        return this.nameTextField.func_146179_b().length() > 0 && this.waypointWorld.getSets().get(this.nameTextField.func_146179_b()) == null;
    }
    
    private void updateConfirmButton() {
        this.field_146292_n.get(0).field_146124_l = this.canConfirm();
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (this.nameTextField.func_146206_l()) {
            this.nameTextField.func_146201_a(par1, par2);
            this.nameTextField.func_146180_a(this.nameText = this.nameTextField.func_146179_b());
            this.updateConfirmButton();
        }
        if (par2 == 28 || par2 == 156) {
            this.func_146284_a(this.field_146292_n.get(0));
        }
        super.func_73869_a(par1, par2);
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        this.nameTextField.func_146192_a(par1, par2, par3);
    }
    
    public void func_73876_c() {
        this.nameTextField.func_146178_a();
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146124_l) {
            final int var2 = this.field_146297_k.field_71474_y.field_74335_Z;
            if (par1GuiButton.field_146127_k == 200 && this.canConfirm()) {
                final String setName = this.nameTextField.func_146179_b().replace(":", "§§");
                this.waypointWorld.setCurrent(setName);
                this.waypointWorld.addSet(setName);
                this.waypointsManager.updateWaypoints();
                try {
                    this.modMain.getSettings().saveWaypoints(this.waypointWorld);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                this.goBack();
            }
            if (par1GuiButton.field_146127_k == 201) {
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
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        this.renderEscapeScreen(par1, par2, par3);
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, this.screenTitle, this.field_146294_l / 2, 20, 16777215);
        this.nameTextField.func_146194_f();
        super.func_73863_a(par1, par2, par3);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.inventory.HunterBasicContainer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiHunterBasic extends GuiContainer
{
    private static final ResourceLocation guiTexture;
    private GuiButton buttonLevelup;
    private HunterBasicContainer container;
    private int missing;
    private int timer;
    
    public GuiHunterBasic(final EntityPlayer player) {
        super((Container)new HunterBasicContainer(player.field_71071_by));
        this.missing = 0;
        this.timer = 0;
        this.container = (HunterBasicContainer)this.field_147002_h;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        final String name = I18n.func_135052_a("text.vampirism.level_up", new Object[0]);
        this.field_146292_n.add(this.buttonLevelup = new GuiButton(1, i + 37, j + 55, 100, 20, name));
        this.buttonLevelup.field_146124_l = false;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.timer = (this.timer + 1) % 10;
        if (this.timer == 0) {
            this.missing = this.container.getMissingCount();
            this.buttonLevelup.field_146124_l = (this.missing == 0);
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == 1) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("bl", ""));
        }
        else {
            super.func_146284_a(button);
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiHunterBasic.guiTexture);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        String text = null;
        if (this.missing == 0) {
            text = UtilLib.translate("text.vampirism.basic_hunter.i_will_train_you");
        }
        else if (this.missing > 0) {
            text = UtilLib.translateFormatted("text.vampirism.basic_hunter.pay_n_vampire_blood_more", this.missing);
        }
        if (text != null) {
            this.field_146289_q.func_78279_b(text, 50, 12, 120, 0);
        }
    }
    
    static {
        guiTexture = new ResourceLocation("vampirism", "textures/gui/hunter_basic.png");
    }
}

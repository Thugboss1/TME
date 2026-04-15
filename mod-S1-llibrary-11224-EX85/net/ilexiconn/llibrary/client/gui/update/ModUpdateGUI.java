// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.update;

import net.minecraft.util.text.ITextComponent;
import org.lwjgl.opengl.GL11;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.io.IOException;
import java.net.URI;
import java.awt.Desktop;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import net.ilexiconn.llibrary.server.update.UpdateContainer;
import net.ilexiconn.llibrary.server.update.UpdateHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class ModUpdateGUI extends GuiScreen
{
    private GuiMainMenu parent;
    private ModUpdateListGUI modList;
    private ModUpdateEntryGUI modInfo;
    private int selected;
    private GuiButton buttonUpdate;
    private GuiButton buttonDone;
    
    public ModUpdateGUI(final GuiMainMenu parent) {
        this.selected = -1;
        this.parent = parent;
    }
    
    public ModUpdateListGUI getModList() {
        return this.modList;
    }
    
    public ModUpdateEntryGUI getModInfo() {
        return this.modInfo;
    }
    
    public void func_73866_w_() {
        int width = 0;
        for (final UpdateContainer mod : UpdateHandler.INSTANCE.getOutdatedModList()) {
            width = Math.max(width, this.field_146289_q.func_78256_a(mod.getModContainer().getName()) + 47);
            width = Math.max(width, this.field_146289_q.func_78256_a(mod.getModContainer().getVersion()) + 47);
        }
        width = Math.min(width, 150);
        this.modList = new ModUpdateListGUI(this, width);
        this.field_146292_n.add(this.buttonDone = new GuiButton(6, (this.modList.getRight() + this.field_146294_l) / 2 - 100, this.field_146295_m - 38, I18n.func_135052_a("gui.done", new Object[0])));
        this.field_146292_n.add(this.buttonUpdate = new GuiButton(20, 10, this.field_146295_m - 38, this.modList.getWidth(), 20, I18n.func_135052_a("gui.llibrary.update", new Object[0])));
        this.updateModInfo();
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146124_l) {
            switch (button.field_146127_k) {
                case 6: {
                    this.field_146297_k.func_147108_a((GuiScreen)this.parent);
                    return;
                }
                case 20: {
                    final Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
                    if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                        try {
                            desktop.browse(new URI(UpdateHandler.INSTANCE.getOutdatedModList().get(this.selected).getUpdateURL()));
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    break;
                }
            }
        }
        super.func_146284_a(button);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (UpdateHandler.INSTANCE.getOutdatedModList().isEmpty()) {
            this.func_146276_q_();
            final int i = this.field_146294_l / 2;
            final int j = this.field_146295_m / 2;
            this.buttonDone.field_146128_h = this.field_146294_l / 2 - 100;
            this.buttonDone.field_146129_i = this.field_146295_m - 38;
            this.field_146292_n.clear();
            this.field_146292_n.add(this.buttonDone);
            this.drawScaledString(I18n.func_135052_a("gui.llibrary.updated.1", new Object[0]), i, j - 40, 16777215, 2.0f);
            this.drawScaledString(I18n.func_135052_a("gui.llibrary.updated.2", new Object[0]), i, j - 15, 16777215, 1.0f);
        }
        else {
            this.modList.drawScreen(mouseX, mouseY, partialTicks);
            if (this.modInfo != null) {
                this.modInfo.drawScreen(mouseX, mouseY, partialTicks);
            }
            final int left = (this.field_146294_l - this.modList.getWidth() - 38) / 2 + this.modList.getWidth() + 30;
            this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.llibrary.update.title", new Object[0]), left, 16, 16777215);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public void selectModIndex(final int index) {
        if (this.selected != index) {
            this.selected = index;
            this.updateModInfo();
        }
    }
    
    public boolean modIndexSelected(final int index) {
        return this.selected == index;
    }
    
    private void updateModInfo() {
        this.buttonUpdate.field_146125_m = false;
        this.modInfo = null;
        if (this.selected == -1) {
            return;
        }
        final List<String> textList = new ArrayList<String>();
        this.buttonUpdate.field_146125_m = true;
        this.buttonUpdate.field_146124_l = true;
        this.buttonUpdate.field_146126_j = I18n.func_135052_a("gui.llibrary.update", new Object[0]);
        final UpdateContainer updateContainer = UpdateHandler.INSTANCE.getOutdatedModList().get(this.selected);
        textList.add(updateContainer.getModContainer().getName());
        textList.add(I18n.func_135052_a("gui.llibrary.currentVersion", new Object[0]) + String.format(": %s", updateContainer.getModContainer().getVersion()));
        textList.add(I18n.func_135052_a("gui.llibrary.latestVersion", new Object[0]) + String.format(": %s", updateContainer.getLatestVersion().getVersionString()));
        textList.add(null);
        Collections.addAll(textList, UpdateHandler.INSTANCE.getChangelog(updateContainer, updateContainer.getLatestVersion()));
        this.modInfo = new ModUpdateEntryGUI(this, this.field_146294_l - this.modList.getWidth() - 30, textList);
    }
    
    public void drawScaledString(final String text, final int x, final int y, final int color, final float scale) {
        GL11.glPushMatrix();
        GL11.glScalef(scale, scale, scale);
        this.func_73732_a(this.field_146289_q, text, (int)(x / scale), (int)(y / scale), color);
        GL11.glPopMatrix();
    }
    
    public boolean func_175276_a(final ITextComponent component) {
        return super.func_175276_a(component);
    }
}

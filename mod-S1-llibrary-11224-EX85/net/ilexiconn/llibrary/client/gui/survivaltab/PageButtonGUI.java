// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.survivaltab;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class PageButtonGUI extends GuiButton
{
    private GuiScreen screen;
    
    public PageButtonGUI(final int id, final int x, final int y, final GuiScreen screen) {
        super(id, x, y, 20, 20, (id == -1) ? "<" : ">");
        this.screen = screen;
        this.updateState();
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        super.func_191745_a(mc, mouseX, mouseY, partialTicks);
        if (this.field_146127_k == -1) {
            mc.field_71466_p.func_78276_b(SurvivalTabHandler.INSTANCE.getCurrentPage() + 1 + "/" + SurvivalTabHandler.INSTANCE.getSurvivalTabList().size() / 8 + 1, this.field_146128_h + 31, this.field_146129_i + 6, -1);
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (super.func_146116_c(mc, mouseX, mouseY)) {
            if (this.field_146127_k == -1) {
                final int currentPage = SurvivalTabHandler.INSTANCE.getCurrentPage();
                if (currentPage > 0) {
                    SurvivalTabHandler.INSTANCE.setCurrentPage(currentPage - 1);
                    this.initGui();
                    this.updateState();
                }
            }
            else if (this.field_146127_k == -2) {
                final int currentPage = SurvivalTabHandler.INSTANCE.getCurrentPage();
                if (currentPage < SurvivalTabHandler.INSTANCE.getSurvivalTabList().size() / 8) {
                    SurvivalTabHandler.INSTANCE.setCurrentPage(currentPage + 1);
                    this.initGui();
                    this.updateState();
                }
            }
            return true;
        }
        return false;
    }
    
    private void updateState() {
        for (final GuiButton button : this.screen.field_146292_n) {
            if (button.field_146127_k == -1) {
                button.field_146124_l = (SurvivalTabHandler.INSTANCE.getCurrentPage() >= SurvivalTabHandler.INSTANCE.getSurvivalTabList().size() / 8);
            }
            else {
                if (button.field_146127_k != -2) {
                    continue;
                }
                button.field_146124_l = (SurvivalTabHandler.INSTANCE.getCurrentPage() <= 0);
            }
        }
    }
    
    public void initGui() {
        this.screen.field_146292_n.removeIf(guiButton -> guiButton instanceof SurvivalTabGUI);
        this.screen.func_73866_w_();
        MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.InitGuiEvent.Post(this.screen, this.screen.field_146292_n));
    }
}

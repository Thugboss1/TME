// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.survivaltab;

import net.minecraft.client.audio.SoundHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ilexiconn.llibrary.server.network.SurvivalTabMessage;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.player.EntityPlayer;
import net.ilexiconn.llibrary.server.event.SurvivalTabClickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class SurvivalTabGUI extends GuiButton
{
    public static final ResourceLocation TABS_TEXTURE;
    private SurvivalTab survivalTab;
    
    public SurvivalTabGUI(final int id, final SurvivalTab survivalTab) {
        super(id, 0, 0, 0, 0, "");
        this.survivalTab = survivalTab;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final GuiContainer container = (GuiContainer)mc.field_71462_r;
        final boolean isSelected = mc.field_71462_r.getClass() == this.survivalTab.getContainer();
        mc.field_71446_o.func_110577_a(SurvivalTabGUI.TABS_TEXTURE);
        final String label = I18n.func_135052_a(this.survivalTab.getLabel(), new Object[0]);
        final int textWidth = mc.field_71466_p.func_78256_a(label) + 4;
        this.field_146128_h = container.field_147003_i + (LLibrary.CONFIG.areTabsLeftSide() ? (-textWidth) : container.field_146999_f);
        this.field_146129_i = container.field_147009_r + this.survivalTab.getColumn() * 17 + 3;
        this.field_146120_f = textWidth;
        this.field_146121_g = 17;
        if (LLibrary.CONFIG.areTabsLeftSide()) {
            if (isSelected) {
                this.func_73729_b(this.field_146128_h + textWidth, this.field_146129_i, 4, 0, 3, 17);
                this.func_73729_b(this.field_146128_h - 3, this.field_146129_i, 0, 0, 4, 17);
                for (int i = 0; i < textWidth; ++i) {
                    this.func_73729_b(this.field_146128_h + i, this.field_146129_i, 14, 0, 1, 17);
                }
            }
            else {
                this.func_73729_b(this.field_146128_h - 3, this.field_146129_i, 7, 0, 4, 17);
                for (int i = 0; i < textWidth; ++i) {
                    this.func_73729_b(this.field_146128_h + i, this.field_146129_i, 11, 0, 1, 17);
                }
            }
        }
        else if (isSelected) {
            this.func_73729_b(this.field_146128_h - 3, this.field_146129_i, 12, 0, 2, 17);
            this.func_73729_b(this.field_146128_h - 1 + textWidth, this.field_146129_i, 15, 0, 4, 17);
            for (int i = 0; i < textWidth; ++i) {
                this.func_73729_b(this.field_146128_h - 1 + i, this.field_146129_i, 14, 0, 1, 17);
            }
        }
        else {
            this.func_73729_b(this.field_146128_h + textWidth, this.field_146129_i, 20, 0, 4, 17);
            for (int i = 0; i < textWidth; ++i) {
                this.func_73729_b(this.field_146128_h + i, this.field_146129_i, 19, 0, 1, 17);
            }
        }
        mc.field_71466_p.func_78276_b(label, this.field_146128_h + 2, this.field_146129_i + 5, 4210752);
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (!super.func_146116_c(mc, mouseX, mouseY)) {
            return false;
        }
        if (mc.field_71462_r.getClass() != this.survivalTab.getContainer()) {
            MinecraftForge.EVENT_BUS.post((Event)new SurvivalTabClickEvent(this.survivalTab.getLabel(), (EntityPlayer)mc.field_71439_g));
            LLibrary.NETWORK_WRAPPER.sendToServer((IMessage)new SurvivalTabMessage(this.survivalTab.getLabel()));
            return true;
        }
        return false;
    }
    
    public void func_146113_a(final SoundHandler soundHandler) {
    }
    
    static {
        TABS_TEXTURE = new ResourceLocation("llibrary", "textures/gui/survival_tab.png");
    }
}

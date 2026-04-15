// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.config;

import java.io.IOException;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiButton;
import com.brandon3055.brandonscore.client.gui.ButtonColourRect;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiScreen;

public class GuiIncompatibleConfig extends ModularGuiScreen
{
    private Map<ModConfigParser.PropertyHelper, Object> incompatibleProps;
    private String error;
    
    public GuiIncompatibleConfig(final Map<ModConfigParser.PropertyHelper, Object> incompatibleProps) {
        this.error = "";
        this.incompatibleProps = incompatibleProps;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int cx = this.field_146294_l / 2;
        final int cy = this.field_146295_m / 2;
        this.manager.clear();
        final MGuiList list;
        this.manager.add(list = new MGuiList(this, cx - 230, cy - 90, 460, 100));
        list.addEntry(new MGuiListEntryWrapper(this, new MGuiLabel(this, 0, 0, 460, 15, "[modid:configName] - [Your Config] -> [Server Config]").setTextColour(65280).setAlignment(EnumAlignment.LEFT)));
        this.incompatibleProps.forEach((prop, s) -> {
            final String client = prop.isArray ? "{Array Value}" : prop.property.getString();
            String string;
            if (prop.isArray) {
                string = "{Array Value}";
            }
            else {
                string = s + "";
            }
            final String server = string;
            new(com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper.class)();
            new MGuiLabel(this, 0, 0, 460, 15, TextFormatting.GOLD + prop.modid + ":" + prop.name + ":  " + TextFormatting.RED + client + TextFormatting.RESET + " -> " + TextFormatting.GREEN + server);
            final MGuiLabel mGuiLabel;
            new MGuiListEntryWrapper(this, mGuiLabel.setAlignment(EnumAlignment.LEFT));
            final MGuiListEntry entry;
            list.addEntry(entry);
            return;
        });
        this.manager.initElements();
        this.func_189646_b((GuiButton)new ButtonColourRect(0, TextFormatting.RED + "Ignore conflict", cx - 230, cy + 80, 100, 15, -16777216, -7303024, -1));
        this.func_189646_b((GuiButton)new ButtonColourRect(1, "Disconnect from server", cx - 120, cy + 80, 150, 15, -16777216, -7303024, -1));
        this.func_189646_b((GuiButton)new ButtonColourRect(2, TextFormatting.GREEN + "Accept Server Config", cx + 40, cy + 80, 190, 15, -16777216, -7303024, -1));
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        final int cx = this.field_146294_l / 2;
        final int cy = this.field_146295_m / 2;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)cx, (float)(cy - 140), 0.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        GuiHelper.drawCenteredSplitString(this.field_146289_q, "Incompatible client config detected!", 0, 0, 300, 16711680, false);
        GlStateManager.func_179121_F();
        GuiHelper.drawCenteredSplitString(this.field_146289_q, "Brandon's Core has detected that some critical configs in your client do not match the server and could not be synced automatically.\n Bellow is a list of the incompatible configs.", cx, cy - 120, 450, 16711680, false);
        GuiHelper.drawCenteredSplitString(this.field_146289_q, "You have the following options. You can attempt to play with your current config but this is not recommended because things will probably break. You can disconnect from the server, or you can accept the server config which requires a client restart.\n If you accept the server config properties that do not match your client will be saved to your client config.You then simply need to restart your client to apply the changes and connect to this server again.", cx, cy + 22, 460, 16777215, false);
        GuiHelper.drawCenteredSplitString(this.field_146289_q, this.error, cx, cy + 100, 460, 16711680, false);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == 0) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
        else if (button.field_146127_k == 1) {
            this.field_146297_k.field_71441_e.func_72882_A();
            this.field_146297_k.func_71403_a((WorldClient)null);
            this.field_146297_k.func_147108_a((GuiScreen)new GuiMultiplayer((GuiScreen)new GuiMainMenu()));
        }
        else if (button.field_146127_k == 2) {
            try {
                ModConfigParser.acceptServerConfig(this.incompatibleProps);
                this.field_146297_k.func_147108_a((GuiScreen)null);
                if (this.field_146297_k.field_71462_r == null) {
                    this.field_146297_k.func_71381_h();
                }
                this.field_146297_k.field_71439_g.func_145747_a(new TextComponentString("Config saved! The changes will be applied when you restart your client. You may continue playing but mods may break or not function correctly.").func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
            }
            catch (final Throwable e) {
                e.printStackTrace();
                this.error = "Something went wrong while attempting to set config value! See log for details";
            }
        }
    }
    
    @Override
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
    }
}

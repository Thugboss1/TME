// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.audio;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import ic2.core.init.MainConfig;
import ic2.core.util.Util;
import ic2.core.init.Localization;
import ic2.core.IC2;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreenOptionsSounds;
import net.minecraftforge.client.event.GuiScreenEvent;

public class AudioConfigHandler
{
    @SubscribeEvent
    public static void guiCreate(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiScreenOptionsSounds) {
            final GuiScreen gui = event.getGui();
            final int slot = 11;
            event.getButtonList().add(new GuiButton(50, gui.field_146294_l / 2 - 155 + slot % 2 * 160, gui.field_146295_m / 6 - 12 + 24 * (slot >> 1), 150, 20, "") {
                private final String categoryName = "IC2";
                private float volume = IC2.audioManager.getMasterVolume();
                private boolean pressed;
                
                {
                    this.field_146126_j = "IC2: " + this.getVolumeDisplay();
                }
                
                protected int func_146114_a(final boolean mouseOver) {
                    return 0;
                }
                
                private String getVolumeDisplay() {
                    return (this.volume == 0.0f) ? Localization.translate("options.off") : ((int)(this.volume * 100.0f) + "%");
                }
                
                private void updateVolume(final int mouseX, final int mouseY) {
                    final AudioManagerClient audioManagerClient = (AudioManagerClient)IC2.audioManager;
                    final float limit = Util.limit((mouseX - (this.field_146128_h + 4)) / (float)(this.field_146120_f - 8), 0.0f, 1.0f);
                    this.volume = limit;
                    audioManagerClient.masterVolume = limit;
                    this.field_146126_j = "IC2: " + this.getVolumeDisplay();
                    MainConfig.get().set("audio/volume", String.format("%.2f", this.volume));
                    MainConfig.save();
                }
                
                protected void func_146119_b(final Minecraft mc, final int mouseX, final int mouseY) {
                    if (this.field_146125_m) {
                        if (this.pressed) {
                            this.updateVolume(mouseX, mouseY);
                        }
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        final int sliderPos = (int)(this.volume * (this.field_146120_f - 8));
                        this.func_73729_b(this.field_146128_h + sliderPos, this.field_146129_i, 0, 66, 4, 20);
                        this.func_73729_b(this.field_146128_h + sliderPos + 4, this.field_146129_i, 196, 66, 4, 20);
                    }
                }
                
                public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
                    if (super.func_146116_c(mc, mouseX, mouseY)) {
                        this.updateVolume(mouseX, mouseY);
                        return this.pressed = true;
                    }
                    return false;
                }
                
                public void func_146113_a(final SoundHandler handler) {
                }
                
                public void func_146118_a(final int mouseX, final int mouseY) {
                    if (this.pressed) {
                        gui.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                    }
                    this.pressed = false;
                }
            });
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.component;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import com.buuz135.industrial.api.conveyor.gui.PositionedGuiComponent;

public abstract class TexturedStateButtonGuiComponent extends PositionedGuiComponent
{
    private final int id;
    private StateButtonInfo[] buttonInfos;
    
    public TexturedStateButtonGuiComponent(final int id, final int x, final int y, final int xSize, final int ySize, final StateButtonInfo... buttonInfos) {
        super(x, y, xSize, ySize);
        this.id = id;
        this.buttonInfos = new StateButtonInfo[0];
        if (buttonInfos != null) {
            this.buttonInfos = buttonInfos;
        }
    }
    
    @Override
    public void handleClick(final GuiConveyor conveyor, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        conveyor.sendMessage(this.id, new NBTTagCompound());
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    @Override
    public void drawGuiBackgroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        final StateButtonInfo buttonInfo = this.getStateInfo();
        if (buttonInfo != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            Minecraft.func_71410_x().func_110434_K().func_110577_a(buttonInfo.getTexture());
            Minecraft.func_71410_x().field_71462_r.func_73729_b(guiX + this.getXPos(), guiY + this.getYPos(), buttonInfo.getTextureX(), buttonInfo.getTextureY(), this.getXSize(), this.getYSize());
        }
    }
    
    @Override
    public void drawGuiForegroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        final StateButtonInfo buttonInfo = this.getStateInfo();
        if (buttonInfo != null && this.isInside(mouseX, mouseY)) {
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            final GuiScreen field_71462_r = Minecraft.func_71410_x().field_71462_r;
            GuiScreen.func_73734_a(this.getXPos() - guiX, this.getYPos() - guiY, this.getXPos() + this.getXSize() - guiX, this.getYPos() + this.getYSize() - guiY, -2130706433);
            GlStateManager.func_179145_e();
            GlStateManager.func_179097_i();
        }
    }
    
    @Nullable
    @Override
    public List<String> getTooltip(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        final StateButtonInfo buttonInfo = this.getStateInfo();
        if (buttonInfo != null) {
            return Arrays.asList(buttonInfo.getTooltip());
        }
        return null;
    }
    
    public abstract int getState();
    
    private StateButtonInfo getStateInfo() {
        for (final StateButtonInfo buttonInfo : this.buttonInfos) {
            if (buttonInfo.getState() == this.getState()) {
                return buttonInfo;
            }
        }
        return null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiYesNo;

@SideOnly(Side.CLIENT)
public class GuiRevertBack extends GuiYesNo
{
    private static String getDescription() {
        String s = UtilLib.translate("gui.vampirism.revertback.desc");
        final World w = (World)Minecraft.func_71410_x().field_71441_e;
        if (w != null && w.func_72912_H().func_76093_s()) {
            s += " You won't die in hardcore mode.";
        }
        return s;
    }
    
    protected void func_146284_a(final GuiButton p_146284_1_) {
        final boolean result = p_146284_1_.field_146127_k == 0;
        if (result) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("rb", "0"));
        }
        this.field_146297_k.func_147108_a((GuiScreen)null);
    }
    
    public GuiRevertBack() {
        super((GuiYesNoCallback)null, UtilLib.translate("gui.vampirism.revertback.head"), getDescription(), 0);
    }
}

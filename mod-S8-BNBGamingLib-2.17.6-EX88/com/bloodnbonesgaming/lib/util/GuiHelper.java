// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiButton;

public class GuiHelper
{
    public static GuiButton clone(final GuiButton button) {
        final GuiButton button2 = new GuiButton(button.field_146127_k, button.field_146128_h, button.field_146129_i, button.field_146120_f, button.field_146121_g, button.field_146126_j);
        button2.field_146124_l = button.field_146124_l;
        button2.field_146125_m = button.field_146125_m;
        button2.packedFGColour = button.packedFGColour;
        return button2;
    }
    
    public static GuiTextField clone(final GuiTextField textField) {
        final GuiTextField textField2 = new GuiTextField(textField.func_175206_d(), textField.field_146211_a, textField.field_146209_f, textField.field_146210_g, textField.field_146218_h, textField.field_146219_i);
        textField2.func_146180_a(textField.func_146179_b());
        textField2.func_146203_f(textField.func_146208_g());
        textField2.func_146185_a(textField.func_146181_i());
        textField2.func_146205_d(textField.field_146212_n);
        textField2.func_146195_b(textField.func_146206_l());
        textField2.func_146184_c(textField.field_146226_p);
        textField2.func_146193_g(textField.field_146222_t);
        textField2.func_146204_h(textField.field_146221_u);
        textField2.func_146189_e(textField.func_146176_q());
        return textField2;
    }
    
    public static GuiLabel clone(final GuiLabel label) {
        final GuiLabel label2 = new GuiLabel(label.field_146164_r, label.field_175204_i, label.field_146162_g, label.field_146174_h, label.field_146167_a, label.field_146161_f, label.field_146168_n);
        label2.field_146170_l = label.field_146170_l;
        label2.field_146172_j = label.field_146172_j;
        label2.field_146171_m = label.field_146171_m;
        return label2;
    }
    
    public static List<GuiButton> deepCloneButton(final List<GuiButton> list) {
        final List<GuiButton> list2 = Lists.newArrayList();
        for (final GuiButton button : list) {
            list2.add(clone(button));
        }
        return list2;
    }
    
    public static List<GuiTextField> deepCloneText(final List<GuiTextField> list) {
        final List<GuiTextField> list2 = Lists.newArrayList();
        for (final GuiTextField textField : list) {
            list2.add(clone(textField));
        }
        return list2;
    }
    
    public static List<GuiLabel> deepCloneLabel(final List<GuiLabel> list) {
        final List<GuiLabel> list2 = Lists.newArrayList();
        for (final GuiLabel label : list) {
            list2.add(clone(label));
        }
        return list2;
    }
}

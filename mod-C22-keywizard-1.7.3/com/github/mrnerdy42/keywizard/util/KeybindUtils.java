// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.util;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraft.client.settings.KeyBinding;

public class KeybindUtils
{
    public static final KeyBinding[] ALL_BINDINGS;
    
    public static ArrayList<String> getBindingNames(final int keyId, final KeyModifier modifier) {
        final ArrayList<String> bindingNames = new ArrayList<String>();
        if (keyId == 0) {
            return bindingNames;
        }
        for (final KeyBinding currentBinding : KeybindUtils.ALL_BINDINGS) {
            if (currentBinding.func_151463_i() == keyId && currentBinding.getKeyModifier() == modifier) {
                bindingNames.add(I18n.func_135052_a(currentBinding.func_151464_g(), new Object[0]));
            }
        }
        return bindingNames;
    }
    
    public static ArrayList<String> getBindingNamesAndCategories(final int keyId, final KeyModifier modifier) {
        final ArrayList<String> bindingNames = new ArrayList<String>();
        if (keyId == 0) {
            return bindingNames;
        }
        for (final KeyBinding currentBinding : KeybindUtils.ALL_BINDINGS) {
            if (currentBinding.func_151463_i() == keyId && currentBinding.getKeyModifier() == modifier) {
                bindingNames.add(I18n.func_135052_a(currentBinding.func_151464_g(), new Object[0]) + " (" + I18n.func_135052_a(currentBinding.func_151466_e(), new Object[0]) + ")");
            }
        }
        return bindingNames;
    }
    
    public static int getNumBindings(final int keyId, final KeyModifier modifier) {
        int num = 0;
        if (keyId == 0) {
            return num;
        }
        for (final KeyBinding currentBinding : KeybindUtils.ALL_BINDINGS) {
            if (currentBinding.func_151463_i() == keyId && currentBinding.getKeyModifier() == modifier) {
                ++num;
            }
        }
        return num;
    }
    
    public static int getNumConficts(final KeyBinding binding) {
        int num = 0;
        for (final KeyBinding currentBinding : KeybindUtils.ALL_BINDINGS) {
            if (currentBinding != binding && currentBinding.func_151463_i() == binding.func_151463_i() && currentBinding.getKeyModifier() == binding.getKeyModifier()) {
                ++num;
            }
        }
        return num;
    }
    
    public static ArrayList<String> getCategories() {
        final ArrayList<String> categories = new ArrayList<String>();
        for (final KeyBinding currentBinding : KeybindUtils.ALL_BINDINGS) {
            if (!categories.contains(currentBinding.func_151466_e())) {
                categories.add(currentBinding.func_151466_e());
            }
        }
        return categories;
    }
    
    static {
        ALL_BINDINGS = FMLClientHandler.instance().getClient().field_71474_y.field_74324_K;
    }
}

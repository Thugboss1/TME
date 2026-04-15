// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.util.Iterator;
import net.optifine.util.StrUtils;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.optifine.Lang;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.gui.GuiButtonShaderOption;

public class TooltipProviderShaderOptions extends TooltipProviderOptions
{
    @Override
    public String[] getTooltipLines(final bja btn, final int width) {
        if (!(btn instanceof GuiButtonShaderOption)) {
            return null;
        }
        final GuiButtonShaderOption btnSo = (GuiButtonShaderOption)btn;
        final ShaderOption so = btnSo.getShaderOption();
        final String[] lines = this.makeTooltipLines(so, width);
        return lines;
    }
    
    private String[] makeTooltipLines(final ShaderOption so, final int width) {
        final String name = so.getNameText();
        final String desc = Config.normalize(so.getDescriptionText()).trim();
        final String[] descs = this.splitDescription(desc);
        final bid settings = Config.getGameSettings();
        String id = null;
        if (!name.equals(so.getName()) && settings.z) {
            id = "§8" + Lang.get("of.general.id") + ": " + so.getName();
        }
        String source = null;
        if (so.getPaths() != null && settings.z) {
            source = "§8" + Lang.get("of.general.from") + ": " + Config.arrayToString(so.getPaths());
        }
        String def = null;
        if (so.getValueDefault() != null && settings.z) {
            final String defVal = so.isEnabled() ? so.getValueText(so.getValueDefault()) : Lang.get("of.general.ambiguous");
            def = "§8" + Lang.getDefault() + ": " + defVal;
        }
        final List<String> list = new ArrayList<String>();
        list.add(name);
        list.addAll(Arrays.asList(descs));
        if (id != null) {
            list.add(id);
        }
        if (source != null) {
            list.add(source);
        }
        if (def != null) {
            list.add(def);
        }
        final String[] lines = this.makeTooltipLines(width, list);
        return lines;
    }
    
    private String[] splitDescription(String desc) {
        if (desc.length() <= 0) {
            return new String[0];
        }
        desc = StrUtils.removePrefix(desc, "//");
        final String[] descs = desc.split("\\. ");
        for (int i = 0; i < descs.length; ++i) {
            descs[i] = "- " + descs[i].trim();
            descs[i] = StrUtils.removeSuffix(descs[i], ".");
        }
        return descs;
    }
    
    private String[] makeTooltipLines(final int width, final List<String> args) {
        final bip fr = Config.getMinecraft().k;
        final List<String> list = new ArrayList<String>();
        for (int i = 0; i < args.size(); ++i) {
            final String arg = args.get(i);
            if (arg != null) {
                if (arg.length() > 0) {
                    final List<String> parts = fr.c(arg, width);
                    for (final String part : parts) {
                        list.add(part);
                    }
                }
            }
        }
        final String[] lines = list.toArray(new String[list.size()]);
        return lines;
    }
}

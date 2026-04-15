// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.manual;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageShaderManual;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.ManualHelper;
import blusunrize.lib.manual.IManualPage;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.world.World;
import net.minecraft.util.text.TextFormatting;
import org.lwjgl.input.Keyboard;
import java.util.Locale;
import net.minecraftforge.common.DimensionManager;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import java.util.HashSet;
import net.minecraft.client.gui.FontRenderer;
import blusunrize.immersiveengineering.client.IEItemFontRender;
import java.util.LinkedHashSet;
import java.util.Set;
import blusunrize.lib.manual.ManualInstance;

public class IEManualInstance extends ManualInstance
{
    private final Set<String> hiddenEntries;
    LinkedHashSet<String> categorySet;
    
    public IEManualInstance() {
        super(new IEItemFontRender(), "immersiveengineering:textures/gui/manual.png");
        this.hiddenEntries = new HashSet<String>();
        this.categorySet = new LinkedHashSet<String>();
        this.fontRenderer.field_78285_g[6] = -557004;
        this.fontRenderer.field_78285_g[22] = -12705779;
        ((IEItemFontRender)this.fontRenderer).createColourBackup();
        if (Minecraft.func_71410_x().field_71474_y.field_74363_ab != null) {
            this.fontRenderer.func_78264_a(ClientUtils.mc().func_135016_M().func_135042_a());
            this.fontRenderer.func_78275_b(ClientUtils.mc().func_135016_M().func_135044_b());
        }
        ((IReloadableResourceManager)ClientUtils.mc().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this.fontRenderer);
    }
    
    @Override
    public String formatText(String s) {
        if (!s.contains(" ")) {
            s = ManualUtils.attemptStringTranslation("ie.manual.entry.%s", s);
        }
        final String splitKey = ";";
        s = s.replaceAll("<br>", "\n");
        int start;
        String rep;
        String result;
        for (int overflow = 0; (start = s.indexOf("<config")) >= 0 && overflow < 50; s = s.replaceFirst(rep, result)) {
            ++overflow;
            final int end = s.indexOf(">", start);
            rep = s.substring(start, end + 1);
            final String[] segment = rep.substring(0, rep.length() - 1).split(splitKey);
            if (segment.length < 3) {
                break;
            }
            result = "";
            if (segment[1].equalsIgnoreCase("b")) {
                if (segment.length > 3) {
                    result = (Config.manual_bool.get(segment[2]) ? segment[3] : ((segment.length > 4) ? segment[4] : ""));
                }
                else {
                    result = "" + Config.manual_bool.get(segment[2]);
                }
            }
            else if (segment[1].equalsIgnoreCase("i")) {
                result = "" + Config.manual_int.get(segment[2]);
            }
            else if (segment[1].equalsIgnoreCase("iA")) {
                final int[] iA = Config.manual_intA.get(segment[2]);
                Label_0466: {
                    if (segment.length > 3) {
                        try {
                            if (segment[3].startsWith("l")) {
                                for (int limiter = Integer.parseInt(segment[3].substring(1)), i = 0; i < limiter; ++i) {
                                    result = result + ((i > 0) ? ", " : "") + iA[i];
                                }
                            }
                            else {
                                final int idx = Integer.parseInt(segment[3]);
                                result = "" + iA[idx];
                            }
                            break Label_0466;
                        }
                        catch (final Exception ex) {
                            break;
                        }
                    }
                    for (int j = 0; j < iA.length; ++j) {
                        result = result + ((j > 0) ? ", " : "") + iA[j];
                    }
                }
            }
            else if (segment[1].equalsIgnoreCase("d")) {
                result = "" + Config.manual_double.get(segment[2]);
            }
            else if (segment[1].equalsIgnoreCase("dA")) {
                final double[] iD = Config.manual_doubleA.get(segment[2]);
                if (segment.length > 3) {
                    try {
                        final int idx = Integer.parseInt(segment[3]);
                        result = "" + Utils.formatDouble(iD[idx], "##0.0##");
                        continue;
                    }
                    catch (final Exception ex) {
                        break;
                    }
                }
                for (int j = 0; j < iD.length; ++j) {
                    result = result + ((j > 0) ? ", " : "") + Utils.formatDouble(iD[j], "##0.0##");
                }
            }
        }
        for (int overflow = 0; (start = s.indexOf("<dim")) >= 0 && overflow < 50; s = s.replaceFirst(rep, result)) {
            ++overflow;
            final int end = s.indexOf(">", start);
            rep = s.substring(start, end + 1);
            final String[] segment = rep.substring(0, rep.length() - 1).split(splitKey);
            if (segment.length < 2) {
                break;
            }
            result = "";
            try {
                final int dim = Integer.parseInt(segment[1]);
                final World world = (World)DimensionManager.getWorld(dim);
                if (world != null && world.field_73011_w != null) {
                    String name = world.field_73011_w.func_186058_p().func_186065_b();
                    if (name.toLowerCase(Locale.ENGLISH).startsWith("the ") || name.toLowerCase(Locale.ENGLISH).startsWith("the_")) {
                        name = name.substring(4, 5).toUpperCase() + name.substring(5);
                    }
                    result = name;
                }
                else {
                    result = "Dimension " + dim;
                }
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
        }
        for (int overflow = 0; (start = s.indexOf("<keybind")) >= 0 && overflow < 50; s = s.replaceFirst(rep, result)) {
            ++overflow;
            final int end = s.indexOf(">", start);
            rep = s.substring(start, end + 1);
            final String[] segment = rep.substring(0, rep.length() - 1).split(splitKey);
            if (segment.length < 2) {
                break;
            }
            result = "";
            for (final KeyBinding kb : ClientUtils.mc().field_71474_y.field_74324_K) {
                if (segment[1].equalsIgnoreCase(kb.func_151464_g())) {
                    result = Utils.toCamelCase(Keyboard.getKeyName(kb.func_151463_i()));
                    break;
                }
            }
        }
        if (this.improveReadability()) {
            for (int overflow = 0, end = 0; (start = s.indexOf(TextFormatting.RESET.toString(), end)) >= 0 && overflow < 50; ++overflow, end = start + TextFormatting.RESET.toString().length(), s = s.substring(0, end) + TextFormatting.BOLD.toString() + s.substring(end)) {}
            s = TextFormatting.BOLD + s;
        }
        return s;
    }
    
    @Override
    public void openManual() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).spacingModifier = -0.5f;
            ((IEItemFontRender)this.fontRenderer).customSpaceWidth = 1.0f;
        }
    }
    
    @Override
    public void titleRenderPre() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).spacingModifier = 0.5f;
            ((IEItemFontRender)this.fontRenderer).customSpaceWidth = 4.0f;
        }
    }
    
    @Override
    public void titleRenderPost() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).spacingModifier = -0.5f;
            ((IEItemFontRender)this.fontRenderer).customSpaceWidth = 1.0f;
        }
    }
    
    @Override
    public void entryRenderPre() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).verticalBoldness = true;
        }
    }
    
    @Override
    public void entryRenderPost() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).verticalBoldness = false;
        }
    }
    
    @Override
    public void tooltipRenderPre() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).spacingModifier = 0.0f;
            ((IEItemFontRender)this.fontRenderer).customSpaceWidth = 4.0f;
            ((IEItemFontRender)this.fontRenderer).verticalBoldness = false;
        }
    }
    
    @Override
    public void tooltipRenderPost() {
        if (this.improveReadability()) {
            ((IEItemFontRender)this.fontRenderer).spacingModifier = -0.5f;
            ((IEItemFontRender)this.fontRenderer).customSpaceWidth = 1.0f;
            ((IEItemFontRender)this.fontRenderer).verticalBoldness = true;
        }
    }
    
    @Override
    public String getManualName() {
        return I18n.func_135052_a("item.immersiveengineering.tool.manual.name", new Object[0]);
    }
    
    @Override
    public void addEntry(final String name, final String category, final IManualPage... pages) {
        super.addEntry(name, category, pages);
        this.categorySet.add(category);
    }
    
    @Override
    public String[] getSortedCategoryList() {
        return this.categorySet.toArray(new String[this.categorySet.size()]);
    }
    
    @Override
    public String formatCategoryName(final String s) {
        return (this.improveReadability() ? TextFormatting.BOLD : "") + I18n.func_135052_a("ie.manual.category." + s + ".name", new Object[0]);
    }
    
    @Override
    public String formatEntryName(final String s) {
        final String unformatted = "ie.manual.entry." + s + ".name";
        final String formatted = I18n.func_135052_a(unformatted, new Object[0]);
        return (this.improveReadability() ? TextFormatting.BOLD : "") + (unformatted.equals(formatted) ? s : formatted);
    }
    
    @Override
    public String formatEntrySubtext(final String s) {
        final String unformatted = "ie.manual.entry." + s + ".subtext";
        final String formatted = I18n.func_135052_a(unformatted, new Object[0]);
        return unformatted.equals(formatted) ? "" : formatted;
    }
    
    public void hideEntry(final String name) {
        this.hiddenEntries.add(name.toLowerCase());
    }
    
    @Override
    public boolean showEntryInList(final ManualEntry entry) {
        if (entry != null && ManualHelper.CAT_UPDATE.equalsIgnoreCase(entry.getCategory())) {
            return Config.IEConfig.showUpdateNews;
        }
        return entry == null || !this.hiddenEntries.contains(entry.getName().toLowerCase());
    }
    
    @Override
    public boolean showCategoryInList(final String category) {
        return true;
    }
    
    @Override
    public String formatLink(final ManualLink link) {
        return TextFormatting.GOLD + "  -> " + this.formatEntryName(link.getKey()) + ", " + (link.getPage() + 1);
    }
    
    @Override
    public void openEntry(final String entry) {
        if ("shaderList".equalsIgnoreCase(entry)) {
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageShaderManual(MessageShaderManual.MessageType.SYNC, new String[0]));
        }
    }
    
    @Override
    public int getTitleColour() {
        return 16220212;
    }
    
    @Override
    public int getSubTitleColour() {
        return 16220212;
    }
    
    @Override
    public int getTextColour() {
        return this.improveReadability() ? 0 : 5592405;
    }
    
    @Override
    public int getHighlightColour() {
        return 13926474;
    }
    
    @Override
    public int getPagenumberColour() {
        return 10260860;
    }
    
    @Override
    public boolean allowGuiRescale() {
        return Config.IEConfig.adjustManualScale;
    }
    
    @Override
    public boolean improveReadability() {
        return Config.IEConfig.badEyesight;
    }
}

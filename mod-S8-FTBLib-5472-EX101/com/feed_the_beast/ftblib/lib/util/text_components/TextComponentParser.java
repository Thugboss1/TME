// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.text_components;

import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentString;
import javax.annotation.Nullable;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.ITextComponent;
import java.util.function.Function;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;

public class TextComponentParser
{
    public static final NameMap.ObjectProperties<TextFormatting> TEXT_FORMATTING_OBJECT_PROPERTIES;
    public static final NameMap<TextFormatting> TEXT_FORMATTING_NAME_MAP;
    public static final NameMap<TextFormatting> TEXT_FORMATTING_COLORS_NAME_MAP;
    public static final Char2ObjectOpenHashMap<TextFormatting> CODE_TO_FORMATTING;
    private String text;
    private Function<String, ITextComponent> substitutes;
    private ITextComponent component;
    private StringBuilder builder;
    private Style style;
    
    public static ITextComponent parse(final String text, @Nullable final Function<String, ITextComponent> substitutes) {
        return new TextComponentParser(text, substitutes).parse();
    }
    
    private TextComponentParser(final String txt, @Nullable final Function<String, ITextComponent> sub) {
        this.text = txt;
        this.substitutes = sub;
    }
    
    private ITextComponent parse() {
        if (this.text.isEmpty()) {
            return (ITextComponent)new TextComponentString("");
        }
        final char[] c = this.text.toCharArray();
        boolean hasSpecialCodes = false;
        for (final char c2 : c) {
            if (c2 == '{' || c2 == '&' || c2 == '§') {
                hasSpecialCodes = true;
                break;
            }
        }
        if (!hasSpecialCodes) {
            return (ITextComponent)new TextComponentString(this.text);
        }
        this.component = (ITextComponent)new TextComponentString("");
        this.style = new Style();
        this.builder = new StringBuilder();
        boolean sub = false;
        for (int i = 0; i < c.length; ++i) {
            final boolean escape = i > 0 && c[i - 1] == '\\';
            final boolean end = i == c.length - 1;
            if (sub && (end || c[i] == '{' || c[i] == '}')) {
                if (c[i] == '{') {
                    throw new IllegalArgumentException("Invalid formatting! Can't nest multiple substitutes!");
                }
                this.finishPart();
                sub = false;
            }
            else {
                if (!escape) {
                    if (c[i] == '&') {
                        c[i] = '§';
                    }
                    if (c[i] == '§') {
                        this.finishPart();
                        if (end) {
                            throw new IllegalArgumentException("Invalid formatting! Can't end string with & or §!");
                        }
                        ++i;
                        final TextFormatting formatting = (TextFormatting)TextComponentParser.CODE_TO_FORMATTING.get(c[i]);
                        if (formatting == null) {
                            throw new IllegalArgumentException("Illegal formatting! Unknown color code character: " + c[i] + "!");
                        }
                        switch (formatting) {
                            case OBFUSCATED: {
                                this.style.func_150237_e(Boolean.valueOf(!this.style.func_150233_f()));
                                continue;
                            }
                            case BOLD: {
                                this.style.func_150227_a(Boolean.valueOf(!this.style.func_150223_b()));
                                continue;
                            }
                            case STRIKETHROUGH: {
                                this.style.func_150225_c(Boolean.valueOf(!this.style.func_150236_d()));
                                continue;
                            }
                            case UNDERLINE: {
                                this.style.func_150228_d(Boolean.valueOf(!this.style.func_150234_e()));
                                continue;
                            }
                            case ITALIC: {
                                this.style.func_150217_b(Boolean.valueOf(!this.style.func_150242_c()));
                                continue;
                            }
                            case RESET: {
                                this.style = new Style();
                                continue;
                            }
                            default: {
                                this.style.func_150238_a(formatting);
                                continue;
                            }
                        }
                    }
                    else if (c[i] == '{') {
                        this.finishPart();
                        if (end) {
                            throw new IllegalArgumentException("Invalid formatting! Can't end string with {!");
                        }
                        sub = true;
                    }
                }
                if (c[i] != '\\' || escape) {
                    this.builder.append(c[i]);
                }
            }
        }
        this.finishPart();
        return this.component;
    }
    
    private void finishPart() {
        final String string = this.builder.toString();
        this.builder.setLength(0);
        if (string.isEmpty()) {
            return;
        }
        if (string.length() < 2 || string.charAt(0) != '{') {
            final ITextComponent component1 = (ITextComponent)new TextComponentString(string);
            component1.func_150255_a(this.style.func_150232_l());
            this.component.func_150257_a(component1);
            return;
        }
        final ITextComponent component1 = this.substitutes.apply(string.substring(1));
        if (component1 != null) {
            final Style style0 = component1.func_150256_b().func_150232_l();
            final Style style2 = this.style.func_150232_l();
            style2.func_150209_a(style0.func_150210_i());
            style2.func_150241_a(style0.func_150235_h());
            style2.func_179989_a(style0.func_179986_j());
            component1.func_150255_a(style2);
            this.component.func_150257_a(component1);
            return;
        }
        throw new IllegalArgumentException("Invalid formatting! Unknown substitute " + string);
    }
    
    static {
        TEXT_FORMATTING_OBJECT_PROPERTIES = new NameMap.ObjectProperties<TextFormatting>() {
            @Override
            public String getName(final TextFormatting value) {
                return value.func_96297_d();
            }
            
            @Override
            public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final TextFormatting value) {
                return StringUtils.color((ITextComponent)new TextComponentString(this.getName(value)), value);
            }
        };
        TEXT_FORMATTING_NAME_MAP = NameMap.create(TextFormatting.RESET, TextComponentParser.TEXT_FORMATTING_OBJECT_PROPERTIES, TextFormatting.values());
        TEXT_FORMATTING_COLORS_NAME_MAP = NameMap.create(TextFormatting.WHITE, TextComponentParser.TEXT_FORMATTING_OBJECT_PROPERTIES, TextFormatting.BLACK, TextFormatting.DARK_BLUE, TextFormatting.DARK_GREEN, TextFormatting.DARK_AQUA, TextFormatting.DARK_RED, TextFormatting.DARK_PURPLE, TextFormatting.GOLD, TextFormatting.GRAY, TextFormatting.DARK_GRAY, TextFormatting.BLUE, TextFormatting.GREEN, TextFormatting.AQUA, TextFormatting.RED, TextFormatting.LIGHT_PURPLE, TextFormatting.YELLOW, TextFormatting.WHITE);
        CODE_TO_FORMATTING = new Char2ObjectOpenHashMap();
        for (final TextFormatting formatting : TextComponentParser.TEXT_FORMATTING_NAME_MAP.values) {
            TextComponentParser.CODE_TO_FORMATTING.put(formatting.field_96329_z, (Object)formatting);
        }
    }
}

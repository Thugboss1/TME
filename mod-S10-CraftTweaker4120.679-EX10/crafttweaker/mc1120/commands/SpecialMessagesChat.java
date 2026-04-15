// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.ITextComponent;

public class SpecialMessagesChat
{
    public static final ITextComponent EMPTY_TEXTMESSAGE;
    
    public static ITextComponent getClickableCommandText(final String message, final String command, final boolean runDirectly) {
        final Style style = new Style();
        final ClickEvent click = new ClickEvent(runDirectly ? ClickEvent.Action.RUN_COMMAND : ClickEvent.Action.SUGGEST_COMMAND, command);
        style.func_150241_a(click);
        final HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("Click to execute [§6" + command + "§r]"));
        style.func_150209_a(hoverEvent);
        return new TextComponentString(message).func_150255_a(style);
    }
    
    public static ITextComponent getClickableBrowserLinkText(final String message, final String url) {
        final Style style = new Style();
        final ClickEvent click = new ClickEvent(ClickEvent.Action.OPEN_URL, url);
        style.func_150241_a(click);
        style.func_150238_a(TextFormatting.AQUA);
        style.func_150228_d(Boolean.valueOf(true));
        final HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("Click to Open [§6" + url + "§r]"));
        style.func_150209_a(hoverEvent);
        return new TextComponentString(message).func_150255_a(style);
    }
    
    public static ITextComponent getFileOpenText(final String message, final String filepath) {
        final Style style = new Style();
        final ClickEvent click = new ClickEvent(ClickEvent.Action.OPEN_FILE, filepath);
        style.func_150241_a(click);
        final HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("Click to open [§6" + filepath + "§r]"));
        style.func_150209_a(hoverEvent);
        return new TextComponentString(message).func_150255_a(style);
    }
    
    public static ITextComponent getNormalMessage(final String message) {
        return (ITextComponent)new TextComponentString(message);
    }
    
    public static ITextComponent getLinkToCraftTweakerLog(final String message, final ICommandSender sender) {
        if (sender.func_130014_f_().field_72995_K) {
            return getNormalMessage(message + "\nSee §acrafttweaker.log §rin your minecraft dir");
        }
        return getFileOpenText(message + "\nSee §acrafttweaker.log §r[§6Click here to open§r]", CTChatCommand.CRAFTTWEAKER_LOG_PATH);
    }
    
    public static ITextComponent getCopyMessage(final String message, final String copyMessage) {
        final Style style = new Style();
        final ClickEvent click = new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/ct copy " + copyMessage);
        style.func_150241_a(click);
        final HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("Click to copy [§6" + copyMessage + "§r]"));
        style.func_150209_a(hoverEvent);
        return new TextComponentString(message).func_150255_a(style);
    }
    
    static {
        EMPTY_TEXTMESSAGE = (ITextComponent)new TextComponentString("");
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;

public class HelpCommand extends CraftTweakerCommand
{
    private final List<SizedList<CraftTweakerCommand>> pages;
    public static final int lineLimit = 19;
    public static final int windowWidth = 64;
    
    public HelpCommand() {
        super("help");
        this.pages = new ArrayList<SizedList<CraftTweakerCommand>>();
    }
    
    @Override
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        int page = 0;
        if (args.length > 0) {
            try {
                page = Integer.parseInt(args[0]);
            }
            catch (final NumberFormatException e) {
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Page number provided was invalid!"));
            }
        }
        this.sendUsage(sender, page);
    }
    
    @Override
    protected void init() {
        this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct help", "/ct help", true), SpecialMessagesChat.getNormalMessage(" §3Prints out the this help page"));
    }
    
    public void sendUsage(final ICommandSender sender, final int pageNum) {
        this.calculatePages();
        final SizedList<CraftTweakerCommand> page = this.pages.get(pageNum);
        sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Tex: " + page.getTextSize()));
        sender.func_145747_a(SpecialMessagesChat.getNormalMessage(TextFormatting.DARK_BLUE + "-----------------------------"));
        for (int i = 0, textSize = 19 - page.getTextSize(); i < textSize; ++i) {
            sender.func_145747_a(SpecialMessagesChat.EMPTY_TEXTMESSAGE);
        }
        for (final CraftTweakerCommand craftTweakerCommand : page.getList()) {
            for (final ITextComponent s : craftTweakerCommand.getDescription()) {
                sender.func_145747_a(s);
            }
            sender.func_145747_a(SpecialMessagesChat.EMPTY_TEXTMESSAGE);
        }
        final ITextComponent back = (pageNum == 0) ? SpecialMessagesChat.getClickableCommandText(TextFormatting.YELLOW + "##", "/ct help " + pageNum, true) : SpecialMessagesChat.getClickableCommandText(TextFormatting.GREEN + "<<", "/ct help " + (pageNum - 1), true);
        final ITextComponent forth = (pageNum == this.pages.size() - 1) ? SpecialMessagesChat.getClickableCommandText(TextFormatting.YELLOW + "##", "/ct help " + pageNum, true) : SpecialMessagesChat.getClickableCommandText(TextFormatting.GREEN + ">>", "/ct help " + (pageNum + 1), true);
        back.func_150257_a(SpecialMessagesChat.getClickableCommandText(TextFormatting.DARK_BLUE + " ----  " + TextFormatting.GOLD + (pageNum + 1) + "/" + this.pages.size() + TextFormatting.DARK_BLUE + "  ----- ", "/ct help " + pageNum, true));
        back.func_150257_a(forth);
        sender.func_145747_a(back);
    }
    
    private void calculatePages() {
        this.pages.clear();
        SizedList<CraftTweakerCommand> currentList = new SizedList<CraftTweakerCommand>();
        this.pages.add(currentList);
        int currentCount = 1;
        for (final CraftTweakerCommand entry : CTChatCommand.getCraftTweakerCommands().values()) {
            int currentEntry = 1;
            for (final ITextComponent iTextComponent : entry.getDescription()) {
                final int width = iTextComponent.func_150260_c().length() / 64 + 1;
                currentEntry += width;
            }
            currentCount += currentEntry;
            if (currentCount >= 19) {
                currentList.setTextSize(currentCount - currentEntry);
                currentList = new SizedList<CraftTweakerCommand>();
                this.pages.add(currentList);
                currentCount = 1 + currentEntry;
            }
            currentList.add(entry);
        }
        currentList.setTextSize(currentCount);
    }
    
    private static class SizedList<T>
    {
        private int textSize;
        private List<T> list;
        
        private SizedList() {
            this.textSize = 0;
            this.list = new ArrayList<T>();
        }
        
        public int getTextSize() {
            return this.textSize;
        }
        
        public void setTextSize(final int textSize) {
            this.textSize = textSize;
        }
        
        public List<T> getList() {
            return this.list;
        }
        
        public boolean add(final T t) {
            return this.list.add(t);
        }
    }
}

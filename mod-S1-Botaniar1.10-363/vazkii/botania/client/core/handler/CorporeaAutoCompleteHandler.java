// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import javax.annotation.Nonnull;
import java.util.SortedSet;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.List;

public class CorporeaAutoCompleteHandler
{
    private boolean isAutoCompleted;
    private String originalString;
    private List<CompletionData> completions;
    private int position;
    static final TreeSet<String> itemNames;
    private boolean tabLastTick;
    
    public CorporeaAutoCompleteHandler() {
        this.isAutoCompleted = false;
        this.originalString = "";
        this.completions = new ArrayList<CompletionData>();
        this.tabLastTick = false;
    }
    
    public static void updateItemList() {
        CorporeaAutoCompleteHandler.itemNames.clear();
        final Iterator<Item> iterator = Item.field_150901_e.iterator();
        final NonNullList<ItemStack> curList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        while (iterator.hasNext()) {
            final Item item = iterator.next();
            if (item != null && item.func_77640_w() != null) {
                curList.clear();
                try {
                    item.func_150895_a((CreativeTabs)null, (NonNullList)curList);
                    for (final ItemStack stack : curList) {
                        CorporeaAutoCompleteHandler.itemNames.add(CorporeaHelper.stripControlCodes(stack.func_82833_r().trim()));
                    }
                }
                catch (final Exception ex) {}
            }
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
        if (!(screen instanceof GuiChat)) {
            this.isAutoCompleted = false;
            return;
        }
        final GuiChat chat = (GuiChat)screen;
        if (this.isAutoCompleted) {
            final boolean valid = false;
            if (!valid) {
                this.isAutoCompleted = false;
            }
        }
        if (!Keyboard.isKeyDown(15)) {
            this.tabLastTick = false;
            return;
        }
        if (this.tabLastTick) {
            return;
        }
        this.tabLastTick = true;
        if (!CorporeaHelper.shouldAutoComplete()) {
            return;
        }
        if (!this.isAutoCompleted) {
            this.buildAutoCompletes(chat.field_146415_a, chat);
        }
        if (this.isAutoCompleted && !this.completions.isEmpty()) {
            this.advanceAutoComplete(chat.field_146415_a, chat);
        }
    }
    
    private void advanceAutoComplete(final GuiTextField inputField, final GuiChat chat) {
        ++this.position;
        if (this.position >= this.completions.size()) {
            this.position -= this.completions.size();
        }
        final CompletionData data = this.completions.get(this.position);
        final String str = this.originalString.substring(0, this.originalString.length() - data.prefixLength) + data.string;
        inputField.func_146180_a(str);
    }
    
    private void buildAutoCompletes(final GuiTextField inputField, final GuiChat chat) {
        String leftOfCursor;
        if (inputField.func_146198_h() == 0) {
            leftOfCursor = "";
        }
        else {
            leftOfCursor = inputField.func_146179_b().substring(0, inputField.func_146198_h());
        }
        if (leftOfCursor.length() == 0 || leftOfCursor.charAt(0) == '/') {
            return;
        }
        this.completions = this.getNames(leftOfCursor);
        if (this.completions.isEmpty()) {
            return;
        }
        this.position = -1;
        final StringBuilder stringbuilder = new StringBuilder();
        for (final CompletionData data : this.completions) {
            if (stringbuilder.length() > 0) {
                stringbuilder.append(", ");
            }
            stringbuilder.append(data.string);
        }
        Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a((ITextComponent)new TextComponentString(stringbuilder.toString()), 1);
        this.isAutoCompleted = true;
        this.originalString = inputField.func_146179_b();
    }
    
    private List<CompletionData> getNames(final String prefix) {
        final String s = prefix.trim();
        if (s.isEmpty()) {
            return (List<CompletionData>)ImmutableList.of();
        }
        final TreeSet<CompletionData> result = new TreeSet<CompletionData>();
        final String[] words = s.split(" ");
        int i = words.length - 1;
        String curPrefix = words[i];
        while (i >= 0) {
            result.addAll(this.getNamesStartingWith(curPrefix.toLowerCase()));
            if (--i >= 0) {
                curPrefix = words[i] + " " + curPrefix;
            }
        }
        return new ArrayList<CompletionData>(result);
    }
    
    private List<CompletionData> getNamesStartingWith(final String prefix) {
        final ArrayList<CompletionData> result = new ArrayList<CompletionData>();
        final int length = prefix.length();
        final SortedSet<String> after = CorporeaAutoCompleteHandler.itemNames.tailSet(prefix);
        for (final String str : after) {
            if (!str.toLowerCase().startsWith(prefix)) {
                return result;
            }
            result.add(new CompletionData(str, length));
        }
        return result;
    }
    
    static {
        itemNames = new TreeSet<String>(String::compareToIgnoreCase);
    }
    
    private static class CompletionData implements Comparable<CompletionData>
    {
        private final String string;
        private final int prefixLength;
        
        public CompletionData(final String string, final int prefixLength) {
            this.string = string;
            this.prefixLength = prefixLength;
        }
        
        @Override
        public int compareTo(@Nonnull final CompletionData arg0) {
            return this.string.compareTo(arg0.string);
        }
    }
}

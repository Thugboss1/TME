// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import javax.annotation.Nonnull;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Book;
import net.minecraftforge.fml.common.eventhandler.Event;

public class BookEvent extends Event
{
    private final Book book;
    private final ItemStack stack;
    private final EntityPlayer player;
    
    protected BookEvent(final Book book, final ItemStack stack, final EntityPlayer player) {
        this.book = book;
        this.stack = stack;
        this.player = player;
    }
    
    public Book getBook() {
        return this.book;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @Cancelable
    public static class Open extends BookEvent
    {
        private static final ITextComponent DEFAULT_CANCEL;
        private ITextComponent canceledText;
        
        public Open(final Book book, final ItemStack stack, final EntityPlayer player) {
            super(book, stack, player);
            this.canceledText = Open.DEFAULT_CANCEL;
        }
        
        @Nonnull
        public ITextComponent getCanceledText() {
            return this.canceledText;
        }
        
        public void setCanceledText(@Nonnull final ITextComponent canceledText) {
            this.canceledText = canceledText;
        }
        
        static {
            DEFAULT_CANCEL = new TextComponentTranslation("text.open.failed", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED));
        }
    }
}

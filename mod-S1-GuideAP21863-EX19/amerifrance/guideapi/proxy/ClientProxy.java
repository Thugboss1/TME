// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.proxy;

import amerifrance.guideapi.api.IGuideItem;
import java.util.Iterator;
import net.minecraft.item.Item;
import amerifrance.guideapi.api.GuideAPI;
import net.minecraft.client.gui.GuiScreen;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import amerifrance.guideapi.api.BookEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundEvent;

public class ClientProxy extends CommonProxy
{
    @Override
    public void playSound(final SoundEvent sound) {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(sound, 1.0f));
    }
    
    @Override
    public void openEntry(final Book book, final CategoryAbstract categoryAbstract, final EntryAbstract entryAbstract, final EntityPlayer player, final ItemStack stack) {
        final BookEvent.Open event = new BookEvent.Open(book, stack, player);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            player.func_146105_b(event.getCanceledText(), true);
            return;
        }
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiEntry(book, categoryAbstract, entryAbstract, player, stack));
    }
    
    @Override
    public void initColors() {
        for (final ItemStack bookStack : GuideAPI.getBookToStack().values()) {
            Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
                final IGuideItem guideItem = (IGuideItem)stack.func_77973_b();
                if (guideItem.getBook(stack) != null && tintIndex == 0) {
                    return guideItem.getBook(stack).getColor().getRGB();
                }
                return -1;
            }, new Item[] { bookStack.func_77973_b() });
        }
    }
}

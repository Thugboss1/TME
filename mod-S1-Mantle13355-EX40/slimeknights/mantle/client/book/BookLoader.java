// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book;

import java.lang.reflect.Type;
import slimeknights.mantle.client.book.data.deserializer.HexStringDeserializer;
import com.google.gson.GsonBuilder;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Loader;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.mantle.client.book.action.protocol.ActionProtocol;
import slimeknights.mantle.client.book.action.StringActionProcessor;
import slimeknights.mantle.client.book.action.protocol.ProtocolGoToPage;
import slimeknights.mantle.client.book.data.content.ContentStructure;
import slimeknights.mantle.client.book.data.content.ContentBlockInteraction;
import slimeknights.mantle.client.book.data.content.ContentSmithing;
import slimeknights.mantle.client.book.data.content.ContentSmelting;
import slimeknights.mantle.client.book.data.content.ContentCrafting;
import slimeknights.mantle.client.book.data.content.ContentTextRightImage;
import slimeknights.mantle.client.book.data.content.ContentTextLeftImage;
import slimeknights.mantle.client.book.data.content.ContentTextImage;
import slimeknights.mantle.client.book.data.content.ContentImageText;
import slimeknights.mantle.client.book.data.content.ContentImage;
import slimeknights.mantle.client.book.data.content.ContentText;
import slimeknights.mantle.client.book.data.content.ContentBlank;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.mantle.network.book.PacketUpdateSavedPage;
import slimeknights.mantle.network.NetworkWrapper;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.content.PageContent;
import java.util.HashMap;
import com.google.gson.Gson;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public class BookLoader implements IResourceManagerReloadListener
{
    public static final Gson GSON;
    private static final HashMap<String, Class<? extends PageContent>> typeToContentMap;
    private static final HashMap<String, BookData> books;
    private static final NetworkWrapper wrapper;
    
    public BookLoader() {
        BookLoader.wrapper.registerPacketServer(PacketUpdateSavedPage.class);
        registerPageType("blank", ContentBlank.class);
        registerPageType("text", ContentText.class);
        registerPageType("image", ContentImage.class);
        registerPageType("image with text below", ContentImageText.class);
        registerPageType("text with image below", ContentTextImage.class);
        registerPageType("text with left image etch", ContentTextLeftImage.class);
        registerPageType("text with right image etch", ContentTextRightImage.class);
        registerPageType("crafting", ContentCrafting.class);
        registerPageType("smelting", ContentSmelting.class);
        registerPageType("smithing", ContentSmithing.class);
        registerPageType("block interaction", ContentBlockInteraction.class);
        registerPageType("structure", ContentStructure.class);
        StringActionProcessor.registerProtocol(new ProtocolGoToPage());
        StringActionProcessor.registerProtocol(new ProtocolGoToPage(true, "go-to-page-rtn"));
    }
    
    public static void registerPageType(final String name, final Class<? extends PageContent> clazz) {
        if (BookLoader.typeToContentMap.containsKey(name)) {
            throw new IllegalArgumentException("Page type " + name + " already in use.");
        }
        BookLoader.typeToContentMap.put(name, clazz);
    }
    
    public static Class<? extends PageContent> getPageType(final String name) {
        return BookLoader.typeToContentMap.get(name);
    }
    
    public static BookData registerBook(final String name, final BookRepository... repositories) {
        return registerBook(name, true, true, repositories);
    }
    
    public static BookData registerBook(final String name, final boolean appendIndex, final boolean appendContentTable, final BookRepository... repositories) {
        final BookData info = new BookData(repositories);
        BookLoader.books.put(name.contains(":") ? name : (Loader.instance().activeModContainer().getModId() + ":" + name), info);
        if (appendIndex) {
            info.addTransformer(BookTransformer.IndexTranformer());
        }
        if (appendContentTable) {
            info.addTransformer(BookTransformer.contentTableTransformer());
        }
        return info;
    }
    
    public static void updateSavedPage(final EntityPlayer player, final ItemStack item, final String page) {
        if (player == null) {
            return;
        }
        if (player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b()) {
            return;
        }
        BookHelper.writeSavedPage(item, page);
        BookLoader.wrapper.network.sendToServer((IMessage)new PacketUpdateSavedPage(page));
    }
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        BookLoader.books.forEach((s, bookData) -> bookData.reset());
    }
    
    static {
        GSON = new GsonBuilder().registerTypeAdapter((Type)Integer.TYPE, (Object)new HexStringDeserializer()).create();
        typeToContentMap = new HashMap<String, Class<? extends PageContent>>();
        books = new HashMap<String, BookData>();
        wrapper = new NetworkWrapper("mantle:books");
    }
}

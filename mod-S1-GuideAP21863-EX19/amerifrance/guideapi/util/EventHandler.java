// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.util;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import com.google.common.collect.Multimap;
import amerifrance.guideapi.api.IInfoRenderer;
import amerifrance.guideapi.api.util.TextHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.ScaledResolution;
import com.google.common.base.Strings;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.IGuideLinked;
import amerifrance.guideapi.api.IGuideItem;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.ItemHandlerHelper;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.GuideAPI;
import amerifrance.guideapi.ConfigHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "guideapi")
public class EventHandler
{
    @SubscribeEvent
    public static void onPlayerJoinWorld(final EntityJoinWorldEvent event) {
        if (!event.getEntity().field_70170_p.field_72995_K && event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            final NBTTagCompound tag = getModTag(player, "guideapi");
            if (ConfigHandler.canSpawnWithBooks) {
                for (final Book book : GuideAPI.getBooks().values()) {
                    if (ConfigHandler.SPAWN_BOOKS.getOrDefault(book, false) && !tag.func_74767_n("hasInitial" + book.getTitle())) {
                        ItemHandlerHelper.giveItemToPlayer(player, GuideAPI.getStackFromBook(book));
                        tag.func_74757_a("hasInitial" + book.getTitle(), true);
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void renderOverlay(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
            return;
        }
        final RayTraceResult rayTrace = Minecraft.func_71410_x().field_71476_x;
        if (rayTrace == null || rayTrace.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        ItemStack held = ItemStack.field_190927_a;
        Book book = null;
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack heldStack = player.func_184586_b(hand);
            if (heldStack.func_77973_b() instanceof IGuideItem) {
                held = heldStack;
                book = ((IGuideItem)heldStack.func_77973_b()).getBook(heldStack);
                break;
            }
        }
        if (book == null) {
            return;
        }
        final IBlockState state = world.func_180495_p(rayTrace.func_178782_a());
        String linkedEntry = null;
        if (state.func_177230_c() instanceof IGuideLinked) {
            final IGuideLinked linked = (IGuideLinked)state.func_177230_c();
            final ResourceLocation entryKey = linked.getLinkedEntry(world, rayTrace.func_178782_a(), player, held);
            if (entryKey != null) {
                for (final CategoryAbstract category : book.getCategoryList()) {
                    if (category.entries.containsKey(entryKey)) {
                        linkedEntry = category.getEntry(entryKey).getLocalizedName();
                        break;
                    }
                }
            }
        }
        if (!Strings.isNullOrEmpty(linkedEntry)) {
            final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
            final ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
            int drawX = scaledResolution.func_78326_a() / 2 + 10;
            int drawY = scaledResolution.func_78328_b() / 2 - 8;
            Minecraft.func_71410_x().func_175599_af().func_175042_a(held, drawX, drawY);
            drawY -= 2;
            drawX += 20;
            fontRenderer.func_175063_a(TextFormatting.WHITE + linkedEntry, (float)drawX, (float)drawY, 0);
            fontRenderer.func_175063_a(TextFormatting.WHITE.toString() + TextFormatting.ITALIC.toString() + TextHelper.localize("text.linked.open", new Object[0]), (float)drawX, (float)(drawY + 12), 0);
        }
        if (state.func_177230_c() instanceof IInfoRenderer.Block) {
            final IInfoRenderer infoRenderer = ((IInfoRenderer.Block)state.func_177230_c()).getInfoRenderer(book, world, rayTrace.func_178782_a(), state, rayTrace, player);
            if (book == ((IInfoRenderer.Block)state.func_177230_c()).getBook() && infoRenderer != null) {
                infoRenderer.drawInformation(book, world, rayTrace.func_178782_a(), state, rayTrace, player);
            }
        }
        final Multimap<Class<? extends Block>, IInfoRenderer> bookRenderers = GuideAPI.getInfoRenderers().get(book);
        if (bookRenderers == null) {
            return;
        }
        final Collection<IInfoRenderer> renderers = bookRenderers.get((Object)state.func_177230_c().getClass());
        for (final IInfoRenderer renderer : renderers) {
            renderer.drawInformation(book, world, rayTrace.func_178782_a(), state, rayTrace, player);
        }
    }
    
    public static NBTTagCompound getModTag(final EntityPlayer player, final String modName) {
        final NBTTagCompound tag = player.getEntityData();
        NBTTagCompound persistTag;
        if (tag.func_74764_b("PlayerPersisted")) {
            persistTag = tag.func_74775_l("PlayerPersisted");
        }
        else {
            persistTag = new NBTTagCompound();
            tag.func_74782_a("PlayerPersisted", (NBTBase)persistTag);
        }
        NBTTagCompound modTag;
        if (persistTag.func_74764_b(modName)) {
            modTag = persistTag.func_74775_l(modName);
        }
        else {
            modTag = new NBTTagCompound();
            persistTag.func_74782_a(modName, (NBTBase)modTag);
        }
        return modTag;
    }
}

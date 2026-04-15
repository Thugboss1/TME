// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import vazkii.botania.api.mana.IManaCollector;
import vazkii.botania.api.mana.TileSignature;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.block.subtile.functional.SubTileVinculotus;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class ClientTickHandler
{
    public static int ticksWithLexicaOpen;
    public static int pageFlipTicks;
    public static int ticksInGame;
    public static float partialTicks;
    public static float delta;
    public static float total;
    
    private ClientTickHandler() {
    }
    
    private static void calcDelta() {
        final float oldTotal = ClientTickHandler.total;
        ClientTickHandler.total = ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks;
        ClientTickHandler.delta = ClientTickHandler.total - oldTotal;
    }
    
    @SubscribeEvent
    public static void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            ClientTickHandler.partialTicks = event.renderTickTime;
        }
        else {
            calcDelta();
        }
    }
    
    @SubscribeEvent
    public static void clientTickEnd(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            RedStringRenderer.tick();
            ItemsRemainingRenderHandler.tick();
            if (Minecraft.func_71410_x().field_71441_e == null) {
                ManaNetworkHandler.instance.clear();
                SubTileVinculotus.existingFlowers.clear();
            }
            final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
            if (gui == null || !gui.func_73868_f()) {
                ++ClientTickHandler.ticksInGame;
                ClientTickHandler.partialTicks = 0.0f;
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                if (player != null && PlayerHelper.hasHeldItemClass(player, ModItems.twigWand)) {
                    for (final TileSignature sig : ImmutableList.copyOf((Collection)ManaNetworkHandler.instance.getAllCollectorsInWorld((World)Minecraft.func_71410_x().field_71441_e))) {
                        if (!sig.isRemote()) {
                            continue;
                        }
                        final TileEntity tile = sig.getTile();
                        if (!(tile instanceof IManaCollector)) {
                            continue;
                        }
                        ((IManaCollector)tile).onClientDisplayTick();
                    }
                }
            }
            final int ticksToOpen = 10;
            if (gui instanceof GuiLexicon) {
                if (ClientTickHandler.ticksWithLexicaOpen < 0) {
                    ClientTickHandler.ticksWithLexicaOpen = 0;
                }
                if (ClientTickHandler.ticksWithLexicaOpen < ticksToOpen) {
                    ++ClientTickHandler.ticksWithLexicaOpen;
                }
                if (ClientTickHandler.pageFlipTicks > 0) {
                    --ClientTickHandler.pageFlipTicks;
                }
            }
            else {
                ClientTickHandler.pageFlipTicks = 0;
                if (ClientTickHandler.ticksWithLexicaOpen > 0) {
                    if (ClientTickHandler.ticksWithLexicaOpen > ticksToOpen) {
                        ClientTickHandler.ticksWithLexicaOpen = ticksToOpen;
                    }
                    --ClientTickHandler.ticksWithLexicaOpen;
                }
            }
            calcDelta();
        }
    }
    
    public static void notifyPageChange() {
        if (ClientTickHandler.pageFlipTicks == 0) {
            ClientTickHandler.pageFlipTicks = 5;
        }
    }
    
    static {
        ClientTickHandler.ticksWithLexicaOpen = 0;
        ClientTickHandler.pageFlipTicks = 0;
        ClientTickHandler.ticksInGame = 0;
        ClientTickHandler.partialTicks = 0.0f;
        ClientTickHandler.delta = 0.0f;
        ClientTickHandler.total = 0.0f;
    }
}

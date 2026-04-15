// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.wiki.IWikiProvider;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.client.gui.FontRenderer;
import vazkii.botania.api.wiki.WikiHooks;
import net.minecraft.block.BlockLiquid;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.client.gui.Gui;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import vazkii.botania.client.core.helper.RenderHelper;
import org.lwjgl.opengl.GL11;
import java.awt.Color;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.item.ItemTwigWand;
import net.minecraft.client.gui.ScaledResolution;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Map;
import vazkii.botania.api.mana.ICreativeManaProvider;
import vazkii.botania.api.mana.IManaItem;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import vazkii.botania.common.item.equipment.bauble.ItemMonocle;
import vazkii.botania.common.Botania;
import vazkii.botania.common.item.ItemSextant;
import vazkii.botania.common.item.ItemCraftingHalo;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiChat;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import vazkii.botania.common.block.tile.corporea.TileCorporeaCrystalCube;
import vazkii.botania.common.block.tile.TileRuneAltar;
import vazkii.botania.common.block.tile.TileAltar;
import vazkii.botania.common.block.tile.mana.TilePool;
import vazkii.botania.api.lexicon.ILexicon;
import net.minecraft.world.World;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.profiler.Profiler;
import vazkii.botania.common.item.equipment.bauble.ItemDodgeRing;
import vazkii.botania.common.item.equipment.bauble.ItemFlightTiara;
import vazkii.botania.common.item.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaublesApi;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class HUDHandler
{
    public static final ResourceLocation manaBar;
    
    private HUDHandler() {
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onDrawScreenPre(final RenderGameOverlayEvent.Pre event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        if (event.getType() == RenderGameOverlayEvent.ElementType.HEALTH) {
            profiler.func_76320_a("botania-hud");
            final IItemHandler baublesInv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)mc.field_71439_g);
            final ItemStack headpiece = baublesInv.getStackInSlot(4);
            if (!headpiece.func_190926_b() && headpiece.func_77973_b() == ModItems.flightTiara) {
                profiler.func_76320_a("flugelTiara");
                ItemFlightTiara.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g, headpiece);
                profiler.func_76319_b();
            }
            ItemStack ring = baublesInv.getStackInSlot(1);
            Label_0170: {
                if (ring.func_190926_b() || !(ring.func_77973_b() instanceof ItemDodgeRing)) {
                    ring = baublesInv.getStackInSlot(2);
                    if (ring.func_190926_b()) {
                        break Label_0170;
                    }
                    if (!(ring.func_77973_b() instanceof ItemDodgeRing)) {
                        break Label_0170;
                    }
                }
                profiler.func_76320_a("dodgeRing");
                ItemDodgeRing.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g, ring, event.getPartialTicks());
                profiler.func_76319_b();
            }
            profiler.func_76319_b();
        }
    }
    
    @SubscribeEvent
    public static void onDrawScreenPost(final RenderGameOverlayEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        final ItemStack main = mc.field_71439_g.func_184614_ca();
        final ItemStack offhand = mc.field_71439_g.func_184592_cb();
        if (event.getType() == RenderGameOverlayEvent.ElementType.ALL) {
            profiler.func_76320_a("botania-hud");
            final RayTraceResult pos = mc.field_71476_x;
            if (pos != null) {
                final IBlockState state = (pos.field_72313_a == RayTraceResult.Type.BLOCK) ? mc.field_71441_e.func_180495_p(pos.func_178782_a()) : null;
                final Block block = (state == null) ? null : state.func_177230_c();
                final TileEntity tile = (pos.field_72313_a == RayTraceResult.Type.BLOCK) ? mc.field_71441_e.func_175625_s(pos.func_178782_a()) : null;
                if (PlayerHelper.hasAnyHeldItem((EntityPlayer)mc.field_71439_g)) {
                    if (pos != null && PlayerHelper.hasHeldItem((EntityPlayer)mc.field_71439_g, ModItems.twigWand)) {
                        renderWandModeDisplay(PlayerHelper.getFirstHeldItem((EntityPlayer)mc.field_71439_g, ModItems.twigWand), event.getResolution());
                        if (block instanceof IWandHUD) {
                            profiler.func_76320_a("wandItem");
                            ((IWandHUD)block).renderHUD(mc, event.getResolution(), (World)mc.field_71441_e, pos.func_178782_a());
                            profiler.func_76319_b();
                        }
                    }
                    else if (block != null && PlayerHelper.hasHeldItemClass((EntityPlayer)mc.field_71439_g, ILexicon.class)) {
                        drawLexiconHUD(PlayerHelper.getFirstHeldItemClass((EntityPlayer)mc.field_71439_g, ILexicon.class), state, pos, event.getResolution());
                    }
                    if (tile instanceof TilePool && !mc.field_71439_g.func_184614_ca().func_190926_b()) {
                        renderPoolRecipeHUD(event.getResolution(), (TilePool)tile, mc.field_71439_g.func_184614_ca());
                    }
                }
                if (!PlayerHelper.hasHeldItemClass((EntityPlayer)mc.field_71439_g, ILexicon.class)) {
                    if (tile instanceof TileAltar) {
                        ((TileAltar)tile).renderHUD(mc, event.getResolution());
                    }
                    else if (tile instanceof TileRuneAltar) {
                        ((TileRuneAltar)tile).renderHUD(mc, event.getResolution());
                    }
                    else if (tile instanceof TileCorporeaCrystalCube) {
                        renderCrystalCubeHUD(event.getResolution(), (TileCorporeaCrystalCube)tile);
                    }
                }
            }
            TileCorporeaIndex.getInputHandler();
            if (!TileCorporeaIndex.InputHandler.getNearbyIndexes((EntityPlayer)mc.field_71439_g).isEmpty() && mc.field_71462_r != null && mc.field_71462_r instanceof GuiChat) {
                profiler.func_76320_a("nearIndex");
                renderNearIndexDisplay(event.getResolution());
                profiler.func_76319_b();
            }
            if (MultiblockRenderHandler.currentMultiblock != null && MultiblockRenderHandler.anchor == null) {
                profiler.func_76320_a("multiblockRightClick");
                final String s = I18n.func_135052_a("botaniamisc.rightClickToAnchor", new Object[0]);
                mc.field_71466_p.func_175063_a(s, (float)(event.getResolution().func_78326_a() / 2 - mc.field_71466_p.func_78256_a(s) / 2), (float)(event.getResolution().func_78328_b() / 2 - 30), 16777215);
                profiler.func_76319_b();
            }
            if (!main.func_190926_b() && main.func_77973_b() instanceof ItemCraftingHalo) {
                profiler.func_76320_a("craftingHalo_main");
                ItemCraftingHalo.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g, main);
                profiler.func_76319_b();
            }
            else if (!offhand.func_190926_b() && offhand.func_77973_b() instanceof ItemCraftingHalo) {
                profiler.func_76320_a("craftingHalo_off");
                ItemCraftingHalo.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g, offhand);
                profiler.func_76319_b();
            }
            if (!main.func_190926_b() && main.func_77973_b() instanceof ItemSextant) {
                profiler.func_76320_a("sextant");
                ItemSextant.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g, main);
                profiler.func_76319_b();
            }
            if (Botania.proxy.isClientPlayerWearingMonocle()) {
                profiler.func_76320_a("monocle");
                ItemMonocle.renderHUD(event.getResolution(), (EntityPlayer)mc.field_71439_g);
                profiler.func_76319_b();
            }
            profiler.func_76320_a("manaBar");
            final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
            if (!player.func_175149_v()) {
                int totalMana = 0;
                int totalMaxMana = 0;
                boolean anyRequest = false;
                boolean creative = false;
                final IItemHandler mainInv = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                final IItemHandler baublesInv = (IItemHandler)BaublesApi.getBaublesHandler(player);
                int size;
                final int invSize = size = mainInv.getSlots();
                if (baublesInv != null) {
                    size += baublesInv.getSlots();
                }
                for (int i = 0; i < size; ++i) {
                    final boolean useBaubles = i >= invSize;
                    final IItemHandler inv = useBaubles ? baublesInv : mainInv;
                    final ItemStack stack = inv.getStackInSlot(i - (useBaubles ? invSize : 0));
                    if (!stack.func_190926_b()) {
                        final Item item = stack.func_77973_b();
                        if (item instanceof IManaUsingItem) {
                            anyRequest = (anyRequest || ((IManaUsingItem)item).usesMana(stack));
                        }
                    }
                }
                final List<ItemStack> items = ManaItemHandler.getManaItems(player);
                for (final ItemStack stack2 : items) {
                    final Item item2 = stack2.func_77973_b();
                    if (!((IManaItem)item2).isNoExport(stack2)) {
                        totalMana += ((IManaItem)item2).getMana(stack2);
                        totalMaxMana += ((IManaItem)item2).getMaxMana(stack2);
                    }
                    if (item2 instanceof ICreativeManaProvider && ((ICreativeManaProvider)item2).isCreative(stack2)) {
                        creative = true;
                    }
                }
                final Map<Integer, ItemStack> baubles = ManaItemHandler.getManaBaubles(player);
                for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
                    final ItemStack stack3 = entry.getValue();
                    final Item item3 = stack3.func_77973_b();
                    if (!((IManaItem)item3).isNoExport(stack3)) {
                        totalMana += ((IManaItem)item3).getMana(stack3);
                        totalMaxMana += ((IManaItem)item3).getMaxMana(stack3);
                    }
                    if (item3 instanceof ICreativeManaProvider && ((ICreativeManaProvider)item3).isCreative(stack3)) {
                        creative = true;
                    }
                }
                if (anyRequest) {
                    renderManaInvBar(event.getResolution(), creative, totalMana, totalMaxMana);
                }
            }
            profiler.func_76318_c("itemsRemaining");
            ItemsRemainingRenderHandler.render(event.getResolution(), event.getPartialTicks());
            profiler.func_76319_b();
            profiler.func_76319_b();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    private static void renderWandModeDisplay(final ItemStack stack, final ScaledResolution res) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        profiler.func_76320_a("wandMode");
        int ticks = mc.field_71456_v.field_92017_k;
        ticks -= 15;
        if (ticks > 0) {
            final int alpha = Math.min(255, (int)(ticks * 256.0f / 10.0f));
            final int color = 52224 + (alpha << 24);
            final String disp = I18n.func_135052_a(ItemTwigWand.getModeString(stack), new Object[0]);
            final int x = res.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(disp) / 2;
            final int y = res.func_78328_b() - 70;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            mc.field_71466_p.func_175063_a(disp, (float)x, (float)y, color);
            GlStateManager.func_179084_k();
        }
        profiler.func_76319_b();
    }
    
    private static void renderManaInvBar(final ScaledResolution res, final boolean hasCreative, final int totalMana, final int totalMaxMana) {
        final Minecraft mc = Minecraft.func_71410_x();
        int width = 182;
        final int x = res.func_78326_a() / 2 - width / 2;
        final int y = res.func_78328_b() - ConfigHandler.manaBarHeight;
        if (!hasCreative) {
            if (totalMaxMana == 0) {
                width = 0;
            }
            else {
                width *= (int)(totalMana / (double)totalMaxMana);
            }
        }
        if (width == 0) {
            if (totalMana <= 0) {
                return;
            }
            width = 1;
        }
        final Color color = new Color(Color.HSBtoRGB(0.55f, (float)Math.min(1.0, Math.sin(System.currentTimeMillis() / 200.0) * 0.5 + 1.0), 1.0f));
        GL11.glColor4ub((byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue(), (byte)(255 - color.getRed()));
        mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.drawTexturedModalRect(x, y, 0.0f, 0, 251, width, 5);
        GlStateManager.func_179084_k();
        GL11.glColor4ub((byte)(-1), (byte)(-1), (byte)(-1), (byte)(-1));
    }
    
    private static void renderPoolRecipeHUD(final ScaledResolution res, final TilePool tile, final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        profiler.func_76320_a("poolRecipe");
        final RecipeManaInfusion recipe = TilePool.getMatchingRecipe(stack, tile.func_145831_w().func_180495_p(tile.func_174877_v().func_177977_b()));
        if (recipe != null) {
            final int x = res.func_78326_a() / 2 - 11;
            final int y = res.func_78328_b() / 2 + 10;
            final int u = (tile.getCurrentMana() >= recipe.getManaToConsume()) ? 0 : 22;
            final int v = (mc.field_71439_g.func_70005_c_().equals("haighyorkie") && mc.field_71439_g.func_70093_af()) ? 23 : 8;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
            RenderHelper.drawTexturedModalRect(x, y, 0.0f, u, v, 22, 15);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            net.minecraft.client.renderer.RenderHelper.func_74520_c();
            mc.func_175599_af().func_180450_b(stack, x - 20, y);
            mc.func_175599_af().func_180450_b(recipe.getOutput(), x + 26, y);
            mc.func_175599_af().func_175030_a(mc.field_71466_p, recipe.getOutput(), x + 26, y);
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179084_k();
        }
        profiler.func_76319_b();
    }
    
    private static void renderCrystalCubeHUD(final ScaledResolution res, final TileCorporeaCrystalCube tile) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        profiler.func_76320_a("crystalCube");
        final ItemStack target = tile.getRequestTarget();
        if (!target.func_190926_b()) {
            final String s1 = target.func_82833_r();
            final String s2 = tile.getItemCount() + "x";
            final int strlen = Math.max(mc.field_71466_p.func_78256_a(s1), mc.field_71466_p.func_78256_a(s2));
            final int w = res.func_78326_a();
            final int h = res.func_78328_b();
            final int boxH = h / 2 + (tile.locked ? 20 : 10);
            Gui.func_73734_a(w / 2 + 8, h / 2 - 12, w / 2 + strlen + 32, boxH, 1140850688);
            Gui.func_73734_a(w / 2 + 6, h / 2 - 14, w / 2 + strlen + 34, boxH + 2, 1140850688);
            mc.field_71466_p.func_175063_a(target.func_82833_r(), (float)(w / 2 + 30), (float)(h / 2 - 10), 6711039);
            mc.field_71466_p.func_175063_a(tile.getItemCount() + "x", (float)(w / 2 + 30), (float)(h / 2), 16777215);
            if (tile.locked) {
                mc.field_71466_p.func_175063_a(I18n.func_135052_a("botaniamisc.locked", new Object[0]), (float)(w / 2 + 30), (float)(h / 2 + 10), 16755200);
            }
            net.minecraft.client.renderer.RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            mc.func_175599_af().func_180450_b(target, w / 2 + 10, h / 2 - 10);
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
        }
        profiler.func_76319_b();
    }
    
    private static void drawLexiconHUD(final ItemStack stack, final IBlockState state, final RayTraceResult pos, final ScaledResolution res) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Block block = state.func_177230_c();
        final Profiler profiler = mc.field_71424_I;
        profiler.func_76320_a("lexicon");
        FontRenderer font = mc.field_71466_p;
        boolean draw = false;
        String drawStr = "";
        String secondLine = "";
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final int sx = res.func_78326_a() / 2 - 17;
        final int sy = res.func_78328_b() / 2 + 2;
        if (block instanceof ILexiconable) {
            final LexiconEntry entry = ((ILexiconable)block).getEntry((World)mc.field_71441_e, pos.func_178782_a(), (EntityPlayer)mc.field_71439_g, stack);
            if (entry != null) {
                if (!((ILexicon)stack.func_77973_b()).isKnowledgeUnlocked(stack, entry.getKnowledgeType())) {
                    font = mc.field_71464_q;
                }
                drawStr = I18n.func_135052_a(entry.getUnlocalizedName(), new Object[0]);
                secondLine = TextFormatting.ITALIC + I18n.func_135052_a(entry.getTagline(), new Object[0]);
                draw = true;
            }
        }
        if (!ConfigHandler.lexicaOfflineMode && !draw && pos.field_72308_g == null) {
            profiler.func_76320_a("wikiLookup");
            if (!block.isAir(state, (IBlockAccess)mc.field_71441_e, pos.func_178782_a()) && !(block instanceof BlockLiquid)) {
                final IWikiProvider provider = WikiHooks.getWikiFor(block);
                final String url = provider.getWikiURL((World)mc.field_71441_e, pos, (EntityPlayer)mc.field_71439_g);
                if (url != null && !url.isEmpty()) {
                    final String name = provider.getBlockName((World)mc.field_71441_e, pos, (EntityPlayer)mc.field_71439_g);
                    final String wikiName = provider.getWikiName((World)mc.field_71441_e, pos, (EntityPlayer)mc.field_71439_g);
                    drawStr = name + " @ " + TextFormatting.AQUA + wikiName;
                    draw = true;
                }
            }
            profiler.func_76319_b();
        }
        if (draw) {
            if (!mc.field_71439_g.func_70093_af()) {
                drawStr = "?";
                secondLine = "";
                font = mc.field_71466_p;
            }
            mc.func_175599_af().func_175042_a(new ItemStack(ModItems.lexicon), sx, sy);
            GlStateManager.func_179140_f();
            font.func_175063_a(drawStr, (float)(sx + 20), (float)(sy + 4), -1);
            font.func_175063_a(secondLine, (float)(sx + 20), (float)(sy + 14), -5592406);
            if (!mc.field_71439_g.func_70093_af()) {
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                mc.field_71466_p.func_175063_a(TextFormatting.BOLD + mc.field_71474_y.field_74311_E.getDisplayName(), (float)((sx + 10) * 2 - 16), (float)((sy + 8) * 2 + 20), -1);
                GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        profiler.func_76319_b();
    }
    
    private static void renderNearIndexDisplay(final ScaledResolution res) {
        final Minecraft mc = Minecraft.func_71410_x();
        final String txt0 = I18n.func_135052_a("botaniamisc.nearIndex0", new Object[0]);
        final String txt2 = TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.nearIndex1", new Object[0]);
        final String txt3 = TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.nearIndex2", new Object[0]);
        final int l = Math.max(mc.field_71466_p.func_78256_a(txt0), Math.max(mc.field_71466_p.func_78256_a(txt2), mc.field_71466_p.func_78256_a(txt3))) + 20;
        final int x = res.func_78326_a() - l - 20;
        final int y = res.func_78328_b() - 60;
        Gui.func_73734_a(x - 6, y - 6, x + l + 6, y + 37, 1140850688);
        Gui.func_73734_a(x - 4, y - 4, x + l + 4, y + 35, 1140850688);
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        mc.func_175599_af().func_180450_b(new ItemStack(ModBlocks.corporeaIndex), x, y + 10);
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        mc.field_71466_p.func_175063_a(txt0, (float)(x + 20), (float)y, 16777215);
        mc.field_71466_p.func_175063_a(txt2, (float)(x + 20), (float)(y + 14), 16777215);
        mc.field_71466_p.func_175063_a(txt3, (float)(x + 20), (float)(y + 24), 16777215);
    }
    
    public static void drawSimpleManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final Minecraft mc = Minecraft.func_71410_x();
        int x = res.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(name) / 2;
        int y = res.func_78328_b() / 2 + 10;
        mc.field_71466_p.func_175063_a(name, (float)x, (float)y, color);
        x = res.func_78326_a() / 2 - 51;
        y += 10;
        renderManaBar(x, y, color, (mana < 0) ? 0.5f : 1.0f, mana, maxMana);
        if (mana < 0) {
            final String text = I18n.func_135052_a("botaniamisc.statusUnknown", new Object[0]);
            x = res.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(text) / 2;
            --y;
            mc.field_71466_p.func_78276_b(text, x, y, color);
        }
        GlStateManager.func_179084_k();
    }
    
    public static void drawComplexManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res, final ItemStack bindDisplay, final boolean properlyBound) {
        drawSimpleManaHUD(color, mana, maxMana, name, res);
        final Minecraft mc = Minecraft.func_71410_x();
        final int x = res.func_78326_a() / 2 + 55;
        final int y = res.func_78328_b() / 2 + 12;
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        mc.func_175599_af().func_180450_b(bindDisplay, x, y);
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        if (properlyBound) {
            mc.field_71466_p.func_175063_a("\u2714", (float)(x + 10), (float)(y + 9), 19456);
            mc.field_71466_p.func_175063_a("\u2714", (float)(x + 10), (float)(y + 8), 774669);
        }
        else {
            mc.field_71466_p.func_175063_a("\u2718", (float)(x + 10), (float)(y + 9), 4980736);
            mc.field_71466_p.func_175063_a("\u2718", (float)(x + 10), (float)(y + 8), 13764621);
        }
        GlStateManager.func_179126_j();
    }
    
    public static void renderManaBar(final int x, final int y, final int color, final float alpha, final int mana, final int maxMana) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
        RenderHelper.drawTexturedModalRect(x, y, 0.0f, 0, 0, 102, 5);
        int manaPercentage = Math.max(0, (int)(mana / (double)maxMana * 100.0));
        if (manaPercentage == 0 && mana > 0) {
            manaPercentage = 1;
        }
        RenderHelper.drawTexturedModalRect(x + 1, y + 1, 0.0f, 0, 5, 100, 3);
        final Color color_ = new Color(color);
        GL11.glColor4ub((byte)color_.getRed(), (byte)color_.getGreen(), (byte)color_.getBlue(), (byte)(255.0f * alpha));
        RenderHelper.drawTexturedModalRect(x + 1, y + 1, 0.0f, 0, 5, Math.min(100, manaPercentage), 3);
        GL11.glColor4ub((byte)(-1), (byte)(-1), (byte)(-1), (byte)(-1));
    }
    
    static {
        manaBar = new ResourceLocation("botania:textures/gui/manaHud.png");
    }
}

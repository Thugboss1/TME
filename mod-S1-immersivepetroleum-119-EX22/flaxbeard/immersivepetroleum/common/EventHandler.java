// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import flaxbeard.immersivepetroleum.common.blocks.BlockNapalm;
import java.util.Collection;
import org.lwjgl.opengl.GL11;
import blusunrize.immersiveengineering.common.items.ItemChemthrower;
import blusunrize.immersiveengineering.common.items.ItemDrill;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import java.util.ArrayList;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.util.math.Vec3i;
import java.util.Set;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import java.util.HashSet;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderBlockOverlayEvent;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.client.gui.FontRenderer;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import blusunrize.immersiveengineering.client.ClientProxy;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCoresample;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import flaxbeard.immersivepetroleum.common.network.MessageReservoirListSync;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fluids.Fluid;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import java.text.DecimalFormat;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.api.Lib;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.common.items.ItemCoresample;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.lib.manual.IManualPage;
import blusunrize.lib.manual.ManualInstance;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import flaxbeard.immersivepetroleum.common.network.CloseBookPacket;
import flaxbeard.immersivepetroleum.common.network.IPPacketHandler;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.api.ManualPageMultiblock;
import blusunrize.lib.manual.gui.GuiManual;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.world.World;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "immersivepetroleum")
public class EventHandler
{
    private static Object lastGui;
    public static Map<World, List<BlockPos>> napalmPositions;
    public static Map<World, List<BlockPos>> toRemove;
    
    @SubscribeEvent
    public static void onSave(final WorldEvent.Save event) {
        IPSaveData.setDirty(0);
    }
    
    @SubscribeEvent
    public static void onUnload(final WorldEvent.Unload event) {
        IPSaveData.setDirty(0);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void guiOpen(final GuiOpenEvent event) {
        if (event.getGui() == null && EventHandler.lastGui instanceof GuiManual) {
            final GuiManual gui = (GuiManual)EventHandler.lastGui;
            String name = null;
            final ManualInstance inst = gui.getManual();
            if (inst != null) {
                final ManualInstance.ManualEntry entry = inst.getEntry(gui.getSelectedEntry());
                if (entry != null) {
                    final IManualPage[] pages = entry.getPages();
                    for (int i = 0; i < pages.length; ++i) {
                        final IManualPage page = pages[i];
                        if (page instanceof ManualPageMultiblock) {
                            final ManualPageMultiblock mbPage = (ManualPageMultiblock)page;
                            final MultiblockHandler.IMultiblock mb = (MultiblockHandler.IMultiblock)ReflectionHelper.getPrivateValue((Class)ManualPageMultiblock.class, (Object)mbPage, 0);
                            if (mb != null && (name == null || i == gui.page)) {
                                name = mb.getUniqueName();
                            }
                        }
                    }
                }
            }
            final EntityPlayer p = (EntityPlayer)ClientUtils.mc().field_71439_g;
            final ItemStack mainItem = p.func_184614_ca();
            final ItemStack offItem = p.func_184592_cb();
            final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() == IEContent.itemTool && mainItem.func_77952_i() == 3;
            final boolean off = !offItem.func_190926_b() && offItem.func_77973_b() == IEContent.itemTool && offItem.func_77952_i() == 3;
            final ItemStack target = main ? mainItem : offItem;
            if (main || off) {
                IPPacketHandler.INSTANCE.sendToServer((IMessage)new CloseBookPacket(name));
                if (name == null && ItemNBTHelper.hasKey(target, "lastMultiblock")) {
                    ItemNBTHelper.remove(target, "lastMultiblock");
                }
                else if (name != null) {
                    ItemNBTHelper.setString(target, "lastMultiblock", name);
                }
            }
        }
        EventHandler.lastGui = event.getGui();
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void renderLast(final RenderWorldLastEvent event) {
        GlStateManager.func_179094_E();
        final Minecraft mc = Minecraft.func_71410_x();
        if (Config.IPConfig.sample_displayBorder && mc.field_71439_g != null) {
            final ItemStack mainItem = mc.field_71439_g.func_184614_ca();
            final ItemStack secondItem = mc.field_71439_g.func_184592_cb();
            final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() instanceof ItemCoresample && ItemNBTHelper.hasKey(mainItem, "coords");
            final boolean off = !secondItem.func_190926_b() && secondItem.func_77973_b() instanceof ItemCoresample && ItemNBTHelper.hasKey(secondItem, "coords");
            boolean chunkBorders = false;
            for (final EnumHand hand : EnumHand.values()) {
                if (OreDictionary.itemMatches(new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta()), ClientUtils.mc().field_71439_g.func_184586_b(hand), true)) {
                    chunkBorders = true;
                    break;
                }
            }
            if (!chunkBorders && ClientUtils.mc().field_71476_x != null && ClientUtils.mc().field_71476_x.field_72313_a == RayTraceResult.Type.BLOCK && ClientUtils.mc().field_71441_e.func_175625_s(ClientUtils.mc().field_71476_x.func_178782_a()) instanceof TileEntitySampleDrill) {
                chunkBorders = true;
            }
            final ItemStack target = main ? mainItem : secondItem;
            if (!chunkBorders && (main || off)) {
                final int[] coords = ItemNBTHelper.getIntArray(target, "coords");
                final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
                renderChunkBorder(coords[1] << 4, coords[2] << 4);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderChunkBorder(final int chunkX, final int chunkZ) {
        final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
        final double px = TileEntityRendererDispatcher.field_147554_b;
        final double py = TileEntityRendererDispatcher.field_147555_c;
        final double pz = TileEntityRendererDispatcher.field_147552_d;
        final int y = Math.min((int)player.field_70163_u - 2, player.func_130014_f_().func_175726_f(new BlockPos(chunkX, 0, chunkZ)).func_177442_v());
        final float h = (float)Math.max(32.0, player.field_70163_u - y + 4.0);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final float r = Lib.COLOUR_F_ImmersiveOrange[0];
        final float g = Lib.COLOUR_F_ImmersiveOrange[1];
        final float b = Lib.COLOUR_F_ImmersiveOrange[2];
        vertexbuffer.func_178969_c(chunkX - px, y + 2 - py, chunkZ - pz);
        GlStateManager.func_187441_d(5.0f);
        vertexbuffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, (double)h, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 0.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, (double)h, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 0.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, (double)h, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 0.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, (double)h, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        vertexbuffer.func_181662_b(16.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        tessellator.func_78381_a();
        vertexbuffer.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void handlePickupItem(final PlayerInteractEvent.RightClickBlock event) {
        final BlockPos pos = event.getPos();
        final IBlockState state = event.getWorld().func_180495_p(pos);
        if (!event.getWorld().field_72995_K && state.func_177230_c() == IEContent.blockMetalDevice1) {
            TileEntity te = event.getWorld().func_175625_s(pos);
            if (te instanceof TileEntitySampleDrill) {
                TileEntitySampleDrill drill = (TileEntitySampleDrill)te;
                if (drill.dummy != 0) {
                    te = event.getWorld().func_175625_s(pos.func_177982_a(0, -drill.dummy, 0));
                    if (te instanceof TileEntitySampleDrill) {
                        drill = (TileEntitySampleDrill)te;
                    }
                }
                if (!drill.sample.func_190926_b() && ItemNBTHelper.hasKey(drill.sample, "coords")) {
                    final int[] coords = ItemNBTHelper.getIntArray(drill.sample, "coords");
                    final World world = (World)DimensionManager.getWorld(coords[0]);
                    final PumpjackHandler.OilWorldInfo info = PumpjackHandler.getOilWorldInfo(world, coords[1], coords[2]);
                    if (info.getType() != null) {
                        ItemNBTHelper.setString(drill.sample, "resType", PumpjackHandler.getOilWorldInfo(world, coords[1], coords[2]).getType().name);
                        ItemNBTHelper.setInt(drill.sample, "oil", info.current);
                    }
                    else {
                        ItemNBTHelper.setInt(drill.sample, "oil", 0);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    @SideOnly(Side.CLIENT)
    public static void handleItemTooltip(final ItemTooltipEvent event) {
        final ItemStack stack = event.getItemStack();
        if (stack.func_77973_b() instanceof ItemCoresample && ItemNBTHelper.hasKey(stack, "oil")) {
            String resName = ItemNBTHelper.hasKey(stack, "resType") ? ItemNBTHelper.getString(stack, "resType") : null;
            if (ItemNBTHelper.hasKey(stack, "oil") && resName == null) {
                resName = "";
            }
            PumpjackHandler.ReservoirType res = null;
            for (final PumpjackHandler.ReservoirType type : PumpjackHandler.reservoirList.keySet()) {
                if (resName.equals(type.name)) {
                    res = type;
                }
            }
            final int amnt = ItemNBTHelper.getInt(stack, "oil");
            final List<String> tooltip = event.getToolTip();
            if (amnt > 0) {
                final int est = amnt / 1000 * 1000;
                final String test = new DecimalFormat("#,###.##").format(est);
                final Fluid f = FluidRegistry.getFluid(res.fluid);
                final String fluidName = f.getLocalizedName(new FluidStack(f, 1));
                tooltip.add(2, I18n.func_135052_a("chat.immersivepetroleum.info.coresample.oil", new Object[] { test, fluidName }));
            }
            else if (res != null && res.replenishRate > 0) {
                final Fluid f2 = FluidRegistry.getFluid(res.fluid);
                final String fluidName2 = f2.getLocalizedName(new FluidStack(f2, 1));
                tooltip.add(2, I18n.func_135052_a("chat.immersivepetroleum.info.coresample.oilRep", new Object[] { res.replenishRate, fluidName2 }));
            }
            else {
                tooltip.add(2, I18n.func_135052_a("chat.immersivepetroleum.info.coresample.noOil", new Object[0]));
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        ExcavatorHandler.allowPackets = true;
        if (!event.player.field_70170_p.field_72995_K) {
            final HashMap<PumpjackHandler.ReservoirType, Integer> packetMap = new HashMap<PumpjackHandler.ReservoirType, Integer>();
            for (final Map.Entry<PumpjackHandler.ReservoirType, Integer> e : PumpjackHandler.reservoirList.entrySet()) {
                if (e.getKey() != null && e.getValue() != null) {
                    packetMap.put(e.getKey(), e.getValue());
                }
            }
            IPPacketHandler.INSTANCE.sendToAll((IMessage)new MessageReservoirListSync(packetMap));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void renderCoresampleInfo(final RenderGameOverlayEvent.Post event) {
        if (ClientUtils.mc().field_71439_g != null && event.getType() == RenderGameOverlayEvent.ElementType.TEXT) {
            final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
            if (ClientUtils.mc().field_71476_x != null) {
                final boolean hammer = player.func_184586_b(EnumHand.MAIN_HAND) != null && Utils.isHammer(player.func_184586_b(EnumHand.MAIN_HAND));
                final RayTraceResult mop = ClientUtils.mc().field_71476_x;
                if (mop != null && mop.func_178782_a() != null) {
                    final TileEntity tileEntity = player.field_70170_p.func_175625_s(mop.func_178782_a());
                    if (tileEntity instanceof TileEntityCoresample) {
                        final IEBlockInterfaces.IBlockOverlayText overlayBlock = (IEBlockInterfaces.IBlockOverlayText)tileEntity;
                        final String[] text = overlayBlock.getOverlayText((EntityPlayer)ClientUtils.mc().field_71439_g, mop, hammer);
                        final boolean useNixie = overlayBlock.useNixieFont((EntityPlayer)ClientUtils.mc().field_71439_g, mop);
                        final ItemStack coresample = ((TileEntityCoresample)tileEntity).coresample;
                        if (ItemNBTHelper.hasKey(coresample, "oil") && text != null && text.length > 0) {
                            final String resName = ItemNBTHelper.hasKey(coresample, "resType") ? ItemNBTHelper.getString(coresample, "resType") : "";
                            final int amnt = ItemNBTHelper.getInt(coresample, "oil");
                            final FontRenderer font = useNixie ? ClientProxy.nixieFontOptional : ClientUtils.font();
                            final int col = (useNixie && blusunrize.immersiveengineering.common.Config.IEConfig.nixietubeFont) ? 16750848 : 16777215;
                            final int i = text.length;
                            PumpjackHandler.ReservoirType res = null;
                            for (final PumpjackHandler.ReservoirType type : PumpjackHandler.reservoirList.keySet()) {
                                if (resName.equals(type.name)) {
                                    res = type;
                                }
                            }
                            String s = I18n.func_135052_a("chat.immersivepetroleum.info.coresample.noOil", new Object[0]);
                            if (amnt > 0) {
                                final int est = amnt / 1000 * 1000;
                                final String test = new DecimalFormat("#,###.##").format(est);
                                final Fluid f = FluidRegistry.getFluid(res.fluid);
                                final String fluidName = f.getLocalizedName(new FluidStack(f, 1));
                                s = I18n.func_135052_a("chat.immersivepetroleum.info.coresample.oil", new Object[] { test, fluidName });
                            }
                            else if (res != null && res.replenishRate > 0) {
                                final Fluid f2 = FluidRegistry.getFluid(res.fluid);
                                final String fluidName2 = f2.getLocalizedName(new FluidStack(f2, 1));
                                s = I18n.func_135052_a("chat.immersivepetroleum.info.coresample.oilRep", new Object[] { res.replenishRate, fluidName2 });
                            }
                            font.func_175065_a(s, (float)(event.getResolution().func_78326_a() / 2 + 8), (float)(event.getResolution().func_78328_b() / 2 + 8 + i * font.field_78288_b), col, true);
                        }
                    }
                }
                else if (mop != null && mop.field_72308_g != null && mop.field_72308_g instanceof EntitySpeedboat) {
                    final String[] text2 = ((EntitySpeedboat)mop.field_72308_g).getOverlayText((EntityPlayer)ClientUtils.mc().field_71439_g, mop);
                    if (text2 != null && text2.length > 0) {
                        final FontRenderer font2 = ClientUtils.font();
                        final int col2 = 16777215;
                        int j = 0;
                        for (final String s2 : text2) {
                            if (s2 != null) {
                                font2.func_175065_a(s2, (float)(event.getResolution().func_78326_a() / 2 + 8), (float)(event.getResolution().func_78328_b() / 2 + 8 + j++ * font2.field_78288_b), col2, true);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void handleBoatImmunity(final LivingAttackEvent event) {
        if (event.getSource() == DamageSource.field_76371_c || event.getSource() == DamageSource.field_76370_b || event.getSource() == DamageSource.field_76372_a) {
            final EntityLivingBase entity = event.getEntityLiving();
            if (entity.func_184187_bx() instanceof EntitySpeedboat) {
                final EntitySpeedboat boat = (EntitySpeedboat)entity.func_184187_bx();
                if (boat.isFireproof) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void handleBoatImmunity(final TickEvent.PlayerTickEvent event) {
        final EntityPlayer entity = event.player;
        if (entity.func_70027_ad() && entity.func_184187_bx() instanceof EntitySpeedboat) {
            final EntitySpeedboat boat = (EntitySpeedboat)entity.func_184187_bx();
            if (boat.isFireproof) {
                entity.func_70066_B();
                final DataParameter<Byte> FLAGS = EntitySpeedboat.getFlags();
                final byte b0 = (byte)entity.func_184212_Q().func_187225_a((DataParameter)FLAGS);
                entity.func_184212_Q().func_187227_b((DataParameter)FLAGS, (Object)(byte)(b0 & 0xFFFFFFFE));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void handleBoatImmunity(final RenderBlockOverlayEvent event) {
        final EntityPlayer entity = event.getPlayer();
        if (event.getOverlayType() == RenderBlockOverlayEvent.OverlayType.FIRE && entity.func_70027_ad() && entity.func_184187_bx() instanceof EntitySpeedboat) {
            final EntitySpeedboat boat = (EntitySpeedboat)entity.func_184187_bx();
            if (boat.isFireproof) {
                event.setCanceled(true);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void handleFireRender(final RenderPlayerEvent.Pre event) {
        final EntityPlayer entity = event.getEntityPlayer();
        if (entity.func_70027_ad() && entity.func_184187_bx() instanceof EntitySpeedboat) {
            final EntitySpeedboat boat = (EntitySpeedboat)entity.func_184187_bx();
            if (boat.isFireproof) {
                entity.func_70066_B();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void handleLubricatingMachinesClient(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && Minecraft.func_71410_x().field_71441_e != null) {
            handleLubricatingMachines((World)Minecraft.func_71410_x().field_71441_e);
        }
    }
    
    @SubscribeEvent
    public static void handleLubricatingMachinesServer(final TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            handleLubricatingMachines(event.world);
        }
    }
    
    public static void handleLubricatingMachines(final World world) {
        final Set<LubricatedHandler.LubricatedTileInfo> toRemove = new HashSet<LubricatedHandler.LubricatedTileInfo>();
        for (final LubricatedHandler.LubricatedTileInfo info : LubricatedHandler.lubricatedTiles) {
            if (info.world == world.field_73011_w.getDimension() && world.func_175697_a(info.pos, 0)) {
                final TileEntity te = world.func_175625_s(info.pos);
                final LubricatedHandler.ILubricationHandler h = LubricatedHandler.getHandlerForTile(te);
                if (h == null) {
                    continue;
                }
                if (h.isMachineEnabled(world, te)) {
                    h.lubricate(world, info.ticks, te);
                }
                if (world.field_72995_K) {
                    final int n = Block.func_176210_f(IPContent.blockFluidLubricant.func_176223_P());
                    if (te instanceof TileEntityMultiblockPart) {
                        final TileEntityMultiblockPart part = (TileEntityMultiblockPart)te;
                        for (int numBlocks = h.getStructureDimensions()[0] * h.getStructureDimensions()[1] * h.getStructureDimensions()[2], i = 0; i < numBlocks; ++i) {
                            final BlockPos pos = part.getBlockPosForPos(i);
                            final TileEntity te2 = world.func_175625_s(info.pos);
                            if (te2 != null && te2 instanceof TileEntityMultiblockPart && ((TileEntityMultiblockPart)te2).master() == part.master()) {
                                for (final EnumFacing facing : EnumFacing.field_176754_o) {
                                    if (world.field_73012_v.nextInt(30) == 0 && world.func_180495_p(pos.func_177972_a(facing)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177972_a(facing))) {
                                        final Vec3i direction = facing.func_176730_m();
                                        world.func_175688_a(EnumParticleTypes.BLOCK_DUST, (double)(pos.func_177958_n() + 0.5f + direction.func_177958_n() * 0.65f), (double)(pos.func_177956_o() + 1), (double)(pos.func_177952_p() + 0.5f + direction.func_177952_p() * 0.65f), 0.0, 0.0, 0.0, new int[] { n });
                                    }
                                }
                            }
                        }
                    }
                }
                final LubricatedHandler.LubricatedTileInfo lubricatedTileInfo = info;
                --lubricatedTileInfo.ticks;
                if (info.ticks != 0) {
                    continue;
                }
                toRemove.add(info);
            }
        }
        for (final LubricatedHandler.LubricatedTileInfo info : toRemove) {
            LubricatedHandler.lubricatedTiles.remove(info);
        }
    }
    
    @SubscribeEvent
    public static void onEntityJoiningWorld(final EntityJoinWorldEvent event) {
        if (Config.IPConfig.Miscellaneous.autounlock_recipes && event.getEntity() instanceof EntityPlayer) {
            if (event.getEntity() instanceof FakePlayer) {
                return;
            }
            final List<IRecipe> l = new ArrayList<IRecipe>();
            for (final IRecipe recipe : CraftingManager.field_193380_a) {
                final String name = recipe.getRegistryName().toString();
                if (name.length() > 18 && name.substring(0, "immersivepetroleum".length()).equals("immersivepetroleum") && recipe.func_77571_b().func_77973_b() != Item.func_150898_a(Blocks.field_150350_a)) {
                    l.add(recipe);
                }
            }
            ((EntityPlayer)event.getEntity()).func_192021_a((List)l);
        }
    }
    
    @SubscribeEvent
    public static void test(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {}
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onRenderOverlayPost(final RenderGameOverlayEvent.Post event) {
        if (ClientUtils.mc().field_71439_g != null && event.getType() == RenderGameOverlayEvent.ElementType.TEXT) {
            final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
            if (player.func_184187_bx() instanceof EntitySpeedboat) {
                int offset = 0;
                for (final EnumHand hand : EnumHand.values()) {
                    if (!player.func_184586_b(hand).func_190926_b()) {
                        final ItemStack equipped = player.func_184586_b(hand);
                        if ((equipped.func_77973_b() instanceof ItemDrill && equipped.func_77952_i() == 0) || equipped.func_77973_b() instanceof ItemChemthrower) {
                            offset -= 85;
                        }
                    }
                }
                ClientUtils.bindTexture("immersivepetroleum:textures/gui/hud_elements.png");
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                final float dx = (float)(event.getResolution().func_78326_a() - 16);
                final float dy = (float)event.getResolution().func_78328_b();
                GL11.glPushMatrix();
                GL11.glTranslated((double)dx, (double)(dy + offset), 0.0);
                final int w = 31;
                final int h = 62;
                final double uMin = 0.69921875;
                final double uMax = 0.8203125;
                final double vMin = 0.03515625;
                final double vMax = 0.27734375;
                ClientUtils.drawTexturedRect(-24.0f, -68.0f, (float)w, (float)h, new double[] { uMin, uMax, vMin, vMax });
                GL11.glTranslated(-23.0, -37.0, 0.0);
                final EntitySpeedboat boat = (EntitySpeedboat)player.func_184187_bx();
                final int capacity = boat.getMaxFuel();
                final FluidStack fs = boat.getContainedFluid();
                final int amount = (fs == null || fs.getFluid() == null) ? 0 : fs.amount;
                final float cap = (float)capacity;
                final float angle = 83.0f - 166 * amount / cap;
                GL11.glRotatef(angle, 0.0f, 0.0f, 1.0f);
                ClientUtils.drawTexturedRect(6.0f, -2.0f, 24.0f, 4.0f, new double[] { 0.35546875, 0.48046875, 0.3125, 0.33984375 });
                GL11.glRotatef(-angle, 0.0f, 0.0f, 1.0f);
                GL11.glTranslated(23.0, 37.0, 0.0);
                ClientUtils.drawTexturedRect(-41.0f, -73.0f, 53.0f, 72.0f, new double[] { 0.03125, 0.23828125, 0.015625, 0.296875 });
                GL11.glPopMatrix();
            }
        }
    }
    
    @SubscribeEvent
    public static void handleNapalm(final TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            EventHandler.toRemove.put(event.world, new ArrayList<BlockPos>());
            if (EventHandler.napalmPositions.get(event.world) != null) {
                final List<BlockPos> iterate = new ArrayList<BlockPos>(EventHandler.napalmPositions.get(event.world));
                for (final BlockPos position : iterate) {
                    final IBlockState state = event.world.func_180495_p(position);
                    if (state.func_177230_c() instanceof BlockNapalm) {
                        ((BlockNapalm)state.func_177230_c()).processFire(event.world, position);
                    }
                    EventHandler.toRemove.get(event.world).add(position);
                }
            }
        }
        else if (event.phase == TickEvent.Phase.END && EventHandler.toRemove.get(event.world) != null && EventHandler.napalmPositions.get(event.world) != null) {
            for (final BlockPos position2 : EventHandler.toRemove.get(event.world)) {
                EventHandler.napalmPositions.get(event.world).remove(position2);
            }
        }
    }
    
    static {
        EventHandler.lastGui = null;
        EventHandler.napalmPositions = new HashMap<World, List<BlockPos>>();
        EventHandler.toRemove = new HashMap<World, List<BlockPos>>();
    }
}

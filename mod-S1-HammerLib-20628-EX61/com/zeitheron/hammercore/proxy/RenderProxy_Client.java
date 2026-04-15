// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;
import com.zeitheron.hammercore.api.multipart.IMultipartBaked;
import com.zeitheron.hammercore.api.multipart.MultipartSignature;
import com.zeitheron.hammercore.api.multipart.MultipartAPI;
import net.minecraft.world.IBlockAccess;
import java.util.Date;
import java.time.Instant;
import java.text.SimpleDateFormat;
import java.io.IOException;
import net.minecraft.client.gui.toasts.GuiToast;
import net.minecraft.client.gui.toasts.SystemToast;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import com.google.common.io.Files;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.util.NonNullList;
import java.util.concurrent.ExecutorService;
import java.util.stream.Stream;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.api.events.ResourceManagerReloadEvent;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.function.Consumer;
import java.lang.reflect.Field;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import net.minecraft.client.renderer.BlockModelShapes;
import com.zeitheron.hammercore.client.model.mc.BakedMultipartModel;
import com.zeitheron.hammercore.api.inconnect.IBlockConnectable;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.cfg.HammerCoreConfigs;
import net.minecraft.item.ItemStack;
import java.awt.image.BufferedImage;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.GameProfile;
import com.zeitheron.hammercore.lib.zlib.utils.Threading;
import net.minecraft.client.renderer.texture.ITextureObject;
import com.zeitheron.hammercore.client.utils.texture.BufferedTexture;
import com.zeitheron.hammercore.ServerHCClientPlayerData;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.zeitheron.hammercore.client.utils.texture.ClientSkinManager;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemBlock;
import com.zeitheron.hammercore.client.model.HasNoModel;
import net.minecraft.client.gui.GuiNewChat;
import com.zeitheron.hammercore.client.particle.RenderHelperImpl;
import com.zeitheron.hammercore.client.utils.IRenderHelper;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import com.zeitheron.hammercore.client.HCClientOptions;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.internal.init.ItemsHC;
import com.zeitheron.hammercore.client.render.item.TileEntityItemStackRendererHC;
import com.zeitheron.hammercore.client.utils.ItemColorHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.io.FileOutputStream;
import java.io.File;
import java.util.function.Function;
import java.util.Comparator;
import com.zeitheron.hammercore.asm.HammerCoreTransformer;
import net.minecraftforge.fml.common.ModContainer;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.fml.common.Loader;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommand;
import net.minecraft.command.CommandException;
import net.minecraft.client.gui.GuiScreen;
import com.zeitheron.hammercore.client.gui.impl.GuiPersonalisation;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import java.util.Scanner;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.CommandBase;
import net.minecraftforge.client.ClientCommandHandler;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.zeitheron.hammercore.utils.AnnotatedInstanceUtil;
import com.zeitheron.hammercore.annotations.AtTESR;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraft.client.resources.IResourcePack;
import com.zeitheron.hammercore.client.utils.texture.TextureFXManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.zeitheron.hammercore.client.render.item.img.Stack2ImageRenderer;
import com.zeitheron.hammercore.client.HammerCoreClient;
import com.zeitheron.hammercore.client.witty.SplashTextHelper;
import com.zeitheron.hammercore.client.utils.TexturePixelGetter;
import com.zeitheron.hammercore.client.utils.texture.TextureUtils;
import com.zeitheron.hammercore.TooltipAPI;
import com.zeitheron.hammercore.client.render.Render3D;
import com.zeitheron.hammercore.client.utils.RenderGui;
import net.minecraftforge.common.MinecraftForge;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import com.zeitheron.hammercore.utils.IdentityHashMapWC;
import com.zeitheron.hammercore.client.PerUserModule;
import com.zeitheron.hammercore.client.render.tesr.TESR;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;
import com.zeitheron.hammercore.tile.tooltip.own.EntityTooltipRenderEngine;
import com.zeitheron.hammercore.api.inconnect.EmptyModelPack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;
import com.zeitheron.hammercore.client.utils.IEnchantmentColorManager;

@SideOnly(Side.CLIENT)
public class RenderProxy_Client extends RenderProxy_Common implements IEnchantmentColorManager, ISelectiveResourceReloadListener
{
    public static final EmptyModelPack EMP;
    public final EntityTooltipRenderEngine tooltipEngine;
    public static final KeyBinding BIND_RENDER;
    private List<TESR> tesrs;
    private boolean cticked;
    private boolean reloaded;
    public static PerUserModule module;
    public static final IdentityHashMapWC<IBlockState, IBakedModel> bakedModelStore;
    private static final int DELETION_ID = 1505270;
    private static int lastAdded;
    public static boolean needsClConfigSync;
    private boolean renderPress;
    private final Map<String, String> customCapes;
    private Thread curCAPT;
    private static boolean hasConstructed;
    
    public RenderProxy_Client() {
        this.tooltipEngine = new EntityTooltipRenderEngine();
        this.renderPress = false;
        this.customCapes = new HashMap<String, String>();
    }
    
    @Override
    public void construct() {
        MinecraftForge.EVENT_BUS.register((Object)new RenderGui());
        MinecraftForge.EVENT_BUS.register((Object)new Render3D());
        MinecraftForge.EVENT_BUS.register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)new TooltipAPI());
        MinecraftForge.EVENT_BUS.register((Object)new TextureUtils());
        MinecraftForge.EVENT_BUS.register((Object)new TexturePixelGetter());
        MinecraftForge.EVENT_BUS.register((Object)new SplashTextHelper());
        MinecraftForge.EVENT_BUS.register((Object)new HammerCoreClient());
        MinecraftForge.EVENT_BUS.register((Object)Stack2ImageRenderer.INSTANCE);
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this);
        TextureFXManager.INSTANCE.preInit();
        HammerCoreClient.injectResourcePackLast((IResourcePack)RenderProxy_Client.EMP);
        RenderProxy_Client.hasConstructed = true;
    }
    
    public void preInit(final ASMDataTable table) {
        this.tesrs = (List<TESR>)AnnotatedInstanceUtil.getInstances(table, AtTESR.class, TESR.class);
        RenderProxy_Client.module = AnnotatedInstanceUtil.getUserModule(table);
        ClientRegistry.registerKeyBinding(RenderProxy_Client.BIND_RENDER);
        HammerCore.LOG.info("Using per-user module " + RenderProxy_Client.module.getClass().getSimpleName());
        if (RenderProxy_Client.module != null) {
            RenderProxy_Client.module.preInit();
        }
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandBase() {
            public int func_82362_a() {
                return 0;
            }
            
            public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
                return sender instanceof EntityPlayer;
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return "/hc_themes";
            }
            
            public String func_71517_b() {
                return "hc_themes";
            }
            
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                new Thread(() -> {
                    final Scanner sc = new Scanner(HammerCore.class.getResourceAsStream("/assets/hammercore/themes/themes.txt"));
                    while (sc.hasNext()) {
                        GuiTheme.makeTheme(sc.next());
                    }
                    sc.close();
                    try {
                        Thread.sleep(100L);
                    }
                    catch (final Throwable t) {}
                    Minecraft.func_71410_x().func_152344_a(() -> Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiPersonalisation()));
                }).start();
            }
        });
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandBase() {
            public int func_82362_a() {
                return 0;
            }
            
            public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
                return sender instanceof EntityPlayer;
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return "/hc_render_mod";
            }
            
            public String func_71517_b() {
                return "hc_render_mod";
            }
            
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (args.length > 0) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Rendering in " + Runtime.getRuntime().availableProcessors() + " cores."));
                    if (args[0].equals("ALL")) {
                        renderAll((args.length > 1) ? func_175764_a(args[1], 1, 1024) : 1024);
                    }
                    else {
                        renderMod(args[0], (args.length > 1) ? func_175764_a(args[1], 1, 1024) : 1024);
                    }
                    return;
                }
                throw new CommandException("Modid not specified!", new Object[0]);
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
                if (args.length == 1) {
                    final List<String> l = new ArrayList<String>((Collection<? extends String>)Loader.instance().getActiveModList().stream().map(mc -> mc.getModId()).collect(Collectors.toList()));
                    l.add("ALL");
                    return func_175762_a(args, (Collection)l);
                }
                return super.func_184883_a(server, sender, args, targetPos);
            }
        });
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandBase() {
            public int func_82362_a() {
                return 0;
            }
            
            public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
                return sender instanceof EntityPlayer;
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return "/hc_export_mapping";
            }
            
            public String func_71517_b() {
                return "hc_export_mapping";
            }
            
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                sender.func_145747_a((ITextComponent)new TextComponentString("Located " + HammerCoreTransformer.MC_CLASS_MAP.size() + " classes, exporting."));
                final List<String> deobf = new ArrayList<String>(HammerCoreTransformer.MC_CLASS_MAP.keySet());
                deobf.sort(Comparator.comparing((Function<? super String, ? extends Comparable>)String::toString));
                int entry = 0;
                try (final FileOutputStream fos = new FileOutputStream(new File("hc_asm.properties"))) {
                    for (entry = 0; entry < deobf.size(); ++entry) {
                        final String s = deobf.get(entry);
                        final String o = HammerCoreTransformer.MC_CLASS_MAP.get(s);
                        fos.write((s + "=" + o + System.lineSeparator()).getBytes());
                    }
                }
                catch (final Throwable err) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Entry " + (entry + 1) + " failed to export: " + err));
                    sender.func_145747_a((ITextComponent)new TextComponentString("See console for details."));
                    err.printStackTrace();
                }
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
                if (args.length == 1) {
                    final List<String> l = new ArrayList<String>((Collection<? extends String>)Loader.instance().getActiveModList().stream().map(mc -> mc.getModId()).collect(Collectors.toList()));
                    l.add("ALL");
                    return func_175762_a(args, (Collection)l);
                }
                return super.func_184883_a(server, sender, args, targetPos);
            }
        });
    }
    
    public void init() {
        if (RenderProxy_Client.module != null) {
            RenderProxy_Client.module.init();
        }
        ItemColorHelper.addManager(this, Items.field_151062_by, Items.field_151153_ao, Items.field_151156_bN);
        new TileEntityItemStackRendererHC();
        registerRenders(ItemsHC.items);
        for (final Item i : ItemsHC.rendered_items) {
            Minecraft.func_71410_x().func_175599_af().func_175048_a(i, 0, "chest");
        }
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, world, pos, tintIndex) -> {
            final TileMultipart tmp = MultipartAPI.getMultipart(world, pos);
            if (tmp != null) {
                final List<MultipartSignature> signatures = tmp.signatures();
                for (int i = 0; i < signatures.size(); ++i) {
                    final MultipartSignature sign = signatures.get(i);
                    if (sign instanceof IMultipartBaked) {
                        final IMultipartBaked baked = (IMultipartBaked)sign;
                        final int c = baked.getBakedModelTintCount();
                        if (tintIndex < c) {
                            return baked.getColorByTint(tintIndex);
                        }
                        tintIndex -= c;
                    }
                }
            }
            return 16777215;
        }, new Block[] { BlocksHC.MULTIPART });
        HammerCore.LOG.info("Registering TESRs...");
        for (final TESR t : this.tesrs) {
            final AtTESR at = t.getClass().getAnnotation(AtTESR.class);
            if (at != null) {
                HammerCore.LOG.info(" -" + t.getClass().getName() + " for " + at.value().getName());
                ClientRegistry.bindTileEntitySpecialRenderer((Class)at.value(), (TileEntitySpecialRenderer)t);
            }
        }
        HammerCore.LOG.info("Registered " + this.tesrs.size() + " TESRs.");
        try {
            HCClientOptions.options.load((JSONObject)IOUtils.jsonparse(new File("hc_options.txt")));
        }
        catch (final JSONException ex) {}
        this.loadCAPS();
    }
    
    public void postInit() {
        if (RenderProxy_Client.module != null) {
            RenderProxy_Client.module.postInit();
        }
    }
    
    @Override
    public IRenderHelper getRenderHelper() {
        return RenderHelperImpl.INSTANCE;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public void sendNoSpamMessages(final ITextComponent[] messages) {
        final GuiNewChat chat = Minecraft.func_71410_x().field_71456_v.func_146158_b();
        for (int i = 1505270 + messages.length - 1; i <= RenderProxy_Client.lastAdded; ++i) {
            chat.func_146242_c(i);
        }
        for (int i = 0; i < messages.length; ++i) {
            chat.func_146234_a(messages[i], 1505270 + i);
        }
        RenderProxy_Client.lastAdded = 1505270 + messages.length - 1;
    }
    
    public static void registerRenders(final Iterable<Item> items) {
        final Iterator<Item> iter = items.iterator();
        while (iter.hasNext()) {
            registerRender(iter.next());
        }
    }
    
    public static void registerRender(final Item item) {
        if (item.getClass().getAnnotation(HasNoModel.class) != null || (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d().getClass().getAnnotation(HasNoModel.class) != null)) {
            return;
        }
        HammerCore.LOG.info("Model definition for location " + item.func_77658_a().substring(5));
        Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178086_a(item, 0, new ModelResourceLocation(new ResourceLocation(item.func_77658_a().substring(5)), "inventory"));
    }
    
    public static void registerRender(final Item item, final int meta, final String modelName) {
        HammerCore.LOG.info("Model definition for location " + modelName);
        Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178086_a(item, meta, new ModelResourceLocation(new ResourceLocation(modelName), "inventory"));
    }
    
    @Override
    public void cl_loadOpts(final HCClientOptions opts, final NBTTagCompound nbt) {
        if (RenderProxy_Client.module != null && opts == HCClientOptions.getOptions()) {
            RenderProxy_Client.module.loadClientOpts(nbt);
        }
    }
    
    @Override
    public void cl_saveOpts(final HCClientOptions opts, final NBTTagCompound nbt) {
        if (RenderProxy_Client.module != null && opts == HCClientOptions.getOptions()) {
            RenderProxy_Client.module.saveClientOpts(nbt);
        }
    }
    
    @Override
    public World getWorld(final PacketContext context) {
        if (context == null) {
            return (World)Minecraft.func_71410_x().field_71441_e;
        }
        if (context.side == Side.CLIENT) {
            return (World)Minecraft.func_71410_x().field_71441_e;
        }
        return super.getWorld(context);
    }
    
    @Override
    public World getWorld(final PacketContext context, final int dim) {
        if (context == null) {
            return (World)Minecraft.func_71410_x().field_71441_e;
        }
        if (context.side == Side.CLIENT) {
            final World w = this.getWorld(context);
            if (w == null) {
                return null;
            }
            if (w.field_73011_w.getDimension() == dim) {
                return w;
            }
        }
        return super.getWorld(context, dim);
    }
    
    @Override
    public double getBlockReachDistance_client() {
        return Minecraft.func_71410_x().field_71442_b.func_78757_d();
    }
    
    @Override
    public void bindTexture(final ResourceLocation texture) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
    }
    
    public static boolean isKeyDownSFW(final int keyCode) {
        try {
            return Keyboard.isKeyDown(keyCode);
        }
        catch (final IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @SubscribeEvent
    public void ctick(final TickEvent.ClientTickEvent e) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iconst_1       
        //     2: putfield        com/zeitheron/hammercore/proxy/RenderProxy_Client.cticked:Z
        //     5: getstatic       com/zeitheron/hammercore/proxy/RenderProxy_Client.BIND_RENDER:Lnet/minecraft/client/settings/KeyBinding;
        //     8: invokevirtual   net/minecraft/client/settings/KeyBinding.func_151470_d:()Z
        //    11: istore_2        /* rp */
        //    12: iload_2         /* rp */
        //    13: aload_0         /* this */
        //    14: getfield        com/zeitheron/hammercore/proxy/RenderProxy_Client.renderPress:Z
        //    17: if_icmpeq       191
        //    20: aload_0         /* this */
        //    21: iload_2         /* rp */
        //    22: putfield        com/zeitheron/hammercore/proxy/RenderProxy_Client.renderPress:Z
        //    25: iload_2         /* rp */
        //    26: ifeq            191
        //    29: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //    32: getfield        net/minecraft/client/Minecraft.field_71462_r:Lnet/minecraft/client/gui/GuiScreen;
        //    35: astore_3        /* gs */
        //    36: aload_3         /* gs */
        //    37: ldc_w           Lnet/minecraft/client/gui/inventory/GuiContainer;.class
        //    40: invokestatic    com/zeitheron/hammercore/utils/base/Cast.cast:(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
        //    43: checkcast       Lnet/minecraft/client/gui/inventory/GuiContainer;
        //    46: astore          gc
        //    48: new             Lnet/minecraft/util/text/TextComponentString;
        //    51: dup            
        //    52: ldc_w           "Renderer"
        //    55: invokespecial   net/minecraft/util/text/TextComponentString.<init>:(Ljava/lang/String;)V
        //    58: astore          a
        //    60: aconst_null    
        //    61: astore          b
        //    63: aload           gc
        //    65: ifnull          170
        //    68: aload           gc
        //    70: invokevirtual   net/minecraft/client/gui/inventory/GuiContainer.getSlotUnderMouse:()Lnet/minecraft/inventory/Slot;
        //    73: astore          mouse
        //    75: invokestatic    com/zeitheron/hammercore/compat/jei/IJeiHelper.instance:()Lcom/zeitheron/hammercore/compat/jei/IJeiHelper;
        //    78: invokeinterface com/zeitheron/hammercore/compat/jei/IJeiHelper.getSlotUnderMouseInJEI:()Lnet/minecraft/item/ItemStack;
        //    83: astore          jei
        //    85: aload           mouse
        //    87: ifnonnull       98
        //    90: aload           jei
        //    92: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    95: ifne            158
        //    98: aload           mouse
        //   100: ifnull          111
        //   103: aload           mouse
        //   105: invokevirtual   net/minecraft/inventory/Slot.func_75211_c:()Lnet/minecraft/item/ItemStack;
        //   108: goto            113
        //   111: aload           jei
        //   113: astore          stack
        //   115: aload           stack
        //   117: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   120: ifne            143
        //   123: aload           stack
        //   125: sipush          1024
        //   128: aload           a
        //   130: aload           stack
        //   132: invokedynamic   BootstrapMethod #1, accept:(Lnet/minecraft/util/text/ITextComponent;Lnet/minecraft/item/ItemStack;)Ljava/util/function/Consumer;
        //   137: invokestatic    com/zeitheron/hammercore/client/render/item/img/Stack2ImageRenderer.queueRenderer:(Lnet/minecraft/item/ItemStack;ILjava/util/function/Consumer;)V
        //   140: goto            155
        //   143: new             Lnet/minecraft/util/text/TextComponentString;
        //   146: dup            
        //   147: ldc_w           "Slot under mouse is empty!"
        //   150: invokespecial   net/minecraft/util/text/TextComponentString.<init>:(Ljava/lang/String;)V
        //   153: astore          b
        //   155: goto            170
        //   158: new             Lnet/minecraft/util/text/TextComponentString;
        //   161: dup            
        //   162: ldc_w           "Mouse doesn't hover any slot!"
        //   165: invokespecial   net/minecraft/util/text/TextComponentString.<init>:(Ljava/lang/String;)V
        //   168: astore          b
        //   170: aload           b
        //   172: ifnull          191
        //   175: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //   178: invokevirtual   net/minecraft/client/Minecraft.func_193033_an:()Lnet/minecraft/client/gui/toasts/GuiToast;
        //   181: getstatic       net/minecraft/client/gui/toasts/SystemToast$Type.NARRATOR_TOGGLE:Lnet/minecraft/client/gui/toasts/SystemToast$Type;
        //   184: aload           a
        //   186: aload           b
        //   188: invokestatic    net/minecraft/client/gui/toasts/SystemToast.func_193657_a:(Lnet/minecraft/client/gui/toasts/GuiToast;Lnet/minecraft/client/gui/toasts/SystemToast$Type;Lnet/minecraft/util/text/ITextComponent;Lnet/minecraft/util/text/ITextComponent;)V
        //   191: return         
        //    StackMapTable: 00 08 FF 00 62 00 09 07 00 02 07 00 15 01 07 02 93 07 02 74 07 02 95 07 02 95 07 02 97 07 02 8E 00 00 0C 41 07 02 8E FC 00 1D 07 02 8E FA 00 0B 02 F9 00 0B FF 00 14 00 03 07 00 02 07 00 15 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static void renderAll(final int size) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_1        /* sub */
        //     4: getstatic       net/minecraftforge/fml/common/registry/ForgeRegistries.ITEMS:Lnet/minecraftforge/registries/IForgeRegistry;
        //     7: invokeinterface net/minecraftforge/registries/IForgeRegistry.getValuesCollection:()Ljava/util/Collection;
        //    12: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    17: astore_2       
        //    18: aload_2        
        //    19: invokeinterface java/util/Iterator.hasNext:()Z
        //    24: ifeq            98
        //    27: aload_2        
        //    28: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    33: checkcast       Lnet/minecraft/item/Item;
        //    36: astore_3        /* item */
        //    37: invokestatic    net/minecraft/util/NonNullList.func_191196_a:()Lnet/minecraft/util/NonNullList;
        //    40: astore          sb
        //    42: aload_3         /* item */
        //    43: getstatic       net/minecraft/creativetab/CreativeTabs.field_78027_g:Lnet/minecraft/creativetab/CreativeTabs;
        //    46: aload           sb
        //    48: invokevirtual   net/minecraft/item/Item.func_150895_a:(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/util/NonNullList;)V
        //    51: goto            56
        //    54: astore          5
        //    56: aload           sb
        //    58: invokevirtual   net/minecraft/util/NonNullList.iterator:()Ljava/util/Iterator;
        //    61: astore          5
        //    63: aload           5
        //    65: invokeinterface java/util/Iterator.hasNext:()Z
        //    70: ifeq            95
        //    73: aload           5
        //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    80: checkcast       Lnet/minecraft/item/ItemStack;
        //    83: astore          sbs
        //    85: aload_1         /* sub */
        //    86: aload           sbs
        //    88: invokevirtual   net/minecraft/util/NonNullList.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            63
        //    95: goto            18
        //    98: new             Ljava/text/SimpleDateFormat;
        //   101: dup            
        //   102: ldc_w           "dd.MM.yyyy-hh.mm.ss"
        //   105: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   108: astore_2        /* sdf */
        //   109: new             Ljava/io/File;
        //   112: dup            
        //   113: ldc_w           "hammercore"
        //   116: new             Ljava/lang/StringBuilder;
        //   119: dup            
        //   120: invokespecial   java/lang/StringBuilder.<init>:()V
        //   123: ldc_w           "renderers"
        //   126: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   129: getstatic       java/io/File.separator:Ljava/lang/String;
        //   132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   135: ldc_w           "all-"
        //   138: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   141: aload_2         /* sdf */
        //   142: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   145: invokestatic    java/sql/Date.from:(Ljava/time/Instant;)Ljava/util/Date;
        //   148: invokevirtual   java/text/SimpleDateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   151: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   154: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   157: invokespecial   java/io/File.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   160: astore_3        /* faild */
        //   161: iconst_0       
        //   162: istore          i
        //   164: new             Ljava/util/concurrent/atomic/AtomicInteger;
        //   167: dup            
        //   168: iconst_0       
        //   169: invokespecial   java/util/concurrent/atomic/AtomicInteger.<init>:(I)V
        //   172: astore          ati
        //   174: invokestatic    java/lang/Runtime.getRuntime:()Ljava/lang/Runtime;
        //   177: invokevirtual   java/lang/Runtime.availableProcessors:()I
        //   180: invokestatic    java/util/concurrent/Executors.newFixedThreadPool:(I)Ljava/util/concurrent/ExecutorService;
        //   183: astore          saver
        //   185: aload_1         /* sub */
        //   186: invokevirtual   net/minecraft/util/NonNullList.iterator:()Ljava/util/Iterator;
        //   189: astore          7
        //   191: aload           7
        //   193: invokeinterface java/util/Iterator.hasNext:()Z
        //   198: ifeq            244
        //   201: aload           7
        //   203: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   208: checkcast       Lnet/minecraft/item/ItemStack;
        //   211: astore          sttr
        //   213: iload           i
        //   215: istore          index
        //   217: aload           sttr
        //   219: iload_0         /* size */
        //   220: aload           sttr
        //   222: aload           saver
        //   224: aload_3         /* faild */
        //   225: iload           index
        //   227: aload_1         /* sub */
        //   228: aload           ati
        //   230: invokedynamic   BootstrapMethod #2, accept:(Lnet/minecraft/item/ItemStack;Ljava/util/concurrent/ExecutorService;Ljava/io/File;ILnet/minecraft/util/NonNullList;Ljava/util/concurrent/atomic/AtomicInteger;)Ljava/util/function/Consumer;
        //   235: invokestatic    com/zeitheron/hammercore/client/render/item/img/Stack2ImageRenderer.queueRenderer:(Lnet/minecraft/item/ItemStack;ILjava/util/function/Consumer;)V
        //   238: iinc            i, 1
        //   241: goto            191
        //   244: return         
        //    StackMapTable: 00 08 FD 00 12 07 02 CD 07 01 2F FF 00 23 00 05 01 07 02 CD 07 01 2F 07 01 05 07 02 CD 00 01 07 02 CB 01 FC 00 06 07 01 2F F8 00 1F FA 00 02 FF 00 5C 00 08 01 07 02 CD 07 02 F1 07 01 8F 01 07 03 12 07 03 25 07 01 2F 00 00 FA 00 34
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  42     51     54     56     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static void renderMod(final String modid, final int size) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_2        /* sub */
        //     4: getstatic       net/minecraftforge/fml/common/registry/ForgeRegistries.ITEMS:Lnet/minecraftforge/registries/IForgeRegistry;
        //     7: invokeinterface net/minecraftforge/registries/IForgeRegistry.getValuesCollection:()Ljava/util/Collection;
        //    12: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    17: astore_3       
        //    18: aload_3        
        //    19: invokeinterface java/util/Iterator.hasNext:()Z
        //    24: ifeq            118
        //    27: aload_3        
        //    28: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    33: checkcast       Lnet/minecraft/item/Item;
        //    36: astore          item
        //    38: invokestatic    net/minecraft/util/NonNullList.func_191196_a:()Lnet/minecraft/util/NonNullList;
        //    41: astore          sb
        //    43: aload           item
        //    45: getstatic       net/minecraft/creativetab/CreativeTabs.field_78027_g:Lnet/minecraft/creativetab/CreativeTabs;
        //    48: aload           sb
        //    50: invokevirtual   net/minecraft/item/Item.func_150895_a:(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/util/NonNullList;)V
        //    53: goto            58
        //    56: astore          6
        //    58: aload           sb
        //    60: invokevirtual   net/minecraft/util/NonNullList.iterator:()Ljava/util/Iterator;
        //    63: astore          6
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            115
        //    75: aload           6
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: checkcast       Lnet/minecraft/item/ItemStack;
        //    85: astore          sbs
        //    87: aload           sbs
        //    89: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //    92: invokevirtual   net/minecraft/item/Item.getRegistryName:()Lnet/minecraft/util/ResourceLocation;
        //    95: invokevirtual   net/minecraft/util/ResourceLocation.func_110624_b:()Ljava/lang/String;
        //    98: aload_0         /* modid */
        //    99: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   102: ifeq            112
        //   105: aload_2         /* sub */
        //   106: aload           sbs
        //   108: invokevirtual   net/minecraft/util/NonNullList.add:(Ljava/lang/Object;)Z
        //   111: pop            
        //   112: goto            65
        //   115: goto            18
        //   118: new             Ljava/text/SimpleDateFormat;
        //   121: dup            
        //   122: ldc_w           "dd.MM.yyyy-hh.mm.ss"
        //   125: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   128: astore_3        /* sdf */
        //   129: new             Ljava/io/File;
        //   132: dup            
        //   133: ldc_w           "hammercore"
        //   136: new             Ljava/lang/StringBuilder;
        //   139: dup            
        //   140: invokespecial   java/lang/StringBuilder.<init>:()V
        //   143: ldc_w           "renderers"
        //   146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   149: getstatic       java/io/File.separator:Ljava/lang/String;
        //   152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   155: aload_0         /* modid */
        //   156: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   159: ldc_w           "-"
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   165: aload_3         /* sdf */
        //   166: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   169: invokestatic    java/sql/Date.from:(Ljava/time/Instant;)Ljava/util/Date;
        //   172: invokevirtual   java/text/SimpleDateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   181: invokespecial   java/io/File.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   184: astore          faild
        //   186: iconst_0       
        //   187: istore          i
        //   189: new             Ljava/util/concurrent/atomic/AtomicInteger;
        //   192: dup            
        //   193: iconst_0       
        //   194: invokespecial   java/util/concurrent/atomic/AtomicInteger.<init>:(I)V
        //   197: astore          ati
        //   199: invokestatic    java/lang/Runtime.getRuntime:()Ljava/lang/Runtime;
        //   202: invokevirtual   java/lang/Runtime.availableProcessors:()I
        //   205: invokestatic    java/util/concurrent/Executors.newFixedThreadPool:(I)Ljava/util/concurrent/ExecutorService;
        //   208: astore          saver
        //   210: aload_2         /* sub */
        //   211: invokevirtual   net/minecraft/util/NonNullList.iterator:()Ljava/util/Iterator;
        //   214: astore          8
        //   216: aload           8
        //   218: invokeinterface java/util/Iterator.hasNext:()Z
        //   223: ifeq            270
        //   226: aload           8
        //   228: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   233: checkcast       Lnet/minecraft/item/ItemStack;
        //   236: astore          sttr
        //   238: iload           i
        //   240: istore          index
        //   242: aload           sttr
        //   244: iload_1         /* size */
        //   245: aload           sttr
        //   247: aload           saver
        //   249: aload           faild
        //   251: iload           index
        //   253: aload_2         /* sub */
        //   254: aload           ati
        //   256: invokedynamic   BootstrapMethod #3, accept:(Lnet/minecraft/item/ItemStack;Ljava/util/concurrent/ExecutorService;Ljava/io/File;ILnet/minecraft/util/NonNullList;Ljava/util/concurrent/atomic/AtomicInteger;)Ljava/util/function/Consumer;
        //   261: invokestatic    com/zeitheron/hammercore/client/render/item/img/Stack2ImageRenderer.queueRenderer:(Lnet/minecraft/item/ItemStack;ILjava/util/function/Consumer;)V
        //   264: iinc            i, 1
        //   267: goto            216
        //   270: return         
        //    StackMapTable: 00 09 FD 00 12 07 02 CD 07 01 2F FF 00 25 00 06 07 01 EF 01 07 02 CD 07 01 2F 07 01 05 07 02 CD 00 01 07 02 CB 01 FC 00 06 07 01 2F 2E F8 00 02 FA 00 02 FF 00 61 00 09 07 01 EF 01 07 02 CD 07 02 F1 07 01 8F 01 07 03 12 07 03 25 07 01 2F 00 00 FA 00 35
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  43     53     56     58     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SubscribeEvent
    public void crel(final TextureStitchEvent e) {
        this.reloaded = this.cticked;
    }
    
    @SubscribeEvent
    public void clientJoined(final FMLNetworkEvent.ClientConnectedToServerEvent cctse) {
        this.loadCAPS();
        HammerCore.instance.reloadPlugins();
    }
    
    @SubscribeEvent
    public void renderPlayer(final RenderPlayerEvent.Pre rpe) {
        final AbstractClientPlayer acp = Cast.cast(rpe.getEntityPlayer(), AbstractClientPlayer.class);
        if (acp == null) {
            return;
        }
        final GameProfile gp = rpe.getEntityPlayer().func_146103_bH();
        final String name = gp.getName();
        final PropertyMap pm = gp.getProperties();
        final Map<MinecraftProfileTexture.Type, ResourceLocation> mp = ClientSkinManager.getPlayerMap(acp);
        if (mp != null) {
            final ResourceLocation cape = mp.get(MinecraftProfileTexture.Type.CAPE);
            if (cape == null || (!cape.func_110624_b().equals("hammercore") && ServerHCClientPlayerData.getOptionsFor((EntityPlayer)acp).overrideCape)) {
                if (!this.customCapes.containsKey(name)) {
                    return;
                }
                final ResourceLocation loc = new ResourceLocation("hammercore", "capes/" + name);
                mp.put(MinecraftProfileTexture.Type.CAPE, loc);
                Threading.createAndStart(() -> {
                    final BufferedImage bi = IOUtils.downloadPicture(this.customCapes.get(name));
                    Minecraft.func_71410_x().func_152343_a(() -> Minecraft.func_71410_x().func_110434_K().func_110579_a(loc, (ITextureObject)new BufferedTexture(bi)));
                });
            }
        }
    }
    
    @Override
    public int apply(final ItemStack stack, final int prev) {
        if (!HammerCoreConfigs.client_customDefEnchCols) {
            return prev;
        }
        final Item i = stack.func_77973_b();
        if (i == Items.field_151062_by) {
            final float f9 = (float)(System.currentTimeMillis() % 5000L / 1000.0) * 5.0f;
            final float l = (float)((Math.sin(f9 + 0.0f) + 1.0) * 0.5);
            final float j1 = (float)((Math.sin(f9 + 4.1887903f) + 1.0) * 0.10000000149011612);
            return 0xFF000000 | ColorHelper.packRGB(l * 0.75f, 0.75f, j1 * 0.75f);
        }
        if (i == Items.field_151153_ao && stack.func_77952_i() == 1) {
            return -5270016;
        }
        if (i == Items.field_151156_bN) {
            return 1719074918;
        }
        return prev;
    }
    
    @Override
    public boolean applies(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean shouldTruncateColorBrightness(final ItemStack stack) {
        return true;
    }
    
    private Map<String, String> loadCAPS() {
        if (this.curCAPT == null || !this.curCAPT.isAlive()) {
            (this.curCAPT = new Thread(() -> {
                final HashMap<String, String> customCapes = new HashMap<String, String>();
                try {
                    final JSONObject arr = (JSONObject)IOUtils.downloadjson("https://raw.githubusercontent.com/Zeitheron/HCCapes/master/index.json");
                    arr.keySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String key = iterator.next();
                        customCapes.put(key, arr.getString(key));
                    }
                }
                catch (final JSONException ex) {}
                this.customCapes.clear();
                this.customCapes.putAll(customCapes);
                this.curCAPT = null;
                return;
            })).setName("Cape list downloader");
            this.curCAPT.start();
        }
        return this.customCapes;
    }
    
    @Override
    public void loadComplete() {
        final BlockModelShapes shapes = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
        ForgeRegistries.BLOCKS.getValuesCollection().stream().filter(b -> b instanceof IBlockConnectable).flatMap(c -> c.func_176194_O().func_177619_a().stream()).forEach(state -> {
            final IBakedModel bakedModel = RenderProxy_Client.bakedModelStore.putConstant(state, ((IBlockConnectable)state.func_177230_c()).getConnectTextureVersion().create(state));
            return;
        });
        RenderProxy_Client.bakedModelStore.putConstant(BlocksHC.MULTIPART.func_176223_P(), (IBakedModel)new BakedMultipartModel());
        RenderProxy_Client.bakedModelStore.clear();
        try {
            RenderProxy_Client.bakedModelStore.putAll((Map<?, ?>)shapes.field_178129_a);
            final Field modelMap = ReflectionUtil.getFieldByValue(BlockModelShapes.class, shapes, shapes.field_178129_a);
            if (modelMap != null) {
                ReflectionUtil.setFinalField(modelMap, shapes, RenderProxy_Client.bakedModelStore);
            }
            else {
                HammerCore.LOG.info("UNABLE TO FIND bakedModelStore IN " + BlockModelShapes.class + "!! CUSTOM MODEL LOADING IS CORRUPTED!!");
            }
        }
        catch (final Throwable e) {
            HammerCore.LOG.info("EXCEPTION HAPPENED WHILE HOOKING INTO " + BlockModelShapes.class + "!! CUSTOM MODEL LOADING IS CORRUPTED!!");
            e.printStackTrace();
        }
    }
    
    @SubscribeEvent
    public void textureStitch(final TextureStitchEvent.Pre e) {
        final TextureMap txMap = e.getMap();
        ForgeRegistries.BLOCKS.getValuesCollection().stream().filter(b -> b instanceof IBlockConnectable).map(IBlockConnectable.class::cast).flatMap(IBlockConnectable::getSprites).forEach(txMap::func_174942_a);
    }
    
    @Override
    public void noModel(final Block blk) {
        HammerCoreClient.emptyBlockState(blk);
    }
    
    public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
        if (RenderProxy_Client.hasConstructed) {
            MinecraftForge.EVENT_BUS.post((Event)new ResourceManagerReloadEvent(resourceManager, resourcePredicate));
        }
    }
    
    static {
        EMP = new EmptyModelPack();
        BIND_RENDER = new KeyBinding("keybind.hammercorerenderstack", (IKeyConflictContext)KeyConflictContext.GUI, 77, "key.categories.inventory");
        bakedModelStore = new IdentityHashMapWC<IBlockState, IBakedModel>();
    }
}

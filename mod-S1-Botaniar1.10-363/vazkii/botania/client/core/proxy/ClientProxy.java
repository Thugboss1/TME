// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.proxy;

import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.entity.RenderSnowball;
import vazkii.botania.client.render.entity.RenderSnowballStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.client.core.handler.BossBarHandler;
import vazkii.botania.api.boss.IBotaniaBoss;
import vazkii.botania.client.fx.FXLightning;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import vazkii.botania.client.fx.FXWisp;
import net.minecraft.client.particle.Particle;
import vazkii.botania.client.fx.FXSparkle;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.util.EnumFacing;
import vazkii.botania.client.core.handler.MultiblockRenderHandler;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import vazkii.botania.api.lexicon.multiblock.component.AnyComponent;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.core.helper.MathHelper;
import vazkii.botania.common.item.ItemSextant;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.api.wiki.IWikiProvider;
import java.net.URI;
import java.awt.Desktop;
import vazkii.botania.api.wiki.WikiHooks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import vazkii.botania.common.item.equipment.bauble.ItemMonocle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.client.gui.lexicon.GuiLexiconEntry;
import vazkii.botania.client.gui.lexicon.GuiLexiconIndex;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Map;
import vazkii.botania.client.render.entity.LayerGaiaHead;
import vazkii.botania.client.core.handler.BaubleRenderHandler;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import vazkii.botania.client.core.handler.ContributorFancinessHandler;
import net.minecraft.client.renderer.entity.RenderPlayer;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.lexicon.multiblock.IMultiblockRenderHook;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.common.entity.EntityEnderAirBottle;
import vazkii.botania.common.entity.EntityVineBall;
import vazkii.botania.common.entity.EntityThornChakram;
import vazkii.botania.client.render.entity.RenderBabylonWeapon;
import vazkii.botania.common.entity.EntityBabylonWeapon;
import vazkii.botania.client.render.entity.RenderManaStorm;
import vazkii.botania.common.entity.EntityManaStorm;
import vazkii.botania.client.render.entity.RenderPinkWither;
import vazkii.botania.common.entity.EntityPinkWither;
import vazkii.botania.client.render.entity.RenderPoolMinecart;
import vazkii.botania.common.entity.EntityPoolMinecart;
import vazkii.botania.client.render.entity.RenderCorporeaSpark;
import vazkii.botania.common.entity.EntityCorporeaSpark;
import vazkii.botania.client.render.entity.RenderSpark;
import vazkii.botania.common.entity.EntitySpark;
import vazkii.botania.client.render.entity.RenderDoppleganger;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import vazkii.botania.client.render.entity.RenderPixie;
import vazkii.botania.common.entity.EntityPixie;
import vazkii.botania.client.render.tile.RenderTileAnimatedTorch;
import vazkii.botania.common.block.tile.TileAnimatedTorch;
import vazkii.botania.client.render.tile.RenderTileAvatar;
import vazkii.botania.common.block.tile.TileAvatar;
import vazkii.botania.client.render.tile.RenderTileTeruTeruBozu;
import vazkii.botania.common.block.tile.TileTeruTeruBozu;
import vazkii.botania.client.render.tile.RenderTileGaiaHead;
import vazkii.botania.common.block.tile.TileGaiaHead;
import vazkii.botania.client.render.tile.RenderTileBellows;
import vazkii.botania.common.block.tile.mana.TileBellows;
import vazkii.botania.client.render.tile.RenderTileLightRelay;
import vazkii.botania.common.block.tile.TileLightRelay;
import vazkii.botania.client.render.tile.RenderTileCocoon;
import vazkii.botania.common.block.tile.TileCocoon;
import vazkii.botania.client.render.tile.RenderTileSparkChanger;
import vazkii.botania.common.block.tile.TileSparkChanger;
import vazkii.botania.client.render.tile.RenderTileHourglass;
import vazkii.botania.common.block.tile.TileHourglass;
import vazkii.botania.client.render.tile.RenderTileIncensePlate;
import vazkii.botania.common.block.tile.TileIncensePlate;
import vazkii.botania.client.render.tile.RenderTileCorporeaCrystalCube;
import vazkii.botania.common.block.tile.corporea.TileCorporeaCrystalCube;
import net.minecraftforge.client.model.animation.AnimationTESR;
import vazkii.botania.common.block.tile.mana.TilePump;
import vazkii.botania.client.render.tile.RenderTileCorporeaIndex;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import vazkii.botania.client.render.tile.RenderTilePrism;
import vazkii.botania.common.block.tile.mana.TilePrism;
import vazkii.botania.client.render.tile.RenderTileRedString;
import vazkii.botania.common.block.tile.string.TileRedString;
import vazkii.botania.client.render.tile.RenderTileTerraPlate;
import vazkii.botania.common.block.tile.TileTerraPlate;
import vazkii.botania.client.render.tile.RenderTileBrewery;
import vazkii.botania.common.block.tile.TileBrewery;
import vazkii.botania.client.render.tile.RenderTileStarfield;
import vazkii.botania.common.block.tile.TileStarfield;
import vazkii.botania.client.render.tile.RenderTileTinyPotato;
import vazkii.botania.common.block.tile.TileTinyPotato;
import vazkii.botania.common.block.tile.TileFloatingSpecialFlower;
import vazkii.botania.common.block.tile.TileFloatingFlower;
import vazkii.botania.client.render.tile.RenderTileAlfPortal;
import vazkii.botania.common.block.tile.TileAlfPortal;
import vazkii.botania.client.render.tile.RenderTileEnchanter;
import vazkii.botania.common.block.tile.TileEnchanter;
import vazkii.botania.common.block.tile.TilePylon;
import vazkii.botania.client.render.tile.RenderTileRuneAltar;
import vazkii.botania.common.block.tile.TileRuneAltar;
import vazkii.botania.client.render.tile.RenderTilePool;
import vazkii.botania.common.block.tile.mana.TilePool;
import vazkii.botania.client.render.tile.RenderTileSpreader;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import vazkii.botania.client.render.tile.RenderTileAltar;
import vazkii.botania.common.block.tile.TileAltar;
import vazkii.botania.client.render.tile.RenderTileFloatingFlower;
import vazkii.botania.client.core.handler.CorporeaAutoCompleteHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import vazkii.botania.client.render.tile.RenderTilePylon;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import vazkii.botania.client.integration.albedo.AlbedoCompat;
import net.minecraftforge.fml.common.Loader;
import java.time.Month;
import java.time.LocalDateTime;
import vazkii.botania.common.core.version.AdaptorNotifier;
import vazkii.botania.client.core.handler.BoundTileRenderer;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.client.challenge.ModChallenges;
import vazkii.botania.client.core.handler.ColorHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraftforge.common.MinecraftForge;
import java.io.IOException;
import vazkii.botania.common.Botania;
import vazkii.botania.client.core.handler.PersistentVariableHelper;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.vertex.VertexFormat;
import vazkii.botania.common.core.proxy.IProxy;

public class ClientProxy implements IProxy
{
    public static final VertexFormat POSITION_TEX_LMAP_NORMAL;
    public static final VertexFormat POSITION_TEX_LMAP;
    public static boolean jingleTheBells;
    public static boolean dootDoot;
    private static final ModelBiped EMPTY_MODEL;
    public static final KeyBinding CORPOREA_REQUEST;
    private static boolean noclipEnabled;
    private static boolean corruptSparkle;
    private static boolean distanceLimit;
    private static boolean depthTest;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        PersistentVariableHelper.setCacheFile(new File(Minecraft.func_71410_x().field_71412_D, "BotaniaVars.dat"));
        try {
            PersistentVariableHelper.load();
            PersistentVariableHelper.save();
        }
        catch (final IOException e) {
            Botania.LOGGER.fatal("Persistent Variables couldn't load!!");
        }
        MinecraftForge.EVENT_BUS.register((Object)MiscellaneousIcons.INSTANCE);
        this.initRenderers();
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        ColorHandler.init();
        this.initAuxiliaryRender();
        ModChallenges.init();
        if (ConfigHandler.boundBlockWireframe) {
            MinecraftForge.EVENT_BUS.register((Object)BoundTileRenderer.class);
        }
        if (ConfigHandler.useAdaptativeConfig) {
            MinecraftForge.EVENT_BUS.register((Object)AdaptorNotifier.class);
        }
        if (ConfigHandler.enableSeasonalFeatures) {
            final LocalDateTime now = LocalDateTime.now();
            if ((now.getMonth() == Month.DECEMBER && now.getDayOfMonth() >= 16) || (now.getMonth() == Month.JANUARY && now.getDayOfMonth() <= 2)) {
                ClientProxy.jingleTheBells = true;
            }
            if (now.getMonth() == Month.OCTOBER) {
                ClientProxy.dootDoot = true;
            }
        }
        if (Loader.isModLoaded("albedo") && ConfigHandler.enableAlbedo) {
            MinecraftForge.EVENT_BUS.register((Object)AlbedoCompat.class);
        }
        TileEntityItemStackRenderer.field_147719_a = new RenderTilePylon.ForwardingTEISR(TileEntityItemStackRenderer.field_147719_a);
        ClientRegistry.registerKeyBinding(ClientProxy.CORPOREA_REQUEST);
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        CorporeaAutoCompleteHandler.updateItemList();
    }
    
    private void initRenderers() {
        final RenderTileFloatingFlower renderTileFloatingFlower = new RenderTileFloatingFlower();
        final RenderTilePylon renderTilePylon = new RenderTilePylon();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAltar.class, (TileEntitySpecialRenderer)new RenderTileAltar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileSpreader.class, (TileEntitySpecialRenderer)new RenderTileSpreader());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePool.class, (TileEntitySpecialRenderer)new RenderTilePool());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRuneAltar.class, (TileEntitySpecialRenderer)new RenderTileRuneAltar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePylon.class, (TileEntitySpecialRenderer)renderTilePylon);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEnchanter.class, (TileEntitySpecialRenderer)new RenderTileEnchanter());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAlfPortal.class, (TileEntitySpecialRenderer)new RenderTileAlfPortal());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFloatingFlower.class, (TileEntitySpecialRenderer)renderTileFloatingFlower);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFloatingSpecialFlower.class, (TileEntitySpecialRenderer)renderTileFloatingFlower);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileTinyPotato.class, (TileEntitySpecialRenderer)new RenderTileTinyPotato());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStarfield.class, (TileEntitySpecialRenderer)new RenderTileStarfield());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileBrewery.class, (TileEntitySpecialRenderer)new RenderTileBrewery());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileTerraPlate.class, (TileEntitySpecialRenderer)new RenderTileTerraPlate());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRedString.class, (TileEntitySpecialRenderer)new RenderTileRedString());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePrism.class, (TileEntitySpecialRenderer)new RenderTilePrism());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCorporeaIndex.class, (TileEntitySpecialRenderer)new RenderTileCorporeaIndex());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePump.class, (TileEntitySpecialRenderer)new AnimationTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCorporeaCrystalCube.class, (TileEntitySpecialRenderer)new RenderTileCorporeaCrystalCube());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileIncensePlate.class, (TileEntitySpecialRenderer)new RenderTileIncensePlate());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileHourglass.class, (TileEntitySpecialRenderer)new RenderTileHourglass());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileSparkChanger.class, (TileEntitySpecialRenderer)new RenderTileSparkChanger());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCocoon.class, (TileEntitySpecialRenderer)new RenderTileCocoon());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileLightRelay.class, (TileEntitySpecialRenderer)new RenderTileLightRelay());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileBellows.class, (TileEntitySpecialRenderer)new RenderTileBellows());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileGaiaHead.class, (TileEntitySpecialRenderer)new RenderTileGaiaHead());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileTeruTeruBozu.class, (TileEntitySpecialRenderer)new RenderTileTeruTeruBozu());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAvatar.class, (TileEntitySpecialRenderer)new RenderTileAvatar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAnimatedTorch.class, (TileEntitySpecialRenderer)new RenderTileAnimatedTorch());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPixie.class, RenderPixie::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDoppleganger.class, RenderDoppleganger::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySpark.class, RenderSpark::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorporeaSpark.class, RenderCorporeaSpark::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPoolMinecart.class, RenderPoolMinecart::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPinkWither.class, RenderPinkWither::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityManaStorm.class, RenderManaStorm::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBabylonWeapon.class, RenderBabylonWeapon::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityThornChakram.class, renderManager -> new RenderSnowballStack(renderManager, ModItems.thornChakram, Minecraft.func_71410_x().func_175599_af(), entity -> {
            new ItemStack(ModItems.thornChakram, 1, (int)(entity.isFire() ? 1 : 0));
            return;
        }));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVineBall.class, renderManager -> new RenderSnowball(renderManager, ModItems.vineBall, Minecraft.func_71410_x().func_175599_af()));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityEnderAirBottle.class, renderManager -> new RenderSnowballStack(renderManager, ModItems.manaResource, Minecraft.func_71410_x().func_175599_af(), entity -> new ItemStack(ModItems.manaResource, 1, 15)));
        ShaderHelper.initShaders();
        IMultiblockRenderHook.renderHooks.put(ModBlocks.pylon, renderTilePylon);
    }
    
    private void initAuxiliaryRender() {
        final Map<String, RenderPlayer> skinMap = Minecraft.func_71410_x().func_175598_ae().getSkinMap();
        RenderPlayer render = skinMap.get("default");
        render.func_177094_a((LayerRenderer)new ContributorFancinessHandler());
        render.func_177094_a((LayerRenderer)new BaubleRenderHandler());
        render.func_177094_a((LayerRenderer)new LayerGaiaHead(render.func_177087_b().field_78116_c));
        render = skinMap.get("slim");
        render.func_177094_a((LayerRenderer)new ContributorFancinessHandler());
        render.func_177094_a((LayerRenderer)new BaubleRenderHandler());
        render.func_177094_a((LayerRenderer)new LayerGaiaHead(render.func_177087_b().field_78116_c));
    }
    
    @Override
    public void setEntryToOpen(final LexiconEntry entry) {
        GuiLexicon.currentOpenLexicon = new GuiLexiconEntry(entry, new GuiLexiconIndex(entry.category));
    }
    
    @Override
    public void setToTutorialIfFirstLaunch() {
        if (PersistentVariableHelper.firstLoad) {
            GuiLexicon.currentOpenLexicon = new GuiLexiconEntry(LexiconData.welcome, new GuiLexiconEntry(LexiconData.tutorial, new GuiLexicon())).setFirstEntry();
        }
    }
    
    @Override
    public void setLexiconStack(final ItemStack stack) {
        GuiLexicon.stackUsed = stack;
    }
    
    @Override
    public boolean isTheClientPlayer(final EntityLivingBase entity) {
        return entity == Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public boolean isClientPlayerWearingMonocle() {
        return ItemMonocle.hasMonocle((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
    }
    
    @Override
    public boolean openWikiPage(final World world, final Block block, final RayTraceResult pos) {
        if (ConfigHandler.lexicaOfflineMode) {
            return false;
        }
        final IWikiProvider wiki = WikiHooks.getWikiFor(block);
        final String url = wiki.getWikiURL(world, pos, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        if (url != null && !url.isEmpty()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            }
            catch (final Exception e) {
                e.printStackTrace();
                return false;
            }
            return true;
        }
        return false;
    }
    
    @Override
    public String getLastVersion() {
        final String s = PersistentVariableHelper.lastBotaniaVersion;
        if (s == null) {
            return "N/A";
        }
        if (s.indexOf("-") > 0) {
            return s.split("-")[1];
        }
        return s;
    }
    
    @Override
    public long getWorldElapsedTicks() {
        return ClientTickHandler.ticksInGame;
    }
    
    @Override
    public void setMultiblock(final World world, final int x, final int y, final int z, final double radius, final Block block) {
        final ItemSextant.MultiblockSextant mb = new ItemSextant.MultiblockSextant();
        for (int iradius = (int)radius + 1, i = 0; i < iradius * 2 + 1; ++i) {
            for (int j = 0; j < iradius * 2 + 1; ++j) {
                final int xp = x + i - iradius;
                final int zp = z + j - iradius;
                if ((int)Math.floor(MathHelper.pointDistancePlane(xp, zp, x, z)) == iradius - 1) {
                    mb.addComponent(new AnyComponent(new BlockPos(xp - x, 1, zp - z), block.func_176223_P()));
                }
            }
        }
        MultiblockRenderHandler.setMultiblock(mb.makeSet());
        MultiblockRenderHandler.anchor = new BlockPos(x, y, z);
    }
    
    @Override
    public void removeSextantMultiblock() {
        final MultiblockSet set = MultiblockRenderHandler.currentMultiblock;
        if (set != null) {
            final Multiblock mb = set.getForFacing(EnumFacing.SOUTH);
            if (mb instanceof ItemSextant.MultiblockSextant) {
                MultiblockRenderHandler.setMultiblock(null);
            }
        }
    }
    
    @Override
    public void setSparkleFXNoClip(final boolean noclip) {
        ClientProxy.noclipEnabled = noclip;
    }
    
    @Override
    public void setSparkleFXCorrupt(final boolean corrupt) {
        ClientProxy.corruptSparkle = corrupt;
    }
    
    @Override
    public void sparkleFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final int m, final boolean fake) {
        if (!this.doParticle() && !fake) {
            return;
        }
        final FXSparkle sparkle = new FXSparkle((World)Minecraft.func_71410_x().field_71441_e, x, y, z, size, r, g, b, m);
        sparkle.fake = fake;
        sparkle.setCanCollide(!fake);
        if (ClientProxy.noclipEnabled) {
            sparkle.setCanCollide(false);
        }
        if (ClientProxy.corruptSparkle) {
            sparkle.corrupt = true;
        }
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)sparkle);
    }
    
    @Override
    public void setWispFXDistanceLimit(final boolean limit) {
        ClientProxy.distanceLimit = limit;
    }
    
    @Override
    public void setWispFXDepthTest(final boolean test) {
        ClientProxy.depthTest = test;
    }
    
    @Override
    public void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final float motionx, final float motiony, final float motionz, final float maxAgeMul) {
        if (!this.doParticle()) {
            return;
        }
        final FXWisp wisp = new FXWisp((World)Minecraft.func_71410_x().field_71441_e, x, y, z, size, r, g, b, ClientProxy.distanceLimit, ClientProxy.depthTest, maxAgeMul);
        wisp.setSpeed(motionx, motiony, motionz);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)wisp);
    }
    
    private boolean doParticle() {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            return false;
        }
        if (!ConfigHandler.useVanillaParticleLimiter) {
            return true;
        }
        float chance = 1.0f;
        if (Minecraft.func_71410_x().field_71474_y.field_74362_aa == 1) {
            chance = 0.6f;
        }
        else if (Minecraft.func_71410_x().field_71474_y.field_74362_aa == 2) {
            chance = 0.2f;
        }
        return chance == 1.0f || Math.random() < chance;
    }
    
    @Override
    public void lightningFX(final Vector3 vectorStart, final Vector3 vectorEnd, final float ticksPerMeter, final long seed, final int colorOuter, final int colorInner) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new FXLightning((World)Minecraft.func_71410_x().field_71441_e, vectorStart, vectorEnd, ticksPerMeter, seed, colorOuter, colorInner));
    }
    
    @Override
    public void addBoss(final IBotaniaBoss boss) {
        BossBarHandler.bosses.add(boss);
    }
    
    @Override
    public void removeBoss(final IBotaniaBoss boss) {
        BossBarHandler.bosses.remove(boss);
    }
    
    @Override
    public int getClientRenderDistance() {
        return Minecraft.func_71410_x().field_71474_y.field_151451_c;
    }
    
    @Override
    public ModelBiped getEmptyModelBiped() {
        return ClientProxy.EMPTY_MODEL;
    }
    
    static {
        POSITION_TEX_LMAP_NORMAL = new VertexFormat().func_181721_a(DefaultVertexFormats.field_181713_m).func_181721_a(DefaultVertexFormats.field_181715_o).func_181721_a(DefaultVertexFormats.field_181716_p).func_181721_a(DefaultVertexFormats.field_181717_q);
        POSITION_TEX_LMAP = new VertexFormat().func_181721_a(DefaultVertexFormats.field_181713_m).func_181721_a(DefaultVertexFormats.field_181715_o).func_181721_a(DefaultVertexFormats.field_181716_p);
        ClientProxy.jingleTheBells = false;
        ClientProxy.dootDoot = false;
        (EMPTY_MODEL = new ModelBiped()).func_178719_a(false);
        CORPOREA_REQUEST = new KeyBinding("nei.options.keys.gui.botania_corporea_request", (IKeyConflictContext)KeyConflictContext.GUI, 46, "Botania");
        ClientProxy.noclipEnabled = false;
        ClientProxy.corruptSparkle = false;
        ClientProxy.distanceLimit = true;
        ClientProxy.depthTest = true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.proxy;

import net.minecraft.client.particle.ParticleBreaking;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.utils.NBTUtils;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import com.zeitheron.thaumicadditions.client.fx.FXColoredDrop;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraft.client.gui.GuiScreen;
import com.zeitheron.thaumicadditions.inventory.gui.GuiSealGlobe;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.thaumicadditions.items.weapons.ItemShadowBeamStaff;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.proxy.fx.FXHandlerClient;
import com.zeitheron.thaumicadditions.proxy.fx.FXHandler;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.api.fx.TARParticleTypes;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileFluxConcentrator;
import com.zeitheron.thaumicadditions.client.render.tile.TESRFluxConcentrator;
import com.zeitheron.thaumicadditions.tiles.TileCrystalBore;
import com.zeitheron.thaumicadditions.client.render.tile.TESRCrystalBore;
import com.zeitheron.thaumicadditions.tiles.TileCrystalCrusher;
import com.zeitheron.thaumicadditions.client.render.tile.TESRCrystalCrusher;
import com.zeitheron.thaumicadditions.tiles.TileAuraCharger;
import com.zeitheron.thaumicadditions.client.render.tile.TESRAuraCharger;
import com.zeitheron.thaumicadditions.tiles.TileAspectCombiner;
import com.zeitheron.thaumicadditions.client.render.tile.TESRAspectCombiner;
import com.zeitheron.thaumicadditions.items.weapons.ItemEssentiaPistol;
import com.zeitheron.hammercore.client.render.item.IItemRender;
import thaumcraft.common.blocks.essentia.BlockJarItem;
import com.zeitheron.thaumicadditions.blocks.BlockAbstractEssentiaJar;
import com.zeitheron.thaumicadditions.client.isr.ItemRenderJar;
import com.zeitheron.hammercore.client.render.item.ItemRenderingHandler;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.zeitheron.thaumicadditions.client.render.tile.TESRAuraDisperser;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;
import java.util.stream.Stream;
import com.zeitheron.hammercore.api.lighting.ColoredLight;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import thaumcraft.common.tiles.crafting.TileInfusionMatrix;
import com.zeitheron.hammercore.api.lighting.ColoredLightManager;
import thaumcraft.common.tiles.devices.TileMirrorEssentia;
import thaumcraft.common.tiles.devices.TileMirror;
import com.zeitheron.hammercore.api.lighting.LightingBlacklist;
import thaumcraft.common.tiles.misc.TileHole;
import com.zeitheron.thaumicadditions.client.models.baked.BakedCropModel;
import com.zeitheron.hammercore.proxy.RenderProxy_Client;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVisCrop;
import com.zeitheron.thaumicadditions.items.seed.ItemVisSeeds;
import com.zeitheron.thaumicadditions.items.ItemVisPod;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import com.zeitheron.thaumicadditions.client.texture.TextureThaumonomiconBG;
import net.minecraft.client.Minecraft;
import com.zeitheron.thaumicadditions.compat.ITARC;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.thaumicadditions.events.ClientEventReactor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.model.obj.OBJLoader;
import com.zeitheron.thaumicadditions.client.render.entity.RenderEntityEssentiaShot;
import com.zeitheron.thaumicadditions.entity.EntityEssentiaShot;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.zeitheron.thaumicadditions.client.render.entity.RenderEntityChester;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import com.zeitheron.hammercore.internal.blocks.base.IBlockOrientable;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import net.minecraft.world.gen.NoiseGeneratorSimplex;

public class ClientProxy extends CommonProxy
{
    public static final NoiseGeneratorSimplex BASE_SIMPLEX;
    private final List<Vec3d> shadowPositions;
    
    public ClientProxy() {
        this.shadowPositions = new ArrayList<Vec3d>();
    }
    
    @Override
    public void preInit() {
        ModelLoader.setCustomStateMapper((Block)BlocksTAR.CRYSTAL_WATER, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockFluidBase.LEVEL }).func_178441_a());
        ModelLoader.setCustomStateMapper((Block)BlocksTAR.ASPECT_COMBINER, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IBlockHorizontal.FACING }).func_178441_a());
        ModelLoader.setCustomStateMapper((Block)BlocksTAR.CRYSTAL_BORE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IBlockOrientable.FACING }).func_178441_a());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityChester.class, RenderEntityChester::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityEssentiaShot.class, RenderEntityEssentiaShot::new);
        OBJLoader.INSTANCE.addDomain("thaumadditions");
    }
    
    @Override
    public void init() {
        MinecraftForge.EVENT_BUS.register((Object)ClientEventReactor.REACTOR);
        for (final ITARC a : TAReconstructed.arcs) {
            a.initClient();
        }
        Minecraft.func_71410_x().func_110434_K().func_110580_a(ClientProxy.TEXTURE_THAUMONOMICON_BG, (ITickableTextureObject)new TextureThaumonomiconBG());
        Minecraft.func_71410_x().getItemColors().func_186730_a(ItemsTAR.SALT_ESSENCE::getItemColor, new Item[] { ItemsTAR.SALT_ESSENCE });
        Minecraft.func_71410_x().getItemColors().func_186730_a(ItemVisPod::getColor, new Item[] { ItemsTAR.VIS_POD });
        Minecraft.func_71410_x().getItemColors().func_186730_a(ItemVisSeeds::getColor, new Item[] { (Item)ItemsTAR.VIS_SEEDS });
        Minecraft.func_71410_x().getItemColors().func_186731_a((stack, layer) -> {
            if (layer == 1) {
                final AspectList al = EdibleAspect.getSalt(stack);
                return (al.visSize() > 0) ? AspectUtil.getColor(al, true) : 16711680;
            }
            return 16777215;
        }, new Block[] { (Block)BlocksTAR.CAKE });
        Minecraft.func_71410_x().getItemColors().func_186730_a(ItemsTAR.ENTITY_CELL::getColor, new Item[] { ItemsTAR.ENTITY_CELL });
        Minecraft.func_71410_x().getItemColors().func_186730_a(BlocksTAR.CRYSTAL_BLOCK::getColor, new Item[] { (Item)BlocksTAR.CRYSTAL_BLOCK.getItemBlock() });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, index) -> {
            final Aspect a;
            return (index == 0 && (a = ItemSealSymbol.getAspect(stack)) != null) ? a.getColor() : 16777215;
        }, new Item[] { ItemsTAR.SEAL_SYMBOL });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, layer) -> {
            if (layer == 1) {
                int color = 16711680;
                if (stack.func_77942_o()) {
                    final int[] rgb = stack.func_77978_p().func_74759_k("RGB");
                    if (rgb != null && rgb.length >= 3) {
                        color = (rgb[0] << 16 | rgb[1] << 8 | rgb[2]);
                    }
                }
                return color;
            }
            return 16777215;
        }, new Item[] { Item.func_150898_a((Block)BlocksTAR.SEAL) });
        Minecraft.func_71410_x().func_184125_al().func_186722_a(BlocksTAR.CRYSTAL_BLOCK::getColor, new Block[] { (Block)BlocksTAR.CRYSTAL_BLOCK });
        for (final BlockVisCrop blk : BlocksTAR.VIS_CROPS.values()) {
            Minecraft.func_71410_x().func_184125_al().func_186722_a(blk::getColor, new Block[] { (Block)blk });
            blk.func_176194_O().func_177619_a().forEach(state -> {
                final IBakedModel bakedModel = (IBakedModel)RenderProxy_Client.bakedModelStore.putConstant((Object)state, (Object)new BakedCropModel(state));
                return;
            });
        }
        LightingBlacklist.registerShadedTile((Class)TileHole.class);
        LightingBlacklist.registerShadedTile((Class)TileMirror.class);
        LightingBlacklist.registerShadedTile((Class)TileMirrorEssentia.class);
        ColoredLightManager.addGenerator(partialTicks -> {
            final EntityPlayer player = ColoredLightManager.getClientPlayer();
            if (player != null) {
                return player.field_70170_p.field_175730_i.stream().filter((Predicate)Predicates.instanceOf((Class)TileInfusionMatrix.class)).map(te -> {
                    ColoredLight light = null;
                    final TileInfusionMatrix im = (TileInfusionMatrix)te;
                    if (im.active) {
                        final float mod = im.crafting ? 1.0f : 0.5f;
                        final float rad = (float)(ClientProxy.BASE_SIMPLEX.func_151605_a((double)(im.count / 128.0f), 0.0) + 1.5) * 5.0f;
                        light = ColoredLight.builder().pos(te.func_174877_v()).color(mod * 1.0f, mod * 0.5f, mod * 1.0f).radius(rad).build();
                    }
                    return light;
                });
            }
            else {
                return Stream.empty();
            }
        });
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAuraDisperser.class, (TileEntitySpecialRenderer)new TESRAuraDisperser());
        ItemRenderingHandler.INSTANCE.applyItemRender((IItemRender)new ItemRenderJar(), i -> i instanceof BlockAbstractEssentiaJar.BlockAbstractJarItem || i instanceof BlockJarItem);
        ItemRenderingHandler.INSTANCE.applyItemRender((IItemRender)new ItemEssentiaPistol.ItemRendererEssentiaPistol(), i -> i instanceof ItemEssentiaPistol);
        final TESRAspectCombiner acom = new TESRAspectCombiner();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAspectCombiner.class, (TileEntitySpecialRenderer)acom);
        ItemRenderingHandler.INSTANCE.setItemRender(Item.func_150898_a((Block)BlocksTAR.ASPECT_COMBINER), (IItemRender)acom);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(Item.func_150898_a((Block)BlocksTAR.ASPECT_COMBINER), 0, "chest");
        final TESRAuraCharger cha = new TESRAuraCharger();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAuraCharger.class, (TileEntitySpecialRenderer)cha);
        ItemRenderingHandler.INSTANCE.setItemRender(Item.func_150898_a((Block)BlocksTAR.AURA_CHARGER), (IItemRender)cha);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(Item.func_150898_a((Block)BlocksTAR.AURA_CHARGER), 0, "chest");
        final TESRCrystalCrusher crycr = new TESRCrystalCrusher();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCrystalCrusher.class, (TileEntitySpecialRenderer)crycr);
        ItemRenderingHandler.INSTANCE.setItemRender(Item.func_150898_a((Block)BlocksTAR.CRYSTAL_CRUSHER), (IItemRender)crycr);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(Item.func_150898_a((Block)BlocksTAR.CRYSTAL_CRUSHER), 0, "chest");
        final TESRCrystalBore crybo = new TESRCrystalBore();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCrystalBore.class, (TileEntitySpecialRenderer)crybo);
        ItemRenderingHandler.INSTANCE.setItemRender(Item.func_150898_a((Block)BlocksTAR.CRYSTAL_BORE), (IItemRender)crybo);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(Item.func_150898_a((Block)BlocksTAR.CRYSTAL_BORE), 0, "chest");
        final TESRFluxConcentrator fc = new TESRFluxConcentrator();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFluxConcentrator.class, (TileEntitySpecialRenderer)fc);
        ItemRenderingHandler.INSTANCE.setItemRender(Item.func_150898_a((Block)BlocksTAR.FLUX_CONCENTRATOR), (IItemRender)fc);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(Item.func_150898_a((Block)BlocksTAR.FLUX_CONCENTRATOR), 0, "chest");
        final ModelResourceLocation cryloc = new ModelResourceLocation(BlocksTAR.CRYSTAL_BLOCK.getRegistryName(), "normal");
        ModelLoader.setCustomStateMapper((Block)BlocksTAR.CRYSTAL_BLOCK, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return cryloc;
            }
        });
        mapFluid((BlockFluidBase)BlocksTAR.CRYSTAL_WATER);
    }
    
    @Override
    public void postInit() {
        Minecraft.func_71410_x().field_71452_i.func_178929_a(TARParticleTypes.ITEMSTACK_CRACK.func_179348_c(), (particleID, worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, args) -> new ParticleColoredBreaking(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, new ItemStack(NBTUtils.toNBT(args))));
        Minecraft.func_71410_x().field_71452_i.func_178929_a(TARParticleTypes.POLLUTION.func_179348_c(), (particleID, w, x, y, z, x2, y2, z2, args) -> {
            final FXGeneric fb = new FXGeneric(w, x, y, z, (w.field_73012_v.nextFloat() - w.field_73012_v.nextFloat()) * 0.005, 0.02, (w.field_73012_v.nextFloat() - w.field_73012_v.nextFloat()) * 0.005);
            fb.func_187114_a(400 + w.field_73012_v.nextInt(100));
            fb.func_70538_b(1.0f, 0.3f, 0.9f);
            fb.setAlphaF(new float[] { 0.5f, 0.0f });
            fb.setGridSize(16);
            fb.setParticles(56, 1, 1);
            fb.setScale(new float[] { 2.0f, 5.0f });
            fb.setLayer(1);
            fb.setSlowDown(1.0);
            fb.setWind(0.001);
            fb.setRotationSpeed(w.field_73012_v.nextFloat(), w.field_73012_v.nextBoolean() ? -1.0f : 1.0f);
            ParticleEngine.addEffect(w, (Particle)fb);
            return null;
        });
        Minecraft.func_71410_x().field_71452_i.func_178929_a(TARParticleTypes.COLOR_CLOUD.func_179348_c(), (particleID, worldIn, x, y, z, x2, y2, z2, args) -> {
            final int red = (args.length > 1) ? args[0] : 255;
            final int green = (args.length > 2) ? args[1] : 255;
            final int blue = (args.length > 3) ? args[2] : 255;
            final int alpha = (args.length > 4) ? args[3] : 0;
            final int a = 200 + worldIn.field_73012_v.nextInt(100);
            final FXGeneric fb = new FXGeneric(worldIn, x, y, z, (x2 - x) / (a * 0.9), (y2 - y) / (a * 0.9), (z2 - z) / (a * 0.9));
            fb.func_187114_a(a);
            fb.func_70538_b(red / 255.0f, green / 255.0f, blue / 255.0f);
            fb.setAlphaF(new float[] { (alpha == 0) ? 0.3f : (alpha / 255.0f), 0.0f });
            fb.setGridSize(16);
            fb.setParticles(56, 1, 1);
            fb.setScale(new float[] { 2.0f, 5.0f });
            fb.setLayer(0);
            fb.setSlowDown(1.0);
            fb.setNoClip(args.length > 5 && args[4] > 0);
            fb.setRotationSpeed(worldIn.field_73012_v.nextFloat(), worldIn.field_73012_v.nextBoolean() ? -1.0f : 1.0f);
            ParticleEngine.addEffect(worldIn, (Particle)fb);
            return null;
        });
        Minecraft.func_71410_x().field_71452_i.func_178929_a(TARParticleTypes.COLOR_DROP.func_179348_c(), (particleID, worldIn, x, y, z, x2, y2, z2, args) -> {
            if (args.length < 1) {
                return null;
            }
            return (Particle)new FXColoredDrop(worldIn, x, y, z, args[0]);
        });
    }
    
    @Override
    public int getItemColor(final ItemStack stack, final int layer) {
        return Minecraft.func_71410_x().getItemColors().func_186728_a(stack, layer);
    }
    
    @Override
    protected FXHandler createFX() {
        return new FXHandlerClient();
    }
    
    private static void mapFluid(final BlockFluidBase fluidBlock) {
        final Item item = Item.func_150898_a((Block)fluidBlock);
        assert item != null;
        ModelBakery.registerItemVariants(item, new ResourceLocation[0]);
        final ModelResourceLocation modelResourceLocation = new ModelResourceLocation("thaumadditions:fluid", fluidBlock.getFluid().getName());
        ModelLoader.setCustomMeshDefinition(item, stack -> modelResourceLocation);
        ModelLoader.setCustomStateMapper((Block)fluidBlock, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return modelResourceLocation;
            }
        });
    }
    
    @Nonnull
    public static TextureAtlasSprite getSprite(final String path) {
        final TextureMap m = Minecraft.func_71410_x().func_147117_R();
        TextureAtlasSprite s = m.getTextureExtry(path);
        if (s == null) {
            s = m.func_110572_b(path);
        }
        return (s != null) ? s : m.func_174944_f();
    }
    
    @SubscribeEvent
    public void textureStitch(final TextureStitchEvent.Pre e) {
        final TextureMap txMap = e.getMap();
        for (final String tx0 : BakedCropModel.textures0) {
            txMap.func_174942_a(new ResourceLocation(tx0));
        }
        for (final String tx2 : BakedCropModel.textures1) {
            txMap.func_174942_a(new ResourceLocation(tx2));
        }
    }
    
    @SubscribeEvent
    public void renderLast(final RenderWorldLastEvent e) {
        final EntityPlayer player = ColoredLightManager.getClientPlayer();
        final ItemStack mainhand;
        if (player != null && !(mainhand = player.func_184614_ca()).func_190926_b() && mainhand.func_77973_b() instanceof ItemShadowBeamStaff) {
            this.shadowPositions.clear();
            final double cx = 0.0;
            final double cy = 0.0;
            final double cz = 0.0;
            ItemShadowBeamStaff.recursiveLoop(player, e.getPartialTicks(), this.shadowPositions, 80.0);
            final Vec3d v = this.shadowPositions.get(0);
            this.shadowPositions.set(0, new Vec3d(v.field_72450_a, v.field_72448_b - 0.5, v.field_72449_c));
            if (Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(-TileEntityRendererDispatcher.field_147554_b, -TileEntityRendererDispatcher.field_147555_c, -TileEntityRendererDispatcher.field_147552_d);
                GL11.glPushAttrib(8192);
                final float w = GL11.glGetFloat(2849);
                final short st = (short)GL11.glGetInteger(2852);
                GL11.glLineWidth(4.0f);
                GL11.glLineStipple(1, (short)8224);
                GL11.glEnable(2852);
                GlStateManager.func_179147_l();
                ColorHelper.glColor1ia(872415231);
                GlStateManager.func_179090_x();
                GlStateManager.func_179140_f();
                for (int i = 0; i < this.shadowPositions.size() - 1; ++i) {
                    final Vec3d pos = this.shadowPositions.get(i);
                    final Vec3d pos2 = this.shadowPositions.get(i + 1);
                    GL11.glBegin(1);
                    GL11.glVertex3d(pos.field_72450_a - cx, pos.field_72448_b - cy, pos.field_72449_c - cz);
                    GL11.glVertex3d(pos2.field_72450_a - cx, pos2.field_72448_b - cy, pos2.field_72449_c - cz);
                    GL11.glEnd();
                }
                GL11.glLineWidth(w);
                GL11.glLineStipple(1, st);
                GlStateManager.func_179145_e();
                GlStateManager.func_179098_w();
                GlStateManager.func_179121_F();
                GL11.glPopAttrib();
            }
        }
    }
    
    @Override
    public void viewSeal(final TileSeal tile) {
        Minecraft.func_71410_x().func_152344_a(() -> Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiSealGlobe(tile)));
    }
    
    static {
        BASE_SIMPLEX = new NoiseGeneratorSimplex();
    }
    
    public static class ParticleColoredBreaking extends ParticleBreaking
    {
        protected ParticleColoredBreaking(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final ItemStack stack) {
            super(worldIn, posXIn, posYIn, posZIn, xSpeedIn, ySpeedIn, zSpeedIn, stack.func_77973_b(), stack.func_77952_i());
            final int color = TAReconstructed.proxy.getItemColor(stack, 0);
            this.func_70538_b(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color));
        }
    }
}

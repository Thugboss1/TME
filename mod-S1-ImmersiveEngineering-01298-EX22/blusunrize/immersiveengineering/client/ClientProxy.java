// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import blusunrize.immersiveengineering.client.models.smart.FeedthroughModel;
import blusunrize.immersiveengineering.client.models.ModelPowerpack;
import blusunrize.immersiveengineering.client.models.ModelCoresample;
import blusunrize.immersiveengineering.common.util.sound.SkyhookSound;
import net.minecraftforge.fluids.Fluid;
import java.util.Set;
import blusunrize.immersiveengineering.client.models.smart.ConnModelReal;
import com.google.common.collect.ImmutableSet;
import blusunrize.immersiveengineering.client.models.IESmartObjModel;
import net.minecraft.util.BlockRenderLayer;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Collection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPipe;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.client.fx.ParticleFractal;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.client.fx.ParticleIEBubble;
import blusunrize.immersiveengineering.client.fx.ParticleFluidSplash;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.particle.ParticleRedstone;
import net.minecraft.client.particle.Particle;
import blusunrize.immersiveengineering.client.fx.ParticleSparks;
import net.minecraft.client.renderer.entity.RenderArmorStand;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.model.ModelMinecart;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.renderer.entity.RenderMinecart;
import blusunrize.immersiveengineering.client.models.ModelShaderMinecart;
import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundEvent;
import net.minecraft.block.properties.IProperty;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.client.gui.GuiToolboxBlock;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityToolbox;
import blusunrize.immersiveengineering.client.gui.GuiBelljar;
import blusunrize.immersiveengineering.client.gui.GuiFluidSorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityFluidSorter;
import blusunrize.immersiveengineering.client.gui.GuiTurret;
import blusunrize.immersiveengineering.client.gui.GuiMixer;
import blusunrize.immersiveengineering.client.gui.GuiAutoWorkbench;
import blusunrize.immersiveengineering.client.gui.GuiAssembler;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import blusunrize.immersiveengineering.client.gui.GuiArcFurnace;
import blusunrize.immersiveengineering.client.gui.GuiRefinery;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;
import blusunrize.immersiveengineering.client.gui.GuiFermenter;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFermenter;
import blusunrize.immersiveengineering.client.gui.GuiSqueezer;
import blusunrize.immersiveengineering.client.gui.GuiSorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntitySorter;
import blusunrize.immersiveengineering.client.gui.GuiModWorkbench;
import blusunrize.immersiveengineering.client.gui.GuiCrate;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import blusunrize.immersiveengineering.client.gui.GuiBlastFurnace;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;
import blusunrize.immersiveengineering.client.gui.GuiAlloySmelter;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;
import blusunrize.immersiveengineering.client.gui.GuiCokeOven;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCokeOven;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.client.gui.GuiMaintenanceKit;
import blusunrize.immersiveengineering.common.items.ItemMaintenanceKit;
import blusunrize.immersiveengineering.client.gui.GuiToolbox;
import blusunrize.immersiveengineering.common.items.ItemToolbox;
import blusunrize.immersiveengineering.client.gui.GuiRevolver;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorSplit;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorVertical;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorDrop;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorBasic;
import blusunrize.immersiveengineering.client.models.ModelConveyor;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.common.items.ItemDrillhead;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import net.minecraftforge.client.event.TextureStitchEvent;
import org.apache.commons.lang3.tuple.ImmutablePair;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.util.SortedMap;
import net.minecraftforge.common.ForgeVersion;
import net.minecraftforge.fml.common.Loader;
import java.io.IOException;
import com.google.gson.JsonElement;
import java.io.Reader;
import java.io.InputStreamReader;
import com.google.gson.JsonParser;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.fml.common.versioning.ComparableVersion;
import java.util.TreeMap;
import java.text.DecimalFormat;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import java.util.Comparator;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import net.minecraft.command.ICommand;
import blusunrize.immersiveengineering.common.util.commands.CommandHandler;
import net.minecraftforge.client.ClientCommandHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockExcavatorDemo;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBucketWheel;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockExcavator;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockArcFurnace;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockRefinery;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockFermenter;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSqueezer;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMixer;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockCrusher;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAutoWorkbench;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBottlingMachine;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAssembler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMetalPress;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBlastFurnaceAdvanced;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import java.util.Random;
import blusunrize.immersiveengineering.common.items.ItemToolUpgrade;
import com.google.common.collect.Lists;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.EnumDyeColor;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockLightningrod;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockDieselGenerator;
import blusunrize.immersiveengineering.api.energy.ThermoelectricHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockFeedthrough;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSilo;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSheetmetalTank;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_Connector;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration2;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsIE;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice1;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.client.manual.ManualPageShader;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.immersiveengineering.api.ManualPageBlueprint;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice0;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBlastFurnace;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAlloySmelter;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.api.ManualPageMultiblock;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockCokeOven;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.blocks.cloth.BlockTypes_ClothDevice;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.common.IERecipes;
import java.util.ArrayList;
import blusunrize.lib.manual.ManualPages;
import blusunrize.lib.manual.IManualPage;
import blusunrize.immersiveengineering.api.ManualHelper;
import blusunrize.immersiveengineering.client.manual.IEManualInstance;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import blusunrize.immersiveengineering.client.render.IEBipedLayerRenderer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import blusunrize.immersiveengineering.client.render.TileRenderShaderBanner;
import blusunrize.immersiveengineering.common.blocks.cloth.TileEntityShaderBanner;
import blusunrize.immersiveengineering.client.render.TileRenderCoresample;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCoresample;
import blusunrize.immersiveengineering.client.render.TileRenderWorkbench;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;
import blusunrize.immersiveengineering.client.render.TileRenderWindmill;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWindmill;
import blusunrize.immersiveengineering.client.render.TileRenderWatermill;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWatermill;
import blusunrize.immersiveengineering.client.render.TileRenderMixer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;
import blusunrize.immersiveengineering.client.render.TileRenderBottlingMachine;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import blusunrize.immersiveengineering.client.render.TileRenderAutoWorkbench;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;
import blusunrize.immersiveengineering.client.render.TileRenderArcFurnace;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import blusunrize.immersiveengineering.client.render.TileRenderBucketWheel;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import blusunrize.immersiveengineering.client.render.TileRenderDieselGenerator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityDieselGenerator;
import blusunrize.immersiveengineering.client.render.TileRenderSqueezer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySqueezer;
import blusunrize.immersiveengineering.client.render.TileRenderSilo;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySilo;
import blusunrize.immersiveengineering.client.render.TileRenderSheetmetalTank;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySheetmetalTank;
import blusunrize.immersiveengineering.client.render.TileRenderCrusher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import blusunrize.immersiveengineering.client.render.TileRenderMetalPress;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalPress;
import blusunrize.immersiveengineering.client.render.TileRenderBelljar;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;
import blusunrize.immersiveengineering.client.render.TileRenderTurret;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;
import blusunrize.immersiveengineering.client.render.TileRenderTeslaCoil;
import blusunrize.immersiveengineering.client.render.TileRenderSampleDrill;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import blusunrize.immersiveengineering.client.render.TileRenderChargingStation;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityChargingStation;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import com.google.common.collect.ArrayListMultimap;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelBakery;
import blusunrize.immersiveengineering.common.items.ItemIEBase;
import net.minecraft.item.ItemBlock;
import blusunrize.immersiveengineering.common.blocks.BlockIEFluid;
import java.util.Locale;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.block.Block;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.client.shader.Framebuffer;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorChute;
import blusunrize.immersiveengineering.client.models.multilayer.MultiLayerLoader;
import blusunrize.immersiveengineering.client.models.ModelConfigurableSides;
import blusunrize.immersiveengineering.client.models.smart.FeedthroughLoader;
import blusunrize.immersiveengineering.client.models.smart.ConnLoader;
import blusunrize.immersiveengineering.client.render.EntityRenderFluorescentTube;
import blusunrize.immersiveengineering.common.entities.EntityFluorescentTube;
import blusunrize.immersiveengineering.client.render.EntityRenderIEExplosive;
import blusunrize.immersiveengineering.common.entities.EntityIEExplosive;
import blusunrize.immersiveengineering.client.render.EntityRenderRailgunShot;
import blusunrize.immersiveengineering.common.entities.EntityRailgunShot;
import blusunrize.immersiveengineering.client.render.EntityRenderChemthrowerShot;
import blusunrize.immersiveengineering.common.entities.EntityChemthrowerShot;
import blusunrize.immersiveengineering.client.render.EntityRenderNone;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import blusunrize.immersiveengineering.client.render.EntityRenderRevolvershot;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import blusunrize.immersiveengineering.client.render.ItemRendererIEOBJ;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.List;
import blusunrize.immersiveengineering.client.models.ModelItemDynamicOverride;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import blusunrize.immersiveengineering.client.models.obj.IEOBJLoader;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.renderer.OpenGlHelper;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.sound.IETileSound;
import java.util.HashMap;
import blusunrize.lib.manual.ManualInstance;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;
import blusunrize.immersiveengineering.common.CommonProxy;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class ClientProxy extends CommonProxy
{
    public static TextureMap revolverTextureMap;
    public static final ResourceLocation revolverTextureResource;
    public static FontRenderer nixieFontOptional;
    public static IENixieFontRender nixieFont;
    public static IEItemFontRender itemFont;
    public static boolean stencilBufferEnabled;
    public static KeyBinding keybind_magnetEquip;
    public static KeyBinding keybind_chemthrowerSwitch;
    static ManualInstance.ManualEntry mineralEntry;
    HashMap<String, IETileSound> soundMap;
    HashMap<BlockPos, IETileSound> tileSoundMap;
    static Map<String, Boolean> hasArmorModel;
    
    public ClientProxy() {
        this.soundMap = new HashMap<String, IETileSound>();
        this.tileSoundMap = new HashMap<BlockPos, IETileSound>();
    }
    
    @Override
    public void preInit() {
        final Framebuffer fb = ClientUtils.mc().func_147110_a();
        if (OpenGlHelper.field_148823_f && Config.IEConfig.stencilBufferEnabled && !fb.isStencilEnabled()) {
            ClientProxy.stencilBufferEnabled = fb.enableStencil();
        }
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)IEOBJLoader.instance);
        OBJLoader.INSTANCE.addDomain("immersiveengineering");
        IEOBJLoader.instance.addDomain("immersiveengineering");
        MinecraftForge.EVENT_BUS.register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)ImmersiveModelRegistry.instance);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemBullet, 1, 2), new ImmersiveModelRegistry.ItemModelReplacement() {
            @Override
            public IBakedModel createBakedModel(final IBakedModel existingModel) {
                return (IBakedModel)new ModelItemDynamicOverride(existingModel, null);
            }
        });
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemShader), new ImmersiveModelRegistry.ItemModelReplacement() {
            @Override
            public IBakedModel createBakedModel(final IBakedModel existingModel) {
                return (IBakedModel)new ModelItemDynamicOverride(existingModel, null);
            }
        });
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemTool, 1, 2), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/tool/voltmeter.obj", false).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().translate(-0.25, 0.375, 0.3125).rotate(-1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().translate(-0.25, 0.375, -0.625).rotate(-1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(-0.25, 0.125, 0.25).scale(0.625, 0.625, 0.625).rotate(-1.1780972450961724, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(-0.5, 0.125, -0.3125).scale(0.625, 0.625, 0.625).rotate(-1.1780972450961724, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(-0.5, 0.5, -0.5).scale(1.0, 1.0, 1.0).rotate(3.141592653589793, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(0.0, 0.5, 0.0).scale(1.125, 1.125, 1.125).rotate(-0.7853981633974483, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.25, 0.25, 0.25).scale(0.5, 0.5, 0.5)));
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemToolbox), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/toolbox.obj", false).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().scale(0.375, 0.375, 0.375).translate(-0.75, 1.25, 0.3125).rotate(-2.356194490192345, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().scale(0.375, 0.375, 0.375).translate(-0.125, 1.25, 0.9375).rotate(0.7853981633974483, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(-0.25, 0.1875, 0.3125).scale(0.625, 0.625, 0.625).rotate(3.141592653589793, 0.0, 1.0, 0.0).rotate(-1.5707963267948966, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(-0.25, -0.4375, 0.3125).scale(0.625, 0.625, 0.625).rotate(1.5707963267948966, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(0.5, 0.875, -0.5).scale(1.0, 1.0, 1.0).rotate(1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(-0.625, 0.75, 0.0).scale(0.875, 0.875, 0.875).rotate(-2.1598449493429825, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.25, 0.5, 0.25).scale(0.5, 0.5, 0.5)));
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemRevolver, 1, 0), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/revolver.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().rotate(Math.toRadians(-90.0), 0.0, 1.0, 0.0).scale(0.1875, 0.25, 0.25).translate(0.25, 0.25, 0.5)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().rotate(Math.toRadians(90.0), 0.0, 1.0, 0.0).scale(0.1875, 0.25, 0.25).translate(-0.3, 0.25, 0.5)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(-0.125, 0.0625, -0.03125).scale(0.125, 0.125, 0.125).rotate(Math.toRadians(-90.0), 0.0, 1.0, 0.0).rotate(Math.toRadians(-10.0), 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.0625, -0.03125).scale(0.125, 0.125, 0.125).rotate(Math.toRadians(90.0), 0.0, 1.0, 0.0).rotate(Math.toRadians(10.0), 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(0.1875, -0.0781225, -0.15625).scale(0.2, 0.2, 0.2).rotate(Math.toRadians(-40.0), 0.0, 1.0, 0.0).rotate(Math.toRadians(-35.0), 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(-0.375, -0.25, -0.0625).scale(0.1875, 0.1875, 0.1875).rotate(3.141592653589793, 0.0, 1.0, 0.0).rotate(Math.toRadians(-40.0), 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.125, 0.0, 0.0625).scale(0.125, 0.125, 0.125)));
        IEContent.itemRevolver.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemDrill, 1, 0), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/drill/drill_diesel.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().scale(0.375, 0.4375, 0.375).translate(-0.25, 1.0, 0.5).rotate(1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().scale(-0.375, 0.4375, 0.375).translate(0.25, 1.0, 0.5).rotate(-1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0625, 0.9375, 0.25).scale(0.75, 0.75, 0.75).rotate(2.356194490192345, 0.0, 1.0, 0.0).rotate(1.1780972450961724, 0.0, 0.0, 1.0).rotate(-0.7853981633974483, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0625, 0.9375, 0.25).scale(-0.75, 0.75, 0.75).rotate(-2.356194490192345, 0.0, 1.0, 0.0).rotate(-1.1780972450961724, 0.0, 0.0, 1.0).rotate(-0.7853981633974483, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(0.1875, 0.0625, 0.15625).scale(0.4375, 0.4375, 0.4375).rotate(-0.7853981633974483, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(-0.5, 0.25, 0.0).scale(0.75, 0.75, 0.75).rotate(-2.1598449493429825, 0.0, 1.0, 0.0).rotate(-0.39269908169872414, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.125, 0.25, 0.25).scale(0.5, 0.5, 0.5)));
        IEContent.itemDrill.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemFluorescentTube, 1, 0), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/fluorescent_tube.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().translate(0.2, 0.1, 0.0).rotate(-1.0471975511965976, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().translate(0.2, 0.1, 0.0).rotate(-1.0471975511965976, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0, 0.5, 0.1)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.5, 0.1)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4()).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().rotate(-0.7853981633974483, 0.0, 0.0, 1.0).rotate(0.39269908169872414, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().scale(0.5, 0.5, 0.5).translate(0.0, 0.5, 0.0)));
        IEContent.itemFluorescentTube.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemChemthrower, 1, 0), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/chemthrower.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().scale(0.375, 0.375, 0.375).translate(-0.25, 1.0, 0.5).rotate(1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().scale(-0.375, 0.375, 0.375).translate(-0.25, 1.0, 0.5).rotate(-1.5707963267948966, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0, 0.75, 0.1875).scale(0.5, 0.5, 0.5).rotate(2.356194490192345, 0.0, 1.0, 0.0).rotate(1.1780972450961724, 0.0, 0.0, 1.0).rotate(-0.7853981633974483, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.75, 0.1875).scale(0.5, -0.5, 0.5).rotate(2.356194490192345, 0.0, 1.0, 0.0).rotate(1.9634954084936207, 0.0, 0.0, 1.0).rotate(-0.7853981633974483, 1.0, 0.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(0.125, 0.125, -0.25).scale(0.3125, 0.3125, 0.3125).rotate(3.141592653589793, 0.0, 1.0, 0.0).rotate(0.7853981633974483, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(-0.1875, 0.3125, 0.0).scale(0.4375, 0.4375, 0.4375).rotate(-2.1598449493429825, 0.0, 1.0, 0.0).rotate(-0.39269908169872414, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.0, 0.25, 0.125).scale(0.25, 0.25, 0.25)));
        IEContent.itemChemthrower.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemRailgun, 1, 0), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/railgun.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().scale(0.125, 0.125, 0.125).translate(-0.5, 1.5, 0.5).rotate(1.4726215563702154, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().scale(0.125, 0.125, 0.125).translate(-1.75, 1.625, 0.875).rotate(-1.4726215563702154, 0.0, 1.0, 0.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0625, 0.5, -0.3125).scale(0.1875, 0.1875, 0.1875).rotate(1.6689710972195777, 0.0, 1.0, 0.0).rotate(0.7853981633974483, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(-0.1875, 0.5, -0.3125).scale(0.1875, 0.1875, 0.1875).rotate(-1.4726215563702154, 0.0, 1.0, 0.0).rotate(-0.7853981633974483, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().translate(0.1875, 0.0625, 0.0625).scale(0.125, 0.125, 0.125).rotate(-0.7853981633974483, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(-0.1875, 0.0, 0.0).scale(0.1875, 0.1875, 0.1875).rotate(-2.1598449493429825, 0.0, 1.0, 0.0).rotate(-0.5890486225480862, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.125, 0.125, 0.0625).scale(0.125, 0.125, 0.125)));
        IEContent.itemRailgun.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        ImmersiveModelRegistry.instance.registerCustomItemModel(new ItemStack((Item)IEContent.itemShield), new ImmersiveModelRegistry.ItemModelReplacement_OBJ("immersiveengineering:models/item/shield.obj", true).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().rotate(Math.toRadians(90.0), 0.0, 1.0, 0.0).rotate(0.1, 1.0, 0.0, 0.0).translate(0.5, 0.125, 0.5)).setTransformations(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().rotate(Math.toRadians(-90.0), 0.0, 1.0, 0.0).rotate(-0.1, 1.0, 0.0, 0.0).translate(-0.5, 0.125, 0.5)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.59375, 0.375, 0.75)).setTransformations(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().rotate(3.14159, 0.0, 1.0, 0.0).translate(-0.59375, 0.375, 0.25)).setTransformations(ItemCameraTransforms.TransformType.FIXED, new Matrix4().rotate(1.57079, 0.0, 1.0, 0.0).scale(0.75, 0.75, 0.75).translate(0.375, 0.5, 0.5)).setTransformations(ItemCameraTransforms.TransformType.GUI, new Matrix4().translate(-0.375, 0.375, 0.0).scale(0.75, 0.625, 0.75).rotate(-2.35619, 0.0, 1.0, 0.0).rotate(0.13089, 0.0, 0.0, 1.0)).setTransformations(ItemCameraTransforms.TransformType.GROUND, new Matrix4().translate(0.125, 0.125, 0.125).scale(0.25, 0.25, 0.25)));
        IEContent.itemShield.setTileEntityItemStackRenderer(ItemRendererIEOBJ.INSTANCE);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityRevolvershot.class, (IRenderFactory)new IRenderFactory<EntityRevolvershot>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderRevolvershot(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySkylineHook.class, (IRenderFactory)new IRenderFactory<EntitySkylineHook>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderNone(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityChemthrowerShot.class, (IRenderFactory)new IRenderFactory<EntityChemthrowerShot>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderChemthrowerShot(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityRailgunShot.class, (IRenderFactory)new IRenderFactory<EntityRailgunShot>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderRailgunShot(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityIEExplosive.class, (IRenderFactory)new IRenderFactory<EntityIEExplosive>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderIEExplosive(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFluorescentTube.class, (IRenderFactory)new IRenderFactory<EntityFluorescentTube>() {
            public Render createRenderFor(final RenderManager manager) {
                return new EntityRenderFluorescentTube(manager);
            }
        });
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new ConnLoader());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new FeedthroughLoader());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new ModelConfigurableSides.Loader());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new MultiLayerLoader());
        ConveyorChute.clientInit();
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent evt) {
        for (final Block block : IEContent.registeredIEBlocks) {
            final ResourceLocation loc = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
            final Item blockItem = Item.func_150898_a(block);
            if (blockItem == null) {
                throw new RuntimeException("ITEMBLOCK FOR " + loc + " : " + block + " IS NULL");
            }
            if (block instanceof IEBlockInterfaces.IIEMetaBlock) {
                final IEBlockInterfaces.IIEMetaBlock ieMetaBlock = (IEBlockInterfaces.IIEMetaBlock)block;
                if (ieMetaBlock.useCustomStateMapper()) {
                    ModelLoader.setCustomStateMapper(block, (IStateMapper)IECustomStateMapper.getStateMapper(ieMetaBlock));
                }
                ModelLoader.setCustomMeshDefinition(blockItem, (ItemMeshDefinition)new ItemMeshDefinition() {
                    public ModelResourceLocation func_178113_a(final ItemStack stack) {
                        return new ModelResourceLocation(loc, "inventory");
                    }
                });
                for (int meta = 0; meta < ieMetaBlock.getMetaEnums().length; ++meta) {
                    String location = loc.toString();
                    final String prop = ieMetaBlock.appendPropertiesToState() ? ("inventory," + ieMetaBlock.getMetaProperty().func_177701_a() + "=" + ieMetaBlock.getMetaEnums()[meta].toString().toLowerCase(Locale.US)) : null;
                    if (ieMetaBlock.useCustomStateMapper()) {
                        final String custom = ieMetaBlock.getCustomStateMapping(meta, true);
                        if (custom != null) {
                            location = location + "_" + custom;
                        }
                    }
                    try {
                        ModelLoader.setCustomModelResourceLocation(blockItem, meta, new ModelResourceLocation(location, prop));
                    }
                    catch (final NullPointerException npe) {
                        throw new RuntimeException("WELP! apparently " + ieMetaBlock + " lacks an item!", npe);
                    }
                }
            }
            else if (block instanceof BlockIEFluid) {
                mapFluidState(block, ((BlockIEFluid)block).getFluid());
            }
            else {
                ModelLoader.setCustomModelResourceLocation(blockItem, 0, new ModelResourceLocation(loc, "inventory"));
            }
        }
        for (final Item item : IEContent.registeredIEItems) {
            if (item instanceof ItemBlock) {
                continue;
            }
            if (item instanceof ItemIEBase) {
                final ItemIEBase ieMetaItem = (ItemIEBase)item;
                if (ieMetaItem.registerSubModels && ieMetaItem.getSubNames() != null && ieMetaItem.getSubNames().length > 0) {
                    for (int meta2 = 0; meta2 < ieMetaItem.getSubNames().length; ++meta2) {
                        final ResourceLocation loc2 = new ResourceLocation("immersiveengineering", ieMetaItem.itemName + "/" + ieMetaItem.getSubNames()[meta2]);
                        ModelBakery.registerItemVariants((Item)ieMetaItem, new ResourceLocation[] { loc2 });
                        ModelLoader.setCustomModelResourceLocation((Item)ieMetaItem, meta2, new ModelResourceLocation(loc2, "inventory"));
                    }
                }
                else {
                    final ResourceLocation loc3 = new ResourceLocation("immersiveengineering", ieMetaItem.itemName);
                    ModelBakery.registerItemVariants((Item)ieMetaItem, new ResourceLocation[] { loc3 });
                    ModelLoader.setCustomMeshDefinition((Item)ieMetaItem, (ItemMeshDefinition)new ItemMeshDefinition() {
                        public ModelResourceLocation func_178113_a(final ItemStack stack) {
                            return new ModelResourceLocation(loc3, "inventory");
                        }
                    });
                }
            }
            else {
                final ResourceLocation loc = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)item);
                ModelBakery.registerItemVariants(item, new ResourceLocation[] { loc });
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMeshDefinition() {
                    public ModelResourceLocation func_178113_a(final ItemStack stack) {
                        return new ModelResourceLocation(loc, "inventory");
                    }
                });
            }
        }
    }
    
    @Override
    public void preInitEnd() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.clientPreInit();
            }
            catch (final Exception exception) {
                IELogger.error((Object)("Compat module for " + compat + " could not be client pre-initialized"));
            }
        }
    }
    
    @Override
    public void init() {
        super.init();
        final ClientEventHandler handler = new ClientEventHandler();
        MinecraftForge.EVENT_BUS.register((Object)handler);
        ((IReloadableResourceManager)ClientUtils.mc().func_110442_L()).func_110542_a((IResourceManagerReloadListener)handler);
        ClientProxy.keybind_magnetEquip.setKeyConflictContext((IKeyConflictContext)new IKeyConflictContext() {
            public boolean isActive() {
                return ClientUtils.mc().field_71462_r == null;
            }
            
            public boolean conflicts(final IKeyConflictContext other) {
                return false;
            }
        });
        ClientRegistry.registerKeyBinding(ClientProxy.keybind_magnetEquip);
        ShaderHelper.initShaders();
        ClientProxy.keybind_chemthrowerSwitch.setKeyConflictContext((IKeyConflictContext)KeyConflictContext.IN_GAME);
        ClientRegistry.registerKeyBinding(ClientProxy.keybind_chemthrowerSwitch);
        ClientProxy.nixieFontOptional = (Config.IEConfig.nixietubeFont ? new IENixieFontRender() : ClientUtils.font());
        ClientProxy.nixieFont = new IENixieFontRender();
        ClientProxy.itemFont = new IEItemFontRender();
        TileEntityTeslaCoil.effectMap = (ArrayListMultimap<BlockPos, TileEntityTeslaCoil.LightningAnimation>)ArrayListMultimap.create();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityChargingStation.class, (TileEntitySpecialRenderer)new TileRenderChargingStation());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntitySampleDrill.class, (TileEntitySpecialRenderer)new TileRenderSampleDrill());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTeslaCoil.class, (TileEntitySpecialRenderer)new TileRenderTeslaCoil());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTurret.class, (TileEntitySpecialRenderer)new TileRenderTurret());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityBelljar.class, (TileEntitySpecialRenderer)new TileRenderBelljar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityMetalPress.class, (TileEntitySpecialRenderer)new TileRenderMetalPress());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityCrusher.class, (TileEntitySpecialRenderer)new TileRenderCrusher());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntitySheetmetalTank.class, (TileEntitySpecialRenderer)new TileRenderSheetmetalTank());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntitySilo.class, (TileEntitySpecialRenderer)new TileRenderSilo());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntitySqueezer.class, (TileEntitySpecialRenderer)new TileRenderSqueezer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityDieselGenerator.class, (TileEntitySpecialRenderer)new TileRenderDieselGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityBucketWheel.class, (TileEntitySpecialRenderer)new TileRenderBucketWheel());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityArcFurnace.class, (TileEntitySpecialRenderer)new TileRenderArcFurnace());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityAutoWorkbench.class, (TileEntitySpecialRenderer)new TileRenderAutoWorkbench());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityBottlingMachine.class, (TileEntitySpecialRenderer)new TileRenderBottlingMachine());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityMixer.class, (TileEntitySpecialRenderer)new TileRenderMixer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityWatermill.class, (TileEntitySpecialRenderer)new TileRenderWatermill());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityWindmill.class, (TileEntitySpecialRenderer)new TileRenderWindmill());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityModWorkbench.class, (TileEntitySpecialRenderer)new TileRenderWorkbench());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityCoresample.class, (TileEntitySpecialRenderer)new TileRenderCoresample());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityShaderBanner.class, (TileEntitySpecialRenderer)new TileRenderShaderBanner());
        for (final Item item : IEContent.registeredIEItems) {
            if (item instanceof IEItemInterfaces.IColouredItem && ((IEItemInterfaces.IColouredItem)item).hasCustomItemColours()) {
                ClientUtils.mc().getItemColors().func_186730_a((IItemColor)IEDefaultColourHandlers.INSTANCE, new Item[] { item });
            }
        }
        for (final Block block : IEContent.registeredIEBlocks) {
            if (block instanceof IEBlockInterfaces.IColouredBlock && ((IEBlockInterfaces.IColouredBlock)block).hasCustomBlockColours()) {
                ClientUtils.mc().func_184125_al().func_186722_a((IBlockColor)IEDefaultColourHandlers.INSTANCE, new Block[] { block });
            }
        }
        final Map<String, RenderPlayer> skinMap = Minecraft.func_71410_x().func_175598_ae().getSkinMap();
        RenderPlayer render = skinMap.get("default");
        render.func_177094_a((LayerRenderer)new IEBipedLayerRenderer());
        render = skinMap.get("slim");
        render.func_177094_a((LayerRenderer)new IEBipedLayerRenderer());
    }
    
    @Override
    public void initEnd() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.clientInit();
            }
            catch (final Exception exception) {
                IELogger.error((Object)("Compat module for " + compat + " could not be client pre-initialized"));
            }
        }
    }
    
    @Override
    public void postInit() {
        ManualHelper.ieManualInstance = new IEManualInstance();
        this.addChangelogToManual();
        ManualHelper.addEntry("introduction", ManualHelper.CAT_GENERAL, new ManualPages.Text(ManualHelper.getManual(), "introduction0"), new ManualPages.Text(ManualHelper.getManual(), "introduction1"), new ManualPages.Crafting(ManualHelper.getManual(), "introductionHammer", new Object[] { new ItemStack((Item)IEContent.itemTool, 1, 0) }));
        ManualHelper.addEntry("ores", ManualHelper.CAT_GENERAL, new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresCopper", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 0), new ItemStack((Item)IEContent.itemMetal, 1, 0) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresBauxite", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 1), new ItemStack((Item)IEContent.itemMetal, 1, 1) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresLead", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 2), new ItemStack((Item)IEContent.itemMetal, 1, 2) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresSilver", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 3), new ItemStack((Item)IEContent.itemMetal, 1, 3) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresNickel", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 4), new ItemStack((Item)IEContent.itemMetal, 1, 4) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "oresUranium", new ItemStack[] { new ItemStack((Block)IEContent.blockOre, 1, 5), new ItemStack((Item)IEContent.itemMetal, 1, 5) }));
        final List<ManualPages.PositionedItemStack[]> tempRecipeList = new ArrayList<ManualPages.PositionedItemStack[]>();
        if (!IERecipes.hammerCrushingList.isEmpty()) {
            for (final String ore : IERecipes.hammerCrushingList) {
                tempRecipeList.add(new ManualPages.PositionedItemStack[] { new ManualPages.PositionedItemStack(OreDictionary.getOres("ore" + ore), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(IEApi.getPreferredOreStack("dust" + ore), 78, 0) });
            }
            if (!tempRecipeList.isEmpty()) {
                ManualHelper.addEntry("oreProcessing", ManualHelper.CAT_GENERAL, new ManualPages.CraftingMulti(ManualHelper.getManual(), "oreProcessing0", (Object[])tempRecipeList.toArray(new ManualPages.PositionedItemStack[tempRecipeList.size()][3])));
            }
        }
        ManualHelper.addEntry("alloys", ManualHelper.CAT_GENERAL, new ManualPages.CraftingMulti(ManualHelper.getManual(), "alloys0", (Object[])new ManualPages.PositionedItemStack[][] { { new ManualPages.PositionedItemStack(OreDictionary.getOres("dustCopper"), 24, 0), new ManualPages.PositionedItemStack(OreDictionary.getOres("dustNickel"), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 2, 15), 78, 0) }, { new ManualPages.PositionedItemStack(OreDictionary.getOres("dustGold"), 24, 0), new ManualPages.PositionedItemStack(OreDictionary.getOres("dustSilver"), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 2, 16), 78, 0) } }));
        ManualHelper.addEntry("plates", ManualHelper.CAT_GENERAL, new ManualPages.CraftingMulti(ManualHelper.getManual(), "plates0", (Object[])new ManualPages.PositionedItemStack[][] { { new ManualPages.PositionedItemStack(OreDictionary.getOres("ingotIron"), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 1, 39), 78, 0) }, { new ManualPages.PositionedItemStack(OreDictionary.getOres("ingotAluminum"), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 1, 31), 78, 0) }, { new ManualPages.PositionedItemStack(OreDictionary.getOres("ingotLead"), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 1, 32), 78, 0) }, { new ManualPages.PositionedItemStack(OreDictionary.getOres("ingotConstantan"), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 1, 36), 78, 0) }, { new ManualPages.PositionedItemStack(OreDictionary.getOres("ingotSteel"), 24, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemTool, 1, 0), 42, 0), new ManualPages.PositionedItemStack(new ItemStack((Item)IEContent.itemMetal, 1, 38), 78, 0) } }));
        ManualHelper.addEntry("hemp", ManualHelper.CAT_GENERAL, new ManualPages.ItemDisplay(ManualHelper.getManual(), "hemp0", new ItemStack[] { new ItemStack(IEContent.blockCrop, 1, 5), new ItemStack((Item)IEContent.itemSeeds) }), new ManualPages.Crafting(ManualHelper.getManual(), "hemp1", new Object[] { new ItemStack((Item)IEContent.itemMaterial, 1, 5) }), new ManualPages.Crafting(ManualHelper.getManual(), "hemp2", new Object[] { new ItemStack((Block)IEContent.blockClothDevice, 1, BlockTypes_ClothDevice.CUSHION.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "hemp3", new Object[] { new ItemStack((Block)IEContent.blockClothDevice, 1, BlockTypes_ClothDevice.STRIPCURTAIN.getMeta()) }));
        ManualHelper.addEntry("cokeoven", ManualHelper.CAT_GENERAL, new ManualPages.Text(ManualHelper.getManual(), "cokeoven0"), new ManualPages.Crafting(ManualHelper.getManual(), "cokeovenBlock", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.COKEBRICK.getMeta()) }), new ManualPageMultiblock(ManualHelper.getManual(), "", MultiblockCokeOven.instance));
        ManualHelper.addEntry("alloysmelter", ManualHelper.CAT_GENERAL, new ManualPages.Crafting(ManualHelper.getManual(), "alloysmelter0", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta()) }), new ManualPageMultiblock(ManualHelper.getManual(), "alloysmelter1", MultiblockAlloySmelter.instance));
        ManualHelper.addEntry("blastfurnace", ManualHelper.CAT_GENERAL, new ManualPages.Text(ManualHelper.getManual(), "blastfurnace0"), new ManualPages.Crafting(ManualHelper.getManual(), "blastfurnaceBlock", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK.getMeta()) }), new ManualPageMultiblock(ManualHelper.getManual(), "blastfurnace1", MultiblockBlastFurnace.instance));
        ManualHelper.addEntry("workbench", ManualHelper.CAT_GENERAL, new ManualPages.Crafting(ManualHelper.getManual(), "workbench0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.WORKBENCH.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "workbench1"), new ManualPages.Text(ManualHelper.getManual(), "workbench2"));
        ManualHelper.addEntry("blueprints", ManualHelper.CAT_GENERAL, new ManualPages.Crafting(ManualHelper.getManual(), "blueprints0", new Object[] { new ItemStack((Item)IEContent.itemBlueprint) }));
        ((IEManualInstance)ManualHelper.getManual()).hideEntry("blueprints");
        handleMineralManual();
        ManualHelper.addEntry("components", ManualHelper.CAT_GENERAL, new ManualPages.CraftingMulti(ManualHelper.getManual(), "components0", new Object[] { new ItemStack((Item)IEContent.itemMaterial, 1, 8), new ItemStack((Item)IEContent.itemMaterial, 1, 9) }), new ManualPages.Crafting(ManualHelper.getManual(), "components1", new Object[] { BlueprintCraftingRecipe.getTypedBlueprint("components") }), new ManualPageBlueprint(ManualHelper.getManual(), "components2", new ItemStack[] { new ItemStack((Item)IEContent.itemMaterial, 1, 8), new ItemStack((Item)IEContent.itemMaterial, 1, 9), new ItemStack((Item)IEContent.itemMaterial, 1, 26) }), new ManualPageBlueprint(ManualHelper.getManual(), "components3", new ItemStack[] { new ItemStack((Item)IEContent.itemMaterial, 1, 27) }));
        ManualHelper.addEntry("graphite", ManualHelper.CAT_GENERAL, new ManualPages.ItemDisplay(ManualHelper.getManual(), "graphite0", new ItemStack[] { new ItemStack((Item)IEContent.itemMaterial, 1, 18), new ItemStack((Item)IEContent.itemMaterial, 1, 19) }), new ManualPageBlueprint(ManualHelper.getManual(), "graphite1", new ItemStack[] { new ItemStack((Item)IEContent.itemGraphiteElectrode) }));
        ManualHelper.addEntry("shader", ManualHelper.CAT_GENERAL, new ManualPages.Text(ManualHelper.getManual(), "shader0"), new ManualPages.Text(ManualHelper.getManual(), "shader1"), new ManualPages.ItemDisplay(ManualHelper.getManual(), "shader2", new ItemStack[0]), new ManualPages.Text(ManualHelper.getManual(), "shader2"));
        ShaderRegistry.manualEntry = ManualHelper.getManual().getEntry("shader");
        List<IManualPage> pages = new ArrayList<IManualPage>();
        for (final ShaderRegistry.ShaderRegistryEntry entry : ShaderRegistry.shaderRegistry.values()) {
            pages.add(new ManualPageShader(ManualHelper.getManual(), entry));
        }
        ManualHelper.addEntry("shaderList", ManualHelper.CAT_GENERAL, (IManualPage[])pages.toArray(new IManualPage[pages.size()]));
        ((IEManualInstance)ManualHelper.getManual()).hideEntry("shaderList");
        ManualHelper.addEntry("treatedwood", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "treatedwood0", new Object[] { new ItemStack((Block)IEContent.blockTreatedWood, 1, 0) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockTreatedWood, 1, 1), new ItemStack((Block)IEContent.blockTreatedWood, 1, 2), new ItemStack((Block)IEContent.blockTreatedWoodSlabs, 1, 32767) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack(IEContent.blockWoodenStair) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Item)IEContent.itemMaterial, 1, 0), new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.FENCE.getMeta()), new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "treatedwoodPost0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice1, 1, BlockTypes_WoodenDevice1.POST.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "treatedwoodPost1"));
        final NonNullList<ItemStack> storageBlocks = (NonNullList<ItemStack>)NonNullList.func_191197_a(BlockTypes_MetalsIE.values().length, (Object)ItemStack.field_190927_a);
        final NonNullList<ItemStack> storageSlabs = (NonNullList<ItemStack>)NonNullList.func_191197_a(BlockTypes_MetalsIE.values().length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < BlockTypes_MetalsIE.values().length; ++i) {
            storageBlocks.set(i, (Object)new ItemStack((Block)IEContent.blockStorage, 1, i));
            storageSlabs.set(i, (Object)new ItemStack((Block)IEContent.blockStorageSlabs, 1, i));
        }
        NonNullList<ItemStack> tempItemList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < BlockTypes_MetalsAll.values().length; ++i) {
            if (!IEContent.blockSheetmetal.isMetaHidden(i)) {
                tempItemList.add((Object)new ItemStack((Block)IEContent.blockSheetmetal, 1, i));
            }
        }
        final ItemStack[] sheetmetal = (ItemStack[])tempItemList.toArray((Object[])new ItemStack[tempItemList.size()]);
        ManualHelper.addEntry("crate", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "crate0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.CRATE.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "crate1", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.REINFORCED_CRATE.getMeta()) }));
        ManualHelper.addEntry("barrel", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "barrel0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.BARREL.getMeta()) }));
        ManualHelper.addEntry("concrete", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "concrete0", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.CONCRETE.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.CONCRETE_TILE.getMeta()), new ItemStack(IEContent.blockStoneStair_concrete0, 1, 0), new ItemStack(IEContent.blockStoneStair_concrete1, 1, 0) }));
        ManualHelper.addEntry("balloon", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "balloon0", new Object[] { new ItemStack((Block)IEContent.blockClothDevice, 1, BlockTypes_ClothDevice.BALLOON.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "balloon1"));
        ManualHelper.addEntry("metalconstruction", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Text(ManualHelper.getManual(), "metalconstruction0"), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { storageBlocks, storageSlabs, sheetmetal }), new ManualPages.Text(ManualHelper.getManual(), "metalconstruction1"), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.STEEL_WALLMOUNT.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.STEEL_POST.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_0.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.ALUMINUM_WALLMOUNT.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.ALUMINUM_POST.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "metalconstruction2", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_STRUCTURAL.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Item)IEContent.itemWireCoil, 1, 3), new ItemStack((Item)IEContent.itemWireCoil, 1, 4) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "metalconstruction3", new Object[] { new ItemStack(IEContent.blockMetalLadder, 1, 0), new ItemStack(IEContent.blockMetalLadder, 1, 1), new ItemStack(IEContent.blockMetalLadder, 1, 2) }));
        ManualHelper.addEntry("multiblocks", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Text(ManualHelper.getManual(), "multiblocks0"), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.GENERATOR.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RADIATOR.getMeta()) }));
        ManualHelper.addEntry("metalbarrel", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "metalbarrel0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.BARREL.getMeta()) }));
        ManualHelper.addEntry("lighting", ManualHelper.CAT_CONSTRUCTION, new ManualPages.Crafting(ManualHelper.getManual(), "lighting0", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.LANTERN.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "lighting1", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.ELECTRIC_LANTERN.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "lighting2"), new ManualPages.Crafting(ManualHelper.getManual(), "lighting3", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FLOODLIGHT.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "lighting4"));
        ManualHelper.addEntry("tank", ManualHelper.CAT_CONSTRUCTION, new ManualPageMultiblock(ManualHelper.getManual(), "tank0", MultiblockSheetmetalTank.instance), new ManualPages.Text(ManualHelper.getManual(), "tank1"));
        ManualHelper.addEntry("silo", ManualHelper.CAT_CONSTRUCTION, new ManualPageMultiblock(ManualHelper.getManual(), "silo0", MultiblockSilo.instance), new ManualPages.Text(ManualHelper.getManual(), "silo1"), new ManualPages.Text(ManualHelper.getManual(), "silo2"));
        final Object[] wires = { new ItemStack((Item)IEContent.itemMaterial, 1, 20), new ItemStack((Item)IEContent.itemWireCoil, 1, 0), new ItemStack((Item)IEContent.itemWireCoil, 1, 6), new ItemStack((Item)IEContent.itemMaterial, 1, 21), new ItemStack((Item)IEContent.itemWireCoil, 1, 1), new ItemStack((Item)IEContent.itemWireCoil, 1, 7), new ItemStack((Item)IEContent.itemMaterial, 1, 22), new ItemStack((Item)IEContent.itemMaterial, 1, 23), new ItemStack((Item)IEContent.itemWireCoil, 1, 2) };
        ManualHelper.addEntry("wiring", ManualHelper.CAT_ENERGY, new ManualPages.Text(ManualHelper.getManual(), "wiring0"), new ManualPages.CraftingMulti(ManualHelper.getManual(), "wiring1", wires), new ManualPages.Image(ManualHelper.getManual(), "wiring2", new String[] { "immersiveengineering:textures/misc/wiring.png;0;0;110;40", "immersiveengineering:textures/misc/wiring.png;0;40;110;30" }), new ManualPages.Image(ManualHelper.getManual(), "wiring3", new String[] { "immersiveengineering:textures/misc/wiring.png;0;70;110;60", "immersiveengineering:textures/misc/wiring.png;0;130;110;60" }), new ManualPages.Text(ManualHelper.getManual(), "wiring4"), new ManualPages.Text(ManualHelper.getManual(), "wiring5"), new ManualPages.CraftingMulti(ManualHelper.getManual(), "wiringConnector", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_LV.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.RELAY_LV.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_MV.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.RELAY_HV.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_HV.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.RELAY_HV.getMeta()) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "wiringCapacitor", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.CAPACITOR_LV.getMeta()), new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.CAPACITOR_MV.getMeta()), new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.CAPACITOR_HV.getMeta()) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "wiringTransformer0", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.TRANSFORMER.getMeta()), new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.TRANSFORMER_HV.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "wiringTransformer1"), new ManualPages.Crafting(ManualHelper.getManual(), "wiringCutters", new Object[] { new ItemStack((Item)IEContent.itemTool, 1, 1) }), new ManualPages.Crafting(ManualHelper.getManual(), "wiringVoltmeter", new Object[] { new ItemStack((Item)IEContent.itemTool, 1, 2) }), new ManualPageMultiblock(ManualHelper.getManual(), "wiringFeedthrough0", MultiblockFeedthrough.instance), new ManualPages.Text(ManualHelper.getManual(), "wiringFeedthrough1"));
        ManualHelper.getManual().addEntry("generator", ManualHelper.CAT_ENERGY, new ManualPages.Crafting(ManualHelper.getManual(), "generator0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.DYNAMO.getMeta()) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "generator1", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice1, 1, BlockTypes_WoodenDevice1.WATERMILL.getMeta()), new ItemStack((Item)IEContent.itemMaterial, 1, 10) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "generator2", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice1, 1, BlockTypes_WoodenDevice1.WINDMILL.getMeta()), new ItemStack((Item)IEContent.itemMaterial, 1, 11) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "generator3", new Object[] { new ItemStack((Item)IEContent.itemMaterial, 1, 12) }));
        ManualHelper.getManual().addEntry("breaker", ManualHelper.CAT_ENERGY, new ManualPages.Crafting(ManualHelper.getManual(), "breaker0", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.BREAKERSWITCH.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "breaker1"), new ManualPages.Crafting(ManualHelper.getManual(), "breaker2", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.REDSTONE_BREAKER.getMeta()) }));
        ManualHelper.getManual().addEntry("eMeter", ManualHelper.CAT_ENERGY, new ManualPages.Crafting(ManualHelper.getManual(), "eMeter0", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.ENERGY_METER.getMeta()) }));
        ManualHelper.getManual().addEntry("redstoneWires", ManualHelper.CAT_ENERGY, new ManualPages.Crafting(ManualHelper.getManual(), "redstoneWires0", new Object[] { new ItemStack((Item)IEContent.itemWireCoil, 1, 5) }), new ManualPages.Crafting(ManualHelper.getManual(), "redstoneWires1", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_REDSTONE.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "redstoneWires2", new Object[] { new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.CONNECTOR_PROBE.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "redstoneWires3"), new ManualPages.Text(ManualHelper.getManual(), "redstoneWires4"), new ManualPages.Text(ManualHelper.getManual(), "redstoneWires5"));
        Map<String, Integer> sortedMap = ThermoelectricHandler.getThermalValuesSorted(true);
        String[][] table = formatToTable_ItemIntHashmap(sortedMap, "K");
        ManualHelper.getManual().addEntry("thermoElectric", ManualHelper.CAT_ENERGY, new ManualPages.Crafting(ManualHelper.getManual(), "thermoElectric0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.THERMOELECTRIC_GEN.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "thermoElectric1"), new ManualPages.Table(ManualHelper.getManual(), "", table, false));
        ManualHelper.addEntry("dieselgen", ManualHelper.CAT_ENERGY, new ManualPages.Text(ManualHelper.getManual(), "dieselgen0"), new ManualPageMultiblock(ManualHelper.getManual(), "dieselgen1", MultiblockDieselGenerator.instance), new ManualPages.Text(ManualHelper.getManual(), "dieselgen2"));
        ManualHelper.addEntry("lightningrod", ManualHelper.CAT_ENERGY, new ManualPageMultiblock(ManualHelper.getManual(), "lightningrod0", MultiblockLightningrod.instance), new ManualPages.Text(ManualHelper.getManual(), "lightningrod1"));
        ManualHelper.addEntry("jerrycan", ManualHelper.CAT_TOOLS, new ManualPages.Crafting(ManualHelper.getManual(), "jerrycan0", new Object[] { new ItemStack((Item)IEContent.itemJerrycan) }));
        tempItemList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int j = 0; j < 16; ++j) {
            tempItemList.add((Object)ItemNBTHelper.stackWithData(new ItemStack(IEContent.itemEarmuffs), "IE:EarmuffColour", EnumDyeColor.func_176766_a(j).func_193350_e()));
        }
        ManualHelper.addEntry("earmuffs", ManualHelper.CAT_TOOLS, new ManualPages.Crafting(ManualHelper.getManual(), "earmuffs0", new Object[] { new ItemStack(IEContent.itemEarmuffs) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "earmuffs1", (Object[])new ManualPages.PositionedItemStack[][] { { new ManualPages.PositionedItemStack(new ItemStack(IEContent.itemEarmuffs), 24, 0), new ManualPages.PositionedItemStack(new ItemStack(Items.field_151100_aR, 1, 32767), 42, 0), new ManualPages.PositionedItemStack(tempItemList, 78, 0) }, { new ManualPages.PositionedItemStack(new ItemStack(IEContent.itemEarmuffs), 24, 0), new ManualPages.PositionedItemStack(Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Item)Items.field_151024_Q), new ItemStack((Item)Items.field_151028_Y) }), 42, 0), new ManualPages.PositionedItemStack(Lists.newArrayList((Object[])new ItemStack[] { ItemNBTHelper.stackWithData(new ItemStack((Item)Items.field_151024_Q), "IE:Earmuffs", true), ItemNBTHelper.stackWithData(new ItemStack((Item)Items.field_151028_Y), "IE:Earmuffs", true) }), 78, 0) } }));
        ManualHelper.addEntry("toolbox", ManualHelper.CAT_TOOLS, new ManualPages.Crafting(ManualHelper.getManual(), "toolbox0", new Object[] { new ItemStack((Item)IEContent.itemToolbox) }), new ManualPages.Text(ManualHelper.getManual(), "toolbox1"));
        ManualHelper.addEntry("shield", ManualHelper.CAT_TOOLS, new ManualPages.Crafting(ManualHelper.getManual(), "shield0", new Object[] { new ItemStack((Item)IEContent.itemShield) }), new ManualPages.Crafting(ManualHelper.getManual(), "shield1", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.SHIELD_FLASH.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "shield2", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.SHIELD_SHOCK.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "shield3", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.SHIELD_MAGNET.ordinal()) }));
        ManualHelper.addEntry("drill", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "drill0", new Object[] { new ItemStack((Item)IEContent.itemDrill, 1, 0), new ItemStack((Item)IEContent.itemMaterial, 1, 13) }), new ManualPages.Crafting(ManualHelper.getManual(), "drill1", new Object[] { new ItemStack((Item)IEContent.itemDrillhead, 1, 0) }), new ManualPages.Crafting(ManualHelper.getManual(), "drill2", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.DRILL_WATERPROOF.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "drill3", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.DRILL_LUBE.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "drill4", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.DRILL_DAMAGE.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "drill5", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.DRILL_CAPACITY.ordinal()) }));
        ManualHelper.addEntry("maintenanceKit", ManualHelper.CAT_TOOLS, new ManualPages.Crafting(ManualHelper.getManual(), "maintenanceKit0", new Object[] { new ItemStack((Item)IEContent.itemMaintenanceKit, 1, 0) }), new ManualPages.Text(ManualHelper.getManual(), "maintenanceKit1"));
        final ItemStack barrel_perked = new ItemStack((Item)IEContent.itemMaterial, 1, 14);
        final ItemStack drum_perked = new ItemStack((Item)IEContent.itemMaterial, 1, 15);
        final ItemStack hammer_perked = new ItemStack((Item)IEContent.itemMaterial, 1, 16);
        final Random rand = new Random();
        ItemNBTHelper.setTagCompound(barrel_perked, "perks", ItemRevolver.RevolverPerk.generatePerkSet(rand, 2.0f));
        ItemNBTHelper.setTagCompound(drum_perked, "perks", ItemRevolver.RevolverPerk.generatePerkSet(rand, 2.0f));
        ItemNBTHelper.setTagCompound(hammer_perked, "perks", ItemRevolver.RevolverPerk.generatePerkSet(rand, 2.0f));
        ManualHelper.addEntry("revolver", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "revolver0", new Object[] { new ItemStack((Item)IEContent.itemRevolver, 1, 0), new ItemStack((Item)IEContent.itemMaterial, 1, 13), new ItemStack((Item)IEContent.itemMaterial, 1, 14), new ItemStack((Item)IEContent.itemMaterial, 1, 15), new ItemStack((Item)IEContent.itemMaterial, 1, 16) }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "revolver1", new Object[] { new ItemStack((Item)IEContent.itemRevolver, 1, 1) }), new ManualPages.Crafting(ManualHelper.getManual(), "revolver2", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.REVOLVER_BAYONET.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "revolver3", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.REVOLVER_MAGAZINE.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "revolver4", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.REVOLVER_ELECTRO.ordinal()) }), new ManualPages.ItemDisplay(ManualHelper.getManual(), "revolver5", new ItemStack[] { barrel_perked, drum_perked, hammer_perked }));
        pages = new ArrayList<IManualPage>();
        pages.add(new ManualPages.Crafting(ManualHelper.getManual(), "bullets0", new Object[] { BlueprintCraftingRecipe.getTypedBlueprint("bullet") }));
        pages.add(new ManualPages.CraftingMulti(ManualHelper.getManual(), "bullets1", new Object[] { new ItemStack((Item)IEContent.itemBullet, 1, 0), new ItemStack((Item)IEContent.itemBullet, 1, 1), new ItemStack((Item)IEContent.itemMold, 1, 3) }));
        for (final String key : BulletHandler.registry.keySet()) {
            if (BulletHandler.registry.get(key).isProperCartridge()) {
                pages.add(new ManualPages.ItemDisplay(ManualHelper.getManual(), "bullets_" + key, new ItemStack[] { BulletHandler.getBulletStack(key) }));
            }
        }
        ManualHelper.addEntry("bullets", ManualHelper.CAT_TOOLS, (IManualPage[])pages.toArray(new IManualPage[pages.size()]));
        ManualHelper.addEntry("skyhook", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "skyhook0", new Object[] { new ItemStack((Item)IEContent.itemSkyhook), new ItemStack((Item)IEContent.itemMaterial, 1, 13) }), new ManualPages.Text(ManualHelper.getManual(), "skyhook1"));
        ManualHelper.addEntry("chemthrower", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "chemthrower0", new Object[] { new ItemStack((Item)IEContent.itemChemthrower, 1, 0), new ItemStack((Item)IEContent.itemMaterial, 1, 13), new ItemStack((Item)IEContent.itemToolUpgrades, 1, 0) }), new ManualPages.Crafting(ManualHelper.getManual(), "chemthrower1", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.DRILL_CAPACITY.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "chemthrower2", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.CHEMTHROWER_FOCUS.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "chemthrower3", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.CHEMTHROWER_MULTITANK.ordinal()) }));
        ManualHelper.addEntry("powerpack", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "powerpack0", new Object[] { new ItemStack(IEContent.itemPowerpack) }), new ManualPages.Text(ManualHelper.getManual(), "powerpack1"));
        ManualHelper.addEntry("railgun", ManualHelper.CAT_TOOLS, new ManualPages.CraftingMulti(ManualHelper.getManual(), "railgun0", new Object[] { new ItemStack((Item)IEContent.itemRailgun, 1, 0), new ItemStack((Item)IEContent.itemMaterial, 1, 13) }), new ManualPages.Text(ManualHelper.getManual(), "railgun1"), new ManualPages.Crafting(ManualHelper.getManual(), "railgun2", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.RAILGUN_CAPACITORS.ordinal()) }), new ManualPages.Crafting(ManualHelper.getManual(), "railgun3", new Object[] { new ItemStack((Item)IEContent.itemToolUpgrades, 1, ItemToolUpgrade.ToolUpgrades.RAILGUN_SCOPE.ordinal()) }));
        ManualHelper.addEntry("conveyor", ManualHelper.CAT_MACHINES, new ManualPages.CraftingMulti(ManualHelper.getManual(), "conveyor0", new Object[] { new ResourceLocation("immersiveengineering", "conveyors/conveyor_basic"), new ResourceLocation("immersiveengineering", "conveyors/conveyor_uncontrolled") }), new ManualPages.Text(ManualHelper.getManual(), "conveyor1"), new ManualPages.Crafting(ManualHelper.getManual(), "conveyor2", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:dropper") }), new ManualPages.Crafting(ManualHelper.getManual(), "conveyor3", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:extract") }), new ManualPages.Crafting(ManualHelper.getManual(), "conveyor4", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:vertical") }), new ManualPages.Crafting(ManualHelper.getManual(), "conveyor5", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:splitter") }), new ManualPages.Crafting(ManualHelper.getManual(), "conveyor6", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:covered") }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "conveyor7", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:droppercovered"), ConveyorHandler.getConveyorStack("immersiveengineering:extractcovered"), ConveyorHandler.getConveyorStack("immersiveengineering:verticalcovered") }), new ManualPages.CraftingMulti(ManualHelper.getManual(), "conveyor8", new Object[] { ConveyorHandler.getConveyorStack("immersiveengineering:chute_iron"), ConveyorHandler.getConveyorStack("immersiveengineering:chute_steel"), ConveyorHandler.getConveyorStack("immersiveengineering:chute_aluminum"), ConveyorHandler.getConveyorStack("immersiveengineering:chute_copper") }), new ManualPages.Image(ManualHelper.getManual(), "conveyor9", new String[] { "immersiveengineering:textures/misc/wiring.png;0;190;110;60" }));
        ManualHelper.addEntry("furnaceHeater", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "furnaceHeater0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FURNACE_HEATER.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "furnaceHeater1"), new ManualPages.Text(ManualHelper.getManual(), "furnaceHeater2"));
        ManualHelper.addEntry("sorter", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "sorter0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.SORTER.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "sorter1"));
        ManualHelper.addEntry("fluidSorter", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "fluidSorter0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.FLUID_SORTER.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "fluidSorter1"));
        ManualHelper.addEntry("turntable", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "turntable0", new Object[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.TURNTABLE.getMeta()) }));
        pages = new ArrayList<IManualPage>();
        pages.add(new ManualPages.Crafting(ManualHelper.getManual(), "fluidPipes0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta()) }));
        pages.add(new ManualPages.Text(ManualHelper.getManual(), "fluidPipes1"));
        pages.add(new ManualPages.Crafting(ManualHelper.getManual(), "fluidPipes2", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta()) }));
        pages.add(new ManualPages.Text(ManualHelper.getManual(), "fluidPipes3"));
        if (Config.IEConfig.Machines.pump_infiniteWater || Config.IEConfig.Machines.pump_placeCobble) {
            pages.add(new ManualPages.Text(ManualHelper.getManual(), "fluidPipes4"));
        }
        pages.add(new ManualPages.Crafting(ManualHelper.getManual(), "fluidPipes5", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.FLUID_PLACER.getMeta()) }));
        ManualHelper.addEntry("fluidPipes", ManualHelper.CAT_MACHINES, (IManualPage[])pages.toArray(new IManualPage[pages.size()]));
        ManualHelper.addEntry("chargingStation", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "chargingStation0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.CHARGING_STATION.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "chargingStation1"));
        ManualHelper.addEntry("belljar", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "belljar0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.BELLJAR.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "belljar1"));
        ManualHelper.addEntry("teslaCoil", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "teslaCoil0", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.TESLA_COIL.getMeta()) }), new ManualPages.Text(ManualHelper.getManual(), "teslaCoil1"), new ManualPages.CraftingMulti(ManualHelper.getManual(), "teslaCoil2", new Object[] { new ItemStack((Item)IEContent.itemsFaradaySuit[0]), new ItemStack((Item)IEContent.itemsFaradaySuit[1]), new ItemStack((Item)IEContent.itemsFaradaySuit[2]), new ItemStack((Item)IEContent.itemsFaradaySuit[3]), new ItemStack((Item)IEContent.itemFluorescentTube) }), new ManualPages.Text(ManualHelper.getManual(), "teslaCoil3"), new ManualPages.Text(ManualHelper.getManual(), "teslaCoil4"));
        ManualHelper.addEntry("razorwire", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "razorwire0", new Object[] { new ItemStack((Block)IEContent.blockMetalDecoration2, 1, BlockTypes_MetalDecoration2.RAZOR_WIRE.getMeta()) }));
        ManualHelper.addEntry("turret", ManualHelper.CAT_MACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "turret0", new Object[0]), new ManualPages.Crafting(ManualHelper.getManual(), "turret1", new Object[0]), new ManualPages.Crafting(ManualHelper.getManual(), "turret2", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.TURRET_CHEM.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "turret3", new Object[0]), new ManualPages.Crafting(ManualHelper.getManual(), "turret4", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.TURRET_GUN.getMeta()) }), new ManualPages.Crafting(ManualHelper.getManual(), "turret5", new Object[0]));
        ManualHelper.addEntry("improvedBlastfurnace", ManualHelper.CAT_HEAVYMACHINES, new ManualPages.Crafting(ManualHelper.getManual(), "improvedBlastfurnace0", new Object[] { new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta()) }), new ManualPageMultiblock(ManualHelper.getManual(), "improvedBlastfurnace1", MultiblockBlastFurnaceAdvanced.instance), new ManualPages.Text(ManualHelper.getManual(), "improvedBlastfurnace2"), new ManualPages.Crafting(ManualHelper.getManual(), "improvedBlastfurnace3", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.BLAST_FURNACE_PREHEATER.getMeta()) }));
        tempItemList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        IEContent.itemMold.func_150895_a(ImmersiveEngineering.creativeTab, tempItemList);
        ManualHelper.addEntry("metalPress", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "metalPress0", MultiblockMetalPress.instance), new ManualPages.Text(ManualHelper.getManual(), "metalPress1"), new ManualPages.Crafting(ManualHelper.getManual(), "metalPress2", new Object[] { BlueprintCraftingRecipe.getTypedBlueprint("molds") }), new ManualPageBlueprint(ManualHelper.getManual(), "metalPress3", (ItemStack[])tempItemList.toArray((Object[])new ItemStack[tempItemList.size()])), new ManualPages.ItemDisplay(ManualHelper.getManual(), "metalPress4", new ItemStack[] { new ItemStack((Item)IEContent.itemMold, 1, 5), new ItemStack((Item)IEContent.itemMold, 1, 6), new ItemStack((Item)IEContent.itemMold, 1, 7) }));
        ManualHelper.addEntry("assembler", ManualHelper.CAT_MACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "assembler0", MultiblockAssembler.instance), new ManualPages.Text(ManualHelper.getManual(), "assembler1"), new ManualPages.Text(ManualHelper.getManual(), "assembler2"));
        ManualHelper.addEntry("bottlingMachine", ManualHelper.CAT_MACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "bottlingMachine0", MultiblockBottlingMachine.instance), new ManualPages.Text(ManualHelper.getManual(), "bottlingMachine1"));
        ManualHelper.addEntry("autoworkbench", ManualHelper.CAT_MACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "autoworkbench0", MultiblockAutoWorkbench.instance), new ManualPages.Text(ManualHelper.getManual(), "autoworkbench1"));
        ManualHelper.addEntry("crusher", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "crusher0", MultiblockCrusher.instance), new ManualPages.Text(ManualHelper.getManual(), "crusher1"));
        ManualHelper.addEntry("mixer", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "mixer0", MultiblockMixer.instance), new ManualPages.Text(ManualHelper.getManual(), "mixer1"), new ManualPages.Text(ManualHelper.getManual(), "mixer2"));
        sortedMap = SqueezerRecipe.getFluidValuesSorted(IEContent.fluidPlantoil, true);
        table = formatToTable_ItemIntHashmap(sortedMap, "mB");
        ManualHelper.addEntry("squeezer", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "squeezer0", MultiblockSqueezer.instance), new ManualPages.Text(ManualHelper.getManual(), "squeezer1"), new ManualPages.Table(ManualHelper.getManual(), "squeezer2T", table, false));
        sortedMap = FermenterRecipe.getFluidValuesSorted(IEContent.fluidEthanol, true);
        table = formatToTable_ItemIntHashmap(sortedMap, "mB");
        ManualHelper.addEntry("fermenter", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "fermenter0", MultiblockFermenter.instance), new ManualPages.Text(ManualHelper.getManual(), "fermenter1"), new ManualPages.Table(ManualHelper.getManual(), "fermenter2T", table, false));
        ManualHelper.addEntry("refinery", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "refinery0", MultiblockRefinery.instance), new ManualPages.Text(ManualHelper.getManual(), "refinery1"));
        sortedMap = FermenterRecipe.getFluidValuesSorted(IEContent.fluidEthanol, true);
        final String[][] table2 = formatToTable_ItemIntHashmap(sortedMap, "mB");
        ManualHelper.addEntry("arcfurnace", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "arcfurnace0", MultiblockArcFurnace.instance), new ManualPages.Text(ManualHelper.getManual(), "arcfurnace1"), new ManualPages.Text(ManualHelper.getManual(), "arcfurnace2"), new ManualPages.Text(ManualHelper.getManual(), "arcfurnace3"), new ManualPages.Text(ManualHelper.getManual(), "arcfurnace4"), new ManualPages.Text(ManualHelper.getManual(), "arcfurnace5"));
        ManualHelper.addEntry("excavator", ManualHelper.CAT_HEAVYMACHINES, new ManualPageMultiblock(ManualHelper.getManual(), "excavator0", MultiblockExcavator.instance), new ManualPageMultiblock(ManualHelper.getManual(), "", MultiblockBucketWheel.instance), new ManualPageMultiblock(ManualHelper.getManual(), "", MultiblockExcavatorDemo.instance), new ManualPages.Text(ManualHelper.getManual(), "excavator1"));
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandHandler(true));
    }
    
    @Override
    public void postInitEnd() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.clientPostInit();
            }
            catch (final Exception exception) {
                IELogger.error((Object)("Compat module for " + compat + " could not be client pre-initialized"));
            }
        }
        ManualHelper.getManual().indexRecipes();
    }
    
    public static void handleMineralManual() {
        if (ManualHelper.getManual() != null) {
            final ArrayList<IManualPage> pages = new ArrayList<IManualPage>();
            pages.add(new ManualPages.Text(ManualHelper.getManual(), "minerals0"));
            pages.add(new ManualPages.Crafting(ManualHelper.getManual(), "minerals1", new Object[] { new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta()) }));
            pages.add(new ManualPages.Text(ManualHelper.getManual(), "minerals2"));
            final ExcavatorHandler.MineralMix[] minerals = ExcavatorHandler.mineralList.keySet().toArray(new ExcavatorHandler.MineralMix[0]);
            final ArrayList<Integer> mineralIndices = new ArrayList<Integer>();
            for (int i = 0; i < minerals.length; ++i) {
                if (minerals[i].isValid()) {
                    mineralIndices.add(i);
                }
            }
            Collections.sort(mineralIndices, new Comparator<Integer>() {
                @Override
                public int compare(final Integer paramT1, final Integer paramT2) {
                    final String name1 = "desc.immersiveengineering.info.mineral." + minerals[paramT1].name;
                    String localizedName1 = I18n.func_135052_a(name1, new Object[0]);
                    if (localizedName1 == name1) {
                        localizedName1 = minerals[paramT1].name;
                    }
                    final String name2 = "desc.immersiveengineering.info.mineral." + minerals[paramT2].name;
                    String localizedName2 = I18n.func_135052_a(name2, new Object[0]);
                    if (localizedName2 == name2) {
                        localizedName2 = minerals[paramT2].name;
                    }
                    return localizedName1.compareToIgnoreCase(localizedName2);
                }
            });
            for (final int j : mineralIndices) {
                final String name = "desc.immersiveengineering.info.mineral." + minerals[j].name;
                String localizedName = I18n.func_135052_a(name, new Object[0]);
                if (localizedName.equalsIgnoreCase(name)) {
                    localizedName = minerals[j].name;
                }
                String s0 = "";
                if (minerals[j].dimensionWhitelist != null && minerals[j].dimensionWhitelist.length > 0) {
                    String validDims = "";
                    for (final int dim : minerals[j].dimensionWhitelist) {
                        validDims = validDims + (validDims.isEmpty() ? "" : ", ") + "<dim;" + dim + ">";
                    }
                    s0 = I18n.func_135052_a("ie.manual.entry.mineralsDimValid", new Object[] { localizedName, validDims });
                }
                else if (minerals[j].dimensionBlacklist != null && minerals[j].dimensionBlacklist.length > 0) {
                    String invalidDims = "";
                    for (final int dim : minerals[j].dimensionBlacklist) {
                        invalidDims = invalidDims + (invalidDims.isEmpty() ? "" : ", ") + "<dim;" + dim + ">";
                    }
                    s0 = I18n.func_135052_a("ie.manual.entry.mineralsDimInvalid", new Object[] { localizedName, invalidDims });
                }
                else {
                    s0 = I18n.func_135052_a("ie.manual.entry.mineralsDimAny", new Object[] { localizedName });
                }
                final ArrayList<Integer> formattedOutputs = new ArrayList<Integer>();
                for (int k = 0; k < minerals[j].oreOutput.size(); ++k) {
                    formattedOutputs.add(k);
                }
                final int fi = j;
                Collections.sort(formattedOutputs, new Comparator<Integer>() {
                    @Override
                    public int compare(final Integer paramT1, final Integer paramT2) {
                        return -Double.compare(minerals[fi].recalculatedChances[paramT1], minerals[fi].recalculatedChances[paramT2]);
                    }
                });
                String s2 = "";
                final NonNullList<ItemStack> sortedOres = (NonNullList<ItemStack>)NonNullList.func_191197_a(minerals[j].oreOutput.size(), (Object)ItemStack.field_190927_a);
                for (int l = 0; l < formattedOutputs.size(); ++l) {
                    if (!((ItemStack)minerals[j].oreOutput.get(l)).func_190926_b()) {
                        final int sorted = formattedOutputs.get(l);
                        s2 = s2 + "<br>" + new DecimalFormat("00.00").format(minerals[j].recalculatedChances[sorted] * 100.0f).replaceAll("\\G0", " ") + "% " + ((ItemStack)minerals[j].oreOutput.get(sorted)).func_82833_r();
                        sortedOres.set(l, minerals[j].oreOutput.get(sorted));
                    }
                }
                final String s3 = I18n.func_135052_a("ie.manual.entry.minerals3", new Object[] { s0, s2 });
                pages.add(new ManualPages.ItemDisplay(ManualHelper.getManual(), s3, sortedOres));
            }
            if (ClientProxy.mineralEntry != null) {
                ClientProxy.mineralEntry.setPages(pages.toArray(new IManualPage[pages.size()]));
            }
            else {
                ManualHelper.addEntry("minerals", ManualHelper.CAT_GENERAL, (IManualPage[])pages.toArray(new IManualPage[pages.size()]));
                ClientProxy.mineralEntry = ManualHelper.getManual().getEntry("minerals");
            }
        }
    }
    
    static String[][][] formatToTable_ExcavatorMinerals() {
        final ExcavatorHandler.MineralMix[] minerals = ExcavatorHandler.mineralList.keySet().toArray(new ExcavatorHandler.MineralMix[0]);
        String[][][] multiTables = new String[1][minerals.length][2];
        int curTable = 0;
        int totalLines = 0;
        for (int i = 0; i < minerals.length; ++i) {
            if (minerals[i].isValid()) {
                String name = "desc.immersiveengineering.info.mineral." + minerals[i].name;
                if (I18n.func_135052_a(name, new Object[0]) == name) {
                    name = minerals[i].name;
                }
                multiTables[curTable][i][0] = name;
                multiTables[curTable][i][1] = "";
                for (int j = 0; j < minerals[i].oreOutput.size(); ++j) {
                    if (!((ItemStack)minerals[i].oreOutput.get(j)).func_190926_b()) {
                        final StringBuilder sb = new StringBuilder();
                        final String[] array = multiTables[curTable][i];
                        final int n = 1;
                        array[n] = sb.append(array[n]).append(((ItemStack)minerals[i].oreOutput.get(j)).func_82833_r()).append(" ").append(new DecimalFormat("#.00").format(minerals[i].recalculatedChances[j] * 100.0f)).append("%").append((j < minerals[i].oreOutput.size() - 1) ? "\n" : "").toString();
                        ++totalLines;
                    }
                }
                if (i < minerals.length - 1 && totalLines + minerals[i + 1].oreOutput.size() >= 13) {
                    final String[][][] newMultiTables = new String[multiTables.length + 1][minerals.length][2];
                    System.arraycopy(multiTables, 0, newMultiTables, 0, multiTables.length);
                    multiTables = newMultiTables;
                    totalLines = 0;
                    ++curTable;
                }
            }
        }
        return multiTables;
    }
    
    public void addChangelogToManual() {
        final FontRenderer fr = ManualHelper.getManual().fontRenderer;
        final boolean isUnicode = fr.func_82883_a();
        fr.func_78264_a(true);
        final SortedMap<ComparableVersion, Pair<String, IManualPage[]>> allChanges = new TreeMap<ComparableVersion, Pair<String, IManualPage[]>>(Comparator.reverseOrder());
        final ComparableVersion currIEVer = new ComparableVersion("0.12-98");
        try (final InputStream in = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("immersiveengineering", "changelog.json")).func_110527_b()) {
            final JsonElement ele = new JsonParser().parse((Reader)new InputStreamReader(in));
            final JsonObject upToCurrent = ele.getAsJsonObject();
            for (final Map.Entry<String, JsonElement> entry : upToCurrent.entrySet()) {
                final ComparableVersion version = new ComparableVersion((String)entry.getKey());
                final Pair<String, IManualPage[]> manualEntry = this.addVersionToManual(currIEVer, version, entry.getValue().getAsString(), false);
                if (manualEntry != null) {
                    allChanges.put(version, manualEntry);
                }
            }
        }
        catch (final IOException x) {
            x.printStackTrace();
        }
        final ForgeVersion.CheckResult result = ForgeVersion.getResult(Loader.instance().activeModContainer());
        if (result.status != ForgeVersion.Status.PENDING && result.status != ForgeVersion.Status.FAILED) {
            for (final Map.Entry<ComparableVersion, String> e : result.changes.entrySet()) {
                allChanges.put(e.getKey(), this.addVersionToManual(currIEVer, e.getKey(), e.getValue(), true));
            }
        }
        for (final Pair<String, IManualPage[]> entry2 : allChanges.values()) {
            ManualHelper.addEntry((String)entry2.getLeft(), ManualHelper.CAT_UPDATE, (IManualPage[])entry2.getRight());
        }
        fr.func_78264_a(isUnicode);
    }
    
    private Pair<String, IManualPage[]> addVersionToManual(final ComparableVersion currVer, final ComparableVersion version, final String changes, final boolean ahead) {
        String title = version.toString();
        if (ahead) {
            title += I18n.func_135052_a("ie.manual.newerVersion", new Object[0]);
        }
        else {
            final int cmp = currVer.compareTo(version);
            if (cmp == 0) {
                title += I18n.func_135052_a("ie.manual.currentVersion", new Object[0]);
            }
            else if (cmp < 0) {
                return null;
            }
        }
        final List<String> l = ManualHelper.getManual().fontRenderer.func_78271_c(changes.replace("\t", "  "), 120);
        final int LINES_PER_PAGE = 16;
        final int pageCount = l.size() / 16 + ((l.size() % 16 != 0) ? 1 : 0);
        final ManualPages.Text[] pages = new ManualPages.Text[pageCount];
        for (int i = 0; i < pageCount; ++i) {
            final StringBuilder nextPage = new StringBuilder();
            for (int j = 16 * i; j < l.size() && j < (i + 1) * 16; ++j) {
                nextPage.append(l.get(j)).append("\n");
            }
            pages[i] = new ManualPages.Text(ManualHelper.getManual(), nextPage.toString());
        }
        return (Pair<String, IManualPage[]>)new ImmutablePair((Object)title, (Object)pages);
    }
    
    @Override
    public void serverStarting() {
    }
    
    @SubscribeEvent
    public void textureStichPre(final TextureStitchEvent.Pre event) {
        IELogger.info((Object)"Stitching Revolver Textures!");
        ((ItemRevolver)IEContent.itemRevolver).stichRevolverTextures(event.getMap());
        for (final ShaderRegistry.ShaderRegistryEntry entry : ShaderRegistry.shaderRegistry.values()) {
            for (final ShaderCase sCase : entry.getCases()) {
                if (sCase.stitchIntoSheet()) {
                    for (final ShaderCase.ShaderLayer layer : sCase.getLayers()) {
                        if (layer.getTexture() != null) {
                            ApiUtils.getRegisterSprite(event.getMap(), layer.getTexture());
                        }
                    }
                }
            }
        }
        for (final ItemDrillhead.DrillHeadPerm p : ((ItemDrillhead)IEContent.itemDrillhead).perms) {
            p.sprite = ApiUtils.getRegisterSprite(event.getMap(), p.texture);
        }
        WireType.iconDefaultWire = ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/wire");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/shaders/greyscale_fire");
        for (final BulletHandler.IBullet bullet : BulletHandler.registry.values()) {
            for (final ResourceLocation rl : bullet.getTextures()) {
                ApiUtils.getRegisterSprite(event.getMap(), rl);
            }
        }
        for (final ResourceLocation rl2 : ModelConveyor.rl_casing) {
            ApiUtils.getRegisterSprite(event.getMap(), rl2);
        }
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorHandler.textureConveyorColour);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorBasic.texture_off);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorBasic.texture_on);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorDrop.texture_off);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorDrop.texture_on);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorVertical.texture_off);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorVertical.texture_on);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorSplit.texture_off);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorSplit.texture_on);
        ApiUtils.getRegisterSprite(event.getMap(), ConveyorSplit.texture_casing);
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/creosote_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/creosote_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/plantoil_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/plantoil_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/ethanol_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/ethanol_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/biodiesel_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/biodiesel_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/concrete_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/concrete_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/potion_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/potion_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/hot_metal_still");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:blocks/fluid/hot_metal_flow");
        ApiUtils.getRegisterSprite(event.getMap(), "immersiveengineering:items/shader_slot");
    }
    
    @SubscribeEvent
    public void textureStichPost(final TextureStitchEvent.Post event) {
        this.clearRenderCaches();
    }
    
    @Override
    public Object getClientGuiElement(int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID >= 64) {
            final EntityEquipmentSlot slot = EntityEquipmentSlot.values()[ID / 100];
            ID %= 100;
            final ItemStack item = player.func_184582_a(slot);
            if (!item.func_190926_b() && item.func_77973_b() instanceof IEItemInterfaces.IGuiItem && ((IEItemInterfaces.IGuiItem)item.func_77973_b()).getGuiID(item) == ID) {
                if (ID == 64 && ManualHelper.getManual() != null && OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemTool, 1, 3), item, false)) {
                    return ManualHelper.getManual().getGui();
                }
                if (ID == 65 && item.func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
                    return new GuiRevolver(player.field_71071_by, world, slot, item);
                }
                if (ID == 66 && item.func_77973_b() instanceof ItemToolbox) {
                    return new GuiToolbox(player.field_71071_by, world, slot, item);
                }
                if (ID == 67 && item.func_77973_b() instanceof ItemMaintenanceKit) {
                    return new GuiMaintenanceKit(player.field_71071_by, world, slot, item);
                }
            }
        }
        if (ID >= 64) {
            ItemStack item2 = ItemStack.field_190927_a;
            for (final EnumHand hand : EnumHand.values()) {
                final ItemStack held = player.func_184586_b(hand);
                if (!held.func_190926_b() && held.func_77973_b() instanceof IEItemInterfaces.IGuiItem && ((IEItemInterfaces.IGuiItem)held.func_77973_b()).getGuiID(held) == ID) {
                    item2 = held;
                }
            }
            if (!item2.func_190926_b()) {}
        }
        else {
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            if (te instanceof IEBlockInterfaces.IGuiTile) {
                Object gui = null;
                if (ID == 0 && te instanceof TileEntityCokeOven) {
                    gui = new GuiCokeOven(player.field_71071_by, (TileEntityCokeOven)te);
                }
                if (ID == 1 && te instanceof TileEntityAlloySmelter) {
                    gui = new GuiAlloySmelter(player.field_71071_by, (TileEntityAlloySmelter)te);
                }
                if (ID == 2 && te instanceof TileEntityBlastFurnace) {
                    gui = new GuiBlastFurnace(player.field_71071_by, (TileEntityBlastFurnace)te);
                }
                if (ID == 3 && te instanceof TileEntityWoodenCrate) {
                    gui = new GuiCrate(player.field_71071_by, (TileEntityWoodenCrate)te);
                }
                if (ID == 4 && te instanceof TileEntityModWorkbench) {
                    gui = new GuiModWorkbench(player.field_71071_by, world, (TileEntityModWorkbench)te);
                }
                if (ID == 6 && te instanceof TileEntitySorter) {
                    gui = new GuiSorter(player.field_71071_by, (TileEntitySorter)te);
                }
                if (ID == 7 && te instanceof TileEntitySqueezer) {
                    gui = new GuiSqueezer(player.field_71071_by, (TileEntitySqueezer)te);
                }
                if (ID == 8 && te instanceof TileEntityFermenter) {
                    gui = new GuiFermenter(player.field_71071_by, (TileEntityFermenter)te);
                }
                if (ID == 9 && te instanceof TileEntityRefinery) {
                    gui = new GuiRefinery(player.field_71071_by, (TileEntityRefinery)te);
                }
                if (ID == 10 && te instanceof TileEntityArcFurnace) {
                    gui = new GuiArcFurnace(player.field_71071_by, (TileEntityArcFurnace)te);
                }
                if (ID == 5 && te instanceof TileEntityAssembler) {
                    gui = new GuiAssembler(player.field_71071_by, (TileEntityAssembler)te);
                }
                if (ID == 11 && te instanceof TileEntityAutoWorkbench) {
                    gui = new GuiAutoWorkbench(player.field_71071_by, (TileEntityAutoWorkbench)te);
                }
                if (ID == 12 && te instanceof TileEntityMixer) {
                    gui = new GuiMixer(player.field_71071_by, (TileEntityMixer)te);
                }
                if (ID == 13 && te instanceof TileEntityTurret) {
                    gui = new GuiTurret(player.field_71071_by, (TileEntityTurret)te);
                }
                if (ID == 14 && te instanceof TileEntityFluidSorter) {
                    gui = new GuiFluidSorter(player.field_71071_by, (TileEntityFluidSorter)te);
                }
                if (ID == 15 && te instanceof TileEntityBelljar) {
                    gui = new GuiBelljar(player.field_71071_by, (TileEntityBelljar)te);
                }
                if (ID == 16 && te instanceof TileEntityToolbox) {
                    gui = new GuiToolboxBlock(player.field_71071_by, (TileEntityToolbox)te);
                }
                if (gui != null) {
                    ((IEBlockInterfaces.IGuiTile)te).onGuiOpened(player, true);
                }
                return gui;
            }
        }
        return null;
    }
    
    public void registerItemModel(final Item item, final int meta, final String path, final String renderCase) {
        Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178086_a(item, meta, new ModelResourceLocation(path, renderCase));
    }
    
    public static String getPropertyString(final Map<IProperty, Comparable> propertyMap) {
        final StringBuilder stringbuilder = new StringBuilder();
        for (final Map.Entry<IProperty, Comparable> entry : propertyMap.entrySet()) {
            if (stringbuilder.length() != 0) {
                stringbuilder.append(",");
            }
            final IProperty iproperty = entry.getKey();
            final Comparable comparable = entry.getValue();
            stringbuilder.append(iproperty.func_177701_a());
            stringbuilder.append("=");
            stringbuilder.append(iproperty.func_177702_a(comparable));
        }
        if (stringbuilder.length() == 0) {
            stringbuilder.append("normal");
        }
        return stringbuilder.toString();
    }
    
    @Override
    public void handleTileSound(final SoundEvent soundEvent, final TileEntity tile, final boolean tileActive, final float volume, final float pitch) {
        final BlockPos pos = tile.func_174877_v();
        IETileSound sound = this.tileSoundMap.get(pos);
        if (sound == null && tileActive) {
            sound = ClientUtils.generatePositionedIESound(soundEvent, volume, pitch, true, 0, pos);
            this.tileSoundMap.put(pos, sound);
        }
        else if (sound != null && !tileActive) {
            sound.donePlaying = true;
            ClientUtils.mc().func_147118_V().func_147683_b((ISound)sound);
            this.tileSoundMap.remove(pos);
        }
    }
    
    @Override
    public void stopTileSound(final String soundName, final TileEntity tile) {
        IETileSound sound = this.soundMap.get(soundName);
        if (sound != null && new BlockPos((double)sound.func_147649_g(), (double)sound.func_147654_h(), (double)sound.func_147651_i()).equals((Object)tile.func_174877_v())) {
            ClientUtils.mc().func_147118_V().func_147683_b((ISound)sound);
            sound = null;
        }
    }
    
    @Override
    public void onWorldLoad() {
        if (!ModelShaderMinecart.rendersReplaced) {
            for (final Object render : ClientUtils.mc().func_175598_ae().field_78729_o.values()) {
                if (RenderMinecart.class.isAssignableFrom(render.getClass())) {
                    final Object wrapped = ObfuscationReflectionHelper.getPrivateValue((Class)RenderMinecart.class, (Object)render, new String[] { "field_77013_a", "modelMinecart" });
                    if (!(wrapped instanceof ModelMinecart)) {
                        continue;
                    }
                    ObfuscationReflectionHelper.setPrivateValue((Class)RenderMinecart.class, (Object)render, (Object)new ModelShaderMinecart((ModelMinecart)wrapped), new String[] { "field_77013_a", "modelMinecart" });
                }
            }
            ModelShaderMinecart.rendersReplaced = true;
        }
        if (!IEBipedLayerRenderer.rendersAssigned) {
            for (final Object render : ClientUtils.mc().func_175598_ae().field_78729_o.values()) {
                if (RenderBiped.class.isAssignableFrom(render.getClass())) {
                    ((RenderBiped)render).func_177094_a((LayerRenderer)new IEBipedLayerRenderer());
                }
                else {
                    if (!RenderArmorStand.class.isAssignableFrom(render.getClass())) {
                        continue;
                    }
                    ((RenderArmorStand)render).func_177094_a((LayerRenderer)new IEBipedLayerRenderer());
                }
            }
            IEBipedLayerRenderer.rendersAssigned = true;
        }
    }
    
    @Override
    public void spawnBucketWheelFX(final TileEntityBucketWheel tile, final ItemStack stack) {
    }
    
    @Override
    public void spawnSparkFX(final World world, final double x, final double y, final double z, final double mx, final double my, final double mz) {
        final Particle particle = new ParticleSparks(world, x, y, z, mx, my, mz);
        Minecraft.func_71410_x().field_71452_i.func_78873_a(particle);
    }
    
    @Override
    public void spawnRedstoneFX(final World world, final double x, final double y, final double z, final double mx, final double my, final double mz, final float size, final float r, final float g, final float b) {
        final ParticleRedstone particleRedstone;
        final ParticleRedstone particle = particleRedstone = (ParticleRedstone)ClientUtils.mc().field_71452_i.func_178927_a(EnumParticleTypes.REDSTONE.func_179348_c(), x, y, z, 0.0, 0.0, 0.0, new int[0]);
        particleRedstone.field_187129_i *= mx;
        final ParticleRedstone particleRedstone2 = particle;
        particleRedstone2.field_187130_j *= my;
        final ParticleRedstone particleRedstone3 = particle;
        particleRedstone3.field_187131_k *= mz;
        particle.func_70538_b(r, g, b);
        particle.field_70570_a = size;
    }
    
    @Override
    public void spawnFluidSplashFX(final World world, final FluidStack fs, final double x, final double y, final double z, final double mx, final double my, final double mz) {
        final ParticleFluidSplash particle = new ParticleFluidSplash(world, x, y, z, mx, my, mz);
        particle.setFluidTexture(fs);
        ClientUtils.mc().field_71452_i.func_78873_a((Particle)particle);
    }
    
    @Override
    public void spawnBubbleFX(final World world, final FluidStack fs, final double x, final double y, final double z, final double mx, final double my, final double mz) {
        final ParticleIEBubble particle = new ParticleIEBubble(world, x, y, z, mx, my, mz);
        ClientUtils.mc().field_71452_i.func_78873_a((Particle)particle);
    }
    
    @Override
    public void spawnFractalFX(final World world, final double x, final double y, final double z, final Vec3d direction, final double scale, final int prefixColour, float[][] colour) {
        if (prefixColour >= 0) {
            colour = ((prefixColour == 1) ? ParticleFractal.COLOUR_ORANGE : ((prefixColour == 2) ? ParticleFractal.COLOUR_RED : ParticleFractal.COLOUR_LIGHTNING));
        }
        final ParticleFractal particle = new ParticleFractal(world, x, y, z, direction, scale, colour[0], colour[1]);
        ClientUtils.mc().field_71452_i.func_78873_a((Particle)particle);
    }
    
    @Override
    public void draw3DBlockCauldron() {
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final IBlockState state = Blocks.field_150383_bp.func_176223_P();
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        blockRenderer.func_175019_b().func_178266_a(model, state, 0.75f, false);
    }
    
    @Override
    public void drawSpecificFluidPipe(final String configuration) {
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        IBlockState state = IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.FLUID_PIPE.getMeta());
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)TileEntityFluidPipe.getStateFromKey(configuration));
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        blockRenderer.func_175019_b().func_178266_a(model, state, 0.75f, false);
        GlStateManager.func_179121_F();
    }
    
    @Override
    public boolean armorHasCustomModel(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemArmor) {
            Boolean b = ClientProxy.hasArmorModel.get(stack.func_77977_a());
            if (b == null) {
                try {
                    final ModelBiped model = stack.func_77973_b().getArmorModel((EntityLivingBase)ClientUtils.mc().field_71439_g, stack, ((ItemArmor)stack.func_77973_b()).func_185083_B_(), (ModelBiped)null);
                    b = (model != null && model.getClass() != ModelBiped.class);
                    ClientProxy.hasArmorModel.put(stack.func_77977_a(), b);
                }
                catch (final Exception ex) {}
            }
            return b != null && b;
        }
        return false;
    }
    
    @Override
    public boolean drawConveyorInGui(final String conveyor, final EnumFacing facing) {
        final ConveyorHandler.IConveyorBelt con = ConveyorHandler.getConveyor(new ResourceLocation(conveyor), null);
        if (con != null) {
            GlStateManager.func_179094_E();
            final List<BakedQuad> quads = ModelConveyor.getBaseConveyor(facing, 1.0f, new Matrix4(facing), ConveyorHandler.ConveyorDirection.HORIZONTAL, ClientUtils.getSprite(con.getActiveTexture()), new boolean[] { true, true }, new boolean[] { true, true }, null, 0);
            ClientUtils.renderQuads(quads, 1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            return true;
        }
        return false;
    }
    
    @Override
    public void drawFluidPumpTop() {
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        IBlockState state = IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.FLUID_PUMP.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.MULTIBLOCKSLAVE, (Comparable)true);
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        blockRenderer.func_175019_b().func_178266_a(model, state, 0.75f, false);
        GlStateManager.func_179121_F();
    }
    
    static String[][] formatToTable_ItemIntHashmap(final Map<String, Integer> map, final String valueType) {
        final Map.Entry<String, Integer>[] sortedMapArray = map.entrySet().toArray(new Map.Entry[0]);
        final ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            for (final Map.Entry<String, Integer> entry : sortedMapArray) {
                String item = entry.getKey();
                if (ApiUtils.isExistingOreName(entry.getKey())) {
                    final ItemStack is = (ItemStack)OreDictionary.getOres((String)entry.getKey()).get(0);
                    if (!is.func_190926_b()) {
                        item = is.func_82833_r();
                    }
                }
                if (item != null) {
                    final int bt = entry.getValue();
                    final String am = bt + " " + valueType;
                    list.add(new String[] { item, am });
                }
            }
        }
        catch (final Exception ex) {}
        return list.toArray(new String[0][]);
    }
    
    @Override
    public String[] splitStringOnWidth(final String s, final int w) {
        return ClientUtils.font().func_78271_c(s, w).toArray(new String[0]);
    }
    
    @Override
    public World getClientWorld() {
        return (World)ClientUtils.mc().field_71441_e;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)ClientUtils.mc().field_71439_g;
    }
    
    @Override
    public String getNameFromUUID(final String uuid) {
        return ClientUtils.mc().func_152347_ac().fillProfileProperties(new GameProfile(UUID.fromString(uuid.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5")), (String)null), false).getName();
    }
    
    @Override
    public void reInitGui() {
        if (ClientUtils.mc().field_71462_r != null) {
            ClientUtils.mc().field_71462_r.func_73866_w_();
        }
    }
    
    @Override
    public void removeStateFromSmartModelCache(final IExtendedBlockState state) {
        for (final BlockRenderLayer r : BlockRenderLayer.values()) {
            IESmartObjModel.modelCache.remove(new ConnModelReal.ExtBlockstateAdapter(state, r, (Set<Object>)ImmutableSet.of()));
        }
        IESmartObjModel.modelCache.remove(new ConnModelReal.ExtBlockstateAdapter(state, null, (Set<Object>)ImmutableSet.of()));
    }
    
    @Override
    public void removeStateFromConnectionModelCache(final IExtendedBlockState state) {
        for (final BlockRenderLayer r : BlockRenderLayer.values()) {
            ConnModelReal.cache.invalidate((Object)new ConnModelReal.ExtBlockstateAdapter(state, r, (Set<Object>)ImmutableSet.of()));
        }
        ConnModelReal.cache.invalidate((Object)new ConnModelReal.ExtBlockstateAdapter(state, null, (Set<Object>)ImmutableSet.of()));
    }
    
    @Override
    public void clearConnectionModelCache() {
        ConnModelReal.cache.invalidateAll();
    }
    
    @Override
    public void clearRenderCaches() {
        for (final Runnable r : IEApi.renderCacheClearers) {
            r.run();
        }
    }
    
    private static void mapFluidState(final Block block, final Fluid fluid) {
        final Item item = Item.func_150898_a(block);
        final FluidStateMapper mapper = new FluidStateMapper(fluid);
        if (item != Items.field_190931_a) {
            ModelLoader.registerItemVariants(item, new ResourceLocation[0]);
            ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)mapper);
        }
        ModelLoader.setCustomStateMapper(block, (IStateMapper)mapper);
    }
    
    @Override
    public void startSkyhookSound(final EntitySkylineHook hook) {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)new SkyhookSound(hook, new ResourceLocation("immersiveengineering", "skyhook")));
    }
    
    static {
        revolverTextureResource = new ResourceLocation("textures/atlas/immersiveengineering/revolvers.png");
        ClientProxy.stencilBufferEnabled = false;
        ClientProxy.keybind_magnetEquip = new KeyBinding("key.immersiveengineering.magnetEquip", 31, "key.categories.gameplay");
        ClientProxy.keybind_chemthrowerSwitch = new KeyBinding("key.immersiveengineering.chemthrowerSwitch", 0, "key.categories.gameplay");
        ClientProxy.hasArmorModel = new HashMap<String, Boolean>();
        IEApi.renderCacheClearers.add(IESmartObjModel.modelCache::clear);
        IEApi.renderCacheClearers.add(IESmartObjModel.cachedBakedItemModels::invalidateAll);
        IEApi.renderCacheClearers.add(ConnModelReal.cache::invalidateAll);
        IEApi.renderCacheClearers.add(ModelConveyor.modelCache::clear);
        IEApi.renderCacheClearers.add(ModelConfigurableSides.modelCache::clear);
        IEApi.renderCacheClearers.add(TileEntityFluidPipe.cachedOBJStates::clear);
        IEApi.renderCacheClearers.add(TileRenderBelljar::reset);
        IEApi.renderCacheClearers.add(TileRenderWatermill::reset);
        IEApi.renderCacheClearers.add(TileRenderWindmill::reset);
        IEApi.renderCacheClearers.add(ModelCoresample.modelCache::clear);
        IEApi.renderCacheClearers.add(ModelItemDynamicOverride.modelCache::clear);
        IEApi.renderCacheClearers.add(ModelPowerpack.catenaryCacheLeft::invalidateAll);
        IEApi.renderCacheClearers.add(ModelPowerpack.catenaryCacheRight::invalidateAll);
        IEApi.renderCacheClearers.add(FeedthroughModel.CACHE::invalidateAll);
    }
    
    static class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
    {
        public final ModelResourceLocation location;
        
        public FluidStateMapper(final Fluid fluid) {
            this.location = new ModelResourceLocation("immersiveengineering:fluid_block", fluid.getName());
        }
        
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            return this.location;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            return this.location;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.reflect;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.util.Map;
import java.io.Reader;
import java.util.Optional;
import javax.vecmath.Matrix4f;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Reflector
{
    private static boolean logForge;
    public static ReflectorClass BetterFoliageClient;
    public static ReflectorClass ChunkWatchEvent_UnWatch;
    public static ReflectorConstructor ChunkWatchEvent_UnWatch_Constructor;
    public static ReflectorClass CoreModManager;
    public static ReflectorMethod CoreModManager_onCrash;
    public static ReflectorClass DimensionManager;
    public static ReflectorMethod DimensionManager_createProviderFor;
    public static ReflectorMethod DimensionManager_getStaticDimensionIDs;
    public static ReflectorClass DrawScreenEvent_Pre;
    public static ReflectorConstructor DrawScreenEvent_Pre_Constructor;
    public static ReflectorClass DrawScreenEvent_Post;
    public static ReflectorConstructor DrawScreenEvent_Post_Constructor;
    public static ReflectorClass EntityViewRenderEvent_CameraSetup;
    public static ReflectorConstructor EntityViewRenderEvent_CameraSetup_Constructor;
    public static ReflectorMethod EntityViewRenderEvent_CameraSetup_getRoll;
    public static ReflectorMethod EntityViewRenderEvent_CameraSetup_getPitch;
    public static ReflectorMethod EntityViewRenderEvent_CameraSetup_getYaw;
    public static ReflectorClass EntityViewRenderEvent_FogColors;
    public static ReflectorConstructor EntityViewRenderEvent_FogColors_Constructor;
    public static ReflectorMethod EntityViewRenderEvent_FogColors_getRed;
    public static ReflectorMethod EntityViewRenderEvent_FogColors_getGreen;
    public static ReflectorMethod EntityViewRenderEvent_FogColors_getBlue;
    public static ReflectorClass EntityViewRenderEvent_RenderFogEvent;
    public static ReflectorConstructor EntityViewRenderEvent_RenderFogEvent_Constructor;
    public static ReflectorClass Event;
    public static ReflectorMethod Event_isCanceled;
    public static ReflectorClass EventBus;
    public static ReflectorMethod EventBus_post;
    public static ReflectorClass Event_Result;
    public static ReflectorField Event_Result_DENY;
    public static ReflectorField Event_Result_ALLOW;
    public static ReflectorField Event_Result_DEFAULT;
    public static ReflectorClass ExtendedBlockState;
    public static ReflectorConstructor ExtendedBlockState_Constructor;
    public static ReflectorClass FMLClientHandler;
    public static ReflectorMethod FMLClientHandler_instance;
    public static ReflectorMethod FMLClientHandler_handleLoadingScreen;
    public static ReflectorMethod FMLClientHandler_isLoading;
    public static ReflectorMethod FMLClientHandler_refreshResources;
    public static ReflectorMethod FMLClientHandler_renderClouds;
    public static ReflectorMethod FMLClientHandler_trackBrokenTexture;
    public static ReflectorMethod FMLClientHandler_trackMissingTexture;
    public static ReflectorClass FMLCommonHandler;
    public static ReflectorMethod FMLCommonHandler_callFuture;
    public static ReflectorMethod FMLCommonHandler_enhanceCrashReport;
    public static ReflectorMethod FMLCommonHandler_getBrandings;
    public static ReflectorMethod FMLCommonHandler_handleServerAboutToStart;
    public static ReflectorMethod FMLCommonHandler_handleServerStarting;
    public static ReflectorMethod FMLCommonHandler_instance;
    public static ReflectorClass ActiveRenderInfo;
    public static ReflectorMethod ActiveRenderInfo_getCameraPosition;
    public static ReflectorMethod ActiveRenderInfo_updateRenderInfo2;
    public static ReflectorClass ForgeBiome;
    public static ReflectorMethod ForgeBiome_getWaterColorMultiplier;
    public static ReflectorClass ForgeBiomeSpawnListEntry;
    public static ReflectorMethod ForgeBiomeSpawnListEntry_newInstance;
    public static ReflectorClass ForgeBlock;
    public static ReflectorMethod ForgeBlock_addDestroyEffects;
    public static ReflectorMethod ForgeBlock_addHitEffects;
    public static ReflectorMethod ForgeBlock_canCreatureSpawn;
    public static ReflectorMethod ForgeBlock_canRenderInLayer;
    public static ReflectorMethod ForgeBlock_doesSideBlockRendering;
    public static ReflectorMethod ForgeBlock_doesSideBlockChestOpening;
    public static ReflectorMethod ForgeBlock_getBedDirection;
    public static ReflectorMethod ForgeBlock_getExtendedState;
    public static ReflectorMethod ForgeBlock_getFogColor;
    public static ReflectorMethod ForgeBlock_getLightOpacity;
    public static ReflectorMethod ForgeBlock_getLightValue;
    public static ReflectorMethod ForgeBlock_getSoundType;
    public static ReflectorMethod ForgeBlock_hasTileEntity;
    public static ReflectorMethod ForgeBlock_isAir;
    public static ReflectorMethod ForgeBlock_isBed;
    public static ReflectorMethod ForgeBlock_isBedFoot;
    public static ReflectorMethod ForgeBlock_isSideSolid;
    public static ReflectorClass ForgeIBakedModel;
    public static ReflectorMethod ForgeIBakedModel_isAmbientOcclusion2;
    public static ReflectorClass ForgeIBlockProperties;
    public static ReflectorMethod ForgeIBlockProperties_getLightValue2;
    public static ReflectorClass ForgeChunkCache;
    public static ReflectorMethod ForgeChunkCache_isSideSolid;
    public static ReflectorClass ForgeEntity;
    public static ReflectorMethod ForgeEntity_canRiderInteract;
    public static ReflectorField ForgeEntity_captureDrops;
    public static ReflectorField ForgeEntity_capturedDrops;
    public static ReflectorMethod ForgeEntity_shouldRenderInPass;
    public static ReflectorMethod ForgeEntity_shouldRiderSit;
    public static ReflectorClass ForgeEventFactory;
    public static ReflectorMethod ForgeEventFactory_canEntitySpawn;
    public static ReflectorMethod ForgeEventFactory_canEntityDespawn;
    public static ReflectorMethod ForgeEventFactory_doSpecialSpawn;
    public static ReflectorMethod ForgeEventFactory_getMaxSpawnPackSize;
    public static ReflectorMethod ForgeEventFactory_getMobGriefingEvent;
    public static ReflectorMethod ForgeEventFactory_renderBlockOverlay;
    public static ReflectorMethod ForgeEventFactory_renderFireOverlay;
    public static ReflectorMethod ForgeEventFactory_renderWaterOverlay;
    public static ReflectorClass ForgeHooks;
    public static ReflectorMethod ForgeHooks_onLivingAttack;
    public static ReflectorMethod ForgeHooks_onLivingDeath;
    public static ReflectorMethod ForgeHooks_onLivingDrops;
    public static ReflectorMethod ForgeHooks_onLivingFall;
    public static ReflectorMethod ForgeHooks_onLivingHurt;
    public static ReflectorMethod ForgeHooks_onLivingJump;
    public static ReflectorMethod ForgeHooks_onLivingSetAttackTarget;
    public static ReflectorMethod ForgeHooks_onLivingUpdate;
    public static ReflectorClass ForgeHooksClient;
    public static ReflectorMethod ForgeHooksClient_applyTransform_M4;
    public static ReflectorMethod ForgeHooksClient_applyTransform_MR;
    public static ReflectorMethod ForgeHooksClient_applyUVLock;
    public static ReflectorMethod ForgeHooksClient_dispatchRenderLast;
    public static ReflectorMethod ForgeHooksClient_drawScreen;
    public static ReflectorMethod ForgeHooksClient_fillNormal;
    public static ReflectorMethod ForgeHooksClient_handleCameraTransforms;
    public static ReflectorMethod ForgeHooksClient_getArmorModel;
    public static ReflectorMethod ForgeHooksClient_getArmorTexture;
    public static ReflectorMethod ForgeHooksClient_getFogDensity;
    public static ReflectorMethod ForgeHooksClient_getFOVModifier;
    public static ReflectorMethod ForgeHooksClient_getMatrix;
    public static ReflectorMethod ForgeHooksClient_getOffsetFOV;
    public static ReflectorMethod ForgeHooksClient_loadEntityShader;
    public static ReflectorMethod ForgeHooksClient_onDrawBlockHighlight;
    public static ReflectorMethod ForgeHooksClient_onFogRender;
    public static ReflectorMethod ForgeHooksClient_onScreenshot;
    public static ReflectorMethod ForgeHooksClient_onTextureStitchedPre;
    public static ReflectorMethod ForgeHooksClient_onTextureStitchedPost;
    public static ReflectorMethod ForgeHooksClient_orientBedCamera;
    public static ReflectorMethod ForgeHooksClient_putQuadColor;
    public static ReflectorMethod ForgeHooksClient_renderFirstPersonHand;
    public static ReflectorMethod ForgeHooksClient_renderLitItem;
    public static ReflectorMethod ForgeHooksClient_renderMainMenu;
    public static ReflectorMethod ForgeHooksClient_renderSpecificFirstPersonHand;
    public static ReflectorMethod ForgeHooksClient_setRenderLayer;
    public static ReflectorMethod ForgeHooksClient_setRenderPass;
    public static ReflectorMethod ForgeHooksClient_shouldCauseReequipAnimation;
    public static ReflectorMethod ForgeHooksClient_transform;
    public static ReflectorClass ForgeItem;
    public static ReflectorField ForgeItem_delegate;
    public static ReflectorMethod ForgeItem_getDurabilityForDisplay;
    public static ReflectorMethod ForgeItem_getEquipmentSlot;
    public static ReflectorMethod ForgeItem_getTileEntityItemStackRenderer;
    public static ReflectorMethod ForgeItem_getRGBDurabilityForDisplay;
    public static ReflectorMethod ForgeItem_isShield;
    public static ReflectorMethod ForgeItem_onEntitySwing;
    public static ReflectorMethod ForgeItem_shouldCauseReequipAnimation;
    public static ReflectorMethod ForgeItem_showDurabilityBar;
    public static ReflectorClass ForgeItemArmor;
    public static ReflectorMethod ForgeItemArmor_hasOverlay;
    public static ReflectorClass ForgeKeyBinding;
    public static ReflectorMethod ForgeKeyBinding_setKeyConflictContext;
    public static ReflectorMethod ForgeKeyBinding_setKeyModifierAndCode;
    public static ReflectorMethod ForgeKeyBinding_getKeyModifier;
    public static ReflectorClass ForgeModContainer;
    public static ReflectorField ForgeModContainer_forgeLightPipelineEnabled;
    public static ReflectorField ForgeModContainer_allowEmissiveItems;
    public static ReflectorClass ForgeModelBlockDefinition;
    public static ReflectorMethod ForgeModelBlockDefinition_parseFromReader2;
    public static ReflectorClass ForgePotion;
    public static ReflectorMethod ForgePotion_shouldRenderHUD;
    public static ReflectorMethod ForgePotion_renderHUDEffect;
    public static ReflectorClass ForgePotionEffect;
    public static ReflectorMethod ForgePotionEffect_isCurativeItem;
    public static ReflectorClass ForgeTileEntity;
    public static ReflectorMethod ForgeTileEntity_canRenderBreaking;
    public static ReflectorMethod ForgeTileEntity_getRenderBoundingBox;
    public static ReflectorMethod ForgeTileEntity_hasFastRenderer;
    public static ReflectorMethod ForgeTileEntity_shouldRenderInPass;
    public static ReflectorClass ForgeVertexFormatElementEnumUseage;
    public static ReflectorMethod ForgeVertexFormatElementEnumUseage_preDraw;
    public static ReflectorMethod ForgeVertexFormatElementEnumUseage_postDraw;
    public static ReflectorClass ForgeWorld;
    public static ReflectorMethod ForgeWorld_countEntities;
    public static ReflectorMethod ForgeWorld_getPerWorldStorage;
    public static ReflectorMethod ForgeWorld_initCapabilities;
    public static ReflectorClass ForgeWorldProvider;
    public static ReflectorMethod ForgeWorldProvider_getCloudRenderer;
    public static ReflectorMethod ForgeWorldProvider_getSkyRenderer;
    public static ReflectorMethod ForgeWorldProvider_getWeatherRenderer;
    public static ReflectorMethod ForgeWorldProvider_getLightmapColors;
    public static ReflectorMethod ForgeWorldProvider_getSaveFolder;
    public static ReflectorClass GuiModList;
    public static ReflectorConstructor GuiModList_Constructor;
    public static ReflectorClass IExtendedBlockState;
    public static ReflectorMethod IExtendedBlockState_getClean;
    public static ReflectorClass IForgeRegistryEntry_Impl;
    public static ReflectorMethod IForgeRegistryEntry_Impl_getRegistryName;
    public static ReflectorClass IModel;
    public static ReflectorMethod IModel_getTextures;
    public static ReflectorClass IRenderHandler;
    public static ReflectorMethod IRenderHandler_render;
    public static ReflectorClass ItemModelMesherForge;
    public static ReflectorConstructor ItemModelMesherForge_Constructor;
    public static ReflectorClass KeyConflictContext;
    public static ReflectorField KeyConflictContext_IN_GAME;
    public static ReflectorClass KeyModifier;
    public static ReflectorMethod KeyModifier_valueFromString;
    public static ReflectorField KeyModifier_NONE;
    public static ReflectorClass Launch;
    public static ReflectorField Launch_blackboard;
    public static ReflectorClass LightUtil;
    public static ReflectorField LightUtil_itemConsumer;
    public static ReflectorMethod LightUtil_putBakedQuad;
    public static ReflectorMethod LightUtil_renderQuadColor;
    public static ReflectorField LightUtil_tessellator;
    public static ReflectorClass Loader;
    public static ReflectorMethod Loader_getActiveModList;
    public static ReflectorMethod Loader_instance;
    public static ReflectorClass MinecraftForge;
    public static ReflectorField MinecraftForge_EVENT_BUS;
    public static ReflectorClass MinecraftForgeClient;
    public static ReflectorMethod MinecraftForgeClient_getImageLayer;
    public static ReflectorMethod MinecraftForgeClient_getRenderPass;
    public static ReflectorMethod MinecraftForgeClient_onRebuildChunk;
    public static ReflectorClass ModContainer;
    public static ReflectorMethod ModContainer_getModId;
    public static ReflectorClass ModelLoader;
    public static ReflectorField ModelLoader_stateModels;
    public static ReflectorMethod ModelLoader_onRegisterItems;
    public static ReflectorMethod ModelLoader_getInventoryVariant;
    public static ReflectorClass ModelLoader_VanillaLoader;
    public static ReflectorField ModelLoader_VanillaLoader_INSTANCE;
    public static ReflectorMethod ModelLoader_VanillaLoader_loadModel;
    public static ReflectorClass ModelLoaderRegistry;
    public static ReflectorField ModelLoaderRegistry_textures;
    public static ReflectorClass NotificationModUpdateScreen;
    public static ReflectorMethod NotificationModUpdateScreen_init;
    public static ReflectorClass RenderBlockOverlayEvent_OverlayType;
    public static ReflectorField RenderBlockOverlayEvent_OverlayType_BLOCK;
    public static ReflectorClass RenderingRegistry;
    public static ReflectorMethod RenderingRegistry_loadEntityRenderers;
    public static ReflectorClass RenderItemInFrameEvent;
    public static ReflectorConstructor RenderItemInFrameEvent_Constructor;
    public static ReflectorClass RenderLivingEvent_Pre;
    public static ReflectorConstructor RenderLivingEvent_Pre_Constructor;
    public static ReflectorClass RenderLivingEvent_Post;
    public static ReflectorConstructor RenderLivingEvent_Post_Constructor;
    public static ReflectorClass RenderLivingEvent_Specials_Pre;
    public static ReflectorConstructor RenderLivingEvent_Specials_Pre_Constructor;
    public static ReflectorClass RenderLivingEvent_Specials_Post;
    public static ReflectorConstructor RenderLivingEvent_Specials_Post_Constructor;
    public static ReflectorClass ScreenshotEvent;
    public static ReflectorMethod ScreenshotEvent_getCancelMessage;
    public static ReflectorMethod ScreenshotEvent_getScreenshotFile;
    public static ReflectorMethod ScreenshotEvent_getResultMessage;
    public static ReflectorClass SplashScreen;
    public static ReflectorClass VanillaResourceType;
    public static ReflectorField VanillaResourceType_TEXTURES;
    public static ReflectorClass WorldEvent_Load;
    public static ReflectorConstructor WorldEvent_Load_Constructor;
    private static boolean logVanilla;
    public static ReflectorClass ChunkProviderClient;
    public static ReflectorField ChunkProviderClient_chunkMapping;
    public static ReflectorClass EntityVillager;
    public static ReflectorField EntityVillager_careerId;
    public static ReflectorField EntityVillager_careerLevel;
    public static ReflectorClass GuiBeacon;
    public static ReflectorField GuiBeacon_tileBeacon;
    public static ReflectorClass GuiBrewingStand;
    public static ReflectorField GuiBrewingStand_tileBrewingStand;
    public static ReflectorClass GuiChest;
    public static ReflectorField GuiChest_lowerChestInventory;
    public static ReflectorClass GuiEnchantment;
    public static ReflectorField GuiEnchantment_nameable;
    public static ReflectorClass GuiFurnace;
    public static ReflectorField GuiFurnace_tileFurnace;
    public static ReflectorClass GuiHopper;
    public static ReflectorField GuiHopper_hopperInventory;
    public static ReflectorClass GuiMainMenu;
    public static ReflectorField GuiMainMenu_splashText;
    public static ReflectorClass GuiShulkerBox;
    public static ReflectorField GuiShulkerBox_inventory;
    public static ReflectorClass ItemOverride;
    public static ReflectorField ItemOverride_mapResourceValues;
    public static ReflectorClass LegacyV2Adapter;
    public static ReflectorField LegacyV2Adapter_pack;
    public static ReflectorClass Minecraft;
    public static ReflectorField Minecraft_defaultResourcePack;
    public static ReflectorField Minecraft_actionKeyF3;
    public static ReflectorClass ModelHumanoidHead;
    public static ReflectorField ModelHumanoidHead_head;
    public static ReflectorClass ModelBat;
    public static ReflectorFields ModelBat_ModelRenderers;
    public static ReflectorClass ModelBlaze;
    public static ReflectorField ModelBlaze_blazeHead;
    public static ReflectorField ModelBlaze_blazeSticks;
    public static ReflectorClass ModelDragon;
    public static ReflectorFields ModelDragon_ModelRenderers;
    public static ReflectorClass ModelEnderCrystal;
    public static ReflectorFields ModelEnderCrystal_ModelRenderers;
    public static ReflectorClass RenderEnderCrystal;
    public static ReflectorField RenderEnderCrystal_modelEnderCrystal;
    public static ReflectorField RenderEnderCrystal_modelEnderCrystalNoBase;
    public static ReflectorClass ModelEnderMite;
    public static ReflectorField ModelEnderMite_bodyParts;
    public static ReflectorClass ModelEvokerFangs;
    public static ReflectorFields ModelEvokerFangs_ModelRenderers;
    public static ReflectorClass ModelGhast;
    public static ReflectorField ModelGhast_body;
    public static ReflectorField ModelGhast_tentacles;
    public static ReflectorClass ModelGuardian;
    public static ReflectorField ModelGuardian_body;
    public static ReflectorField ModelGuardian_eye;
    public static ReflectorField ModelGuardian_spines;
    public static ReflectorField ModelGuardian_tail;
    public static ReflectorClass ModelDragonHead;
    public static ReflectorField ModelDragonHead_head;
    public static ReflectorField ModelDragonHead_jaw;
    public static ReflectorClass ModelHorse;
    public static ReflectorFields ModelHorse_ModelRenderers;
    public static ReflectorClass RenderLeashKnot;
    public static ReflectorField RenderLeashKnot_leashKnotModel;
    public static ReflectorClass ModelMagmaCube;
    public static ReflectorField ModelMagmaCube_core;
    public static ReflectorField ModelMagmaCube_segments;
    public static ReflectorClass ModelOcelot;
    public static ReflectorFields ModelOcelot_ModelRenderers;
    public static ReflectorClass ModelParrot;
    public static ReflectorFields ModelParrot_ModelRenderers;
    public static ReflectorClass ModelRabbit;
    public static ReflectorFields ModelRabbit_renderers;
    public static ReflectorClass ModelSilverfish;
    public static ReflectorField ModelSilverfish_bodyParts;
    public static ReflectorField ModelSilverfish_wingParts;
    public static ReflectorClass ModelSlime;
    public static ReflectorFields ModelSlime_ModelRenderers;
    public static ReflectorClass ModelSquid;
    public static ReflectorField ModelSquid_body;
    public static ReflectorField ModelSquid_tentacles;
    public static ReflectorClass ModelVex;
    public static ReflectorField ModelVex_leftWing;
    public static ReflectorField ModelVex_rightWing;
    public static ReflectorClass ModelWitch;
    public static ReflectorField ModelWitch_mole;
    public static ReflectorField ModelWitch_hat;
    public static ReflectorClass ModelWither;
    public static ReflectorField ModelWither_bodyParts;
    public static ReflectorField ModelWither_heads;
    public static ReflectorClass ModelWolf;
    public static ReflectorField ModelWolf_tail;
    public static ReflectorField ModelWolf_mane;
    public static ReflectorClass OptiFineClassTransformer;
    public static ReflectorField OptiFineClassTransformer_instance;
    public static ReflectorMethod OptiFineClassTransformer_getOptiFineResource;
    public static ReflectorClass RenderBoat;
    public static ReflectorField RenderBoat_modelBoat;
    public static ReflectorClass RenderEvokerFangs;
    public static ReflectorField RenderEvokerFangs_model;
    public static ReflectorClass RenderMinecart;
    public static ReflectorField RenderMinecart_modelMinecart;
    public static ReflectorClass RenderShulkerBullet;
    public static ReflectorField RenderShulkerBullet_model;
    public static ReflectorClass RenderWitherSkull;
    public static ReflectorField RenderWitherSkull_model;
    public static ReflectorClass TileEntityBannerRenderer;
    public static ReflectorField TileEntityBannerRenderer_bannerModel;
    public static ReflectorClass TileEntityBedRenderer;
    public static ReflectorField TileEntityBedRenderer_model;
    public static ReflectorClass TileEntityBeacon;
    public static ReflectorField TileEntityBeacon_customName;
    public static ReflectorClass TileEntityBrewingStand;
    public static ReflectorField TileEntityBrewingStand_customName;
    public static ReflectorClass TileEntityChestRenderer;
    public static ReflectorField TileEntityChestRenderer_simpleChest;
    public static ReflectorField TileEntityChestRenderer_largeChest;
    public static ReflectorClass TileEntityEnchantmentTable;
    public static ReflectorField TileEntityEnchantmentTable_customName;
    public static ReflectorClass TileEntityEnchantmentTableRenderer;
    public static ReflectorField TileEntityEnchantmentTableRenderer_modelBook;
    public static ReflectorClass TileEntityEnderChestRenderer;
    public static ReflectorField TileEntityEnderChestRenderer_modelChest;
    public static ReflectorClass TileEntityFurnace;
    public static ReflectorField TileEntityFurnace_customName;
    public static ReflectorClass TileEntityLockableLoot;
    public static ReflectorField TileEntityLockableLoot_customName;
    public static ReflectorClass TileEntityShulkerBoxRenderer;
    public static ReflectorField TileEntityShulkerBoxRenderer_model;
    public static ReflectorClass TileEntitySignRenderer;
    public static ReflectorField TileEntitySignRenderer_model;
    public static ReflectorClass TileEntitySkullRenderer;
    public static ReflectorField TileEntitySkullRenderer_dragonHead;
    public static ReflectorField TileEntitySkullRenderer_skeletonHead;
    public static ReflectorField TileEntitySkullRenderer_humanoidHead;
    
    public static void callVoid(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method m = refMethod.getTargetMethod();
            if (m == null) {
                return;
            }
            m.invoke(null, params);
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
        }
    }
    
    public static boolean callBoolean(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return false;
            }
            final Boolean retVal = (Boolean)method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return false;
        }
    }
    
    public static int callInt(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0;
            }
            final Integer retVal = (Integer)method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return 0;
        }
    }
    
    public static float callFloat(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0.0f;
            }
            final Float retVal = (Float)method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return 0.0f;
        }
    }
    
    public static double callDouble(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0.0;
            }
            final Double retVal = (Double)method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return 0.0;
        }
    }
    
    public static String callString(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return null;
            }
            final String retVal = (String)method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return null;
        }
    }
    
    public static Object call(final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return null;
            }
            final Object retVal = method.invoke(null, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, null, refMethod, params);
            return null;
        }
    }
    
    public static void callVoid(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            if (obj == null) {
                return;
            }
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return;
            }
            method.invoke(obj, params);
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
        }
    }
    
    public static boolean callBoolean(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return false;
            }
            final Boolean retVal = (Boolean)method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return false;
        }
    }
    
    public static int callInt(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0;
            }
            final Integer retVal = (Integer)method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return 0;
        }
    }
    
    public static float callFloat(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0.0f;
            }
            final Float retVal = (Float)method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return 0.0f;
        }
    }
    
    public static double callDouble(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return 0.0;
            }
            final Double retVal = (Double)method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return 0.0;
        }
    }
    
    public static String callString(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return null;
            }
            final String retVal = (String)method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return null;
        }
    }
    
    public static Object call(final Object obj, final ReflectorMethod refMethod, final Object... params) {
        try {
            final Method method = refMethod.getTargetMethod();
            if (method == null) {
                return null;
            }
            final Object retVal = method.invoke(obj, params);
            return retVal;
        }
        catch (final Throwable e) {
            handleException(e, obj, refMethod, params);
            return null;
        }
    }
    
    public static Object getFieldValue(final ReflectorField refField) {
        return getFieldValue(null, refField);
    }
    
    public static Object getFieldValue(final Object obj, final ReflectorField refField) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return null;
            }
            final Object value = field.get(obj);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static boolean getFieldValueBoolean(final ReflectorField refField, final boolean def) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return def;
            }
            final boolean value = field.getBoolean(null);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static boolean getFieldValueBoolean(final Object obj, final ReflectorField refField, final boolean def) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return def;
            }
            final boolean value = field.getBoolean(obj);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static Object getFieldValue(final ReflectorFields refFields, final int index) {
        final ReflectorField refField = refFields.getReflectorField(index);
        if (refField == null) {
            return null;
        }
        return getFieldValue(refField);
    }
    
    public static Object getFieldValue(final Object obj, final ReflectorFields refFields, final int index) {
        final ReflectorField refField = refFields.getReflectorField(index);
        if (refField == null) {
            return null;
        }
        return getFieldValue(obj, refField);
    }
    
    public static float getFieldValueFloat(final Object obj, final ReflectorField refField, final float def) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return def;
            }
            final float value = field.getFloat(obj);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static int getFieldValueInt(final Object obj, final ReflectorField refField, final int def) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return def;
            }
            final int value = field.getInt(obj);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static long getFieldValueLong(final Object obj, final ReflectorField refField, final long def) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return def;
            }
            final long value = field.getLong(obj);
            return value;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static boolean setFieldValue(final ReflectorField refField, final Object value) {
        return setFieldValue(null, refField, value);
    }
    
    public static boolean setFieldValue(final Object obj, final ReflectorField refField, final Object value) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return false;
            }
            field.set(obj, value);
            return true;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean setFieldValueInt(final ReflectorField refField, final int value) {
        return setFieldValueInt(null, refField, value);
    }
    
    public static boolean setFieldValueInt(final Object obj, final ReflectorField refField, final int value) {
        try {
            final Field field = refField.getTargetField();
            if (field == null) {
                return false;
            }
            field.setInt(obj, value);
            return true;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean postForgeBusEvent(final ReflectorConstructor constr, final Object... params) {
        final Object event = newInstance(constr, params);
        return event != null && postForgeBusEvent(event);
    }
    
    public static boolean postForgeBusEvent(final Object event) {
        if (event == null) {
            return false;
        }
        final Object eventBus = getFieldValue(Reflector.MinecraftForge_EVENT_BUS);
        if (eventBus == null) {
            return false;
        }
        final Object ret = call(eventBus, Reflector.EventBus_post, event);
        if (!(ret instanceof Boolean)) {
            return false;
        }
        final Boolean retBool = (Boolean)ret;
        return retBool;
    }
    
    public static Object newInstance(final ReflectorConstructor constr, final Object... params) {
        final Constructor c = constr.getTargetConstructor();
        if (c == null) {
            return null;
        }
        try {
            final Object obj = c.newInstance(params);
            return obj;
        }
        catch (final Throwable e) {
            handleException(e, constr, params);
            return null;
        }
    }
    
    public static boolean matchesTypes(final Class[] pTypes, final Class[] cTypes) {
        if (pTypes.length != cTypes.length) {
            return false;
        }
        for (int i = 0; i < cTypes.length; ++i) {
            final Class pType = pTypes[i];
            final Class cType = cTypes[i];
            if (pType != cType) {
                return false;
            }
        }
        return true;
    }
    
    private static void dbgCall(final boolean isStatic, final String callType, final ReflectorMethod refMethod, final Object[] params, final Object retVal) {
        final String className = refMethod.getTargetMethod().getDeclaringClass().getName();
        final String methodName = refMethod.getTargetMethod().getName();
        String staticStr = "";
        if (isStatic) {
            staticStr = " static";
        }
        Config.dbg(callType + staticStr + " " + className + "." + methodName + "(" + Config.arrayToString(params) + ") => " + retVal);
    }
    
    private static void dbgCallVoid(final boolean isStatic, final String callType, final ReflectorMethod refMethod, final Object[] params) {
        final String className = refMethod.getTargetMethod().getDeclaringClass().getName();
        final String methodName = refMethod.getTargetMethod().getName();
        String staticStr = "";
        if (isStatic) {
            staticStr = " static";
        }
        Config.dbg(callType + staticStr + " " + className + "." + methodName + "(" + Config.arrayToString(params) + ")");
    }
    
    private static void dbgFieldValue(final boolean isStatic, final String accessType, final ReflectorField refField, final Object val) {
        final String className = refField.getTargetField().getDeclaringClass().getName();
        final String fieldName = refField.getTargetField().getName();
        String staticStr = "";
        if (isStatic) {
            staticStr = " static";
        }
        Config.dbg(accessType + staticStr + " " + className + "." + fieldName + " => " + val);
    }
    
    private static void handleException(final Throwable e, final Object obj, final ReflectorMethod refMethod, final Object[] params) {
        if (!(e instanceof InvocationTargetException)) {
            if (e instanceof IllegalArgumentException) {
                Config.warn("*** IllegalArgumentException ***");
                Config.warn("Method: " + refMethod.getTargetMethod());
                Config.warn("Object: " + obj);
                Config.warn("Parameter classes: " + Config.arrayToString(getClasses(params)));
                Config.warn("Parameters: " + Config.arrayToString(params));
            }
            Config.warn("*** Exception outside of method ***");
            Config.warn("Method deactivated: " + refMethod.getTargetMethod());
            refMethod.deactivate();
            e.printStackTrace();
            return;
        }
        final Throwable cause = e.getCause();
        if (cause instanceof RuntimeException) {
            final RuntimeException causeRuntime = (RuntimeException)cause;
            throw causeRuntime;
        }
        e.printStackTrace();
    }
    
    private static void handleException(final Throwable e, final ReflectorConstructor refConstr, final Object[] params) {
        if (e instanceof InvocationTargetException) {
            e.printStackTrace();
            return;
        }
        if (e instanceof IllegalArgumentException) {
            Config.warn("*** IllegalArgumentException ***");
            Config.warn("Constructor: " + refConstr.getTargetConstructor());
            Config.warn("Parameter classes: " + Config.arrayToString(getClasses(params)));
            Config.warn("Parameters: " + Config.arrayToString(params));
        }
        Config.warn("*** Exception outside of constructor ***");
        Config.warn("Constructor deactivated: " + refConstr.getTargetConstructor());
        refConstr.deactivate();
        e.printStackTrace();
    }
    
    private static Object[] getClasses(final Object[] objs) {
        if (objs == null) {
            return new Class[0];
        }
        final Class[] classes = new Class[objs.length];
        for (int i = 0; i < classes.length; ++i) {
            final Object obj = objs[i];
            if (obj != null) {
                classes[i] = obj.getClass();
            }
        }
        return classes;
    }
    
    private static ReflectorField[] getReflectorFields(final ReflectorClass parentClass, final Class fieldType, final int count) {
        final ReflectorField[] rfs = new ReflectorField[count];
        for (int i = 0; i < rfs.length; ++i) {
            rfs[i] = new ReflectorField(parentClass, fieldType, i);
        }
        return rfs;
    }
    
    private static boolean logEntry(final String str) {
        Config.dbg(str);
        return true;
    }
    
    static {
        Reflector.logForge = logEntry("*** Reflector Forge ***");
        Reflector.BetterFoliageClient = new ReflectorClass("mods.betterfoliage.client.BetterFoliageClient");
        Reflector.ChunkWatchEvent_UnWatch = new ReflectorClass("net.minecraftforge.event.world.ChunkWatchEvent$UnWatch");
        Reflector.ChunkWatchEvent_UnWatch_Constructor = new ReflectorConstructor(Reflector.ChunkWatchEvent_UnWatch, new Class[] { amn.class, oq.class });
        Reflector.CoreModManager = new ReflectorClass("net.minecraftforge.fml.relauncher.CoreModManager");
        Reflector.CoreModManager_onCrash = new ReflectorMethod(Reflector.CoreModManager, "onCrash");
        Reflector.DimensionManager = new ReflectorClass("net.minecraftforge.common.DimensionManager");
        Reflector.DimensionManager_createProviderFor = new ReflectorMethod(Reflector.DimensionManager, "createProviderFor");
        Reflector.DimensionManager_getStaticDimensionIDs = new ReflectorMethod(Reflector.DimensionManager, "getStaticDimensionIDs");
        Reflector.DrawScreenEvent_Pre = new ReflectorClass("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Pre");
        Reflector.DrawScreenEvent_Pre_Constructor = new ReflectorConstructor(Reflector.DrawScreenEvent_Pre, new Class[] { blk.class, Integer.TYPE, Integer.TYPE, Float.TYPE });
        Reflector.DrawScreenEvent_Post = new ReflectorClass("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post");
        Reflector.DrawScreenEvent_Post_Constructor = new ReflectorConstructor(Reflector.DrawScreenEvent_Post, new Class[] { blk.class, Integer.TYPE, Integer.TYPE, Float.TYPE });
        Reflector.EntityViewRenderEvent_CameraSetup = new ReflectorClass("net.minecraftforge.client.event.EntityViewRenderEvent$CameraSetup");
        Reflector.EntityViewRenderEvent_CameraSetup_Constructor = new ReflectorConstructor(Reflector.EntityViewRenderEvent_CameraSetup, new Class[] { buq.class, vg.class, awt.class, Double.TYPE, Float.TYPE, Float.TYPE, Float.TYPE });
        Reflector.EntityViewRenderEvent_CameraSetup_getRoll = new ReflectorMethod(Reflector.EntityViewRenderEvent_CameraSetup, "getRoll");
        Reflector.EntityViewRenderEvent_CameraSetup_getPitch = new ReflectorMethod(Reflector.EntityViewRenderEvent_CameraSetup, "getPitch");
        Reflector.EntityViewRenderEvent_CameraSetup_getYaw = new ReflectorMethod(Reflector.EntityViewRenderEvent_CameraSetup, "getYaw");
        Reflector.EntityViewRenderEvent_FogColors = new ReflectorClass("net.minecraftforge.client.event.EntityViewRenderEvent$FogColors");
        Reflector.EntityViewRenderEvent_FogColors_Constructor = new ReflectorConstructor(Reflector.EntityViewRenderEvent_FogColors, new Class[] { buq.class, vg.class, awt.class, Double.TYPE, Float.TYPE, Float.TYPE, Float.TYPE });
        Reflector.EntityViewRenderEvent_FogColors_getRed = new ReflectorMethod(Reflector.EntityViewRenderEvent_FogColors, "getRed");
        Reflector.EntityViewRenderEvent_FogColors_getGreen = new ReflectorMethod(Reflector.EntityViewRenderEvent_FogColors, "getGreen");
        Reflector.EntityViewRenderEvent_FogColors_getBlue = new ReflectorMethod(Reflector.EntityViewRenderEvent_FogColors, "getBlue");
        Reflector.EntityViewRenderEvent_RenderFogEvent = new ReflectorClass("net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent");
        Reflector.EntityViewRenderEvent_RenderFogEvent_Constructor = new ReflectorConstructor(Reflector.EntityViewRenderEvent_RenderFogEvent, new Class[] { buq.class, vg.class, awt.class, Double.TYPE, Integer.TYPE, Float.TYPE });
        Reflector.Event = new ReflectorClass("net.minecraftforge.fml.common.eventhandler.Event");
        Reflector.Event_isCanceled = new ReflectorMethod(Reflector.Event, "isCanceled");
        Reflector.EventBus = new ReflectorClass("net.minecraftforge.fml.common.eventhandler.EventBus");
        Reflector.EventBus_post = new ReflectorMethod(Reflector.EventBus, "post");
        Reflector.Event_Result = new ReflectorClass("net.minecraftforge.fml.common.eventhandler.Event$Result");
        Reflector.Event_Result_DENY = new ReflectorField(Reflector.Event_Result, "DENY");
        Reflector.Event_Result_ALLOW = new ReflectorField(Reflector.Event_Result, "ALLOW");
        Reflector.Event_Result_DEFAULT = new ReflectorField(Reflector.Event_Result, "DEFAULT");
        Reflector.ExtendedBlockState = new ReflectorClass("net.minecraftforge.common.property.ExtendedBlockState");
        Reflector.ExtendedBlockState_Constructor = new ReflectorConstructor(Reflector.ExtendedBlockState, new Class[] { aow.class, axj[].class, IUnlistedProperty[].class });
        Reflector.FMLClientHandler = new ReflectorClass("net.minecraftforge.fml.client.FMLClientHandler");
        Reflector.FMLClientHandler_instance = new ReflectorMethod(Reflector.FMLClientHandler, "instance");
        Reflector.FMLClientHandler_handleLoadingScreen = new ReflectorMethod(Reflector.FMLClientHandler, "handleLoadingScreen");
        Reflector.FMLClientHandler_isLoading = new ReflectorMethod(Reflector.FMLClientHandler, "isLoading");
        Reflector.FMLClientHandler_refreshResources = new ReflectorMethod(Reflector.FMLClientHandler, "refreshResources", new Class[] { IResourceType[].class });
        Reflector.FMLClientHandler_renderClouds = new ReflectorMethod(Reflector.FMLClientHandler, "renderClouds");
        Reflector.FMLClientHandler_trackBrokenTexture = new ReflectorMethod(Reflector.FMLClientHandler, "trackBrokenTexture");
        Reflector.FMLClientHandler_trackMissingTexture = new ReflectorMethod(Reflector.FMLClientHandler, "trackMissingTexture");
        Reflector.FMLCommonHandler = new ReflectorClass("net.minecraftforge.fml.common.FMLCommonHandler");
        Reflector.FMLCommonHandler_callFuture = new ReflectorMethod(Reflector.FMLCommonHandler, "callFuture");
        Reflector.FMLCommonHandler_enhanceCrashReport = new ReflectorMethod(Reflector.FMLCommonHandler, "enhanceCrashReport");
        Reflector.FMLCommonHandler_getBrandings = new ReflectorMethod(Reflector.FMLCommonHandler, "getBrandings");
        Reflector.FMLCommonHandler_handleServerAboutToStart = new ReflectorMethod(Reflector.FMLCommonHandler, "handleServerAboutToStart");
        Reflector.FMLCommonHandler_handleServerStarting = new ReflectorMethod(Reflector.FMLCommonHandler, "handleServerStarting");
        Reflector.FMLCommonHandler_instance = new ReflectorMethod(Reflector.FMLCommonHandler, "instance");
        Reflector.ActiveRenderInfo = new ReflectorClass(bhv.class);
        Reflector.ActiveRenderInfo_getCameraPosition = new ReflectorMethod(Reflector.ActiveRenderInfo, "getCameraPosition");
        Reflector.ActiveRenderInfo_updateRenderInfo2 = new ReflectorMethod(Reflector.ActiveRenderInfo, "updateRenderInfo", new Class[] { vg.class, Boolean.TYPE });
        Reflector.ForgeBiome = new ReflectorClass(anh.class);
        Reflector.ForgeBiome_getWaterColorMultiplier = new ReflectorMethod(Reflector.ForgeBiome, "getWaterColorMultiplier");
        Reflector.ForgeBiomeSpawnListEntry = new ReflectorClass(anh.c.class);
        Reflector.ForgeBiomeSpawnListEntry_newInstance = new ReflectorMethod(Reflector.ForgeBiomeSpawnListEntry, "newInstance");
        Reflector.ForgeBlock = new ReflectorClass(aow.class);
        Reflector.ForgeBlock_addDestroyEffects = new ReflectorMethod(Reflector.ForgeBlock, "addDestroyEffects");
        Reflector.ForgeBlock_addHitEffects = new ReflectorMethod(Reflector.ForgeBlock, "addHitEffects");
        Reflector.ForgeBlock_canCreatureSpawn = new ReflectorMethod(Reflector.ForgeBlock, "canCreatureSpawn");
        Reflector.ForgeBlock_canRenderInLayer = new ReflectorMethod(Reflector.ForgeBlock, "canRenderInLayer", new Class[] { awt.class, amm.class });
        Reflector.ForgeBlock_doesSideBlockRendering = new ReflectorMethod(Reflector.ForgeBlock, "doesSideBlockRendering");
        Reflector.ForgeBlock_doesSideBlockChestOpening = new ReflectorMethod(Reflector.ForgeBlock, "doesSideBlockChestOpening");
        Reflector.ForgeBlock_getBedDirection = new ReflectorMethod(Reflector.ForgeBlock, "getBedDirection");
        Reflector.ForgeBlock_getExtendedState = new ReflectorMethod(Reflector.ForgeBlock, "getExtendedState");
        Reflector.ForgeBlock_getFogColor = new ReflectorMethod(Reflector.ForgeBlock, "getFogColor");
        Reflector.ForgeBlock_getLightOpacity = new ReflectorMethod(Reflector.ForgeBlock, "getLightOpacity", new Class[] { awt.class, amy.class, et.class });
        Reflector.ForgeBlock_getLightValue = new ReflectorMethod(Reflector.ForgeBlock, "getLightValue", new Class[] { awt.class, amy.class, et.class });
        Reflector.ForgeBlock_getSoundType = new ReflectorMethod(Reflector.ForgeBlock, "getSoundType", new Class[] { awt.class, amu.class, et.class, vg.class });
        Reflector.ForgeBlock_hasTileEntity = new ReflectorMethod(Reflector.ForgeBlock, "hasTileEntity", new Class[] { awt.class });
        Reflector.ForgeBlock_isAir = new ReflectorMethod(Reflector.ForgeBlock, "isAir");
        Reflector.ForgeBlock_isBed = new ReflectorMethod(Reflector.ForgeBlock, "isBed");
        Reflector.ForgeBlock_isBedFoot = new ReflectorMethod(Reflector.ForgeBlock, "isBedFoot");
        Reflector.ForgeBlock_isSideSolid = new ReflectorMethod(Reflector.ForgeBlock, "isSideSolid");
        Reflector.ForgeIBakedModel = new ReflectorClass(cfy.class);
        Reflector.ForgeIBakedModel_isAmbientOcclusion2 = new ReflectorMethod(Reflector.ForgeIBakedModel, "isAmbientOcclusion", new Class[] { awt.class });
        Reflector.ForgeIBlockProperties = new ReflectorClass(aws.class);
        Reflector.ForgeIBlockProperties_getLightValue2 = new ReflectorMethod(Reflector.ForgeIBlockProperties, "getLightValue", new Class[] { amy.class, et.class });
        Reflector.ForgeChunkCache = new ReflectorClass(and.class);
        Reflector.ForgeChunkCache_isSideSolid = new ReflectorMethod(Reflector.ForgeChunkCache, "isSideSolid");
        Reflector.ForgeEntity = new ReflectorClass(vg.class);
        Reflector.ForgeEntity_canRiderInteract = new ReflectorMethod(Reflector.ForgeEntity, "canRiderInteract");
        Reflector.ForgeEntity_captureDrops = new ReflectorField(Reflector.ForgeEntity, "captureDrops");
        Reflector.ForgeEntity_capturedDrops = new ReflectorField(Reflector.ForgeEntity, "capturedDrops");
        Reflector.ForgeEntity_shouldRenderInPass = new ReflectorMethod(Reflector.ForgeEntity, "shouldRenderInPass");
        Reflector.ForgeEntity_shouldRiderSit = new ReflectorMethod(Reflector.ForgeEntity, "shouldRiderSit");
        Reflector.ForgeEventFactory = new ReflectorClass("net.minecraftforge.event.ForgeEventFactory");
        Reflector.ForgeEventFactory_canEntitySpawn = new ReflectorMethod(Reflector.ForgeEventFactory, "canEntitySpawn", new Class[] { vq.class, amu.class, Float.TYPE, Float.TYPE, Float.TYPE, Boolean.TYPE });
        Reflector.ForgeEventFactory_canEntityDespawn = new ReflectorMethod(Reflector.ForgeEventFactory, "canEntityDespawn");
        Reflector.ForgeEventFactory_doSpecialSpawn = new ReflectorMethod(Reflector.ForgeEventFactory, "doSpecialSpawn", new Class[] { vq.class, amu.class, Float.TYPE, Float.TYPE, Float.TYPE });
        Reflector.ForgeEventFactory_getMaxSpawnPackSize = new ReflectorMethod(Reflector.ForgeEventFactory, "getMaxSpawnPackSize");
        Reflector.ForgeEventFactory_getMobGriefingEvent = new ReflectorMethod(Reflector.ForgeEventFactory, "getMobGriefingEvent");
        Reflector.ForgeEventFactory_renderBlockOverlay = new ReflectorMethod(Reflector.ForgeEventFactory, "renderBlockOverlay");
        Reflector.ForgeEventFactory_renderFireOverlay = new ReflectorMethod(Reflector.ForgeEventFactory, "renderFireOverlay");
        Reflector.ForgeEventFactory_renderWaterOverlay = new ReflectorMethod(Reflector.ForgeEventFactory, "renderWaterOverlay");
        Reflector.ForgeHooks = new ReflectorClass("net.minecraftforge.common.ForgeHooks");
        Reflector.ForgeHooks_onLivingAttack = new ReflectorMethod(Reflector.ForgeHooks, "onLivingAttack");
        Reflector.ForgeHooks_onLivingDeath = new ReflectorMethod(Reflector.ForgeHooks, "onLivingDeath");
        Reflector.ForgeHooks_onLivingDrops = new ReflectorMethod(Reflector.ForgeHooks, "onLivingDrops");
        Reflector.ForgeHooks_onLivingFall = new ReflectorMethod(Reflector.ForgeHooks, "onLivingFall");
        Reflector.ForgeHooks_onLivingHurt = new ReflectorMethod(Reflector.ForgeHooks, "onLivingHurt");
        Reflector.ForgeHooks_onLivingJump = new ReflectorMethod(Reflector.ForgeHooks, "onLivingJump");
        Reflector.ForgeHooks_onLivingSetAttackTarget = new ReflectorMethod(Reflector.ForgeHooks, "onLivingSetAttackTarget");
        Reflector.ForgeHooks_onLivingUpdate = new ReflectorMethod(Reflector.ForgeHooks, "onLivingUpdate");
        Reflector.ForgeHooksClient = new ReflectorClass("net.minecraftforge.client.ForgeHooksClient");
        Reflector.ForgeHooksClient_applyTransform_M4 = new ReflectorMethod(Reflector.ForgeHooksClient, "applyTransform", new Class[] { Matrix4f.class, Optional.class });
        Reflector.ForgeHooksClient_applyTransform_MR = new ReflectorMethod(Reflector.ForgeHooksClient, "applyTransform", new Class[] { cfz.class, Optional.class });
        Reflector.ForgeHooksClient_applyUVLock = new ReflectorMethod(Reflector.ForgeHooksClient, "applyUVLock");
        Reflector.ForgeHooksClient_dispatchRenderLast = new ReflectorMethod(Reflector.ForgeHooksClient, "dispatchRenderLast");
        Reflector.ForgeHooksClient_drawScreen = new ReflectorMethod(Reflector.ForgeHooksClient, "drawScreen");
        Reflector.ForgeHooksClient_fillNormal = new ReflectorMethod(Reflector.ForgeHooksClient, "fillNormal");
        Reflector.ForgeHooksClient_handleCameraTransforms = new ReflectorMethod(Reflector.ForgeHooksClient, "handleCameraTransforms");
        Reflector.ForgeHooksClient_getArmorModel = new ReflectorMethod(Reflector.ForgeHooksClient, "getArmorModel");
        Reflector.ForgeHooksClient_getArmorTexture = new ReflectorMethod(Reflector.ForgeHooksClient, "getArmorTexture");
        Reflector.ForgeHooksClient_getFogDensity = new ReflectorMethod(Reflector.ForgeHooksClient, "getFogDensity");
        Reflector.ForgeHooksClient_getFOVModifier = new ReflectorMethod(Reflector.ForgeHooksClient, "getFOVModifier");
        Reflector.ForgeHooksClient_getMatrix = new ReflectorMethod(Reflector.ForgeHooksClient, "getMatrix", new Class[] { cfz.class });
        Reflector.ForgeHooksClient_getOffsetFOV = new ReflectorMethod(Reflector.ForgeHooksClient, "getOffsetFOV");
        Reflector.ForgeHooksClient_loadEntityShader = new ReflectorMethod(Reflector.ForgeHooksClient, "loadEntityShader");
        Reflector.ForgeHooksClient_onDrawBlockHighlight = new ReflectorMethod(Reflector.ForgeHooksClient, "onDrawBlockHighlight");
        Reflector.ForgeHooksClient_onFogRender = new ReflectorMethod(Reflector.ForgeHooksClient, "onFogRender");
        Reflector.ForgeHooksClient_onScreenshot = new ReflectorMethod(Reflector.ForgeHooksClient, "onScreenshot");
        Reflector.ForgeHooksClient_onTextureStitchedPre = new ReflectorMethod(Reflector.ForgeHooksClient, "onTextureStitchedPre");
        Reflector.ForgeHooksClient_onTextureStitchedPost = new ReflectorMethod(Reflector.ForgeHooksClient, "onTextureStitchedPost");
        Reflector.ForgeHooksClient_orientBedCamera = new ReflectorMethod(Reflector.ForgeHooksClient, "orientBedCamera");
        Reflector.ForgeHooksClient_putQuadColor = new ReflectorMethod(Reflector.ForgeHooksClient, "putQuadColor");
        Reflector.ForgeHooksClient_renderFirstPersonHand = new ReflectorMethod(Reflector.ForgeHooksClient, "renderFirstPersonHand");
        Reflector.ForgeHooksClient_renderLitItem = new ReflectorMethod(Reflector.ForgeHooksClient, "renderLitItem");
        Reflector.ForgeHooksClient_renderMainMenu = new ReflectorMethod(Reflector.ForgeHooksClient, "renderMainMenu");
        Reflector.ForgeHooksClient_renderSpecificFirstPersonHand = new ReflectorMethod(Reflector.ForgeHooksClient, "renderSpecificFirstPersonHand");
        Reflector.ForgeHooksClient_setRenderLayer = new ReflectorMethod(Reflector.ForgeHooksClient, "setRenderLayer");
        Reflector.ForgeHooksClient_setRenderPass = new ReflectorMethod(Reflector.ForgeHooksClient, "setRenderPass");
        Reflector.ForgeHooksClient_shouldCauseReequipAnimation = new ReflectorMethod(Reflector.ForgeHooksClient, "shouldCauseReequipAnimation");
        Reflector.ForgeHooksClient_transform = new ReflectorMethod(Reflector.ForgeHooksClient, "transform");
        Reflector.ForgeItem = new ReflectorClass(ain.class);
        Reflector.ForgeItem_delegate = new ReflectorField(Reflector.ForgeItem, "delegate");
        Reflector.ForgeItem_getDurabilityForDisplay = new ReflectorMethod(Reflector.ForgeItem, "getDurabilityForDisplay");
        Reflector.ForgeItem_getEquipmentSlot = new ReflectorMethod(Reflector.ForgeItem, "getEquipmentSlot");
        Reflector.ForgeItem_getTileEntityItemStackRenderer = new ReflectorMethod(Reflector.ForgeItem, "getTileEntityItemStackRenderer");
        Reflector.ForgeItem_getRGBDurabilityForDisplay = new ReflectorMethod(Reflector.ForgeItem, "getRGBDurabilityForDisplay");
        Reflector.ForgeItem_isShield = new ReflectorMethod(Reflector.ForgeItem, "isShield");
        Reflector.ForgeItem_onEntitySwing = new ReflectorMethod(Reflector.ForgeItem, "onEntitySwing");
        Reflector.ForgeItem_shouldCauseReequipAnimation = new ReflectorMethod(Reflector.ForgeItem, "shouldCauseReequipAnimation");
        Reflector.ForgeItem_showDurabilityBar = new ReflectorMethod(Reflector.ForgeItem, "showDurabilityBar");
        Reflector.ForgeItemArmor = new ReflectorClass(agv.class);
        Reflector.ForgeItemArmor_hasOverlay = new ReflectorMethod(Reflector.ForgeItemArmor, "hasOverlay");
        Reflector.ForgeKeyBinding = new ReflectorClass(bhy.class);
        Reflector.ForgeKeyBinding_setKeyConflictContext = new ReflectorMethod(Reflector.ForgeKeyBinding, "setKeyConflictContext");
        Reflector.ForgeKeyBinding_setKeyModifierAndCode = new ReflectorMethod(Reflector.ForgeKeyBinding, "setKeyModifierAndCode");
        Reflector.ForgeKeyBinding_getKeyModifier = new ReflectorMethod(Reflector.ForgeKeyBinding, "getKeyModifier");
        Reflector.ForgeModContainer = new ReflectorClass("net.minecraftforge.common.ForgeModContainer");
        Reflector.ForgeModContainer_forgeLightPipelineEnabled = new ReflectorField(Reflector.ForgeModContainer, "forgeLightPipelineEnabled");
        Reflector.ForgeModContainer_allowEmissiveItems = new ReflectorField(Reflector.ForgeModContainer, "allowEmissiveItems");
        Reflector.ForgeModelBlockDefinition = new ReflectorClass(bvv.class);
        Reflector.ForgeModelBlockDefinition_parseFromReader2 = new ReflectorMethod(Reflector.ForgeModelBlockDefinition, "parseFromReader", new Class[] { Reader.class, nf.class });
        Reflector.ForgePotion = new ReflectorClass(uz.class);
        Reflector.ForgePotion_shouldRenderHUD = Reflector.ForgePotion.makeMethod("shouldRenderHUD");
        Reflector.ForgePotion_renderHUDEffect = Reflector.ForgePotion.makeMethod("renderHUDEffect", new Class[] { va.class, bir.class, Integer.TYPE, Integer.TYPE, Float.TYPE, Float.TYPE });
        Reflector.ForgePotionEffect = new ReflectorClass(va.class);
        Reflector.ForgePotionEffect_isCurativeItem = new ReflectorMethod(Reflector.ForgePotionEffect, "isCurativeItem");
        Reflector.ForgeTileEntity = new ReflectorClass(avj.class);
        Reflector.ForgeTileEntity_canRenderBreaking = new ReflectorMethod(Reflector.ForgeTileEntity, "canRenderBreaking");
        Reflector.ForgeTileEntity_getRenderBoundingBox = new ReflectorMethod(Reflector.ForgeTileEntity, "getRenderBoundingBox");
        Reflector.ForgeTileEntity_hasFastRenderer = new ReflectorMethod(Reflector.ForgeTileEntity, "hasFastRenderer");
        Reflector.ForgeTileEntity_shouldRenderInPass = new ReflectorMethod(Reflector.ForgeTileEntity, "shouldRenderInPass");
        Reflector.ForgeVertexFormatElementEnumUseage = new ReflectorClass(ceb.b.class);
        Reflector.ForgeVertexFormatElementEnumUseage_preDraw = new ReflectorMethod(Reflector.ForgeVertexFormatElementEnumUseage, "preDraw");
        Reflector.ForgeVertexFormatElementEnumUseage_postDraw = new ReflectorMethod(Reflector.ForgeVertexFormatElementEnumUseage, "postDraw");
        Reflector.ForgeWorld = new ReflectorClass(amu.class);
        Reflector.ForgeWorld_countEntities = new ReflectorMethod(Reflector.ForgeWorld, "countEntities", new Class[] { vr.class, Boolean.TYPE });
        Reflector.ForgeWorld_getPerWorldStorage = new ReflectorMethod(Reflector.ForgeWorld, "getPerWorldStorage");
        Reflector.ForgeWorld_initCapabilities = new ReflectorMethod(Reflector.ForgeWorld, "initCapabilities");
        Reflector.ForgeWorldProvider = new ReflectorClass(aym.class);
        Reflector.ForgeWorldProvider_getCloudRenderer = new ReflectorMethod(Reflector.ForgeWorldProvider, "getCloudRenderer");
        Reflector.ForgeWorldProvider_getSkyRenderer = new ReflectorMethod(Reflector.ForgeWorldProvider, "getSkyRenderer");
        Reflector.ForgeWorldProvider_getWeatherRenderer = new ReflectorMethod(Reflector.ForgeWorldProvider, "getWeatherRenderer");
        Reflector.ForgeWorldProvider_getLightmapColors = new ReflectorMethod(Reflector.ForgeWorldProvider, "getLightmapColors");
        Reflector.ForgeWorldProvider_getSaveFolder = new ReflectorMethod(Reflector.ForgeWorldProvider, "getSaveFolder");
        Reflector.GuiModList = new ReflectorClass("net.minecraftforge.fml.client.GuiModList");
        Reflector.GuiModList_Constructor = new ReflectorConstructor(Reflector.GuiModList, new Class[] { blk.class });
        Reflector.IExtendedBlockState = new ReflectorClass("net.minecraftforge.common.property.IExtendedBlockState");
        Reflector.IExtendedBlockState_getClean = new ReflectorMethod(Reflector.IExtendedBlockState, "getClean");
        Reflector.IForgeRegistryEntry_Impl = new ReflectorClass("net.minecraftforge.registries.IForgeRegistryEntry$Impl");
        Reflector.IForgeRegistryEntry_Impl_getRegistryName = new ReflectorMethod(Reflector.IForgeRegistryEntry_Impl, "getRegistryName");
        Reflector.IModel = new ReflectorClass("net.minecraftforge.client.model.IModel");
        Reflector.IModel_getTextures = new ReflectorMethod(Reflector.IModel, "getTextures");
        Reflector.IRenderHandler = new ReflectorClass("net.minecraftforge.client.IRenderHandler");
        Reflector.IRenderHandler_render = new ReflectorMethod(Reflector.IRenderHandler, "render");
        Reflector.ItemModelMesherForge = new ReflectorClass("net.minecraftforge.client.ItemModelMesherForge");
        Reflector.ItemModelMesherForge_Constructor = new ReflectorConstructor(Reflector.ItemModelMesherForge, new Class[] { cgc.class });
        Reflector.KeyConflictContext = new ReflectorClass("net.minecraftforge.client.settings.KeyConflictContext");
        Reflector.KeyConflictContext_IN_GAME = new ReflectorField(Reflector.KeyConflictContext, "IN_GAME");
        Reflector.KeyModifier = new ReflectorClass("net.minecraftforge.client.settings.KeyModifier");
        Reflector.KeyModifier_valueFromString = new ReflectorMethod(Reflector.KeyModifier, "valueFromString");
        Reflector.KeyModifier_NONE = new ReflectorField(Reflector.KeyModifier, "NONE");
        Reflector.Launch = new ReflectorClass("net.minecraft.launchwrapper.Launch");
        Reflector.Launch_blackboard = new ReflectorField(Reflector.Launch, "blackboard");
        Reflector.LightUtil = new ReflectorClass("net.minecraftforge.client.model.pipeline.LightUtil");
        Reflector.LightUtil_itemConsumer = new ReflectorField(Reflector.LightUtil, "itemConsumer");
        Reflector.LightUtil_putBakedQuad = new ReflectorMethod(Reflector.LightUtil, "putBakedQuad");
        Reflector.LightUtil_renderQuadColor = new ReflectorMethod(Reflector.LightUtil, "renderQuadColor");
        Reflector.LightUtil_tessellator = new ReflectorField(Reflector.LightUtil, "tessellator");
        Reflector.Loader = new ReflectorClass("net.minecraftforge.fml.common.Loader");
        Reflector.Loader_getActiveModList = new ReflectorMethod(Reflector.Loader, "getActiveModList");
        Reflector.Loader_instance = new ReflectorMethod(Reflector.Loader, "instance");
        Reflector.MinecraftForge = new ReflectorClass("net.minecraftforge.common.MinecraftForge");
        Reflector.MinecraftForge_EVENT_BUS = new ReflectorField(Reflector.MinecraftForge, "EVENT_BUS");
        Reflector.MinecraftForgeClient = new ReflectorClass("net.minecraftforge.client.MinecraftForgeClient");
        Reflector.MinecraftForgeClient_getImageLayer = new ReflectorMethod(Reflector.MinecraftForgeClient, "getImageLayer");
        Reflector.MinecraftForgeClient_getRenderPass = new ReflectorMethod(Reflector.MinecraftForgeClient, "getRenderPass");
        Reflector.MinecraftForgeClient_onRebuildChunk = new ReflectorMethod(Reflector.MinecraftForgeClient, "onRebuildChunk");
        Reflector.ModContainer = new ReflectorClass("net.minecraftforge.fml.common.ModContainer");
        Reflector.ModContainer_getModId = new ReflectorMethod(Reflector.ModContainer, "getModId");
        Reflector.ModelLoader = new ReflectorClass("net.minecraftforge.client.model.ModelLoader");
        Reflector.ModelLoader_stateModels = new ReflectorField(Reflector.ModelLoader, "stateModels");
        Reflector.ModelLoader_onRegisterItems = new ReflectorMethod(Reflector.ModelLoader, "onRegisterItems");
        Reflector.ModelLoader_getInventoryVariant = new ReflectorMethod(Reflector.ModelLoader, "getInventoryVariant");
        Reflector.ModelLoader_VanillaLoader = new ReflectorClass("net.minecraftforge.client.model.ModelLoader$VanillaLoader", true);
        Reflector.ModelLoader_VanillaLoader_INSTANCE = new ReflectorField(Reflector.ModelLoader_VanillaLoader, "INSTANCE", true);
        Reflector.ModelLoader_VanillaLoader_loadModel = new ReflectorMethod(Reflector.ModelLoader_VanillaLoader, "loadModel", null, true);
        Reflector.ModelLoaderRegistry = new ReflectorClass("net.minecraftforge.client.model.ModelLoaderRegistry", true);
        Reflector.ModelLoaderRegistry_textures = new ReflectorField(Reflector.ModelLoaderRegistry, "textures", true);
        Reflector.NotificationModUpdateScreen = new ReflectorClass("net.minecraftforge.client.gui.NotificationModUpdateScreen");
        Reflector.NotificationModUpdateScreen_init = new ReflectorMethod(Reflector.NotificationModUpdateScreen, "init");
        Reflector.RenderBlockOverlayEvent_OverlayType = new ReflectorClass("net.minecraftforge.client.event.RenderBlockOverlayEvent$OverlayType");
        Reflector.RenderBlockOverlayEvent_OverlayType_BLOCK = new ReflectorField(Reflector.RenderBlockOverlayEvent_OverlayType, "BLOCK");
        Reflector.RenderingRegistry = new ReflectorClass("net.minecraftforge.fml.client.registry.RenderingRegistry");
        Reflector.RenderingRegistry_loadEntityRenderers = new ReflectorMethod(Reflector.RenderingRegistry, "loadEntityRenderers", new Class[] { bzf.class, Map.class });
        Reflector.RenderItemInFrameEvent = new ReflectorClass("net.minecraftforge.client.event.RenderItemInFrameEvent");
        Reflector.RenderItemInFrameEvent_Constructor = new ReflectorConstructor(Reflector.RenderItemInFrameEvent, new Class[] { acb.class, bzv.class });
        Reflector.RenderLivingEvent_Pre = new ReflectorClass("net.minecraftforge.client.event.RenderLivingEvent$Pre");
        Reflector.RenderLivingEvent_Pre_Constructor = new ReflectorConstructor(Reflector.RenderLivingEvent_Pre, new Class[] { vp.class, caa.class, Float.TYPE, Double.TYPE, Double.TYPE, Double.TYPE });
        Reflector.RenderLivingEvent_Post = new ReflectorClass("net.minecraftforge.client.event.RenderLivingEvent$Post");
        Reflector.RenderLivingEvent_Post_Constructor = new ReflectorConstructor(Reflector.RenderLivingEvent_Post, new Class[] { vp.class, caa.class, Float.TYPE, Double.TYPE, Double.TYPE, Double.TYPE });
        Reflector.RenderLivingEvent_Specials_Pre = new ReflectorClass("net.minecraftforge.client.event.RenderLivingEvent$Specials$Pre");
        Reflector.RenderLivingEvent_Specials_Pre_Constructor = new ReflectorConstructor(Reflector.RenderLivingEvent_Specials_Pre, new Class[] { vp.class, caa.class, Double.TYPE, Double.TYPE, Double.TYPE });
        Reflector.RenderLivingEvent_Specials_Post = new ReflectorClass("net.minecraftforge.client.event.RenderLivingEvent$Specials$Post");
        Reflector.RenderLivingEvent_Specials_Post_Constructor = new ReflectorConstructor(Reflector.RenderLivingEvent_Specials_Post, new Class[] { vp.class, caa.class, Double.TYPE, Double.TYPE, Double.TYPE });
        Reflector.ScreenshotEvent = new ReflectorClass("net.minecraftforge.client.event.ScreenshotEvent");
        Reflector.ScreenshotEvent_getCancelMessage = new ReflectorMethod(Reflector.ScreenshotEvent, "getCancelMessage");
        Reflector.ScreenshotEvent_getScreenshotFile = new ReflectorMethod(Reflector.ScreenshotEvent, "getScreenshotFile");
        Reflector.ScreenshotEvent_getResultMessage = new ReflectorMethod(Reflector.ScreenshotEvent, "getResultMessage");
        Reflector.SplashScreen = new ReflectorClass("net.minecraftforge.fml.client.SplashProgress");
        Reflector.VanillaResourceType = new ReflectorClass("net.minecraftforge.client.resource.VanillaResourceType");
        Reflector.VanillaResourceType_TEXTURES = new ReflectorField(Reflector.VanillaResourceType, "TEXTURES");
        Reflector.WorldEvent_Load = new ReflectorClass("net.minecraftforge.event.world.WorldEvent$Load");
        Reflector.WorldEvent_Load_Constructor = new ReflectorConstructor(Reflector.WorldEvent_Load, new Class[] { amu.class });
        Reflector.logVanilla = logEntry("*** Reflector Vanilla ***");
        Reflector.ChunkProviderClient = new ReflectorClass(brx.class);
        Reflector.ChunkProviderClient_chunkMapping = new ReflectorField(Reflector.ChunkProviderClient, Long2ObjectMap.class);
        Reflector.EntityVillager = new ReflectorClass(ady.class);
        Reflector.EntityVillager_careerId = new ReflectorField(new FieldLocatorTypes(ady.class, new Class[0], Integer.TYPE, new Class[] { Integer.TYPE, Boolean.TYPE, Boolean.TYPE, uk.class }, "EntityVillager.careerId"));
        Reflector.EntityVillager_careerLevel = new ReflectorField(new FieldLocatorTypes(ady.class, new Class[] { Integer.TYPE }, Integer.TYPE, new Class[] { Boolean.TYPE, Boolean.TYPE, uk.class }, "EntityVillager.careerLevel"));
        Reflector.GuiBeacon = new ReflectorClass(bmi.class);
        Reflector.GuiBeacon_tileBeacon = new ReflectorField(Reflector.GuiBeacon, tv.class);
        Reflector.GuiBrewingStand = new ReflectorClass(bmk.class);
        Reflector.GuiBrewingStand_tileBrewingStand = new ReflectorField(Reflector.GuiBrewingStand, tv.class);
        Reflector.GuiChest = new ReflectorClass(bmm.class);
        Reflector.GuiChest_lowerChestInventory = new ReflectorField(Reflector.GuiChest, tv.class, 1);
        Reflector.GuiEnchantment = new ReflectorClass(bmt.class);
        Reflector.GuiEnchantment_nameable = new ReflectorField(Reflector.GuiEnchantment, ui.class);
        Reflector.GuiFurnace = new ReflectorClass(bmu.class);
        Reflector.GuiFurnace_tileFurnace = new ReflectorField(Reflector.GuiFurnace, tv.class);
        Reflector.GuiHopper = new ReflectorClass(bmv.class);
        Reflector.GuiHopper_hopperInventory = new ReflectorField(Reflector.GuiHopper, tv.class, 1);
        Reflector.GuiMainMenu = new ReflectorClass(blr.class);
        Reflector.GuiMainMenu_splashText = new ReflectorField(Reflector.GuiMainMenu, String.class);
        Reflector.GuiShulkerBox = new ReflectorClass(bna.class);
        Reflector.GuiShulkerBox_inventory = new ReflectorField(Reflector.GuiShulkerBox, tv.class);
        Reflector.ItemOverride = new ReflectorClass(bvz.class);
        Reflector.ItemOverride_mapResourceValues = new ReflectorField(Reflector.ItemOverride, Map.class);
        Reflector.LegacyV2Adapter = new ReflectorClass(ces.class);
        Reflector.LegacyV2Adapter_pack = new ReflectorField(Reflector.LegacyV2Adapter, cer.class);
        Reflector.Minecraft = new ReflectorClass(bib.class);
        Reflector.Minecraft_defaultResourcePack = new ReflectorField(Reflector.Minecraft, ceg.class);
        Reflector.Minecraft_actionKeyF3 = new ReflectorField(new FieldLocatorActionKeyF3());
        Reflector.ModelHumanoidHead = new ReflectorClass(bpw.class);
        Reflector.ModelHumanoidHead_head = new ReflectorField(Reflector.ModelHumanoidHead, brs.class);
        Reflector.ModelBat = new ReflectorClass(bpg.class);
        Reflector.ModelBat_ModelRenderers = new ReflectorFields(Reflector.ModelBat, brs.class, 6);
        Reflector.ModelBlaze = new ReflectorClass(bpi.class);
        Reflector.ModelBlaze_blazeHead = new ReflectorField(Reflector.ModelBlaze, brs.class);
        Reflector.ModelBlaze_blazeSticks = new ReflectorField(Reflector.ModelBlaze, brs[].class);
        Reflector.ModelDragon = new ReflectorClass(brn.class);
        Reflector.ModelDragon_ModelRenderers = new ReflectorFields(Reflector.ModelDragon, brs.class, 12);
        Reflector.ModelEnderCrystal = new ReflectorClass(bro.class);
        Reflector.ModelEnderCrystal_ModelRenderers = new ReflectorFields(Reflector.ModelEnderCrystal, brs.class, 3);
        Reflector.RenderEnderCrystal = new ReflectorClass(bzb.class);
        Reflector.RenderEnderCrystal_modelEnderCrystal = new ReflectorField(Reflector.RenderEnderCrystal, bqf.class, 0);
        Reflector.RenderEnderCrystal_modelEnderCrystalNoBase = new ReflectorField(Reflector.RenderEnderCrystal, bqf.class, 1);
        Reflector.ModelEnderMite = new ReflectorClass(bpr.class);
        Reflector.ModelEnderMite_bodyParts = new ReflectorField(Reflector.ModelEnderMite, brs[].class);
        Reflector.ModelEvokerFangs = new ReflectorClass(bps.class);
        Reflector.ModelEvokerFangs_ModelRenderers = new ReflectorFields(Reflector.ModelEvokerFangs, brs.class, 3);
        Reflector.ModelGhast = new ReflectorClass(bpt.class);
        Reflector.ModelGhast_body = new ReflectorField(Reflector.ModelGhast, brs.class);
        Reflector.ModelGhast_tentacles = new ReflectorField(Reflector.ModelGhast, brs[].class);
        Reflector.ModelGuardian = new ReflectorClass(bpu.class);
        Reflector.ModelGuardian_body = new ReflectorField(Reflector.ModelGuardian, brs.class, 0);
        Reflector.ModelGuardian_eye = new ReflectorField(Reflector.ModelGuardian, brs.class, 1);
        Reflector.ModelGuardian_spines = new ReflectorField(Reflector.ModelGuardian, brs[].class, 0);
        Reflector.ModelGuardian_tail = new ReflectorField(Reflector.ModelGuardian, brs[].class, 1);
        Reflector.ModelDragonHead = new ReflectorClass(brm.class);
        Reflector.ModelDragonHead_head = new ReflectorField(Reflector.ModelDragonHead, brs.class, 0);
        Reflector.ModelDragonHead_jaw = new ReflectorField(Reflector.ModelDragonHead, brs.class, 1);
        Reflector.ModelHorse = new ReflectorClass(bpv.class);
        Reflector.ModelHorse_ModelRenderers = new ReflectorFields(Reflector.ModelHorse, brs.class, 39);
        Reflector.RenderLeashKnot = new ReflectorClass(bzy.class);
        Reflector.RenderLeashKnot_leashKnotModel = new ReflectorField(Reflector.RenderLeashKnot, bqb.class);
        Reflector.ModelMagmaCube = new ReflectorClass(bqa.class);
        Reflector.ModelMagmaCube_core = new ReflectorField(Reflector.ModelMagmaCube, brs.class);
        Reflector.ModelMagmaCube_segments = new ReflectorField(Reflector.ModelMagmaCube, brs[].class);
        Reflector.ModelOcelot = new ReflectorClass(bqg.class);
        Reflector.ModelOcelot_ModelRenderers = new ReflectorFields(Reflector.ModelOcelot, brs.class, 8);
        Reflector.ModelParrot = new ReflectorClass(bqh.class);
        Reflector.ModelParrot_ModelRenderers = new ReflectorFields(Reflector.ModelParrot, brs.class, 11);
        Reflector.ModelRabbit = new ReflectorClass(bqn.class);
        Reflector.ModelRabbit_renderers = new ReflectorFields(Reflector.ModelRabbit, brs.class, 12);
        Reflector.ModelSilverfish = new ReflectorClass(bqu.class);
        Reflector.ModelSilverfish_bodyParts = new ReflectorField(Reflector.ModelSilverfish, brs[].class, 0);
        Reflector.ModelSilverfish_wingParts = new ReflectorField(Reflector.ModelSilverfish, brs[].class, 1);
        Reflector.ModelSlime = new ReflectorClass(bqy.class);
        Reflector.ModelSlime_ModelRenderers = new ReflectorFields(Reflector.ModelSlime, brs.class, 4);
        Reflector.ModelSquid = new ReflectorClass(brb.class);
        Reflector.ModelSquid_body = new ReflectorField(Reflector.ModelSquid, brs.class);
        Reflector.ModelSquid_tentacles = new ReflectorField(Reflector.ModelSquid, brs[].class);
        Reflector.ModelVex = new ReflectorClass(bre.class);
        Reflector.ModelVex_leftWing = new ReflectorField(Reflector.ModelVex, brs.class, 0);
        Reflector.ModelVex_rightWing = new ReflectorField(Reflector.ModelVex, brs.class, 1);
        Reflector.ModelWitch = new ReflectorClass(bri.class);
        Reflector.ModelWitch_mole = new ReflectorField(Reflector.ModelWitch, brs.class, 0);
        Reflector.ModelWitch_hat = new ReflectorField(Reflector.ModelWitch, brs.class, 1);
        Reflector.ModelWither = new ReflectorClass(brj.class);
        Reflector.ModelWither_bodyParts = new ReflectorField(Reflector.ModelWither, brs[].class, 0);
        Reflector.ModelWither_heads = new ReflectorField(Reflector.ModelWither, brs[].class, 1);
        Reflector.ModelWolf = new ReflectorClass(brk.class);
        Reflector.ModelWolf_tail = new ReflectorField(Reflector.ModelWolf, brs.class, 6);
        Reflector.ModelWolf_mane = new ReflectorField(Reflector.ModelWolf, brs.class, 7);
        Reflector.OptiFineClassTransformer = new ReflectorClass("optifine.OptiFineClassTransformer");
        Reflector.OptiFineClassTransformer_instance = new ReflectorField(Reflector.OptiFineClassTransformer, "instance");
        Reflector.OptiFineClassTransformer_getOptiFineResource = new ReflectorMethod(Reflector.OptiFineClassTransformer, "getOptiFineResource");
        Reflector.RenderBoat = new ReflectorClass(byt.class);
        Reflector.RenderBoat_modelBoat = new ReflectorField(Reflector.RenderBoat, bqf.class);
        Reflector.RenderEvokerFangs = new ReflectorClass(bzh.class);
        Reflector.RenderEvokerFangs_model = new ReflectorField(Reflector.RenderEvokerFangs, bps.class);
        Reflector.RenderMinecart = new ReflectorClass(cad.class);
        Reflector.RenderMinecart_modelMinecart = new ReflectorField(Reflector.RenderMinecart, bqf.class);
        Reflector.RenderShulkerBullet = new ReflectorClass(cap.class);
        Reflector.RenderShulkerBullet_model = new ReflectorField(Reflector.RenderShulkerBullet, bqr.class);
        Reflector.RenderWitherSkull = new ReflectorClass(cbl.class);
        Reflector.RenderWitherSkull_model = new ReflectorField(Reflector.RenderWitherSkull, bqv.class);
        Reflector.TileEntityBannerRenderer = new ReflectorClass(bwu.class);
        Reflector.TileEntityBannerRenderer_bannerModel = new ReflectorField(Reflector.TileEntityBannerRenderer, bpf.class);
        Reflector.TileEntityBedRenderer = new ReflectorClass(bww.class);
        Reflector.TileEntityBedRenderer_model = new ReflectorField(Reflector.TileEntityBedRenderer, bph.class);
        Reflector.TileEntityBeacon = new ReflectorClass(avh.class);
        Reflector.TileEntityBeacon_customName = new ReflectorField(Reflector.TileEntityBeacon, String.class);
        Reflector.TileEntityBrewingStand = new ReflectorClass(avk.class);
        Reflector.TileEntityBrewingStand_customName = new ReflectorField(Reflector.TileEntityBrewingStand, String.class);
        Reflector.TileEntityChestRenderer = new ReflectorClass(bwz.class);
        Reflector.TileEntityChestRenderer_simpleChest = new ReflectorField(Reflector.TileEntityChestRenderer, bpl.class, 0);
        Reflector.TileEntityChestRenderer_largeChest = new ReflectorField(Reflector.TileEntityChestRenderer, bpl.class, 1);
        Reflector.TileEntityEnchantmentTable = new ReflectorClass(avr.class);
        Reflector.TileEntityEnchantmentTable_customName = new ReflectorField(Reflector.TileEntityEnchantmentTable, String.class);
        Reflector.TileEntityEnchantmentTableRenderer = new ReflectorClass(bxa.class);
        Reflector.TileEntityEnchantmentTableRenderer_modelBook = new ReflectorField(Reflector.TileEntityEnchantmentTableRenderer, bpk.class);
        Reflector.TileEntityEnderChestRenderer = new ReflectorClass(bxb.class);
        Reflector.TileEntityEnderChestRenderer_modelChest = new ReflectorField(Reflector.TileEntityEnderChestRenderer, bpl.class);
        Reflector.TileEntityFurnace = new ReflectorClass(avu.class);
        Reflector.TileEntityFurnace_customName = new ReflectorField(Reflector.TileEntityFurnace, String.class);
        Reflector.TileEntityLockableLoot = new ReflectorClass(awa.class);
        Reflector.TileEntityLockableLoot_customName = new ReflectorField(Reflector.TileEntityLockableLoot, String.class);
        Reflector.TileEntityShulkerBoxRenderer = new ReflectorClass(bxe.class);
        Reflector.TileEntityShulkerBoxRenderer_model = new ReflectorField(Reflector.TileEntityShulkerBoxRenderer, bqs.class);
        Reflector.TileEntitySignRenderer = new ReflectorClass(bxf.class);
        Reflector.TileEntitySignRenderer_model = new ReflectorField(Reflector.TileEntitySignRenderer, bqt.class);
        Reflector.TileEntitySkullRenderer = new ReflectorClass(bxg.class);
        Reflector.TileEntitySkullRenderer_dragonHead = new ReflectorField(Reflector.TileEntitySkullRenderer, brm.class, 0);
        Reflector.TileEntitySkullRenderer_skeletonHead = new ReflectorField(Reflector.TileEntitySkullRenderer, bqv.class, 0);
        Reflector.TileEntitySkullRenderer_humanoidHead = new ReflectorField(Reflector.TileEntitySkullRenderer, bqv.class, 1);
    }
}

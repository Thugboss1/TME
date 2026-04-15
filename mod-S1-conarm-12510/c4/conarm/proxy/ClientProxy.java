// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.proxy;

import com.google.common.collect.Maps;
import net.minecraft.client.particle.Particle;
import c4.conarm.client.fx.ParticleSoul;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import slimeknights.tconstruct.tools.ToolClientEvents;
import net.minecraftforge.client.event.ModelBakeEvent;
import java.io.IOException;
import c4.conarm.ConstructsArmory;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.client.model.ModelHelper;
import slimeknights.tconstruct.library.client.CustomTextureCreator;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import c4.conarm.lib.utils.ConstructUtils;
import c4.conarm.common.armor.modifiers.ArmorModifiers;
import slimeknights.tconstruct.tools.TinkerModifiers;
import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.client.utils.ArmorModelUtils;
import c4.conarm.lib.armor.ArmorCore;
import slimeknights.tconstruct.common.ModelRegisterUtil;
import c4.conarm.lib.armor.ArmorPart;
import c4.conarm.lib.ArmoryRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import c4.conarm.common.ConstructsRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.entity.RenderManager;
import slimeknights.tconstruct.library.book.TinkerBook;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.client.renderer.entity.RenderArmorStand;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import c4.conarm.client.layers.LayerAccessories;
import net.minecraft.client.renderer.entity.RenderPlayer;
import c4.conarm.client.gui.PreviewPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.ArmoryRegistryClient;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import c4.conarm.client.events.ClientArmorEvents;
import c4.conarm.lib.book.ArmoryBook;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import c4.conarm.client.utils.ArmorModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class ClientProxy extends CommonProxy
{
    private static final ArmorModelLoader loader;
    private static final String LOCATION_ArmorForge = "conarm:armorforge";
    private static final String LOCATION_ArmorStation = "conarm:armorstation";
    private static final ModelResourceLocation locArmorForge;
    private static final ModelResourceLocation locArmorStation;
    private static final Random random;
    public static final Map<String, String> modifierCache;
    
    @Override
    public void preInit(final FMLPreInitializationEvent evt) {
        super.preInit(evt);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)ClientProxy.loader);
        ArmoryBook.init();
        ClientArmorEvents.init();
    }
    
    @Override
    public void init(final FMLInitializationEvent evt) {
        super.init(evt);
        ArmoryRegistryClient.registerArmorBuildInfo();
        MinecraftForge.EVENT_BUS.register((Object)new ClientArmorEvents());
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent evt) {
        super.postInit(evt);
        final Minecraft mc = Minecraft.func_71410_x();
        final RenderManager manager = mc.func_175598_ae();
        manager.field_78729_o.put(PreviewPlayer.class, new RenderPlayer(manager));
        final Map<String, RenderPlayer> renderPlayerMap = manager.getSkinMap();
        for (final RenderPlayer render : renderPlayerMap.values()) {
            render.func_177094_a((LayerRenderer)new LayerAccessories((RenderLivingBase<?>)render));
        }
        final RenderArmorStand renderer = manager.field_78729_o.get(EntityArmorStand.class);
        renderer.func_177094_a((LayerRenderer)new LayerAccessories((RenderLivingBase<?>)renderer));
        ArmoryBook.INSTANCE.fontRenderer = TinkerBook.INSTANCE.fontRenderer;
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent evt) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)ConstructsRegistry.armorForge), 0, ClientProxy.locArmorForge);
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)ConstructsRegistry.armorStation), 0, ClientProxy.locArmorStation);
        for (final ArmorPart armorPart : ArmoryRegistry.armorParts) {
            ModelRegisterUtil.registerPartModel((Item)armorPart);
        }
        for (final ArmorCore armor : ArmoryRegistry.armor) {
            ArmorModelUtils.registerArmorModel(armor);
        }
        for (final IModifier modifier : ArmoryRegistry.getAllArmorModifiers()) {
            if (modifier != TinkerModifiers.modCreative) {
                if (modifier == ArmorModifiers.modExtraTrait) {
                    continue;
                }
                ModelRegisterUtil.registerModifierModel(modifier, ConstructUtils.getResource("models/item/modifiers/" + modifier.getIdentifier()));
            }
        }
        ConstructsRegistry.initModels();
    }
    
    @SubscribeEvent
    public static void textureStitch(final TextureStitchEvent.Pre evt) {
        CustomTextureCreator.registerTexture(ConstructUtils.getResource("models/armor/armor_core"));
        CustomTextureCreator.registerTexture(ConstructUtils.getResource("models/armor/armor_plates"));
        CustomTextureCreator.registerTexture(ConstructUtils.getResource("models/armor/armor_trim"));
        CustomTextureCreator.registerTexture(ConstructUtils.getResource("models/armor/broken_armor_core"));
        try {
            final Map<String, String> textureEntries = ModelHelper.loadTexturesFromJson(ConstructUtils.getResource("models/model_modifiers"));
            for (final String s : textureEntries.keySet()) {
                final IModifier mod = TinkerRegistry.getModifier(s);
                if (mod != null && mod.hasTexturePerMaterial()) {
                    CustomTextureCreator.registerTexture(ConstructUtils.getResource(textureEntries.get(s)));
                }
                else {
                    Minecraft.func_71410_x().func_147117_R().func_174942_a(ConstructUtils.getResource(textureEntries.get(s)));
                }
            }
            ClientProxy.modifierCache.putAll(textureEntries);
        }
        catch (final IOException e) {
            ConstructsArmory.logger.error("Could not load model modifiers {}", (Object)"models/model_modifiers");
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void modelBake(final ModelBakeEvent evt) {
        ToolClientEvents.replaceTableModel(ClientProxy.locArmorForge, evt);
        ToolClientEvents.replaceTableModel(ClientProxy.locArmorStation, evt);
    }
    
    @Override
    public void generateParticle(final Entity entity) {
        if (entity instanceof EntityLivingBase && ClientProxy.random.nextInt(5) == 0) {
            final Particle soul = new ParticleSoul(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u + entity.field_70131_O / 1.25, entity.field_70161_v, (float)Math.sqrt(((EntityLivingBase)entity).func_110143_aJ()));
            soul.func_82338_g(0.35f);
            Minecraft.func_71410_x().field_71452_i.func_78873_a(soul);
        }
    }
    
    static {
        loader = new ArmorModelLoader();
        locArmorForge = new ModelResourceLocation("conarm:armorforge", "normal");
        locArmorStation = new ModelResourceLocation("conarm:armorstation", "normal");
        random = new Random();
        modifierCache = Maps.newHashMap();
    }
}

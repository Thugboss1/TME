// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.proxy;

import java.awt.Color;
import java.util.Collection;
import net.minecraft.potion.PotionUtils;
import WayofTime.bloodmagic.item.types.AlchemicVialType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.client.render.LayerBloodElytra;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import java.util.Map;
import WayofTime.bloodmagic.client.hud.Elements;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.item.Item;
import net.minecraft.client.Minecraft;
import WayofTime.bloodmagic.client.helper.ShaderHelper;
import WayofTime.bloodmagic.client.render.entity.CorruptedSpiderRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSpider;
import WayofTime.bloodmagic.client.render.entity.CorruptedChickenRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import WayofTime.bloodmagic.client.render.entity.CorruptedSheepRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import WayofTime.bloodmagic.client.render.entity.CorruptedZombieRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedZombie;
import WayofTime.bloodmagic.client.render.entity.MimicRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntityMimic;
import WayofTime.bloodmagic.client.render.entity.SentientSpecterRenderFactory;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import WayofTime.bloodmagic.client.render.entity.MeteorRenderFactory;
import WayofTime.bloodmagic.entity.projectile.EntityMeteor;
import WayofTime.bloodmagic.client.render.entity.BloodLightRenderFactory;
import WayofTime.bloodmagic.entity.projectile.EntityBloodLight;
import WayofTime.bloodmagic.client.render.entity.SentientArrowRenderFactory;
import WayofTime.bloodmagic.entity.projectile.EntitySentientArrow;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import WayofTime.bloodmagic.client.render.entity.SoulSnareRenderFactory;
import WayofTime.bloodmagic.entity.projectile.EntitySoulSnare;
import WayofTime.bloodmagic.client.key.KeyBindings;
import WayofTime.bloodmagic.client.render.block.RenderBloodTank;
import WayofTime.bloodmagic.tile.TileBloodTank;
import WayofTime.bloodmagic.client.render.block.RenderMimic;
import WayofTime.bloodmagic.tile.TileMimic;
import WayofTime.bloodmagic.client.render.block.RenderDemonCrucible;
import WayofTime.bloodmagic.tile.TileDemonCrucible;
import WayofTime.bloodmagic.client.render.block.RenderItemRoutingNode;
import WayofTime.bloodmagic.tile.routing.TileRoutingNode;
import WayofTime.bloodmagic.client.render.block.RenderAltar;
import WayofTime.bloodmagic.tile.TileAltar;
import WayofTime.bloodmagic.client.render.block.RenderAlchemyArray;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.animation.Event;
import net.minecraftforge.client.model.animation.AnimationTESR;
import WayofTime.bloodmagic.tile.TileInversionPillar;
import net.minecraftforge.client.model.obj.OBJLoader;
import WayofTime.bloodmagic.soul.DemonWillHolder;

public class ClientProxy extends CommonProxy
{
    public static DemonWillHolder currentAura;
    
    @Override
    public void preInit() {
        super.preInit();
        OBJLoader.INSTANCE.addDomain("bloodmagic");
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileInversionPillar.class, (TileEntitySpecialRenderer)new AnimationTESR<TileInversionPillar>() {
            public void handleEvents(final TileInversionPillar chest, final float time, final Iterable<Event> pastEvents) {
                chest.handleEvents(time, pastEvents);
            }
        });
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAlchemyArray.class, (TileEntitySpecialRenderer)new RenderAlchemyArray());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAltar.class, (TileEntitySpecialRenderer)new RenderAltar());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRoutingNode.class, (TileEntitySpecialRenderer)new RenderItemRoutingNode());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDemonCrucible.class, (TileEntitySpecialRenderer)new RenderDemonCrucible());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileMimic.class, (TileEntitySpecialRenderer)new RenderMimic());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileBloodTank.class, (TileEntitySpecialRenderer)new RenderBloodTank());
        for (final KeyBindings key : KeyBindings.values()) {
            key.getKey();
        }
    }
    
    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySoulSnare.class, (IRenderFactory)new SoulSnareRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySentientArrow.class, (IRenderFactory)new SentientArrowRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBloodLight.class, (IRenderFactory)new BloodLightRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMeteor.class, (IRenderFactory)new MeteorRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySentientSpecter.class, (IRenderFactory)new SentientSpecterRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMimic.class, (IRenderFactory)new MimicRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorruptedZombie.class, (IRenderFactory)new CorruptedZombieRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorruptedSheep.class, (IRenderFactory)new CorruptedSheepRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorruptedChicken.class, (IRenderFactory)new CorruptedChickenRenderFactory());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorruptedSpider.class, (IRenderFactory)new CorruptedSpiderRenderFactory());
        ShaderHelper.init();
    }
    
    @Override
    public void init() {
        super.init();
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            try {
                if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("color") && tintIndex == 1) {
                    return Color.decode(stack.func_77978_p().func_74779_i("color")).getRGB();
                }
            }
            catch (final NumberFormatException e) {
                return -1;
            }
            return -1;
        }, new Item[] { RegistrarBloodMagicItems.SIGIL_HOLDING });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex != 0 && tintIndex != 2) {
                return -1;
            }
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("empty")) {
                return -1;
            }
            return PotionUtils.func_185181_a((Collection)PotionUtils.func_185189_a(stack));
        }, new Item[] { RegistrarBloodMagicItems.POTION_FLASK });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            final int variant = stack.func_77960_j();
            return AlchemicVialType.getColourForLayer(variant, tintIndex);
        }, new Item[] { RegistrarBloodMagicItems.ALCHEMIC_VIAL });
        this.addElytraLayer();
    }
    
    @Override
    public void postInit() {
        super.postInit();
        Elements.registerElements();
    }
    
    private void addElytraLayer() {
        final RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
        try {
            final Map<String, RenderPlayer> skinMap = (Map<String, RenderPlayer>)ObfuscationReflectionHelper.getPrivateValue((Class)RenderManager.class, (Object)renderManager, new String[] { "skinMap", "field_178636_l" });
            skinMap.get("default").func_177094_a((LayerRenderer)new LayerBloodElytra(skinMap.get("default")));
            skinMap.get("slim").func_177094_a((LayerRenderer)new LayerBloodElytra(skinMap.get("slim")));
            BMLog.DEBUG.info("Elytra layer added", new Object[0]);
        }
        catch (final Exception e) {
            BMLog.DEBUG.error("Failed to set custom Elytra Layer for Elytra Living Armour Upgrade: {}", e.getMessage());
        }
    }
    
    @Override
    public IAnimationStateMachine load(final ResourceLocation location, final ImmutableMap<String, ITimeValue> parameters) {
        return ModelLoaderRegistry.loadASM(location, (ImmutableMap)parameters);
    }
    
    static {
        ClientProxy.currentAura = new DemonWillHolder();
    }
}

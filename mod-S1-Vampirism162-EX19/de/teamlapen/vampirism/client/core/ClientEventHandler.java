// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import de.teamlapen.vampirism.player.LevelAttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraftforge.client.event.FOVUpdateEvent;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import de.teamlapen.vampirism.client.model.blocks.BakedWeaponTableModel;
import de.teamlapen.vampirism.client.model.blocks.BakedAltarInspirationModel;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.collect.Lists;
import net.minecraft.util.registry.RegistrySimple;
import java.util.function.Function;
import net.minecraftforge.client.model.Attributes;
import de.teamlapen.vampirism.client.model.blocks.BakedBloodContainerModel;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.event.ModelBakeEvent;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import java.util.Iterator;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.client.gui.GuiButton;
import de.teamlapen.vampirism.client.gui.GuiSkills;
import net.minecraft.client.gui.inventory.GuiInventory;
import de.teamlapen.vampirism.config.Configs;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.GuiScreen;
import de.teamlapen.vampirism.client.gui.GuiSleepCoffin;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.client.gui.GuiSleepMP;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientEventHandler
{
    private static final int SKILLBUTTONID = 27496;
    private static final ResourceLocation INVENTORY_SKILLS;
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            final Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71441_e != null && mc.field_71441_e != null) {
                if ((mc.field_71462_r == null || mc.field_71462_r instanceof GuiSleepMP) && mc.field_71439_g.func_70608_bn()) {
                    final IBlockState state = mc.field_71439_g.func_130014_f_().func_180495_p(mc.field_71439_g.field_71081_bT);
                    if (state.func_177230_c().equals(ModBlocks.block_coffin)) {
                        mc.func_147108_a((GuiScreen)new GuiSleepCoffin());
                    }
                }
                else if (mc.field_71462_r != null && mc.field_71462_r instanceof GuiSleepCoffin && !mc.field_71439_g.func_70608_bn()) {
                    mc.func_147108_a((GuiScreen)null);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onActionPerformedPre(final GuiScreenEvent.ActionPerformedEvent.Post event) {
        if (Configs.gui_skill_button_enable && event.getGui() instanceof GuiInventory) {
            if (event.getButton().field_146127_k == 27496) {
                event.getGui().field_146297_k.func_147108_a((GuiScreen)new GuiSkills());
            }
            else if (event.getButton().field_146127_k == 10) {
                for (final GuiButton e : event.getButtonList()) {
                    if (e.field_146127_k == 27496) {
                        ((GuiButtonImage)e).func_191746_c(((GuiInventory)event.getGui()).getGuiLeft() + 125, event.getGui().field_146295_m / 2 - 22);
                        break;
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onInitGuiEventPost(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (Configs.gui_skill_button_enable && event.getGui() instanceof GuiInventory && FactionPlayerHandler.get((EntityPlayer)event.getGui().field_146297_k.field_71439_g).getCurrentFactionPlayer() != null) {
            final List<GuiButton> buttonList = event.getButtonList();
            final GuiButton button = (GuiButton)new GuiButtonImage(27496, ((GuiInventory)event.getGui()).getGuiLeft() + 125, event.getGui().field_146295_m / 2 - 22, 20, 18, 178, 0, 19, ClientEventHandler.INVENTORY_SKILLS);
            buttonList.add(button);
            event.setButtonList((List)buttonList);
        }
    }
    
    @SubscribeEvent
    public void onModelBakeEvent(final ModelBakeEvent event) {
        final IModel[] containerFluidModels = new IModel[14];
        try {
            for (int x = 0; x < 14; ++x) {
                containerFluidModels[x] = ModelLoaderRegistry.getModel(new ResourceLocation("vampirism:block/blood_container/fluid_" + (x + 1)));
            }
            final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)(location -> Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString()));
            for (final Map.Entry<String, Fluid> entry : FluidRegistry.getRegisteredFluids().entrySet()) {
                for (int x2 = 0; x2 < containerFluidModels.length; ++x2) {
                    final IModel retexturedModel = containerFluidModels[x2].retexture(new ImmutableMap.Builder().put((Object)"fluid", (Object)entry.getValue().getStill().toString()).build());
                    BakedBloodContainerModel.FLUID_MODELS[x2].put(entry.getKey(), retexturedModel.bake(retexturedModel.getDefaultState(), Attributes.DEFAULT_BAKED_FORMAT, (Function)textureGetter));
                }
            }
            final RegistrySimple<ModelResourceLocation, IBakedModel> registry = (RegistrySimple<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
            final ArrayList<ModelResourceLocation> modelLocations = Lists.newArrayList();
            for (final ModelResourceLocation modelLoc : registry.func_148742_b()) {
                if (modelLoc.func_110624_b().equals("vampirism") && modelLoc.func_110623_a().equals("blood_container")) {
                    modelLocations.add(modelLoc);
                }
            }
            for (final ModelResourceLocation loc : modelLocations) {
                final IBakedModel registeredModel = (IBakedModel)event.getModelRegistry().func_82594_a((Object)loc);
                final IBakedModel newModel = (IBakedModel)new BakedBloodContainerModel(registeredModel);
                event.getModelRegistry().func_82595_a((Object)loc, (Object)newModel);
            }
        }
        catch (final Exception e) {
            VampirismMod.log.e("ModelBake", e, "Failed to load fluid models for blood container", new Object[0]);
            return;
        }
        try {
            final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)(location -> Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString()));
            for (int x3 = 0; x3 < 10; ++x3) {
                final IModel model = ModelLoaderRegistry.getModel(new ResourceLocation("vampirism:block/altar_inspiration/blood" + (x3 + 1)));
                BakedAltarInspirationModel.FLUID_MODELS[x3] = model.bake(model.getDefaultState(), Attributes.DEFAULT_BAKED_FORMAT, (Function)textureGetter);
            }
            final RegistrySimple<ModelResourceLocation, IBakedModel> registry2 = (RegistrySimple<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
            final ArrayList<ModelResourceLocation> modelLocations2 = Lists.newArrayList();
            for (final ModelResourceLocation modelLoc2 : registry2.func_148742_b()) {
                if (modelLoc2.func_110624_b().equals("vampirism") && modelLoc2.func_110623_a().equals("altar_inspiration") && !modelLoc2.func_177518_c().equals("inventory")) {
                    modelLocations2.add(modelLoc2);
                }
            }
            for (final ModelResourceLocation loc2 : modelLocations2) {
                final IBakedModel registeredModel2 = (IBakedModel)event.getModelRegistry().func_82594_a((Object)loc2);
                final IBakedModel newModel2 = (IBakedModel)new BakedAltarInspirationModel(registeredModel2);
                event.getModelRegistry().func_82595_a((Object)loc2, (Object)newModel2);
            }
        }
        catch (final Exception e) {
            VampirismMod.log.e("ModelBake", e, "Failed to load fluid models for altar inspiration", new Object[0]);
        }
        try {
            final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)(location -> Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString()));
            for (int x3 = 0; x3 < 5; ++x3) {
                final IModel model = ModelLoaderRegistry.getModel(new ResourceLocation("vampirism:block/weapon_table/weapon_table_lava" + (x3 + 1)));
                BakedWeaponTableModel.FLUID_MODELS[x3] = model.bake(model.getDefaultState(), Attributes.DEFAULT_BAKED_FORMAT, (Function)textureGetter);
            }
            final RegistrySimple<ModelResourceLocation, IBakedModel> registry2 = (RegistrySimple<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
            final ArrayList<ModelResourceLocation> modelLocations2 = Lists.newArrayList();
            for (final ModelResourceLocation modelLoc2 : registry2.func_148742_b()) {
                if (modelLoc2.func_110624_b().equals("vampirism") && modelLoc2.func_110623_a().equals("weapon_table") && !modelLoc2.func_177518_c().equals("inventory")) {
                    modelLocations2.add(modelLoc2);
                }
            }
            for (final ModelResourceLocation loc2 : modelLocations2) {
                final IBakedModel registeredModel2 = (IBakedModel)event.getModelRegistry().func_82594_a((Object)loc2);
                final IBakedModel newModel2 = (IBakedModel)new BakedWeaponTableModel(registeredModel2);
                event.getModelRegistry().func_82595_a((Object)loc2, (Object)newModel2);
            }
        }
        catch (final Exception e) {
            VampirismMod.log.e("ModelBake", e, "Failed to load fluid models for weapon crafting table", new Object[0]);
        }
    }
    
    @SubscribeEvent
    public void onFovOffsetUpdate(final FOVUpdateEvent event) {
        if (Configs.disable_fov_changes && Helper.isVampire((Entity)event.getEntity())) {
            final IAttributeInstance speed = event.getEntity().func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111263_d);
            final AttributeModifier vampirespeed = speed.func_111127_a(LevelAttributeModifier.getUUID(SharedMonsterAttributes.field_111263_d));
            if (vampirespeed == null) {
                return;
            }
            event.setNewfov((float)(event.getFov() * ((vampirespeed.func_111164_d() + 1.0) * event.getEntity().field_71075_bZ.func_75094_b() + speed.func_111126_e()) / ((vampirespeed.func_111164_d() + 1.0) * (event.getEntity().field_71075_bZ.func_75094_b() + speed.func_111126_e()))));
        }
    }
    
    static {
        INVENTORY_SKILLS = new ResourceLocation("vampirism", "textures/gui/inventory_skills.png");
    }
}

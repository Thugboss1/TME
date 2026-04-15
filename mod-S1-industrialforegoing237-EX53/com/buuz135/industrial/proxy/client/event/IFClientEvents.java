// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.event;

import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderPlayerEvent;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.world.World;
import com.buuz135.industrial.item.infinity.ItemInfinityDrill;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.client.renderer.RenderGlobal;
import com.buuz135.industrial.proxy.block.Cuboid;
import net.minecraft.client.renderer.GlStateManager;
import com.buuz135.industrial.proxy.block.DistanceRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.client.model.IModel;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.proxy.client.model.ConveyorBlockModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Calendar;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import com.buuz135.industrial.proxy.FluidsRegistry;
import java.util.function.Consumer;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.registry.IFRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;

public class IFClientEvents
{
    @SubscribeEvent
    public void textureStich(final TextureStitchEvent.Pre pre) {
        pre.getMap().func_174942_a(new ResourceLocation("industrialforegoing", "blocks/catears"));
        for (final ConveyorUpgradeFactory factory : IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValuesCollection()) {
            factory.getTextures().forEach(pre.getMap()::func_174942_a);
        }
        pre.getMap().func_174942_a(FluidsRegistry.ORE_FLUID_RAW.getStill());
        pre.getMap().func_174942_a(FluidsRegistry.ORE_FLUID_RAW.getFlowing());
        pre.getMap().func_174942_a(FluidsRegistry.ORE_FLUID_FERMENTED.getStill());
        pre.getMap().func_174942_a(FluidsRegistry.ORE_FLUID_FERMENTED.getFlowing());
    }
    
    @SubscribeEvent
    public void modelBake(final ModelBakeEvent event) {
        final boolean isApril = Calendar.getInstance().get(2) == 3 && Calendar.getInstance().get(5) == 1;
        for (final ModelResourceLocation resourceLocation : event.getModelRegistry().func_148742_b()) {
            if (resourceLocation.func_110624_b().equals("industrialforegoing")) {
                if (resourceLocation.func_110623_a().contains("conveyor") && !resourceLocation.func_110623_a().contains("upgrade")) {
                    event.getModelRegistry().func_82595_a((Object)resourceLocation, (Object)new ConveyorBlockModel((IBakedModel)event.getModelRegistry().func_82594_a((Object)resourceLocation)));
                }
                if (!isApril || !CustomConfiguration.enableMultiblockEdition) {
                    continue;
                }
                try {
                    final IModel model = ModelLoaderRegistry.getModel((ResourceLocation)resourceLocation);
                    model.getDependencies().forEach(dep -> {
                        try {
                            ModelLoaderRegistry.getModel(dep).asVanillaModel().ifPresent(modelBlock -> {
                                if (modelBlock.field_178315_d != null) {
                                    if (modelBlock.field_178315_d.field_178317_b.equals(new ResourceLocation("industrialforegoing", "models/block/base_block").toString())) {
                                        try {
                                            ModelLoaderRegistry.getModel(new ResourceLocation("industrialforegoing", "block/base_block_multiblock")).asVanillaModel().ifPresent(modelBlockParent -> modelBlock.field_178315_d = modelBlockParent);
                                        }
                                        catch (final Exception e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    if (modelBlock.field_178315_d.field_178317_b.equals(new ResourceLocation("industrialforegoing", "models/block/base_block_multiblock").toString())) {
                                        event.getModelRegistry().func_82595_a((Object)resourceLocation, (Object)model.bake(model.getDefaultState(), DefaultVertexFormats.field_176600_a, ModelLoader.defaultTextureGetter()));
                                    }
                                }
                            });
                        }
                        catch (final Exception e3) {
                            e3.printStackTrace();
                        }
                        return;
                    });
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
        for (final ConveyorUpgradeFactory conveyorUpgradeFactory : GameRegistry.findRegistry((Class)ConveyorUpgradeFactory.class).getValuesCollection()) {
            for (final EnumFacing upgradeFacing : conveyorUpgradeFactory.getValidFacings()) {
                for (final EnumFacing conveyorFacing : BlockConveyor.FACING.func_177700_c()) {
                    try {
                        ModelLoaderRegistry.getModel(conveyorUpgradeFactory.getModel(upgradeFacing, conveyorFacing));
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void blockOverlayEvent(final DrawBlockHighlightEvent event) {
        final RayTraceResult hit = event.getTarget();
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK && hit instanceof DistanceRayTraceResult) {
            final BlockPos pos = event.getTarget().func_178782_a();
            event.setCanceled(true);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179132_a(false);
            final EntityPlayer player = event.getPlayer();
            x = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * event.getPartialTicks();
            y = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * event.getPartialTicks();
            z = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * event.getPartialTicks();
            RenderGlobal.func_189697_a(((Cuboid)((DistanceRayTraceResult)event.getTarget()).hitInfo).aabb().func_72317_d(-x, -y, -z).func_186670_a(pos).func_186662_g(0.002), 0.0f, 0.0f, 0.0f, 0.4f);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
        }
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK && event.getPlayer().func_184614_ca().func_77973_b().equals(ItemRegistry.itemInfinityDrill)) {
            event.setCanceled(true);
            final ItemStack hand = event.getPlayer().func_184614_ca();
            final ItemInfinityDrill.DrillTier tier = ItemRegistry.itemInfinityDrill.getSelectedDrillTier(hand);
            final World world = event.getPlayer().field_70170_p;
            final Pair<BlockPos, BlockPos> area = ItemRegistry.itemInfinityDrill.getArea(event.getTarget().func_178782_a(), event.getTarget().field_178784_b, tier, false);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179132_a(false);
            final EntityPlayer player2 = event.getPlayer();
            final double x2 = player2.field_70142_S + (player2.field_70165_t - player2.field_70142_S) * event.getPartialTicks();
            final double y2 = player2.field_70137_T + (player2.field_70163_u - player2.field_70137_T) * event.getPartialTicks();
            final double z2 = player2.field_70136_U + (player2.field_70161_v - player2.field_70136_U) * event.getPartialTicks();
            BlockPos.func_177980_a((BlockPos)area.getLeft(), (BlockPos)area.getRight()).forEach(blockPos -> {
                if (!world.func_175623_d(blockPos) && world.func_180495_p(blockPos).func_185887_b(world, blockPos) >= 0.0f && !(world.func_180495_p(blockPos).func_177230_c() instanceof IFluidBlock) && !(world.func_180495_p(blockPos).func_177230_c() instanceof BlockLiquid)) {
                    RenderGlobal.func_189697_a(world.func_180495_p(blockPos).func_177230_c().func_180640_a(world.func_180495_p(blockPos), world, blockPos).func_72317_d(-x, -y, -z).func_186662_g(0.001), 0.0f, 0.0f, 0.0f, 0.4f);
                }
                return;
            });
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
        }
    }
    
    @SubscribeEvent
    public void onRenderPre(final RenderPlayerEvent.Pre event) {
        if (event.getEntityPlayer().func_110124_au().equals(Minecraft.func_71410_x().field_71439_g.func_110124_au()) && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            return;
        }
        if (event.getEntityPlayer().func_184586_b(EnumHand.MAIN_HAND).func_77973_b().equals(ItemRegistry.itemInfinityDrill)) {
            event.getEntityPlayer().func_184598_c(EnumHand.MAIN_HAND);
        }
        else if (event.getEntityPlayer().func_184586_b(EnumHand.OFF_HAND).func_77973_b().equals(ItemRegistry.itemInfinityDrill)) {
            event.getEntityPlayer().func_184598_c(EnumHand.OFF_HAND);
        }
    }
}

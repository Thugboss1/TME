// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client;

import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemDye;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.entity.EntityList;
import com.buuz135.industrial.tile.misc.BlackHoleTankTile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.utils.FluidUtils;
import net.minecraftforge.fluids.FluidRegistry;
import com.buuz135.industrial.item.infinity.ItemInfinityDrill;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.book.IFManual;
import java.util.Map;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.block.Block;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.item.Item;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.buuz135.industrial.proxy.client.entity.RenderPinkSlime;
import com.buuz135.industrial.entity.EntityPinkSlime;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import com.buuz135.industrial.proxy.client.render.ContributorsCatEarsRender;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.TRSRTransformation;
import com.buuz135.industrial.proxy.client.event.IFTooltipEvent;
import com.buuz135.industrial.proxy.client.event.IFWorldRenderLastEvent;
import com.buuz135.industrial.proxy.client.event.IFClientEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.CommonProxy;

public class ClientProxy extends CommonProxy
{
    public static final ResourceLocation beacon;
    public static ResourceLocation GUI;
    public static IBakedModel ears_baked;
    public static IModel ears_model;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        OBJLoader.INSTANCE.addDomain("industrialforegoing");
        MinecraftForge.EVENT_BUS.register((Object)new IFClientEvents());
        MinecraftForge.EVENT_BUS.register((Object)new IFWorldRenderLastEvent());
        MinecraftForge.EVENT_BUS.register((Object)new IFTooltipEvent());
    }
    
    @Override
    public void init() {
        super.init();
        try {
            ClientProxy.ears_model = OBJLoader.INSTANCE.loadModel(new ResourceLocation("industrialforegoing", "models/block/catears.obj"));
            ClientProxy.ears_baked = ClientProxy.ears_model.bake((IModelState)TRSRTransformation.identity(), DefaultVertexFormats.field_176600_a, ModelLoader.defaultTextureGetter());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final RenderManager manager = Minecraft.func_71410_x().func_175598_ae();
        final Map<String, RenderPlayer> map = manager.getSkinMap();
        map.get("default").func_177094_a((LayerRenderer)new ContributorsCatEarsRender());
        map.get("slim").func_177094_a((LayerRenderer)new ContributorsCatEarsRender());
        manager.field_78729_o.put(EntityPinkSlime.class, new RenderPinkSlime(manager));
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(resourceManager -> FluidUtils.colorCache.clear());
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(resourceManager -> IFManual.buildManual());
        if (ItemRegistry.artificalDye != null) {
            Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> ItemDye.field_150922_c[EnumDyeColor.func_176764_b(stack.func_77960_j()).func_176767_b()], new Item[] { ItemRegistry.artificalDye });
        }
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex == 1) {
                return ItemDye.field_150922_c[EnumDyeColor.func_176764_b(stack.func_77960_j()).func_176767_b()];
            }
            return 16777215;
        }, new Item[] { (Item)BlockRegistry.blockConveyor.getItem() });
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, worldIn, pos, tintIndex) -> {
            if (tintIndex == 0) {
                final TileEntity entity = worldIn.func_175625_s(pos);
                if (entity instanceof TileEntityConveyor) {
                    return ItemDye.field_150922_c[((TileEntityConveyor)entity).getColor()];
                }
            }
            return 268435455;
        }, new Block[] { BlockRegistry.blockConveyor });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex == 1 || tintIndex == 2 || tintIndex == 3) {
                EntityList.EntityEggInfo info = null;
                if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("entity", 8)) {
                    final ResourceLocation id = new ResourceLocation(stack.func_77978_p().func_74779_i("entity"));
                    info = EntityList.field_75627_a.get(id);
                }
                return (info == null) ? 6513507 : ((tintIndex == 3) ? (BlockRegistry.mobDuplicatorBlock.blacklistedEntities.contains(info.field_75613_a.toString()) ? 14360602 : 6513507) : ((tintIndex == 1) ? info.field_75611_b : info.field_75612_c));
            }
            return 16777215;
        }, new Item[] { ItemRegistry.mobImprisonmentToolItem });
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, worldIn, pos, tintIndex) -> {
            if (tintIndex == 0 && worldIn.func_175625_s(pos) instanceof BlackHoleTankTile) {
                final BlackHoleTankTile tank = (BlackHoleTankTile)worldIn.func_175625_s(pos);
                if (tank != null && tank.getTank().getFluidAmount() > 0) {
                    final int color = FluidUtils.getFluidColor(tank.getTank().getFluid());
                    if (color != -1) {
                        return color;
                    }
                }
            }
            return 16777215;
        }, new Block[] { (Block)BlockRegistry.blackHoleTankBlock });
        Minecraft.func_71410_x().getItemColors().func_186731_a((stack, tintIndex) -> {
            if (tintIndex == 0 && stack.func_77942_o() && stack.func_77978_p().func_74764_b("FluidName") && FluidRegistry.isFluidRegistered(stack.func_77978_p().func_74779_i("FluidName"))) {
                final Fluid fluid = FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("FluidName"));
                final int color = FluidUtils.getFluidColor(fluid);
                if (color != -1) {
                    return color;
                }
            }
            return 16777215;
        }, new Block[] { (Block)BlockRegistry.blackHoleTankBlock });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex == 0) {
                return ((ItemInfinityDrill.DrillTier)ItemInfinityDrill.DrillTier.getTierBraquet(ItemRegistry.itemInfinityDrill.getPowerFromStack(stack)).getLeft()).getTextureColor();
            }
            return 16777215;
        }, new Item[] { ItemRegistry.itemInfinityDrill });
    }
    
    @Override
    public void postInit() {
        super.postInit();
        IFManual.buildManual();
    }
    
    static {
        beacon = new ResourceLocation("textures/entity/beacon_beam.png");
        ClientProxy.GUI = new ResourceLocation("industrialforegoing", "textures/gui/machines.png");
    }
}

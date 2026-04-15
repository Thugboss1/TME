// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client;

import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.tileentity.TileEntity;
import mekanism.generators.client.gui.GuiReactorLogicAdapter;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import mekanism.generators.client.gui.GuiReactorStats;
import mekanism.generators.client.gui.GuiReactorFuel;
import mekanism.generators.client.gui.GuiReactorHeat;
import mekanism.generators.client.gui.GuiReactorController;
import mekanism.generators.client.gui.GuiTurbineStats;
import mekanism.generators.client.gui.GuiIndustrialTurbine;
import mekanism.generators.client.gui.GuiWindGenerator;
import mekanism.generators.client.gui.GuiBioGenerator;
import mekanism.generators.client.gui.GuiGasGenerator;
import mekanism.generators.client.gui.GuiSolarGenerator;
import mekanism.generators.client.gui.GuiHeatGenerator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import mekanism.client.render.item.ItemLayerWrapper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import mekanism.client.render.MekanismRenderer;
import mekanism.generators.common.block.states.BlockStateReactor;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import mekanism.generators.client.render.item.RenderGeneratorItem;
import mekanism.generators.common.GeneratorsBlocks;
import net.minecraft.item.Item;
import mekanism.generators.common.GeneratorsItems;
import mekanism.generators.client.render.RenderWindGenerator;
import mekanism.generators.common.tile.TileEntityWindGenerator;
import mekanism.generators.common.tile.turbine.TileEntityTurbineVent;
import mekanism.generators.common.tile.turbine.TileEntityTurbineValve;
import mekanism.generators.client.render.RenderTurbineRotor;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import mekanism.generators.client.render.RenderIndustrialTurbine;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.generators.client.render.RenderSolarGenerator;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.generators.client.render.RenderReactor;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.generators.client.render.RenderHeatGenerator;
import mekanism.generators.common.tile.TileEntityHeatGenerator;
import mekanism.generators.client.render.RenderGasGenerator;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import mekanism.generators.client.render.RenderBioGenerator;
import mekanism.generators.common.tile.TileEntityBioGenerator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import mekanism.generators.client.render.RenderAdvancedSolarGenerator;
import mekanism.generators.common.tile.TileEntityAdvancedSolarGenerator;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.GeneratorsCommonProxy;

@SideOnly(Side.CLIENT)
public class GeneratorsClientProxy extends GeneratorsCommonProxy
{
    private static final IStateMapper generatorMapper;
    private static final IStateMapper reactorMapper;
    
    @Override
    public void registerTESRs() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityAdvancedSolarGenerator.class, (TileEntitySpecialRenderer)new RenderAdvancedSolarGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityBioGenerator.class, (TileEntitySpecialRenderer)new RenderBioGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityGasGenerator.class, (TileEntitySpecialRenderer)new RenderGasGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityHeatGenerator.class, (TileEntitySpecialRenderer)new RenderHeatGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityReactorController.class, (TileEntitySpecialRenderer)new RenderReactor());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntitySolarGenerator.class, (TileEntitySpecialRenderer)new RenderSolarGenerator());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTurbineCasing.class, (TileEntitySpecialRenderer)new RenderIndustrialTurbine());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTurbineRotor.class, (TileEntitySpecialRenderer)new RenderTurbineRotor());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTurbineValve.class, (TileEntitySpecialRenderer)new RenderIndustrialTurbine());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTurbineVent.class, (TileEntitySpecialRenderer)new RenderIndustrialTurbine());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityWindGenerator.class, (TileEntitySpecialRenderer)new RenderWindGenerator());
    }
    
    @Override
    public void registerItemRenders() {
        this.registerItemRender(GeneratorsItems.SolarPanel);
        this.registerItemRender((Item)GeneratorsItems.Hohlraum);
        this.registerItemRender(GeneratorsItems.TurbineBlade);
        Item.func_150898_a(GeneratorsBlocks.Generator).setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderGeneratorItem());
    }
    
    @Override
    public void registerBlockRenders() {
        ModelLoader.setCustomStateMapper(GeneratorsBlocks.Generator, GeneratorsClientProxy.generatorMapper);
        ModelLoader.setCustomStateMapper(GeneratorsBlocks.Reactor, GeneratorsClientProxy.reactorMapper);
        ModelLoader.setCustomStateMapper(GeneratorsBlocks.ReactorGlass, GeneratorsClientProxy.reactorMapper);
        for (final BlockStateGenerator.GeneratorType type : BlockStateGenerator.GeneratorType.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(type.blockType.getBlock()), type.meta, new ModelResourceLocation(new ResourceLocation("mekanismgenerators", type.func_176610_l()), "inventory"));
        }
        for (final BlockStateReactor.ReactorBlockType type2 : BlockStateReactor.ReactorBlockType.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(type2.blockType.getBlock()), type2.meta, new ModelResourceLocation(new ResourceLocation("mekanismgenerators", type2.func_176610_l()), "inventory"));
        }
    }
    
    public void registerItemRender(final Item item) {
        MekanismRenderer.registerItemRender("mekanismgenerators", item);
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.HEAT_GENERATOR);
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.SOLAR_GENERATOR);
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.BIO_GENERATOR);
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.WIND_GENERATOR);
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.GAS_GENERATOR);
        this.generatorModelBake(modelRegistry, BlockStateGenerator.GeneratorType.ADVANCED_SOLAR_GENERATOR);
    }
    
    private void generatorModelBake(final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry, final BlockStateGenerator.GeneratorType type) {
        final ModelResourceLocation modelResourceLocation = new ModelResourceLocation(new ResourceLocation("mekanismgenerators", type.func_176610_l()), "inventory");
        final ItemLayerWrapper itemLayerWrapper = new ItemLayerWrapper((IBakedModel)modelRegistry.func_82594_a((Object)modelResourceLocation));
        RenderGeneratorItem.modelMap.put(type, itemLayerWrapper);
        modelRegistry.func_82595_a((Object)modelResourceLocation, (Object)itemLayerWrapper);
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public GuiScreen getClientGui(final int ID, final EntityPlayer player, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                return (GuiScreen)new GuiHeatGenerator(player.field_71071_by, (TileEntityHeatGenerator)tileEntity);
            }
            case 1: {
                return (GuiScreen)new GuiSolarGenerator(player.field_71071_by, (TileEntitySolarGenerator)tileEntity);
            }
            case 3: {
                return (GuiScreen)new GuiGasGenerator(player.field_71071_by, (TileEntityGasGenerator)tileEntity);
            }
            case 4: {
                return (GuiScreen)new GuiBioGenerator(player.field_71071_by, (TileEntityBioGenerator)tileEntity);
            }
            case 5: {
                return (GuiScreen)new GuiWindGenerator(player.field_71071_by, (TileEntityWindGenerator)tileEntity);
            }
            case 6: {
                return (GuiScreen)new GuiIndustrialTurbine(player.field_71071_by, (TileEntityTurbineCasing)tileEntity);
            }
            case 7: {
                return (GuiScreen)new GuiTurbineStats(player.field_71071_by, (TileEntityTurbineCasing)tileEntity);
            }
            case 10: {
                return (GuiScreen)new GuiReactorController(player.field_71071_by, (TileEntityReactorController)tileEntity);
            }
            case 11: {
                return (GuiScreen)new GuiReactorHeat(player.field_71071_by, (TileEntityReactorController)tileEntity);
            }
            case 12: {
                return (GuiScreen)new GuiReactorFuel(player.field_71071_by, (TileEntityReactorController)tileEntity);
            }
            case 13: {
                return (GuiScreen)new GuiReactorStats(player.field_71071_by, (TileEntityReactorController)tileEntity);
            }
            case 15: {
                return (GuiScreen)new GuiReactorLogicAdapter(player.field_71071_by, (TileEntityReactorLogicAdapter)tileEntity);
            }
            default: {
                return null;
            }
        }
    }
    
    @SubscribeEvent
    public void onStitch(final TextureStitchEvent.Pre event) {
    }
    
    static {
        generatorMapper = (IStateMapper)new BlockStateGenerator.GeneratorBlockStateMapper();
        reactorMapper = (IStateMapper)new BlockStateReactor.ReactorBlockStateMapper();
    }
}

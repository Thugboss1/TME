// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.client.renderer.AugmentRenderer;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IUrnType;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningWeakPower;
import thecodex6824.thaumicaugmentation.api.block.property.IStarfieldGlassType;
import thecodex6824.thaumicaugmentation.api.block.property.ITABarsType;
import net.minecraft.block.BlockSlab;
import thecodex6824.thaumicaugmentation.api.block.property.ITASlabType;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpenedBlock;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import thecodex6824.thaumicaugmentation.api.block.property.ILightSourceBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation", value = { Side.CLIENT })
public final class ModelRegistryHandler
{
    private ModelRegistryHandler() {
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        OBJLoader.INSTANCE.addDomain("thaumicaugmentation");
        ModelLoader.setCustomStateMapper(TABlocks.TEMPORARY_LIGHT, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)ILightSourceBlock.LIGHT_LEVEL }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.ARCANE_DOOR_GREATWOOD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpenedBlock.WARD_OPENED }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.ARCANE_DOOR_SILVERWOOD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpenedBlock.WARD_OPENED }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.ARCANE_DOOR_THAUMIUM, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpenedBlock.WARD_OPENED }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.STONE, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)ITAStoneType.STONE_TYPE).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.SLAB, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)ITASlabType.SLAB_TYPE).func_178442_a(new IProperty[] { (IProperty)ITASlabType.DOUBLE }).func_178439_a("_slab").func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.SLAB_DOUBLE, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)ITASlabType.SLAB_TYPE).func_178442_a(new IProperty[] { (IProperty)ITASlabType.DOUBLE }).func_178442_a(new IProperty[] { (IProperty)BlockSlab.field_176554_a }).func_178439_a("_slab_double").func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.BARS, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)ITABarsType.BARS_TYPE).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.STARFIELD_GLASS, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)IStarfieldGlassType.GLASS_TYPE).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.WARDED_BUTTON_GREATWOOD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpeningWeakPower.WEAK_POWER }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.WARDED_BUTTON_SILVERWOOD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpeningWeakPower.WEAK_POWER }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.WARDED_BUTTON_ARCANE_STONE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)IWardOpeningWeakPower.WEAK_POWER }).func_178441_a());
        ModelLoader.setCustomStateMapper(TABlocks.URN, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)IUrnType.URN_TYPE).func_178441_a());
        for (final Block b : TABlocks.getAllBlocks()) {
            if (b instanceof IModelProvider) {
                ((IModelProvider)b).registerModels();
            }
        }
        for (final Item item : TAItems.getAllItems()) {
            if (item instanceof IModelProvider) {
                ((IModelProvider)item).registerModels();
            }
        }
        AugmentRenderer.loadModels();
    }
}

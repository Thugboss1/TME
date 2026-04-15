// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.tconstruct;

import slimeknights.tconstruct.library.fluid.FluidMolten;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import slimeknights.tconstruct.smeltery.block.BlockMolten;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.init.Items;
import arcaratus.bloodarsenal.client.mesh.FluidStateMapper;
import net.minecraft.item.Item;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.common.ModelRegisterUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import slimeknights.tconstruct.library.MaterialIntegration;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.modifiers.Modifier;
import arcaratus.bloodarsenal.compat.CompatibilityPlugin;
import arcaratus.bloodarsenal.compat.ICompatibilityPlugin;

@CompatibilityPlugin("tconstruct")
public class TConstructPlugin implements ICompatibilityPlugin
{
    public static final Modifier MODIFIER_SERRATED;
    public static final Modifier MODIFIER_SENTIENCE;
    public static final ITrait TRAIT_LIVING_1;
    public static final ITrait TRAIT_LIVING_2;
    public static final Material MATERIAL_BLOOD_INFUSED_WOOD;
    public static final Material MATERIAL_BLOOD_INFUSED_IRON;
    public static final Fluid FLUID_MOLTEN_BLOOD_INFUSED_IRON;
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        FluidRegistry.registerFluid(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON);
        registerMoltenBlock(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON);
        FluidRegistry.addBucketForFluid(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD.setCraftable(true);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON.setFluid(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON.setCastable(true).setCraftable(false);
        TinkerRegistry.addMaterial(TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD);
        TinkerRegistry.addMaterialStats(TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD, (IMaterialStats)new HeadMaterialStats(234, 5.0f, 3.6f, 1), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(1.4f, 32), (IMaterialStats)new ExtraMaterialStats(28) });
        TinkerRegistry.addMaterialStats(TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON, (IMaterialStats)new HeadMaterialStats(568, 7.3f, 4.9f, 2), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(1.7f, 72), (IMaterialStats)new ExtraMaterialStats(49) });
        final MaterialIntegration mi = new MaterialIntegration(TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON, TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON, "BloodInfusedIron").toolforge();
        TinkerRegistry.integrate(mi).preInit();
    }
    
    @Override
    public void postInit() {
        TConstructPlugin.MODIFIER_SERRATED.addItem(EnumBaseTypes.GLASS_SHARD.getStack(), 1, 1);
        TConstructPlugin.MODIFIER_SENTIENCE.addItem(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 3), 1, 1);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        TinkerRegistry.registerMelting(EnumBaseTypes.BLOOD_INFUSED_IRON_INGOT.getStack(), TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON, 144);
        TinkerRegistry.registerMelting(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_IRON_BLOCK, TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON, 1296);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD.addItem(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS, 144);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD.setRepresentativeItem(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON.addItem("ingotBloodInfusedIron", 1, 144);
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON.setRepresentativeItem(EnumBaseTypes.BLOOD_INFUSED_IRON_INGOT.getStack());
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        ModelRegisterUtil.registerModifierModel((IModifier)TConstructPlugin.MODIFIER_SERRATED, new ResourceLocation("bloodarsenal", "models/item/modifiers/serrated"));
        ModelRegisterUtil.registerModifierModel((IModifier)TConstructPlugin.MODIFIER_SENTIENCE, new ResourceLocation("bloodarsenal", "models/item/modifiers/sentience"));
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_WOOD.setRenderInfo((MaterialRenderInfo)new MaterialRenderInfo.MultiColor(7085586, 8003086, 9973274));
        TConstructPlugin.MATERIAL_BLOOD_INFUSED_IRON.setRenderInfo((MaterialRenderInfo)new MaterialRenderInfo.Metal(10165010, 0.0f, 0.1f, 0.0f));
        final Item fluidItem = Item.func_150898_a(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON.getBlock());
        final FluidStateMapper mapper = new FluidStateMapper(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON);
        if (fluidItem != Items.field_190931_a) {
            ModelBakery.registerItemVariants(fluidItem, new ResourceLocation[0]);
            ModelLoader.setCustomMeshDefinition(fluidItem, (ItemMeshDefinition)mapper);
        }
        ModelLoader.setCustomStateMapper(TConstructPlugin.FLUID_MOLTEN_BLOOD_INFUSED_IRON.getBlock(), (IStateMapper)mapper);
    }
    
    public static BlockMolten registerMoltenBlock(final Fluid fluid) {
        final BlockMolten block = new BlockMolten(fluid);
        block.func_149663_c("bloodarsenal." + fluid.getName());
        block.setRegistryName("bloodarsenal." + fluid.getName());
        final Item ib = (Item)new ItemBlock((Block)block).setRegistryName(block.getRegistryName());
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)ib);
        return block;
    }
    
    static {
        MODIFIER_SERRATED = (Modifier)new ModifierSerrated();
        MODIFIER_SENTIENCE = (Modifier)new ModifierSentience();
        TRAIT_LIVING_1 = (ITrait)new TraitLiving(1);
        TRAIT_LIVING_2 = (ITrait)new TraitLiving(2);
        MATERIAL_BLOOD_INFUSED_WOOD = new Material("blood_infused_wood", 6824728).addTrait(TConstructPlugin.TRAIT_LIVING_1);
        MATERIAL_BLOOD_INFUSED_IRON = new Material("blood_infused_iron", 13509910).addTrait(TConstructPlugin.TRAIT_LIVING_2);
        FLUID_MOLTEN_BLOOD_INFUSED_IRON = new FluidMolten("molten_blood_infused_iron", 10165010).setUnlocalizedName("bloodarsenal.molten_blood_infused_iron");
    }
}

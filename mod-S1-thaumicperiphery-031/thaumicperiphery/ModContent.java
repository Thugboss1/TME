// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery;

import thaumicperiphery.render.LayerExtraBaubles;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import thaumcraft.api.aspects.AspectEventProxy;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.AspectRegistryEvent;
import thaumicperiphery.compat.MysticalMechanicsCompat;
import thaumicperiphery.crafting.PhantomInkRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import thaumicperiphery.entities.EntityMagicArrow;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.registries.IForgeRegistry;
import thaumicperiphery.items.ItemBase;
import thaumicperiphery.items.ItemVisPhylactery;
import thaumicperiphery.items.ItemMagicQuiver;
import thaumicperiphery.items.ItemMalignantHeart;
import thaumicperiphery.items.ItemPauldronRepulsion;
import thaumicperiphery.items.ItemPauldron;
import thaumicperiphery.items.ItemCasterElementium;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thaumicperiphery.items.ItemCasterEmber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicperiphery")
@GameRegistry.ObjectHolder("thaumicperiphery")
public class ModContent
{
    public static final Item caster_ember;
    public static final Item caster_elementium;
    public static final Item pauldron;
    public static final Item pauldron_repulsion;
    public static final Item malignant_heart;
    public static final Item magic_quiver;
    public static final Item vis_phylactery;
    public static final Item gear_brass;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)event.getRegistry();
        if (Config.emberCaster) {
            registry.register((IForgeRegistryEntry)new ItemCasterEmber());
        }
        if (Config.manaCaster) {
            registry.register((IForgeRegistryEntry)new ItemCasterElementium());
        }
        registry.register((IForgeRegistryEntry)new ItemPauldron());
        registry.register((IForgeRegistryEntry)new ItemPauldronRepulsion());
        registry.register((IForgeRegistryEntry)new ItemMalignantHeart());
        registry.register((IForgeRegistryEntry)new ItemMagicQuiver());
        registry.register((IForgeRegistryEntry)new ItemVisPhylactery());
        if (ThaumicPeriphery.mysticalMechanicsLoaded) {
            registry.register((IForgeRegistryEntry)new ItemBase("gear_brass"));
        }
    }
    
    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        int id = 0;
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityMagicArrow.class).id(new ResourceLocation("thaumicperiphery", "magic_arrow"), id++).name("magic_arrow").tracker(64, 1, true).build());
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
        registry.register(new ShapedOreRecipe((ResourceLocation)null, new ItemStack(ModContent.pauldron), new Object[] { " PP", "PIL", "I B", 'P', "plateIron", 'I', "ingotIron", 'L', "leather", 'B', "ingotBrass" }).setRegistryName("thaumicperiphery", "pauldron"));
        if (ThaumicPeriphery.botaniaLoaded) {
            registry.register(new PhantomInkRecipe().setRegistryName("thaumicperiphery", "phantom_ink"));
        }
        if (ThaumicPeriphery.mysticalMechanicsLoaded) {
            MysticalMechanicsCompat.initRecipes(event);
        }
    }
    
    @SubscribeEvent
    public static void registerAspects(final AspectRegistryEvent event) {
        final AspectEventProxy registry = event.register;
        registry.registerComplexObjectTag(new ItemStack(ModContent.pauldron), new AspectList().add(Aspect.PROTECT, 10));
        registry.registerComplexObjectTag(new ItemStack(ModContent.pauldron_repulsion), new AspectList().add(Aspect.PROTECT, 15));
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        if (Config.emberCaster) {
            ModelLoader.setCustomModelResourceLocation(ModContent.caster_ember, 0, new ModelResourceLocation(ModContent.caster_ember.getRegistryName().toString()));
        }
        if (Config.manaCaster) {
            ModelLoader.setCustomModelResourceLocation(ModContent.caster_elementium, 0, new ModelResourceLocation(ModContent.caster_elementium.getRegistryName().toString()));
        }
        ModelLoader.setCustomModelResourceLocation(ModContent.pauldron, 0, new ModelResourceLocation(ModContent.pauldron.getRegistryName().toString()));
        ModelLoader.setCustomModelResourceLocation(ModContent.pauldron_repulsion, 0, new ModelResourceLocation(ModContent.pauldron_repulsion.getRegistryName().toString()));
        ModelLoader.setCustomModelResourceLocation(ModContent.malignant_heart, 0, new ModelResourceLocation(ModContent.malignant_heart.getRegistryName().toString()));
        ModelLoader.setCustomModelResourceLocation(ModContent.magic_quiver, 0, new ModelResourceLocation(ModContent.magic_quiver.getRegistryName().toString()));
        ModelLoader.setCustomModelResourceLocation(ModContent.vis_phylactery, 0, new ModelResourceLocation(ModContent.vis_phylactery.getRegistryName().toString()));
        if (ThaumicPeriphery.mysticalMechanicsLoaded) {
            ModelLoader.setCustomModelResourceLocation(ModContent.gear_brass, 0, new ModelResourceLocation(ModContent.gear_brass.getRegistryName().toString()));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onTextureStitch(final TextureStitchEvent.Pre event) {
        LayerExtraBaubles.visAmuletSprite = event.getMap().func_174942_a(new ResourceLocation("thaumicperiphery", "model/vis_amulet"));
    }
    
    static {
        caster_ember = null;
        caster_elementium = null;
        pauldron = null;
        pauldron_repulsion = null;
        malignant_heart = null;
        magic_quiver = null;
        vis_phylactery = null;
        gear_brass = null;
    }
}

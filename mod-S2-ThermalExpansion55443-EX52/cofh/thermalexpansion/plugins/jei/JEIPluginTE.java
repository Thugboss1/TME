// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.IModRegistry;
import cofh.thermalexpansion.plugins.jei.device.coolant.CoolantCategory;
import cofh.thermalexpansion.plugins.jei.device.factorizer.FactorizerRecipeCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.numismatic.NumismaticFuelCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.enervation.EnervationFuelCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.reactant.ReactantFuelCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.compression.CompressionFuelCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.magmatic.MagmaticFuelCategory;
import cofh.thermalexpansion.plugins.jei.dynamo.steam.SteamFuelCategory;
import cofh.thermalexpansion.plugins.jei.machine.extruder.ExtruderRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.precipitator.PrecipitatorRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.enchanter.EnchanterRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.brewer.BrewerRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.crafter.CrafterRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.centrifuge.CentrifugeRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.charger.ChargerRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.transposer.TransposerRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.refinery.RefineryRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.crucible.CrucibleRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.compactor.CompactorRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.insolator.InsolatorRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.smelter.SmelterRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.sawmill.SawmillRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.pulverizer.PulverizerRecipeCategory;
import cofh.thermalexpansion.plugins.jei.machine.furnace.FurnaceRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import cofh.thermalexpansion.plugins.jei.item.MorbSubtypeInterpreter;
import cofh.thermalexpansion.plugins.jei.item.FlorbSubtypeInterpreter;
import cofh.thermalexpansion.init.TEItems;
import cofh.thermalexpansion.block.storage.BlockStrongbox;
import cofh.thermalexpansion.block.storage.BlockCache;
import cofh.thermalexpansion.block.storage.BlockTank;
import cofh.thermalexpansion.block.storage.BlockCell;
import net.minecraft.item.Item;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIPluginTE implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IGuiHelper guiHelper;
    public static IJeiRuntime jeiRuntime;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.useNbtForSubtypes(new Item[] { (Item)BlockCell.itemBlock });
        subtypeRegistry.useNbtForSubtypes(new Item[] { (Item)BlockTank.itemBlock });
        subtypeRegistry.useNbtForSubtypes(new Item[] { (Item)BlockCache.itemBlock });
        subtypeRegistry.useNbtForSubtypes(new Item[] { (Item)BlockStrongbox.itemBlock });
        subtypeRegistry.registerSubtypeInterpreter((Item)TEItems.itemFlorb, (ISubtypeRegistry.ISubtypeInterpreter)FlorbSubtypeInterpreter.INSTANCE);
        subtypeRegistry.registerSubtypeInterpreter((Item)TEItems.itemMorb, (ISubtypeRegistry.ISubtypeInterpreter)MorbSubtypeInterpreter.INSTANCE);
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        JEIPluginTE.jeiHelpers = registry.getJeiHelpers();
        JEIPluginTE.guiHelper = JEIPluginTE.jeiHelpers.getGuiHelper();
        FurnaceRecipeCategory.register(registry);
        PulverizerRecipeCategory.register(registry);
        SawmillRecipeCategory.register(registry);
        SmelterRecipeCategory.register(registry);
        InsolatorRecipeCategory.register(registry);
        CompactorRecipeCategory.register(registry);
        CrucibleRecipeCategory.register(registry);
        RefineryRecipeCategory.register(registry);
        TransposerRecipeCategory.register(registry);
        ChargerRecipeCategory.register(registry);
        CentrifugeRecipeCategory.register(registry);
        CrafterRecipeCategory.register(registry);
        BrewerRecipeCategory.register(registry);
        EnchanterRecipeCategory.register(registry);
        PrecipitatorRecipeCategory.register(registry);
        ExtruderRecipeCategory.register(registry);
        SteamFuelCategory.register(registry);
        MagmaticFuelCategory.register(registry);
        CompressionFuelCategory.register(registry);
        ReactantFuelCategory.register(registry);
        EnervationFuelCategory.register(registry);
        NumismaticFuelCategory.register(registry);
        FactorizerRecipeCategory.register(registry);
        CoolantCategory.register(registry);
    }
    
    public void register(final IModRegistry registry) {
        JEIPluginTE.jeiHelpers = registry.getJeiHelpers();
        JEIPluginTE.guiHelper = JEIPluginTE.jeiHelpers.getGuiHelper();
        FurnaceRecipeCategory.initialize(registry);
        PulverizerRecipeCategory.initialize(registry);
        SawmillRecipeCategory.initialize(registry);
        SmelterRecipeCategory.initialize(registry);
        InsolatorRecipeCategory.initialize(registry);
        CompactorRecipeCategory.initialize(registry);
        CrucibleRecipeCategory.initialize(registry);
        RefineryRecipeCategory.initialize(registry);
        TransposerRecipeCategory.initialize(registry);
        ChargerRecipeCategory.initialize(registry);
        CentrifugeRecipeCategory.initialize(registry);
        CrafterRecipeCategory.initialize(registry);
        BrewerRecipeCategory.initialize(registry);
        EnchanterRecipeCategory.initialize(registry);
        PrecipitatorRecipeCategory.initialize(registry);
        ExtruderRecipeCategory.initialize(registry);
        SteamFuelCategory.initialize(registry);
        MagmaticFuelCategory.initialize(registry);
        CompressionFuelCategory.initialize(registry);
        ReactantFuelCategory.initialize(registry);
        EnervationFuelCategory.initialize(registry);
        NumismaticFuelCategory.initialize(registry);
        FactorizerRecipeCategory.initialize(registry);
        CoolantCategory.initialize(registry);
        Descriptions.register(registry);
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        JEIPluginTE.jeiRuntime = jeiRuntime;
    }
    
    public static void drawFluid(final int x, final int y, final FluidStack fluid, final int width, final int height) {
        if (fluid == null) {
            return;
        }
        GL11.glPushMatrix();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.setBlockTextureSheet();
        final int color = fluid.getFluid().getColor(fluid);
        RenderHelper.setGLColorFromInt(color);
        drawTiledTexture(x, y, RenderHelper.getTexture(fluid.getFluid().getStill(fluid)), width, height);
        GL11.glPopMatrix();
    }
    
    public static void drawTiledTexture(final int x, final int y, final TextureAtlasSprite icon, final int width, final int height) {
        for (int i = 0; i < width; i += 16) {
            for (int j = 0; j < height; j += 16) {
                final int drawWidth = Math.min(width - i, 16);
                final int drawHeight = Math.min(height - j, 16);
                drawScaledTexturedModelRectFromIcon(x + i, y + j, icon, drawWidth, drawHeight);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void drawScaledTexturedModelRectFromIcon(final int x, final int y, final TextureAtlasSprite icon, final int width, final int height) {
        if (icon == null) {
            return;
        }
        final double minU = icon.func_94209_e();
        final double maxU = icon.func_94212_f();
        final double minV = icon.func_94206_g();
        final double maxV = icon.func_94210_h();
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), 0.0).func_187315_a(minU, minV + (maxV - minV) * height / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a(minU + (maxU - minU) * width / 16.0, minV + (maxV - minV) * height / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, 0.0).func_187315_a(minU + (maxU - minU) * width / 16.0, minV).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a(minU, minV).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.proxy;

import thaumcraft.common.items.casters.ItemFocus;
import thaumcraft.common.items.casters.ItemCaster;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.color.IItemColor;
import thaumicperiphery.ModContent;
import net.minecraft.item.Item;
import thaumicperiphery.Config;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.Map;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import thaumicperiphery.render.LayerExtraBaubles;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import thaumicperiphery.render.RenderMagicArrow;
import thaumicperiphery.entities.EntityMagicArrow;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMagicArrow.class, (IRenderFactory)new RenderMagicArrow.Factory());
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        this.registerColorHandlers();
        final Map<String, RenderPlayer> skinMap = Minecraft.func_71410_x().func_175598_ae().getSkinMap();
        RenderPlayer render = skinMap.get("default");
        render.func_177094_a((LayerRenderer)new LayerExtraBaubles(render));
        render = skinMap.get("slim");
        render.func_177094_a((LayerRenderer)new LayerExtraBaubles(render));
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    protected void registerColorHandlers() {
        final IItemColor itemCasterColorHandler = (stack, tintIndex) -> {
            final ItemCaster item = (ItemCaster)stack.func_77973_b();
            final ItemFocus focus = item.getFocus(stack);
            return (tintIndex > 0 && focus != null) ? focus.getFocusColor(item.getFocusStack(stack)) : -1;
        };
        if (Config.emberCaster) {
            Minecraft.func_71410_x().getItemColors().func_186730_a(itemCasterColorHandler, new Item[] { ModContent.caster_ember });
        }
        if (Config.manaCaster) {
            Minecraft.func_71410_x().getItemColors().func_186730_a(itemCasterColorHandler, new Item[] { ModContent.caster_elementium });
        }
    }
}

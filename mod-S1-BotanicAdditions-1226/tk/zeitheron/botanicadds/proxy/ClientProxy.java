// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.proxy;

import vazkii.botania.common.Botania;
import java.awt.Color;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.FontRenderer;
import tk.zeitheron.botanicadds.items.ItemTerraProtector;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.profiler.Profiler;
import tk.zeitheron.botanicadds.blocks.tiles.TileElvenAltar;
import tk.zeitheron.botanicadds.IHUDRenderable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import vazkii.botania.api.BotaniaAPIClient;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import tk.zeitheron.botanicadds.flowers.base.Flower;
import vazkii.botania.api.subtile.SubTileEntity;
import tk.zeitheron.botanicadds.BotanicAdditions;
import net.minecraftforge.client.event.ModelRegistryEvent;
import tk.zeitheron.botanicadds.init.ItemsBA;
import net.minecraft.item.Item;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import tk.zeitheron.botanicadds.init.BlocksBA;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class ClientProxy extends CommonProxy
{
    public static TextureAtlasSprite terraCatalystOverlay;
    
    @Override
    public void preInit() {
        ModelLoader.setCustomStateMapper((Block)BlocksBA.DREAMING_POOL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.COLOR }).func_178441_a());
        super.preInit();
    }
    
    @Override
    public void init() {
        Minecraft.func_71410_x().getItemColors().func_186730_a((s, t) -> Color.HSBtoRGB(Botania.proxy.getWorldElapsedTicks() * 2L % 360L / 360.0f, 0.25f, 1.0f), new Item[] { ItemsBA.GAIA_SHARD });
        super.init();
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent evt) {
        for (final Class<? extends SubTileEntity> cl : BotanicAdditions.flowers) {
            final Flower fl = cl.getDeclaredAnnotation(Flower.class);
            BotaniaAPIClient.registerSubtileModel((Class)cl, new ModelResourceLocation("botanicadds:" + fl.value()));
        }
    }
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent.Pre evt) {
        ClientProxy.terraCatalystOverlay = forName(evt.getMap(), "terra_catalyst_overlay", "blocks");
    }
    
    public static TextureAtlasSprite forName(final TextureMap ir, final String name, final String dir) {
        return ir.func_174942_a(new ResourceLocation("botanicadds", dir + "/" + name));
    }
    
    @SubscribeEvent
    public void onDrawScreenPost(final RenderGameOverlayEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Profiler profiler = mc.field_71424_I;
        final ItemStack main = mc.field_71439_g.func_184614_ca();
        final ItemStack offhand = mc.field_71439_g.func_184592_cb();
        if (event.getType() == RenderGameOverlayEvent.ElementType.ALL) {
            profiler.func_76320_a("botanicadditions-hud");
            final RayTraceResult pos = mc.field_71476_x;
            if (pos != null) {
                final IBlockState state = (pos.field_72313_a == RayTraceResult.Type.BLOCK) ? mc.field_71441_e.func_180495_p(pos.func_178782_a()) : null;
                final Block block = (state == null) ? null : state.func_177230_c();
                final TileEntity tile = (pos.field_72313_a == RayTraceResult.Type.BLOCK) ? mc.field_71441_e.func_175625_s(pos.func_178782_a()) : null;
                if (tile instanceof IHUDRenderable) {
                    ((IHUDRenderable)tile).renderHUDPlz(mc, event.getResolution());
                }
                if (tile != null && tile instanceof TileElvenAltar) {
                    ((TileElvenAltar)tile).renderHUD(mc, event.getResolution());
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onToolTipRender(final RenderTooltipEvent.PostText evt) {
        if (evt.getStack().func_190926_b()) {
            return;
        }
        final ItemStack stack = evt.getStack();
        final Minecraft mc = Minecraft.func_71410_x();
        final int width = evt.getWidth();
        final int height = 3;
        final int tooltipX = evt.getX();
        final int tooltipY = evt.getY() - 4;
        final FontRenderer font = evt.getFontRenderer();
        if (stack.func_77973_b() instanceof ItemTerraProtector) {
            final NBTTagCompound shield = stack.func_179543_a("Shield");
            if (shield != null) {
                final float charge = shield.func_74762_e("Charge") / 100000.0f;
                final float defense = shield.func_74762_e("Defense") / 100.0f;
                final float heat = shield.func_74762_e("Heat") / 1000.0f;
                drawManaBar(stack, charge, tooltipX, tooltipY, width, height, 0.528f);
                drawManaBar(stack, defense, tooltipX, tooltipY - height - 1, width, height, defense / 4.0f);
                drawManaBar(stack, heat, tooltipX, tooltipY - height * 2 - 2, width, height, 0.75f);
            }
        }
    }
    
    private static void drawManaBar(final ItemStack stack, final float fraction, final int mouseX, final int mouseY, final int width, final int height, final float hue) {
        final int manaBarWidth = (int)Math.ceil(width * fraction);
        GlStateManager.func_179097_i();
        Gui.func_73734_a(mouseX - 1, mouseY - height - 1, mouseX + width + 1, mouseY, -16777216);
        Gui.func_73734_a(mouseX, mouseY - height, mouseX + manaBarWidth, mouseY, Color.HSBtoRGB(hue, ((float)Math.sin((ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks) * 0.2) + 1.0f) * 0.1f + 0.6f, 1.0f));
        Gui.func_73734_a(mouseX + manaBarWidth, mouseY - height, mouseX + width, mouseY, -11184811);
    }
}

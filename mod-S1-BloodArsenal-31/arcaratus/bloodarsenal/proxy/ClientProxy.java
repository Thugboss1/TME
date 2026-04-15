// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.proxy;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import arcaratus.bloodarsenal.client.mesh.FluidStateMapper;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import arcaratus.bloodarsenal.client.hud.BloodArsenalElements;
import arcaratus.bloodarsenal.client.render.entity.RenderWarpBlade;
import arcaratus.bloodarsenal.entity.projectile.EntityWarpBlade;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import arcaratus.bloodarsenal.client.render.entity.RenderSentientTool;
import arcaratus.bloodarsenal.entity.projectile.EntitySummonedTool;
import arcaratus.bloodarsenal.util.handler.ClientHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import arcaratus.bloodarsenal.client.render.block.RenderStasisPlate;
import arcaratus.bloodarsenal.tile.TileStasisPlate;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit() {
        super.preInit();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStasisPlate.class, (TileEntitySpecialRenderer)new RenderStasisPlate());
        MinecraftForge.EVENT_BUS.register((Object)new ClientHandler());
    }
    
    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySummonedTool.class, RenderSentientTool::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityWarpBlade.class, RenderWarpBlade::new);
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        BloodArsenalElements.registerElements();
    }
    
    @Override
    public IAnimationStateMachine load(final ResourceLocation location, final ImmutableMap<String, ITimeValue> parameters) {
        return ModelLoaderRegistry.loadASM(location, (ImmutableMap)parameters);
    }
    
    @Override
    public void registerFluidModels(final Fluid fluid) {
        if (fluid == null) {
            return;
        }
        final Block block = fluid.getBlock();
        if (block != null) {
            final Item item = Item.func_150898_a(block);
            final FluidStateMapper mapper = new FluidStateMapper(fluid);
            if (item != null) {
                ModelLoader.registerItemVariants(item, new ResourceLocation[0]);
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)mapper);
            }
            ModelLoader.setCustomStateMapper(block, (IStateMapper)mapper);
        }
    }
}

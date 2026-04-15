// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.fml.client.FMLClientHandler;
import pl.asie.foamfix.client.FoamFixModelRegistryDuplicateWipe;
import pl.asie.foamfix.common.WorldNuller;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import pl.asie.foamfix.client.FoamFixDynamicItemModels;
import net.minecraftforge.common.MinecraftForge;
import pl.asie.foamfix.shared.FoamFixShared;
import pl.asie.foamfix.client.FoamFixModelDeduplicate;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import pl.asie.foamfix.client.ModelLoaderCleanup;
import net.minecraft.client.renderer.block.model.IBakedModel;
import pl.asie.foamfix.client.Deduplicator;

public class ProxyClient extends ProxyCommon
{
    public static Deduplicator deduplicator;
    public static int bakingStage;
    public static final IBakedModel DUMMY_MODEL;
    private ModelLoaderCleanup cleanup;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onModelRegistry(final ModelRegistryEvent event) {
        ProxyClient.bakingStage = 0;
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onModelBake(final ModelBakeEvent event) {
        ProxyClient.bakingStage = 1;
        FoamFixModelDeduplicate.INSTANCE.onModelBake(event);
    }
    
    @Override
    public void preInit() {
        super.preInit();
        if (FoamFixShared.isCoremod) {
            try {
                MinecraftForge.EVENT_BUS.register((Object)Class.forName("pl.asie.foamfix.coremod.VertexLighterOverrideHandler").newInstance());
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (!FoamFixShared.config.geDeduplicate) {
            ProxyClient.deduplicator = null;
        }
        if (FoamFixShared.config.clDynamicItemModels) {
            FoamFixDynamicItemModels.register();
        }
        if (FoamFixShared.config.clModelLoaderCleanup) {
            this.cleanup = new ModelLoaderCleanup();
            MinecraftForge.EVENT_BUS.register((Object)this.cleanup);
        }
        this.updateFasterAnimationFlag();
    }
    
    @Override
    public void updateFasterAnimationFlag() {
        if (FoamFixShared.config.txFasterAnimation > 0) {
            final ContextCapabilities caps = GLContext.getCapabilities();
            final boolean copyImageSupported = caps.OpenGL43 || caps.GL_ARB_copy_image;
            if (!copyImageSupported) {
                if (FoamFixShared.config.txFasterAnimation == 2) {
                    FoamFix.logger.warn("Fast animated textures require OpenGL 4.3 or ARB_copy_image extension, which were not detected. Using original slow path.");
                }
                FoamFix.shouldFasterAnimation = false;
            }
            else {
                final String vendor = GL11.glGetString(7936);
                if (FoamFixShared.config.txFasterAnimation == 2) {
                    FoamFix.logger.info("Using fast animated textures.");
                    FoamFix.shouldFasterAnimation = true;
                }
                else {
                    FoamFix.shouldFasterAnimation = false;
                }
            }
        }
    }
    
    @Override
    public void init() {
        super.init();
        if (FoamFixShared.config.gbNotifyNonUnloadedWorlds) {
            WorldNuller.initClient();
        }
        if (FoamFixShared.config.clCleanRedundantModelRegistry) {
            MinecraftForge.EVENT_BUS.register((Object)new FoamFixModelRegistryDuplicateWipe());
        }
        if (this.cleanup != null) {
            this.cleanup.tick();
        }
    }
    
    @Override
    public void postInit() {
        super.postInit();
    }
    
    @Override
    public void refreshResources() {
        FMLClientHandler.instance().scheduleResourcesRefresh(type -> true);
    }
    
    static {
        ProxyClient.deduplicator = new Deduplicator();
        ProxyClient.bakingStage = 0;
        DUMMY_MODEL = (IBakedModel)new IBakedModel() {
            private final ItemOverrideList itemOverrideList = ItemOverrideList.field_188022_a;
            
            public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
                return (List<BakedQuad>)ImmutableList.of();
            }
            
            public boolean func_177555_b() {
                return false;
            }
            
            public boolean func_177556_c() {
                return false;
            }
            
            public boolean func_188618_c() {
                return false;
            }
            
            public TextureAtlasSprite func_177554_e() {
                return Minecraft.func_71410_x().func_147117_R().getTextureExtry(TextureMap.field_174945_f.toString());
            }
            
            public ItemOverrideList func_188617_f() {
                return this.itemOverrideList;
            }
        };
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.proxy;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.lang.reflect.Field;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.client.renderer.RenderItem;
import codechicken.lib.configuration.ConfigTag;
import codechicken.lib.CodeChickenLib;
import net.minecraft.client.renderer.entity.RenderManager;
import codechicken.lib.render.item.entity.WrappedEntityItemRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.Minecraft;
import codechicken.lib.internal.ModDescriptionEnhancer;
import codechicken.lib.render.item.CCRenderItem;
import codechicken.lib.render.block.BlockRenderingRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraft.command.ICommand;
import codechicken.lib.internal.command.client.CCLClientCommand;
import net.minecraftforge.client.ClientCommandHandler;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.internal.network.ClientPacketHandler;
import codechicken.lib.internal.network.PacketDispatcher;
import codechicken.lib.model.loader.bakery.CCBakeryModelLoader;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import codechicken.lib.model.loader.cube.CCCubeLoader;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.render.item.map.MapRenderRegistry;
import codechicken.lib.texture.TextureUtils;
import net.minecraftforge.common.MinecraftForge;
import codechicken.lib.render.CCRenderEventHandler;
import codechicken.lib.model.bakery.ModelBakery;
import codechicken.lib.model.loader.blockstate.CCBlockStateLoader;
import codechicken.lib.render.particle.CustomParticleHandler;
import codechicken.lib.render.OpenGLUtils;

public class ProxyClient extends Proxy
{
    private static boolean hasSanitized;
    public static boolean catchBlockRenderExceptions;
    public static boolean catchItemRenderExceptions;
    public static boolean attemptRecoveryOnItemRenderException;
    public static boolean messagePlayerOnRenderExceptionCaught;
    
    @Override
    public void preInit() {
        super.preInit();
        OpenGLUtils.loadCaps();
        CustomParticleHandler.init();
        CCBlockStateLoader.initialize();
        ModelBakery.init();
        CCRenderEventHandler.init();
        MinecraftForge.EVENT_BUS.register((Object)new TextureUtils());
        MinecraftForge.EVENT_BUS.register((Object)new MapRenderRegistry());
        MinecraftForge.EVENT_BUS.register((Object)new ModelRegistryHelper());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)CCCubeLoader.INSTANCE);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)CCBakeryModelLoader.INSTANCE);
        PacketCustom.assignHandler(PacketDispatcher.NET_CHANNEL, new ClientPacketHandler());
        ClientCommandHandler.instance.func_71560_a((ICommand)new CCLClientCommand());
        RenderingRegistry.registerEntityRenderingHandler((Class)DummyEntity.class, manager -> {
            sanitizeEntityRenderers(manager);
            return new Render<DummyEntity>(manager) {
                protected ResourceLocation getEntityTexture(final DummyEntity entity) {
                    return null;
                }
            };
        });
    }
    
    @Override
    public void init() {
        super.init();
        BlockRenderingRegistry.init();
        CCRenderItem.init();
        ModDescriptionEnhancer.init();
    }
    
    @Override
    public void postInit() {
        super.postInit();
        final RenderManager manager = Minecraft.func_71410_x().func_175598_ae();
        final Render<EntityItem> render = (Render<EntityItem>)manager.field_78729_o.get(EntityItem.class);
        if (render == null) {
            throw new RuntimeException("EntityItem does not have a Render bound... This is likely a bug..");
        }
        manager.field_78729_o.put(EntityItem.class, new WrappedEntityItemRenderer(manager, render));
        manager.field_78729_o.remove(DummyEntity.class);
    }
    
    @Override
    public void loadConfig() {
        super.loadConfig();
        final ConfigTag clientTag = CodeChickenLib.config.getTag("client");
        clientTag.deleteTag("block_renderer_dispatcher_misc");
        ConfigTag tag = clientTag.getTag("catchBlockRenderExceptions").setComment(new String[] { "With this enabled, CCL will catch all exceptions thrown whilst rendering blocks.", "If an exception is caught, the block will not be rendered." });
        ProxyClient.catchBlockRenderExceptions = tag.setDefaultBoolean(true).getBoolean();
        tag = clientTag.getTag("catchItemRenderExceptions").setComment(new String[] { "With this enabled, CCL will catch all exceptions thrown whilst rendering items.", "By default CCL will only enhance the crash report, but with 'attemptRecoveryOnItemRenderException' enabled", " CCL will attempt to recover after the exception." });
        ProxyClient.catchItemRenderExceptions = tag.setDefaultBoolean(true).getBoolean();
        tag = clientTag.getTag("attemptRecoveryOnItemRenderException").setComment(new String[] { "With this enabled, CCL will attempt to recover item rendering after an exception is thrown.", "It is recommended to only enable this when a mod has a known bug and a fix has not been released yet.", "WARNING: This might cause issues with some mods, Some mods modify the GL state rendering items,", "  CCL does not recover the GL state, as a result a GL leak /may/ occur. However, CCL will remember", "  and pop the GL ModelView matrix stack depth, this might incur a bit of a performance hit.", "  Some mods might also have custom BufferBuilders, CCL has no way of recovering the state of those.", "  this /can/ result in 'Already Building' exceptions being thrown. CCL will however recover the vanilla BufferBuilder." });
        ProxyClient.attemptRecoveryOnItemRenderException = tag.setDefaultBoolean(false).getBoolean();
        tag = clientTag.getTag("messagePlayerOnRenderCrashCaught").setComment(new String[] { "With this enabled, CCL will message the player upon an exception from rendering blocks or items.", "Messages are Rate-Limited to one per 5 seconds in the event that the exception continues." });
        ProxyClient.messagePlayerOnRenderExceptionCaught = tag.setDefaultBoolean(true).getBoolean();
        clientTag.save();
    }
    
    @Override
    public boolean isClient() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public static void sanitizeEntityRenderers(final RenderManager renderManager) {
        if (!ProxyClient.hasSanitized) {
            try {
                for (final Render<? extends Entity> render : renderManager.field_78729_o.values()) {
                    if (render != null) {
                        for (final Field field : render.getClass().getDeclaredFields()) {
                            if (field.getType().equals(RenderItem.class)) {
                                field.setAccessible(true);
                                field.set(render, CCRenderItem.getOverridenRenderItem());
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                throw new RuntimeException("Unable to reflect an EntityRenderer!", e);
            }
            ProxyClient.hasSanitized = true;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public class DummyEntity extends Entity
    {
        public DummyEntity(final World worldIn) {
            super(worldIn);
        }
        
        protected void func_70088_a() {
        }
        
        protected void func_70037_a(final NBTTagCompound compound) {
        }
        
        protected void func_70014_b(final NBTTagCompound compound) {
        }
    }
}

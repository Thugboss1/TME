// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.block;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.model.bakedmodels.PerspectiveAwareBakedModel;
import codechicken.lib.model.bakedmodels.ModelProperties;
import codechicken.lib.util.TransformUtils;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import codechicken.lib.texture.TextureUtils;
import codechicken.lib.reflect.ReflectionManager;
import codechicken.lib.reflect.ObfMapping;
import net.minecraft.client.Minecraft;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumBlockRenderType;
import java.util.Map;

public class BlockRenderingRegistry
{
    private static final Map<EnumBlockRenderType, ICCBlockRenderer> blockRendererList;
    private static final ImmutableList<EnumBlockRenderType> vanillaRenderTypes;
    private static boolean initialized;
    
    @SideOnly(Side.CLIENT)
    public static void init() {
        if (!BlockRenderingRegistry.initialized) {
            final Minecraft mc = Minecraft.func_71410_x();
            final BlockRendererDispatcher parentDispatcher = mc.func_175602_ab();
            final CCBlockRendererDispatcher newDispatcher = new CCBlockRendererDispatcher(parentDispatcher, mc.func_184125_al());
            final ObfMapping mapping = new ObfMapping("net/minecraft/client/Minecraft", "field_175618_aM");
            ReflectionManager.setField(mapping, mc, newDispatcher);
            TextureUtils.addIconRegister(newDispatcher);
            BlockRenderingRegistry.initialized = true;
        }
    }
    
    public static EnumBlockRenderType createRenderType(final String name) {
        return (EnumBlockRenderType)EnumHelper.addEnum((Class)EnumBlockRenderType.class, name, new Class[0], new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean canHandle(final EnumBlockRenderType type) {
        return BlockRenderingRegistry.blockRendererList.containsKey(type);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerRenderer(final EnumBlockRenderType type, final ICCBlockRenderer renderer) {
        if (BlockRenderingRegistry.vanillaRenderTypes.contains((Object)type)) {
            throw new IllegalArgumentException("Invalid EnumBlockRenderType! " + type.name());
        }
        if (BlockRenderingRegistry.blockRendererList.containsKey(type)) {
            throw new IllegalArgumentException("Unable to register duplicate render type!" + type.name());
        }
        BlockRenderingRegistry.blockRendererList.put(type, renderer);
        if (renderer instanceof TextureUtils.IIconRegister) {
            TextureUtils.addIconRegister((TextureUtils.IIconRegister)renderer);
        }
    }
    
    @SideOnly(Side.CLIENT)
    static void renderBlockDamage(final IBlockAccess world, final BlockPos pos, IBlockState state, final TextureAtlasSprite sprite) {
        final ICCBlockRenderer renderer = BlockRenderingRegistry.blockRendererList.get(state.func_185901_i());
        if (renderer != null) {
            state = state.func_185899_b(world, pos);
            final BufferBuilder parent = Tessellator.func_178181_a().func_178180_c();
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_178969_c((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p()));
            buffer.func_181668_a(7, parent.func_178973_g());
            renderer.handleRenderBlockDamage(world, pos, state, sprite, buffer);
            buffer.func_178977_d();
            buffer.func_178969_c(0.0, 0.0, 0.0);
            final BlockModelRenderer modelRenderer = Minecraft.func_71410_x().func_175602_ab().func_175019_b();
            modelRenderer.func_178267_a(world, (IBakedModel)new PerspectiveAwareBakedModel(buffer.bake(), (IModelState)TransformUtils.DEFAULT_BLOCK, new ModelProperties(true, true, null)), state, pos, parent, true);
        }
    }
    
    @SideOnly(Side.CLIENT)
    static boolean renderBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state, final BufferBuilder buffer) {
        final ICCBlockRenderer renderer = BlockRenderingRegistry.blockRendererList.get(state.func_185901_i());
        return renderer != null && renderer.renderBlock(world, pos, state, buffer);
    }
    
    @SideOnly(Side.CLIENT)
    static void renderBlockBrightness(final IBlockState state, final float brightness) {
        final ICCBlockRenderer renderer = BlockRenderingRegistry.blockRendererList.get(state.func_185901_i());
        if (renderer != null) {
            renderer.renderBrightness(state, brightness);
        }
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    static void registerTextures(final TextureMap map) {
        for (final ICCBlockRenderer renderer : BlockRenderingRegistry.blockRendererList.values()) {
            renderer.registerTextures(map);
        }
    }
    
    static {
        blockRendererList = new HashMap<EnumBlockRenderType, ICCBlockRenderer>();
        vanillaRenderTypes = ImmutableList.copyOf((Object[])EnumBlockRenderType.values());
        BlockRenderingRegistry.initialized = false;
    }
}

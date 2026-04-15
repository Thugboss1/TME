// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.block;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import codechicken.lib.internal.ExceptionMessageEventHandler;
import org.apache.commons.lang3.exception.ExceptionUtils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import codechicken.lib.util.LambdaUtils;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.crash.CrashReport;
import codechicken.lib.internal.proxy.ProxyClient;
import net.minecraft.world.WorldType;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.color.BlockColors;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.BlockRendererDispatcher;

public class CCBlockRendererDispatcher extends BlockRendererDispatcher implements TextureUtils.IIconRegister
{
    public final BlockRendererDispatcher parentDispatcher;
    private static long lastTime;
    
    public CCBlockRendererDispatcher(final BlockRendererDispatcher dispatcher, final BlockColors blockColours) {
        super(dispatcher.func_175023_a(), blockColours);
        this.parentDispatcher = dispatcher;
    }
    
    public void func_175020_a(final IBlockState state, final BlockPos pos, final TextureAtlasSprite texture, final IBlockAccess blockAccess) {
        if (BlockRenderingRegistry.canHandle(state.func_185901_i())) {
            BlockRenderingRegistry.renderBlockDamage(blockAccess, pos, state, texture);
        }
        else {
            this.parentDispatcher.func_175020_a(state, pos, texture, blockAccess);
        }
    }
    
    public boolean func_175018_a(IBlockState state, final BlockPos pos, final IBlockAccess blockAccess, final BufferBuilder worldRendererIn) {
        final IBlockState inState = state;
        try {
            if (BlockRenderingRegistry.canHandle(state.func_185901_i())) {
                if (blockAccess.func_175624_G() != WorldType.field_180272_g) {
                    try {
                        state = state.func_185899_b(blockAccess, pos);
                    }
                    catch (final Exception ex) {}
                }
                return BlockRenderingRegistry.renderBlock(blockAccess, pos, state, worldRendererIn);
            }
        }
        catch (final Throwable t) {
            if (ProxyClient.catchBlockRenderExceptions) {
                handleCaughtException(t, inState, pos, blockAccess);
                return false;
            }
            final CrashReport crashreport = CrashReport.func_85055_a(t, "Tessellating CCL block in world");
            final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Block being tessellated");
            CrashReportCategory.func_180523_a(crashreportcategory, pos, state.func_177230_c(), state.func_177230_c().func_176201_c(state));
            throw new ReportedException(crashreport);
        }
        try {
            return this.parentDispatcher.func_175018_a(state, pos, blockAccess, worldRendererIn);
        }
        catch (final Throwable t) {
            if (ProxyClient.catchBlockRenderExceptions) {
                handleCaughtException(t, inState, pos, blockAccess);
                return false;
            }
            throw t;
        }
    }
    
    private static void handleCaughtException(final Throwable t, final IBlockState inState, final BlockPos pos, final IBlockAccess world) {
        final Block inBlock = inState.func_177230_c();
        final TileEntity tile = world.func_175625_s(pos);
        final StringBuilder builder = new StringBuilder("\n CCL has caught an exception whilst rendering a block\n");
        builder.append("  BlockPos:      ").append(String.format("x:%s, y:%s, z:%s", pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())).append("\n");
        builder.append("  Block Class:   ").append(LambdaUtils.tryOrNull(() -> inBlock.getClass())).append("\n");
        builder.append("  Registry Name: ").append(LambdaUtils.tryOrNull(() -> inBlock.getRegistryName())).append("\n");
        builder.append("  Metadata:      ").append(LambdaUtils.tryOrNull(() -> inBlock.func_176201_c(inState))).append("\n");
        builder.append("  State:         ").append(inState).append("\n");
        builder.append(" Tile at position\n");
        builder.append("  Tile Class:    ").append(LambdaUtils.tryOrNull(() -> tile.getClass())).append("\n");
        builder.append("  Tile Id:       ").append(LambdaUtils.tryOrNull(() -> TileEntity.func_190559_a((Class)tile.getClass()))).append("\n");
        builder.append("  Tile NBT:      ").append(LambdaUtils.tryOrNull(() -> tile.func_189515_b(new NBTTagCompound()))).append("\n");
        if (ProxyClient.messagePlayerOnRenderExceptionCaught) {
            builder.append("You can turn off player messages in the CCL config file.\n");
        }
        final String logMessage = builder.toString();
        final String key = ExceptionUtils.getStackTrace(t) + logMessage;
        if (!ExceptionMessageEventHandler.exceptionMessageCache.contains(key)) {
            ExceptionMessageEventHandler.exceptionMessageCache.add(key);
            CCLLog.log(Level.ERROR, t, (Object)logMessage);
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (ProxyClient.messagePlayerOnRenderExceptionCaught && player != null) {
            final long time = System.nanoTime();
            if (TimeUnit.NANOSECONDS.toSeconds(time - CCBlockRendererDispatcher.lastTime) > 5L) {
                CCBlockRendererDispatcher.lastTime = time;
                player.func_145747_a((ITextComponent)new TextComponentString("CCL Caught an exception rendering a block. See the log for info."));
            }
        }
    }
    
    public void func_175016_a(final IBlockState state, final float brightness) {
        if (BlockRenderingRegistry.canHandle(state.func_185901_i())) {
            BlockRenderingRegistry.renderBlockBrightness(state, brightness);
        }
        this.parentDispatcher.func_175016_a(state, brightness);
    }
    
    public void registerIcons(final TextureMap textureMap) {
        BlockRenderingRegistry.registerTextures(textureMap);
    }
    
    public BlockModelRenderer func_175019_b() {
        return this.parentDispatcher.func_175019_b();
    }
    
    public IBakedModel func_184389_a(final IBlockState state) {
        return this.parentDispatcher.func_184389_a(state);
    }
    
    public BlockModelShapes func_175023_a() {
        return this.parentDispatcher.func_175023_a();
    }
}

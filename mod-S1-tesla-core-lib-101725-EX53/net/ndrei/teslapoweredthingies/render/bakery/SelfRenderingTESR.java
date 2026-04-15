// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslapoweredthingies.render.bakery;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.ndrei.teslacorelib.render.selfrendering.TESRProxy;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.blocks.AxisAlignedBlock;
import net.minecraft.client.Minecraft;
import net.ndrei.teslacorelib.render.selfrendering.ISelfRenderingBlock;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0005\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\nH\u0007JB\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0016" }, d2 = { "Lnet/ndrei/teslapoweredthingies/render/bakery/SelfRenderingTESR;", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "Lnet/minecraft/tileentity/TileEntity;", "()V", "proxy", "net/ndrei/teslapoweredthingies/render/bakery/SelfRenderingTESR$proxy$1", "Lnet/ndrei/teslapoweredthingies/render/bakery/SelfRenderingTESR$proxy$1;", "registerFor", "", "teClass", "Ljava/lang/Class;", "render", "te", "x", "", "y", "z", "partialTicks", "", "destroyStage", "", "alpha", "tesla-core-lib" })
public final class SelfRenderingTESR extends TileEntitySpecialRenderer<TileEntity>
{
    private static final SelfRenderingTESR$proxy.SelfRenderingTESR$proxy$1 proxy;
    public static final SelfRenderingTESR INSTANCE;
    
    public void func_192841_a(@Nullable final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te != null) {
            final Block block = te.func_145838_q();
            if (block instanceof ISelfRenderingBlock) {
                Minecraft.func_71410_x().field_71424_I.func_76320_a("SelfRenderingTESR");
                try {
                    final World func_145831_w = te.func_145831_w();
                    final IBlockState state = (func_145831_w != null) ? func_145831_w.func_180495_p(te.func_174877_v()) : null;
                    final EnumFacing facing = (state != null && state.func_177230_c() instanceof AxisAlignedBlock) ? ((EnumFacing)state.func_177229_b((IProperty)AxisAlignedBlock.Companion.getFACING())) : null;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.0f, (float)z + 0.5f);
                    final EnumFacing enumFacing = facing;
                    if (enumFacing != null) {
                        switch (SelfRenderingTESR$WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                            case 1: {
                                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                                break;
                            }
                            case 2: {
                                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                                break;
                            }
                            case 3: {
                                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                                break;
                            }
                        }
                    }
                    GlStateManager.func_179137_b(-0.5, 0.0, -0.5);
                    final float magicNumber = 0.03125f;
                    GlStateManager.func_179152_a(magicNumber, -magicNumber, magicNumber);
                    ((ISelfRenderingBlock)block).renderTESR((TESRProxy)SelfRenderingTESR.proxy, te, x, y, z, partialTicks, destroyStage, alpha);
                    GlStateManager.func_179121_F();
                }
                finally {
                    Minecraft.func_71410_x().field_71424_I.func_76319_b();
                }
            }
        }
        super.func_192841_a(te, x, y, z, partialTicks, destroyStage, alpha);
    }
    
    @SideOnly(Side.CLIENT)
    public final void registerFor(@NotNull final Class<? extends TileEntity> teClass) {
        Intrinsics.checkParameterIsNotNull((Object)teClass, "teClass");
        ClientRegistry.bindTileEntitySpecialRenderer((Class)teClass, (TileEntitySpecialRenderer)this);
    }
    
    private SelfRenderingTESR() {
    }
    
    static {
        INSTANCE = new SelfRenderingTESR();
        proxy = new SelfRenderingTESR$proxy.SelfRenderingTESR$proxy$1();
    }
}

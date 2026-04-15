// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.client.renderer.block.model.IBakedModel;
import com.google.common.base.Throwables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.utils.PositionPool;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessEmpty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessMimic;

public class BoxMimic extends Box
{
    public static ThreadLocal<BlockAccessMimic> blockAccessMimicThreadLocal;
    IBlockAccess world;
    BlockPos pos;
    IBlockState mimicState;
    
    public BoxMimic(final IBlockState mimicState) {
        this((IBlockAccess)BlockAccessEmpty.INSTANCE, PositionPool.MID_HEIGHT, mimicState);
    }
    
    public BoxMimic(final IBlockAccess world, final BlockPos pos, final IBlockState mimicState) {
        super(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        this.world = world;
        this.pos = pos;
        this.mimicState = mimicState;
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                BoxMimic.this.layer = BoxMimic.this.mimicState.func_177230_c().func_180664_k();
            }
        });
    }
    
    @Override
    public Box copy() {
        return new BoxMimic(this.world, this.pos, this.mimicState);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        final BlockAccessMimic blockAccessMimic = BoxMimic.blockAccessMimicThreadLocal.get();
        try {
            blockAccessMimic.setBase(this.world);
            blockAccessMimic.state = this.mimicState;
            blockAccessMimic.myPos = this.pos;
            final IBakedModel modelFromBlockState = Minecraft.func_71410_x().func_175602_ab().func_184389_a(this.mimicState);
            final IBlockState extendedState = this.mimicState.func_177230_c().getExtendedState(this.mimicState, (IBlockAccess)blockAccessMimic, this.pos);
            final List<BakedQuad> array = modelFromBlockState.func_188616_a(extendedState, side, 0L);
            blockAccessMimic.setBase(null);
            return array;
        }
        catch (final Throwable throwable) {
            blockAccessMimic.setBase(null);
            throw Throwables.propagate(throwable);
        }
    }
    
    static {
        BoxMimic.blockAccessMimicThreadLocal = ThreadLocal.withInitial(() -> new BlockAccessMimic());
    }
}

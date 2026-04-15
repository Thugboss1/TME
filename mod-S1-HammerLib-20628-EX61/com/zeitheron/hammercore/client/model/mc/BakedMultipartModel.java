// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import com.zeitheron.hammercore.api.multipart.MultipartSignature;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import com.zeitheron.hammercore.api.multipart.IMultipartBaked;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;
import com.zeitheron.hammercore.utils.PositionedStateImplementation;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedMultipartModel implements IBakedModel
{
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (state instanceof PositionedStateImplementation) {
            final PositionedStateImplementation pstate = (PositionedStateImplementation)state;
            final IBlockAccess world = pstate.getWorld();
            final BlockPos pos = pstate.getPos();
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileMultipart) {
                final TileMultipart tmp = (TileMultipart)tile;
                final Consumer<BakedQuad> qc = quads::add;
                final Function<String, TextureAtlasSprite> sf = Minecraft.func_71410_x().func_147117_R()::func_110572_b;
                final AtomicInteger ti = new AtomicInteger();
                tmp.signatures().stream().filter((Predicate<? super Object>)Predicates.instanceOf((Class)IMultipartBaked.class)).map(s -> (IMultipartBaked)s).forEach(b -> {
                    if (b.acceptsFacing(side)) {
                        b.generateBakedQuads(qc, sf, BakedConnectModel.FACE_BAKERY, side, rand, ti.get());
                    }
                    ti.addAndGet(b.getBakedModelTintCount());
                    return;
                });
            }
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return true;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return Minecraft.func_71410_x().func_147117_R().func_174944_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}

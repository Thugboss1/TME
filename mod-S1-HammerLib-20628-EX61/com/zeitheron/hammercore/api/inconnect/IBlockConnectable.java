// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.inconnect;

import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Objects;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import java.util.stream.Stream;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;

public interface IBlockConnectable extends INoBlockstate
{
    @SideOnly(Side.CLIENT)
    ResourceLocation getTxMap();
    
    default ResourceLocation getTx(final int layer, @Nullable final IBlockAccess world, final BlockPos pos) {
        return (layer == 0) ? this.getTxMap() : ((layer == 1) ? new ResourceLocation(this.getTxMap().func_110624_b(), this.getTxMap().func_110623_a() + "2") : null);
    }
    
    default Stream<ResourceLocation> getSprites() {
        final Stream.Builder<ResourceLocation> builder = Stream.builder();
        for (int ls = this.getConnectTextureVersion().getLayers(), i = 0; i < ls; ++i) {
            builder.add(this.getTx(i, null, BlockPos.field_177992_a));
        }
        return builder.build().filter((Predicate<? super ResourceLocation>)Predicates.notNull());
    }
    
    @SideOnly(Side.CLIENT)
    default TextureAtlasSprite getParticleTexture(final IBlockState state) {
        final EnumConnTexVersion ctv = this.getConnectTextureVersion();
        if (ctv == EnumConnTexVersion.V1) {
            final TextureAtlasSprite sprite = getSprite(Objects.toString(this.getTx(0, null, BlockPos.field_177992_a)));
            return InConnectAPI.partial(sprite, 0.375f, 0.375f, 0.25f, 0.25f);
        }
        if (ctv == EnumConnTexVersion.V2) {
            final TextureAtlasSprite sprite = getSprite(Objects.toString(this.getTx(0, null, BlockPos.field_177992_a)));
            return InConnectAPI.partial(sprite, 0.0f, 0.0f, 0.25f, 0.25f);
        }
        if (ctv == EnumConnTexVersion.V3) {
            final TextureAtlasSprite sprite = getSprite(Objects.toString(this.getTx(0, null, BlockPos.field_177992_a)));
            return InConnectAPI.partial(sprite, 0.25f, 0.5f, 0.25f, 0.25f);
        }
        return null;
    }
    
    AxisAlignedBB getBlockShape(final IBlockAccess p0, final BlockPos p1, final IBlockState p2);
    
    default EnumConnTexVersion getConnectTextureVersion() {
        return EnumConnTexVersion.V1;
    }
    
    @SideOnly(Side.CLIENT)
    default TextureAtlasSprite getSpriteForFace(final IBlockAccess world, final BlockPos pos, final IBlockState state, final EnumFacing face, final long rand, final int layer) {
        return getSprite(this.getTx(layer, world, pos).toString());
    }
    
    @SideOnly(Side.CLIENT)
    default TextureAtlasSprite getSprite(final String path) {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(path);
    }
}

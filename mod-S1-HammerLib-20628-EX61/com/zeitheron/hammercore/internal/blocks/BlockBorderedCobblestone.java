// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks;

import com.zeitheron.hammercore.api.inconnect.IBlockConnectable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.api.inconnect.EnumConnTexVersion;
import com.zeitheron.hammercore.api.inconnect.block.BlockConnectable;

public class BlockBorderedCobblestone extends BlockConnectable
{
    protected EnumConnTexVersion connV;
    
    public BlockBorderedCobblestone(final String sub, final EnumConnTexVersion v) {
        super(Material.field_151576_e);
        this.connV = EnumConnTexVersion.V1;
        this.connV = v;
        this.func_149711_c(2.0f);
        this.func_149663_c(sub + "_bordered_cobblestone");
    }
    
    public BlockBorderedCobblestone(final String sub) {
        super(Material.field_151576_e);
        this.connV = EnumConnTexVersion.V1;
        this.func_149711_c(2.0f);
        this.func_149663_c(sub + "_bordered_cobblestone");
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getTxMap() {
        return new ResourceLocation(this.getRegistryName().func_110624_b(), "blocks/" + this.getRegistryName().func_110623_a() + "_ic");
    }
    
    public EnumConnTexVersion getConnectTextureVersion() {
        return this.connV;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getParticleTexture(final IBlockState state) {
        return IBlockConnectable.getSprite(this.getRegistryName().func_110624_b() + ":blocks/" + this.getRegistryName().func_110623_a());
    }
}

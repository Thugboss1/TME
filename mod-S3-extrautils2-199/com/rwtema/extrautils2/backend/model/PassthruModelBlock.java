// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PassthruModelBlock extends NullModel
{
    protected final XUBlock block;
    protected final XUBlockState xuBlockState;
    protected final ModelResourceLocation modelResourceLocation;
    
    public PassthruModelBlock(final XUBlock block, final IBlockState key, final ModelResourceLocation modelResourceLocation) {
        this.block = block;
        this.xuBlockState = (XUBlockState)key;
        this.modelResourceLocation = modelResourceLocation;
    }
    
    @Nonnull
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.block.getInventoryModel(null).getTex();
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (state == null || !(state instanceof XUBlockState) || state.func_177230_c() != this.block) {
            return this.getQuadsNoWorld(state, side, rand);
        }
        final ThreadLocal<MutableModel> result = ((XUBlockState)state).result;
        if (result == null) {
            return this.getQuadsNoWorld(state, side, rand);
        }
        final MutableModel model = result.get();
        if (model == null) {
            return this.getQuadsNoWorld(state, side, rand);
        }
        return model.func_188616_a(state, side, rand);
    }
    
    @Nonnull
    private List<BakedQuad> getQuadsNoWorld(final IBlockState state, final EnumFacing side, final long rand) {
        return this.block.getInventoryModel(null).loadIntoMutable(new MutableModel(Transforms.blockTransforms), MinecraftForgeClient.getRenderLayer()).func_188616_a(state, side, rand);
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_177555_b() {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.SOLID;
    }
}

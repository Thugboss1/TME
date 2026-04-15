// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.tile.TileCamo;
import vazkii.botania.common.block.BlockCamo;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.PlatformVariant;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IUnlistedProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.block.ModBlocks;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class PlatformModel implements IBakedModel
{
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (state == null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        if (state.func_177230_c() != ModBlocks.platform) {
            return Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178126_b().func_174951_a().func_188616_a(state, side, rand);
        }
        BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        if (layer == null) {
            layer = BlockRenderLayer.SOLID;
        }
        final IBlockState heldState = (IBlockState)((IExtendedBlockState)state).getValue((IUnlistedProperty)BotaniaStateProps.HELD_STATE);
        final IBlockAccess heldWorld = (IBlockAccess)((IExtendedBlockState)state).getValue((IUnlistedProperty)BotaniaStateProps.HELD_WORLD);
        final BlockPos heldPos = (BlockPos)((IExtendedBlockState)state).getValue((IUnlistedProperty)BotaniaStateProps.HELD_POS);
        if (heldWorld == null || heldPos == null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (heldState == null && layer == BlockRenderLayer.SOLID) {
            final ModelResourceLocation path = new ModelResourceLocation("botania:platform", "variant=" + ((PlatformVariant)state.func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT)).func_176610_l());
            return mc.func_175602_ab().func_175023_a().func_178126_b().func_174953_a(path).func_188616_a(state, side, rand);
        }
        if (heldState != null) {
            if (heldState.func_177230_c() == ModBlocks.manaGlass) {
                return (List<BakedQuad>)ImmutableList.of();
            }
            if (heldState.func_177230_c().canRenderInLayer(heldState, layer)) {
                final IBlockState actual = heldState.func_177230_c().func_176221_a(heldState, (IBlockAccess)new FakeBlockAccess(heldWorld), heldPos);
                final IBakedModel model = mc.func_175602_ab().func_175023_a().func_178125_b(actual);
                final IBlockState extended = heldState.func_177230_c().getExtendedState(actual, (IBlockAccess)new FakeBlockAccess(heldWorld), heldPos);
                return model.func_188616_a(extended, side, rand);
            }
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b("botania:blocks/livingwood0");
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    private static class FakeBlockAccess implements IBlockAccess
    {
        private final IBlockAccess compose;
        
        private FakeBlockAccess(final IBlockAccess compose) {
            this.compose = compose;
        }
        
        public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
            return this.compose.func_175625_s(pos);
        }
        
        public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
            return 15728880;
        }
        
        @Nonnull
        public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
            IBlockState state = this.compose.func_180495_p(pos);
            if (state.func_177230_c() instanceof BlockCamo) {
                state = ((TileCamo)this.compose.func_175625_s(pos)).camoState;
            }
            return (state == null) ? Blocks.field_150350_a.func_176223_P() : state;
        }
        
        public boolean func_175623_d(@Nonnull final BlockPos pos) {
            return this.compose.func_175623_d(pos);
        }
        
        @Nonnull
        public Biome func_180494_b(@Nonnull final BlockPos pos) {
            return this.compose.func_180494_b(pos);
        }
        
        public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
            return this.compose.func_175627_a(pos, direction);
        }
        
        @Nonnull
        public WorldType func_175624_G() {
            return this.compose.func_175624_G();
        }
        
        public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
            return this.compose.isSideSolid(pos, side, _default);
        }
    }
}

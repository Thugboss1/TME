// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.block;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import thaumicenergistics.tile.TileInfusionProvider;
import thaumicenergistics.client.render.IThEModel;

public class BlockInfusionProvider extends BlockNetwork implements IThEModel
{
    public BlockInfusionProvider(final String id) {
        super(id);
    }
    
    @Override
    public void registerTileEntity() {
        super.registerTileEntity();
        GameRegistry.registerTileEntity((Class)TileInfusionProvider.class, this.getRegistryName());
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K || hand != EnumHand.MAIN_HAND) {
            return super.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileInfusionProvider) {
            final TileInfusionProvider inf = (TileInfusionProvider)te;
            if (player.func_70093_af()) {
                if (inf.getStoredAspects() != null && !inf.getStoredAspects().isEmpty()) {
                    player.func_145747_a((ITextComponent)new TextComponentString("Stored Aspects:"));
                    for (final IAEEssentiaStack stack : inf.getStoredAspects()) {
                        player.func_145747_a((ITextComponent)new TextComponentString(stack.getAspect().getName() + " = " + stack.getStackSize()));
                    }
                }
                else {
                    player.func_145747_a((ITextComponent)new TextComponentString("No aspects found"));
                }
            }
            te.func_70296_d();
            return true;
        }
        return false;
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileInfusionProvider();
    }
    
    @Override
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}

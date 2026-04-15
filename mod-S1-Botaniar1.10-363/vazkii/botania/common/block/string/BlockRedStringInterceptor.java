// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.string;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.block.tile.string.TileRedString;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.common.block.tile.string.TileRedStringInterceptor;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public class BlockRedStringInterceptor extends BlockRedString
{
    public BlockRedStringInterceptor() {
        super("redStringInterceptor");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.DOWN).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    @Override
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.FACING, (IProperty)BotaniaStateProps.POWERED });
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int meta = ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.FACING)).func_176745_a();
        if (state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) {
            meta |= 0x8;
        }
        else {
            meta &= 0xFFFFFFF7;
        }
        return meta;
    }
    
    @Nonnull
    @Override
    public IBlockState func_176203_a(int meta) {
        final boolean powered = (meta & 0x8) != 0x0;
        meta &= 0xFFFFFFF7;
        final EnumFacing facing = EnumFacing.func_82600_a(meta);
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)facing).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)powered);
    }
    
    @SubscribeEvent
    public static void onInteract(final PlayerInteractEvent.RightClickBlock event) {
        TileRedStringInterceptor.onInteract(event.getEntityPlayer(), event.getWorld(), event.getPos(), event.getHand());
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 15 : 0;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random update) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 3);
    }
    
    public int func_149738_a(final World world) {
        return 2;
    }
    
    @Nonnull
    public TileRedString createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileRedStringInterceptor();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.POWERED }).func_178441_a());
        super.registerModels();
    }
}

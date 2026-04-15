// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.Collection;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.block.tile.TileLightRelay;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockLightLauncher extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockLightLauncher() {
        super(Material.field_151575_d, "lightLauncher");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockLightLauncher.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POWERED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 8 : 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)(meta == 8));
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        final boolean power = world.func_175687_A(pos) > 0 || world.func_175687_A(pos.func_177984_a()) > 0;
        final boolean powered = (boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED);
        if (power && !powered) {
            this.pickUpEntities(world, pos);
            world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 4);
        }
        else if (!power && powered) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 4);
        }
    }
    
    private void pickUpEntities(final World world, final BlockPos pos) {
        final List<TileLightRelay> relays = new ArrayList<TileLightRelay>();
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final TileEntity tile = world.func_175625_s(pos.func_177972_a(dir));
            if (tile instanceof TileLightRelay) {
                final TileLightRelay relay = (TileLightRelay)tile;
                if (relay.getNextDestination() != null) {
                    relays.add(relay);
                }
            }
        }
        if (!relays.isEmpty()) {
            final AxisAlignedBB aabb = new AxisAlignedBB(pos, pos.func_177982_a(1, 1, 1));
            final List<Entity> entities = world.func_72872_a((Class)EntityLivingBase.class, aabb);
            entities.addAll(world.func_72872_a((Class)EntityItem.class, aabb));
            if (!entities.isEmpty()) {
                for (final Entity entity : entities) {
                    final TileLightRelay relay2 = relays.get(world.field_73012_v.nextInt(relays.size()));
                    relay2.mountEntity(entity);
                }
            }
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.luminizerTransport;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.25, 1.0);
    }
}

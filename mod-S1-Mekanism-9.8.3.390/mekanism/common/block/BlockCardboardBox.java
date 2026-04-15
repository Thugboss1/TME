// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import mekanism.common.item.ItemBlockCardboardBox;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.common.MekanismBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import mekanism.common.tile.TileEntityCardboardBox;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateCardboardBox;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;

public class BlockCardboardBox extends BlockMekanismContainer
{
    private static boolean testingPlace;
    
    public BlockCardboardBox() {
        super(Material.field_151580_n);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        this.func_149711_c(0.5f);
        this.func_149752_b(1.0f);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateCardboardBox(this);
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStateCardboardBox.storageProperty, (Comparable)(meta == 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockStateCardboardBox.storageProperty)) ? 1 : 0;
    }
    
    public boolean func_176200_f(final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockCardboardBox.testingPlace;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K && entityplayer.func_70093_af()) {
            final TileEntityCardboardBox tileEntity = (TileEntityCardboardBox)world.func_175625_s(pos);
            if (tileEntity.storedData != null) {
                final BlockData data = tileEntity.storedData;
                BlockCardboardBox.testingPlace = true;
                if (!data.block.func_176196_c(world, pos)) {
                    BlockCardboardBox.testingPlace = false;
                    return true;
                }
                BlockCardboardBox.testingPlace = false;
                if (data.block != null) {
                    final IBlockState newstate = data.block.getStateForPlacement(world, pos, side, hitX, hitY, hitZ, data.meta, (EntityLivingBase)entityplayer, hand);
                    data.meta = newstate.func_177230_c().func_176201_c(newstate);
                }
                world.func_180501_a(pos, data.block.func_176203_a(data.meta), 3);
                if (data.tileTag != null && world.func_175625_s(pos) != null) {
                    data.updateLocation(pos);
                    world.func_175625_s(pos).func_145839_a(data.tileTag);
                }
                if (data.block != null) {
                    data.block.func_180633_a(world, pos, data.block.func_176203_a(data.meta), (EntityLivingBase)entityplayer, new ItemStack(data.block, 1, data.meta));
                }
                func_180635_a(world, pos, new ItemStack(MekanismBlocks.CardboardBox));
            }
        }
        return entityplayer.func_70093_af();
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int meta) {
        return new TileEntityCardboardBox();
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final TileEntityCardboardBox tileEntity = (TileEntityCardboardBox)world.func_175625_s(pos);
        final Item item = Item.func_150898_a(state.func_177230_c());
        final ItemStack itemStack = new ItemStack(item, 1, state.func_177230_c().func_176201_c(state));
        if (tileEntity.storedData != null) {
            ((ItemBlockCardboardBox)item).setBlockData(itemStack, tileEntity.storedData);
        }
        return itemStack;
    }
    
    @SubscribeEvent
    public void rightClickEvent(final PlayerInteractEvent.RightClickBlock blockEvent) {
        if (blockEvent.getEntityPlayer().func_70093_af() && blockEvent.getWorld().func_180495_p(blockEvent.getPos()).func_177230_c() == this) {
            blockEvent.setUseBlock(Event.Result.ALLOW);
            blockEvent.setUseItem(Event.Result.DENY);
        }
    }
    
    static {
        BlockCardboardBox.testingPlace = false;
    }
    
    public static class BlockData
    {
        public Block block;
        public int meta;
        public NBTTagCompound tileTag;
        
        public BlockData(final Block b, final int j, final NBTTagCompound nbtTags) {
            this.block = b;
            this.meta = j;
            this.tileTag = nbtTags;
        }
        
        public BlockData() {
        }
        
        public static BlockData read(final NBTTagCompound nbtTags) {
            final BlockData data = new BlockData();
            data.block = Block.func_149729_e(nbtTags.func_74762_e("id"));
            data.meta = nbtTags.func_74762_e("meta");
            if (nbtTags.func_74764_b("tileTag")) {
                data.tileTag = nbtTags.func_74775_l("tileTag");
            }
            return data;
        }
        
        public void updateLocation(final BlockPos pos) {
            if (this.tileTag != null) {
                this.tileTag.func_74768_a("x", pos.func_177958_n());
                this.tileTag.func_74768_a("y", pos.func_177956_o());
                this.tileTag.func_74768_a("z", pos.func_177952_p());
            }
        }
        
        public NBTTagCompound write(final NBTTagCompound nbtTags) {
            nbtTags.func_74768_a("id", Block.func_149682_b(this.block));
            nbtTags.func_74768_a("meta", this.meta);
            if (this.tileTag != null) {
                nbtTags.func_74782_a("tileTag", (NBTBase)this.tileTag);
            }
            return nbtTags;
        }
    }
}

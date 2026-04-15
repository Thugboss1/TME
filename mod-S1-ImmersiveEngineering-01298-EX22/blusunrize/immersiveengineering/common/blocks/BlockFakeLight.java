// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFloodlight;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.EventHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;

public class BlockFakeLight extends BlockIETileProvider<BlockTypes_FakeLight>
{
    public BlockFakeLight() {
        super("fake_light", Material.field_151579_a, PropertyEnum.func_177709_a("type", (Class)BlockTypes_FakeLight.class), ItemBlockIEBase.class, new Object[0]);
        this.setAllNotNormalBlock();
    }
    
    public boolean isAir(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        return null;
    }
    
    @Override
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean func_176209_a(final IBlockState state, final boolean b) {
        return false;
    }
    
    public boolean func_149703_v() {
        return false;
    }
    
    @Override
    public RayTraceResult func_180636_a(final IBlockState state, final World par1World, final BlockPos pos, final Vec3d par5Vec3, final Vec3d par6Vec3) {
        return null;
    }
    
    @Override
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Override
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public TileEntity createBasicTE(final World worldIn, final BlockTypes_FakeLight meta) {
        return new TileEntityFakeLight();
    }
    
    public static class TileEntityFakeLight extends TileEntityIEBase implements ITickable, IEBlockInterfaces.ISpawnInterdiction, IEBlockInterfaces.ILightValue
    {
        public int[] floodlightCoords;
        
        public TileEntityFakeLight() {
            this.floodlightCoords = new int[] { -1, -1, -1 };
            if (Config.IEConfig.Machines.floodlight_spawnPrevent) {
                synchronized (EventHandler.interdictionTiles) {
                    if (!EventHandler.interdictionTiles.contains(this)) {
                        EventHandler.interdictionTiles.add(this);
                    }
                }
            }
        }
        
        public void func_73660_a() {
            if (this.field_145850_b.func_82737_E() % 256L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0xFF)) {
                if (this.floodlightCoords == null || this.floodlightCoords.length < 3) {
                    this.field_145850_b.func_175698_g(this.func_174877_v());
                    return;
                }
                final BlockPos floodlightPos = new BlockPos(this.floodlightCoords[0], this.floodlightCoords[1], this.floodlightCoords[2]);
                final TileEntity tile = Utils.getExistingTileEntity(this.field_145850_b, floodlightPos);
                if (!(tile instanceof TileEntityFloodlight) || !((TileEntityFloodlight)tile).active) {
                    this.field_145850_b.func_175698_g(this.func_174877_v());
                }
            }
        }
        
        public int getLightValue() {
            return 15;
        }
        
        public double getInterdictionRangeSquared() {
            return 1024.0;
        }
        
        public void func_145843_s() {
            synchronized (EventHandler.interdictionTiles) {
                EventHandler.interdictionTiles.remove(this);
            }
            super.func_145843_s();
        }
        
        public void onChunkUnload() {
            synchronized (EventHandler.interdictionTiles) {
                EventHandler.interdictionTiles.remove(this);
            }
            super.onChunkUnload();
        }
        
        @Override
        public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
            this.floodlightCoords = nbt.func_74759_k("floodlightCoords");
        }
        
        @Override
        public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
            nbt.func_74783_a("floodlightCoords", this.floodlightCoords);
        }
    }
}

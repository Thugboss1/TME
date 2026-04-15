// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.tile.TileQuestBarrier;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.Block;

public class BlockQuestBarrier extends Block
{
    public static final PropertyBool COMPLETED;
    private static final Predicate<Entity> PREDICATE;
    
    public BlockQuestBarrier() {
        super(Material.field_175972_I, MapColor.field_151674_s);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockQuestBarrier.COMPLETED, (Comparable)false));
        this.field_149785_s = true;
        this.func_149722_s();
        this.func_149752_b(6000000.0f);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockQuestBarrier.COMPLETED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileQuestBarrier();
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @Deprecated
    public float func_185485_f(final IBlockState state) {
        return 1.0f;
    }
    
    public void func_180653_a(final World world, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    @Deprecated
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entity, final boolean isActualState) {
        if (entity instanceof EntityPlayer) {
            if (((EntityPlayer)entity).field_71075_bZ.field_75098_d) {
                return;
            }
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileQuestBarrier) {
                final QuestFile file = FTBQuests.PROXY.getQuestFile(world);
                if (file != null) {
                    final QuestObject object = ((TileQuestBarrier)tileEntity).getObject(file);
                    final QuestData data = file.getData(entity);
                    if (object != null && data != null && object.isComplete(data)) {
                        return;
                    }
                }
            }
        }
        super.func_185477_a(state, world, pos, entityBox, (List)collidingBoxes, entity, isActualState);
    }
    
    @Nullable
    @Deprecated
    public RayTraceResult func_180636_a(final IBlockState state, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final EntityPlayer player = worldIn.func_190525_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 5.0, (Predicate)BlockQuestBarrier.PREDICATE);
        if (player == null) {
            return null;
        }
        return this.func_185503_a(pos, start, end, state.func_185900_c((IBlockAccess)worldIn, pos));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (player.func_184586_b(hand).func_77973_b() == FTBQuestsItems.BARRIER) {
            return false;
        }
        if (!world.field_72995_K && FTBQuests.canEdit(player)) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileQuestBarrier) {
                ((TileQuestBarrier)tileEntity).editConfig((EntityPlayerMP)player, true);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestBarrier) {
            ((TileQuestBarrier)tileEntity).readFromItem(stack);
        }
    }
    
    @Deprecated
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestBarrier && ((TileQuestBarrier)tileEntity).completed) {
            return state.func_177226_a((IProperty)BlockQuestBarrier.COMPLETED, (Comparable)true);
        }
        return state;
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        return world.func_180495_p(pos.func_177972_a(facing)).func_177230_c() != this && super.func_176225_a(state, world, pos, facing);
    }
    
    static {
        COMPLETED = PropertyBool.func_177716_a("completed");
        PREDICATE = (entity -> entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71075_bZ.field_75098_d);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import com.feed_the_beast.ftbquests.tile.TilePlayerDetector;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import com.feed_the_beast.ftbquests.tile.TileRedstoneDetector;
import com.feed_the_beast.ftbquests.tile.TileWithTeam;
import com.feed_the_beast.ftblib.lib.tile.TileBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.tile.IHasConfig;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockDetector extends Block
{
    public static final PropertyEnum<Variant> VARIANT;
    
    public BlockDetector() {
        super(Material.field_151573_f);
        this.func_149711_c(1.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockDetector.VARIANT, (Comparable)Variant.REDSTONE));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockDetector.VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Variant)state.func_177229_b((IProperty)BlockDetector.VARIANT)).ordinal();
    }
    
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDetector.VARIANT, (Comparable)Variant.VALUES[meta]);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return ((Variant)state.func_177229_b((IProperty)BlockDetector.VARIANT)).tileEntitySupplier.get();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Variant)state.func_177229_b((IProperty)BlockDetector.VARIANT)).ordinal();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (final Variant variant : Variant.VALUES) {
            items.add((Object)new ItemStack((Block)this, 1, variant.ordinal()));
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K && FTBQuests.canEdit(player)) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof IHasConfig) {
                ((IHasConfig)tileEntity).editConfig((EntityPlayerMP)player, true);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileBase) {
            ((TileBase)tileEntity).readFromItem(stack);
            if (tileEntity instanceof TileWithTeam) {
                ((TileWithTeam)tileEntity).setIDFromPlacer(placer);
            }
        }
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (state.func_177229_b((IProperty)BlockDetector.VARIANT) == Variant.REDSTONE) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileRedstoneDetector) {
                ((TileRedstoneDetector)tileEntity).checkRedstone();
            }
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        return state.func_177229_b((IProperty)BlockDetector.VARIANT) == Variant.REDSTONE;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (world == null || !ClientQuestFile.exists()) {
            return;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        final QuestObject object = (nbt == null) ? null : ClientQuestFile.INSTANCE.get(nbt.func_74762_e("object"));
        if (object != null) {
            tooltip.add(object.getYellowDisplayName());
        }
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)Variant.class);
    }
    
    public enum Variant implements IStringSerializable
    {
        REDSTONE("redstone", (Class<? extends TileBase>)TileRedstoneDetector.class, (Supplier<TileBase>)TileRedstoneDetector::new), 
        PLAYER("player", (Class<? extends TileBase>)TilePlayerDetector.class, (Supplier<TileBase>)TilePlayerDetector::new);
        
        public static final Variant[] VALUES;
        private final String name;
        public final Class<? extends TileBase> clazz;
        private final Supplier<TileBase> tileEntitySupplier;
        
        private Variant(final String n, final Class<? extends TileBase> c, final Supplier<TileBase> t) {
            this.name = n;
            this.clazz = c;
            this.tileEntitySupplier = t;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        static {
            VALUES = values();
        }
    }
}

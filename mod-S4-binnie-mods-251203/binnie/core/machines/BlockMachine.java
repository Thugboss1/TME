// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import binnie.core.machines.component.IRender;
import java.util.Random;
import net.minecraft.world.IBlockAccess;
import binnie.core.util.TileUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.google.common.base.Preconditions;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

class BlockMachine extends Block implements IBlockMachine, ITileEntityProvider
{
    public static final PropertyInteger MACHINE_TYPE;
    private final MachineGroup group;
    
    public BlockMachine(final MachineGroup group, final String blockName) {
        super(Material.field_151573_f);
        this.group = group;
        this.func_149711_c(1.5f);
        this.setRegistryName(blockName);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final MachinePackage pack : this.group.getPackages()) {
            if (pack.isActive()) {
                itemList.add((Object)new ItemStack((Block)this, 1, (int)pack.getMetadata()));
            }
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockMachine.MACHINE_TYPE);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockMachine.MACHINE_TYPE, (Comparable)meta);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockMachine.MACHINE_TYPE });
    }
    
    @Nullable
    private MachinePackage getPackage(final int meta) {
        return this.group.getPackage(meta);
    }
    
    public String getMachineName(final int meta) {
        final MachinePackage machinePackage = this.getPackage(meta);
        return (machinePackage == null) ? "Unnamed Machine" : machinePackage.getDisplayName();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, player, (List)tooltip, advanced);
        if (GuiScreen.func_146272_n()) {
            final MachinePackage machinePackage = this.getPackage(stack.func_77960_j());
            if (machinePackage != null) {
                tooltip.add(machinePackage.getInformation());
            }
        }
        else {
            tooltip.add(TextFormatting.ITALIC + "<" + I18N.localise("for.gui.tooltip.tmi") + '>');
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockMachine.MACHINE_TYPE);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        MachinePackage machinePackage = this.group.getPackage(meta);
        if (machinePackage == null) {
            machinePackage = this.group.getPackage(0);
            Preconditions.checkNotNull((Object)machinePackage, "Machine has no packages %s", (Object)this);
        }
        return machinePackage.createTileEntity();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        if (tileEntity != null) {
            if (!playerIn.func_70093_af() && FluidUtil.interactWithFluidHandler(playerIn, hand, worldIn, pos, facing)) {
                return true;
            }
            if (tileEntity instanceof TileEntityMachine) {
                final TileEntityMachine tileEntityMachine = (TileEntityMachine)tileEntity;
                final Machine machine = tileEntityMachine.getMachine();
                machine.onRightClick(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entityliving, final ItemStack stack) {
        super.func_180633_a(world, pos, state, entityliving, stack);
        if (world.field_72995_K) {
            return;
        }
        final IMachine machine = Machine.getMachine(world.func_175625_s(pos));
        if (machine == null) {
            return;
        }
        if (entityliving instanceof EntityPlayer) {
            machine.setOwner(((EntityPlayer)entityliving).func_146103_bH());
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntityMachine entity = TileUtil.getTile((IBlockAccess)world, pos, TileEntityMachine.class);
        if (entity != null) {
            entity.onBlockDestroy();
        }
        super.func_180663_b(world, pos, state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (world.func_175667_e(pos)) {
            final IMachine machine = Machine.getMachine(TileUtil.getTile((IBlockAccess)world, pos, TileEntity.class));
            if (machine != null) {
                for (final IRender.RandomDisplayTick renders : machine.getInterfaces(IRender.RandomDisplayTick.class)) {
                    renders.onRandomDisplayTick(world, pos, rand);
                }
            }
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!player.field_71075_bZ.field_75098_d) {
            return super.removedByPlayer(state, world, pos, player, willHarvest);
        }
        return world.func_175698_g(pos);
    }
    
    static {
        MACHINE_TYPE = PropertyInteger.func_177719_a("machine_type", 0, 15);
    }
}

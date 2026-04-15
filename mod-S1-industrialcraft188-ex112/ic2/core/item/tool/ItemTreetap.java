// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import ic2.core.audio.PositionSpec;
import ic2.core.IC2;
import ic2.core.item.type.MiscResourceType;
import net.minecraft.block.properties.IProperty;
import ic2.core.block.BlockRubWood;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import ic2.core.util.StackUtil;
import net.minecraft.item.ItemStack;
import java.util.List;
import ic2.core.ref.BlockName;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.ref.ItemName;
import ic2.api.item.IBoxable;
import ic2.core.item.ItemIC2;

public class ItemTreetap extends ItemIC2 implements IBoxable
{
    public ItemTreetap() {
        super(ItemName.treetap);
        this.func_77625_d(1);
        this.func_77656_e(16);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xOffset, final float yOffset, final float zOffset) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block != BlockName.rubber_wood.getInstance()) {
            return EnumActionResult.PASS;
        }
        if (attemptExtract(player, world, pos, side, state, null)) {
            if (!world.field_72995_K) {
                StackUtil.damage(player, hand, StackUtil.anyStack, 1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public static boolean attemptExtract(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final IBlockState state, final List<ItemStack> stacks) {
        assert state.func_177230_c() == BlockName.rubber_wood.getInstance();
        final BlockRubWood.RubberWoodState rwState = (BlockRubWood.RubberWoodState)state.func_177229_b((IProperty)BlockRubWood.stateProperty);
        if (rwState.isPlain() || rwState.facing != side) {
            return false;
        }
        if (rwState.wet) {
            if (!world.field_72995_K) {
                world.func_175656_a(pos, state.func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)rwState.getDry()));
                if (stacks != null) {
                    stacks.add(StackUtil.copyWithSize(ItemName.misc_resource.getItemStack(MiscResourceType.resin), world.field_73012_v.nextInt(3) + 1));
                }
                else {
                    ejectResin(world, pos, side, world.field_73012_v.nextInt(3) + 1);
                }
                if (player != null) {
                    IC2.achievements.issueAchievement(player, "acquireResin");
                }
            }
            if (world.field_72995_K && player != null) {
                IC2.audioManager.playOnce(player, PositionSpec.Hand, "Tools/Treetap.ogg", true, IC2.audioManager.getDefaultVolume());
            }
            return true;
        }
        if (!world.field_72995_K && world.field_73012_v.nextInt(5) == 0) {
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)BlockRubWood.RubberWoodState.plain_y));
        }
        if (world.field_73012_v.nextInt(5) == 0) {
            if (!world.field_72995_K) {
                ejectResin(world, pos, side, 1);
                if (stacks != null) {
                    stacks.add(ItemName.misc_resource.getItemStack(MiscResourceType.resin));
                }
                else {
                    ejectResin(world, pos, side, 1);
                }
            }
            if (world.field_72995_K && player != null) {
                IC2.audioManager.playOnce(player, PositionSpec.Hand, "Tools/Treetap.ogg", true, IC2.audioManager.getDefaultVolume());
            }
            return true;
        }
        return false;
    }
    
    private static void ejectResin(final World world, final BlockPos pos, final EnumFacing side, final int quantity) {
        final double ejectBias = 0.3;
        final double ejectX = pos.func_177958_n() + 0.5 + side.func_82601_c() * 0.3;
        final double ejectY = pos.func_177956_o() + 0.5 + side.func_96559_d() * 0.3;
        final double ejectZ = pos.func_177952_p() + 0.5 + side.func_82599_e() * 0.3;
        for (int i = 0; i < quantity; ++i) {
            final EntityItem entityitem = new EntityItem(world, ejectX, ejectY, ejectZ, ItemName.misc_resource.getItemStack(MiscResourceType.resin));
            entityitem.func_174869_p();
            world.func_72838_d((Entity)entityitem);
        }
    }
    
    @Override
    public boolean canBeStoredInToolbox(final ItemStack itemstack) {
        return true;
    }
}

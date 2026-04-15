// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import java.util.Iterator;
import com.rwtema.extrautils2.utils.helpers.WorldHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import java.util.HashSet;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.Vec3i;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemAxe;

public class ItemFireAxe extends ItemAxe implements IXUItem
{
    static final int MAX_DESTROY = 2048;
    static final Vec3i[] ORDERED_SIDES;
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite sprite;
    
    public ItemFireAxe() {
        super(ItemLawSword.material, 10.0f, -3.0f);
        this.func_77625_d(1);
        this.func_77656_e(0);
        this.func_77655_b("extrautils2:fireaxe");
        MinecraftForge.EVENT_BUS.register((Object)new ItemLawSword.OPAnvilHandler((Item)this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        Textures.register("fire_axe");
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addSprite(this.sprite);
    }
    
    @SideOnly(Side.CLIENT)
    public void postTextureRegister() {
        this.sprite = Textures.getSprite("fire_axe");
    }
    
    @SideOnly(Side.CLIENT)
    public boolean renderAsTool() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void clearCaches() {
        this.sprite = null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean allowOverride() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int getMaxMetadata() {
        return 0;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (state.func_185904_a() == Material.field_151584_j) {
            return this.field_77864_a;
        }
        return super.func_150893_a(stack, state);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, @Nonnull final EntityLivingBase attacker) {
        return super.func_77644_a(stack, target, attacker);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, BlockPos pos, final EntityPlayer player) {
        if (player == null || player.field_70170_p.field_72995_K) {
            return false;
        }
        final World world = player.field_70170_p;
        final IBlockState initState = world.func_180495_p(pos);
        if (!initState.func_177230_c().isWood((IBlockAccess)world, pos)) {
            return false;
        }
        final PositionPool positionPool = new PositionPool();
        BlockPos topPoint;
        pos = (topPoint = positionPool.intern(pos));
        final HashSet<BlockPos> checkedPositions = new HashSet<BlockPos>();
        final HashSet<BlockPos> toDestroy = new HashSet<BlockPos>();
        final LinkedList<BlockPos> toCheck = new LinkedList<BlockPos>();
        IBlockState blockState;
        do {
            checkedPositions.add(topPoint);
            for (final EnumFacing horizontalSide : EnumFacing.field_176754_o) {
                toCheck.add(positionPool.offset(topPoint, horizontalSide));
            }
            toDestroy.add(topPoint);
            topPoint = positionPool.offset(topPoint, EnumFacing.UP);
            blockState = world.func_180495_p(topPoint);
        } while (blockState.func_177230_c().isWood((IBlockAccess)world, topPoint));
        if (!blockState.func_177230_c().isLeaves(blockState, (IBlockAccess)world, topPoint)) {
            return false;
        }
        BlockPos nextPos;
        while (toDestroy.size() < 2048 && (nextPos = toCheck.poll()) != null) {
            for (final Vec3i orderedSide : ItemFireAxe.ORDERED_SIDES) {
                final BlockPos offsetPos = positionPool.add(nextPos, orderedSide);
                if (checkedPositions.add(offsetPos)) {
                    final IBlockState state = world.func_180495_p(offsetPos);
                    if (state.func_177230_c().isWood((IBlockAccess)world, offsetPos)) {
                        toDestroy.add(offsetPos);
                        toCheck.add(offsetPos);
                    }
                    else if (state.func_177230_c().isLeaves(state, (IBlockAccess)world, offsetPos)) {
                        world.func_180497_b(nextPos, blockState.func_177230_c(), world.field_73012_v.nextInt(40), 0);
                    }
                }
            }
        }
        for (final BlockPos blockPos : toDestroy) {
            if (!player.field_71075_bZ.field_75098_d) {
                final IBlockState state2 = world.func_180495_p(blockPos);
                state2.func_177230_c().func_180657_a(world, player, blockPos, state2, world.func_175625_s(blockPos), itemstack);
            }
            world.func_180501_a(blockPos, Blocks.field_150350_a.func_176223_P(), 3);
            WorldHelper.markBlockForUpdate(world, blockPos);
        }
        return false;
    }
    
    static {
        ORDERED_SIDES = new Vec3i[] { new Vec3i(0, 1, 0), new Vec3i(0, -1, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1), new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 1, 1), new Vec3i(0, 1, -1), new Vec3i(1, 1, 0), new Vec3i(-1, 1, 0), new Vec3i(0, 1, 1), new Vec3i(0, 1, -1), new Vec3i(1, 1, 0), new Vec3i(-1, 1, 0), new Vec3i(1, 0, 1), new Vec3i(1, 0, -1), new Vec3i(-1, 0, 1), new Vec3i(-1, 0, -1), new Vec3i(1, 1, 1), new Vec3i(1, 1, -1), new Vec3i(-1, 1, 1), new Vec3i(-1, 1, -1), new Vec3i(1, 0, 1), new Vec3i(1, 0, -1), new Vec3i(-1, 0, 1), new Vec3i(-1, 0, -1) };
    }
}

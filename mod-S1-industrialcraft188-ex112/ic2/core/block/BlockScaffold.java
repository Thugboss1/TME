// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.block.SoundType;
import ic2.core.block.type.IBlockSound;
import ic2.core.block.type.IExtBlockType;
import ic2.core.block.state.IIdProvider;
import ic2.api.recipe.Recipes;
import java.util.Set;
import java.util.Queue;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.init.Blocks;
import java.util.Random;
import ic2.core.IC2;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.init.Items;
import net.minecraft.block.properties.IProperty;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.util.Util;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import ic2.core.ref.BlockName;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import ic2.api.recipe.IRecipeInput;

public class BlockScaffold extends BlockMultiID<ScaffoldType>
{
    private static final IRecipeInput stickInput;
    private static final EnumFacing[] supportedFacings;
    private static final double border = 0.03125;
    private static final AxisAlignedBB aabb;
    
    public static BlockScaffold create() {
        return BlockMultiID.create(BlockScaffold.class, ScaffoldType.class, new Object[0]);
    }
    
    private BlockScaffold() {
        super(BlockName.scaffold, Material.field_151575_d);
        this.func_149675_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public Material func_149688_o(final IBlockState state) {
        final ScaffoldType type = this.getType(state);
        if (type == null) {
            return super.func_149688_o(state);
        }
        switch (type) {
            case wood:
            case reinforced_wood: {
                return Material.field_151575_d;
            }
            case iron:
            case reinforced_iron: {
                return Material.field_151573_f;
            }
            default: {
                throw new IllegalStateException("Invalid scaffold type: " + type);
            }
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return false;
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return true;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity rawEntity) {
        if (rawEntity instanceof EntityLivingBase) {
            final EntityLivingBase entity = (EntityLivingBase)rawEntity;
            entity.field_70143_R = 0.0f;
            final double limit = 0.15;
            entity.field_70159_w = Util.limit(entity.field_70159_w, -limit, limit);
            entity.field_70179_y = Util.limit(entity.field_70179_y, -limit, limit);
            if (entity.func_70093_af() && entity instanceof EntityPlayer) {
                if (entity.func_70090_H()) {
                    entity.field_70181_x = 0.02;
                }
                else {
                    entity.field_70181_x = 0.08;
                }
            }
            else if (entity.field_70123_F) {
                entity.field_70181_x = 0.2;
            }
            else {
                entity.field_70181_x = Math.max(entity.field_70181_x, -0.07);
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockScaffold.aabb;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return BlockScaffold.field_185505_j.func_186670_a(pos);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return side.func_176740_k() == EnumFacing.Axis.Y;
    }
    
    @Override
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (state.func_177230_c() != this) {
            return Collections.emptyList();
        }
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final ScaffoldType type = (ScaffoldType)state.func_177229_b((IProperty)this.typeProperty);
        switch (type) {
            case wood:
            case iron: {
                ret.add(this.getItemStack(type));
                break;
            }
            case reinforced_wood: {
                ret.add(this.getItemStack(ScaffoldType.wood));
                ret.add(new ItemStack(Items.field_151055_y, 2));
                break;
            }
            case reinforced_iron: {
                ret.add(this.getItemStack(ScaffoldType.iron));
                ret.add(BlockName.fence.getItemStack(BlockIC2Fence.IC2FenceType.iron));
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        return ret;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (StackUtil.isEmpty(stack)) {
            return false;
        }
        ScaffoldType type = this.getType(state);
        if (type == null) {
            return false;
        }
        final int stickCount = 2;
        final int fenceCount = 1;
        switch (type) {
            case wood: {
                if (!BlockScaffold.stickInput.matches(stack) || StackUtil.getSize(stack) < 2) {
                    return false;
                }
                break;
            }
            case iron: {
                if (!StackUtil.checkItemEquality(stack, BlockName.fence.getItemStack(BlockIC2Fence.IC2FenceType.iron)) || StackUtil.getSize(stack) < 1) {
                    return false;
                }
                break;
            }
            case reinforced_wood:
            case reinforced_iron: {
                return false;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        if (!this.isPillar(world, pos)) {
            return false;
        }
        switch (type) {
            case wood: {
                StackUtil.consumeOrError(player, hand, StackUtil.recipeInput(BlockScaffold.stickInput), 2);
                type = ScaffoldType.reinforced_wood;
                break;
            }
            case iron: {
                StackUtil.consumeOrError(player, hand, StackUtil.sameStack(BlockName.fence.getItemStack(BlockIC2Fence.IC2FenceType.iron)), 1);
                type = ScaffoldType.reinforced_iron;
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        world.func_175656_a(pos, state.func_177226_a((IProperty)this.typeProperty, (Comparable)type));
        return true;
    }
    
    public void func_180649_a(final World world, BlockPos pos, final EntityPlayer player) {
        final EnumHand hand = EnumHand.MAIN_HAND;
        final ItemStack stack = player.func_184586_b(hand);
        if (StackUtil.isEmpty(stack)) {
            return;
        }
        if (StackUtil.checkItemEquality(stack, Item.func_150898_a((Block)this))) {
            while (world.func_180495_p(pos).func_177230_c() == this) {
                pos = pos.func_177984_a();
            }
            if (this.func_176196_c(world, pos) && pos.func_177956_o() < IC2.getWorldHeight(world)) {
                final boolean isCreative = player.field_71075_bZ.field_75098_d;
                final ItemStack prev = isCreative ? StackUtil.copy(stack) : null;
                stack.func_179546_a(player, world, pos.func_177977_b(), hand, EnumFacing.UP, 0.5f, 1.0f, 0.5f);
                if (!isCreative) {
                    StackUtil.clearEmpty(player, hand);
                }
                else {
                    StackUtil.set(player, hand, prev);
                }
            }
        }
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return super.func_176196_c(world, pos) && this.hasSupport((IBlockAccess)world, pos, ScaffoldType.wood);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        this.checkSupport(world, pos);
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        if (random.nextInt(8) == 0) {
            this.checkSupport(world, pos);
        }
    }
    
    private boolean isPillar(final World world, BlockPos pos) {
        while (world.func_180495_p(pos).func_177230_c() == this) {
            pos = pos.func_177977_b();
        }
        return world.func_175677_d(pos, false);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final ScaffoldType type = this.getType(world, pos);
        if (type == null) {
            return 0;
        }
        switch (type) {
            case wood:
            case reinforced_wood: {
                return 8;
            }
            case iron:
            case reinforced_iron: {
                return 0;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final ScaffoldType type = this.getType(world, pos);
        if (type == null) {
            return 0;
        }
        switch (type) {
            case wood:
            case reinforced_wood: {
                return 20;
            }
            case iron:
            case reinforced_iron: {
                return 0;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    private boolean hasSupport(final IBlockAccess world, final BlockPos start, final ScaffoldType type) {
        return this.calculateSupport(world, start, type).get(start).strength >= 0;
    }
    
    private void checkSupport(final World world, final BlockPos start) {
        final IBlockState state = world.func_180495_p(start);
        if (state.func_177230_c() != this) {
            return;
        }
        final Map<BlockPos, Support> results = this.calculateSupport((IBlockAccess)world, start, (ScaffoldType)state.func_177229_b((IProperty)this.typeProperty));
        boolean droppedAny = false;
        for (final Support support : results.values()) {
            if (support.strength >= 0) {
                continue;
            }
            world.func_180501_a(support.pos, Blocks.field_150350_a.func_176223_P(), 2);
            this.func_176226_b(world, support.pos, this.func_176223_P().func_177226_a((IProperty)this.typeProperty, (Comparable)support.type), 0);
            droppedAny = true;
        }
        if (droppedAny) {
            for (final Support support : results.values()) {
                if (support.strength < 0) {
                    world.func_175722_b(support.pos, (Block)this, true);
                }
            }
        }
    }
    
    private Map<BlockPos, Support> calculateSupport(final IBlockAccess world, final BlockPos start, ScaffoldType type) {
        final Map<BlockPos, Support> results = new HashMap<BlockPos, Support>();
        final Queue<Support> queue = new ArrayDeque<Support>();
        final Set<BlockPos> groundSupports = new HashSet<BlockPos>();
        Support support = new Support(start, type, -1);
        results.put(start, support);
        queue.add(support);
        while ((support = queue.poll()) != null) {
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final BlockPos pos = support.pos.func_177972_a(dir);
                if (!results.containsKey(pos)) {
                    final IBlockState state = world.func_180495_p(pos);
                    final Block block = state.func_177230_c();
                    if (block == this) {
                        type = (ScaffoldType)state.func_177229_b((IProperty)this.typeProperty);
                        final Support cSupport = new Support(pos, type, -1);
                        results.put(pos, cSupport);
                        queue.add(cSupport);
                    }
                    else if (block.isNormalCube(state, world, pos)) {
                        groundSupports.add(pos);
                    }
                }
            }
        }
        for (final BlockPos groundPos : groundSupports) {
            BlockPos pos2 = groundPos.func_177984_a();
            int propagatedStrength = 0;
            while (true) {
                support = results.get(pos2);
                if (support == null) {
                    break;
                }
                int strength;
                if (support.type.strength >= propagatedStrength) {
                    strength = support.type.strength;
                    propagatedStrength = strength - 1;
                }
                else {
                    strength = propagatedStrength;
                    --propagatedStrength;
                }
                if (support.strength < strength) {
                    support.strength = strength;
                    for (final EnumFacing dir2 : EnumFacing.field_176754_o) {
                        final BlockPos nPos = pos2.func_177972_a(dir2);
                        final Support nSupport = results.get(nPos);
                        if (nSupport != null) {
                            if (nSupport.strength < strength) {
                                nSupport.strength = strength - 1;
                                queue.add(nSupport);
                            }
                        }
                    }
                }
                pos2 = pos2.func_177984_a();
            }
        }
        while ((support = queue.poll()) != null) {
            for (final EnumFacing dir : BlockScaffold.supportedFacings) {
                final BlockPos pos = support.pos.func_177972_a(dir);
                final Support nSupport2 = results.get(pos);
                if (nSupport2 != null) {
                    if (nSupport2.strength < support.strength) {
                        nSupport2.strength = support.strength - 1;
                        if (nSupport2.strength > 0) {
                            queue.add(nSupport2);
                        }
                    }
                }
            }
        }
        return results;
    }
    
    static {
        stickInput = Recipes.inputFactory.forOreDict("stickWood");
        supportedFacings = new EnumFacing[] { EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST };
        aabb = new AxisAlignedBB(0.03125, 0.0, 0.03125, 0.96875, 1.0, 0.96875);
    }
    
    private static class Support
    {
        final BlockPos pos;
        final ScaffoldType type;
        int strength;
        
        Support(final BlockPos pos, final ScaffoldType type, final int strength) {
            this.pos = pos;
            this.type = type;
            this.strength = strength;
        }
    }
    
    public enum ScaffoldType implements IIdProvider, IExtBlockType, IBlockSound
    {
        wood(2, 0.5f, 0.12f, SoundType.field_185848_a), 
        reinforced_wood(5, 0.6f, 0.24f, SoundType.field_185848_a), 
        iron(5, 0.8f, 6.0f, SoundType.field_185852_e), 
        reinforced_iron(12, 1.0f, 8.0f, SoundType.field_185852_e);
        
        public final int strength;
        private final float hardness;
        private final float explosionResistance;
        private final SoundType sound;
        
        private ScaffoldType(final int strength, final float hardness, final float explosionResistance, final SoundType sound) {
            if (strength < 1) {
                throw new IllegalArgumentException();
            }
            this.strength = strength;
            this.hardness = hardness;
            this.explosionResistance = explosionResistance;
            this.sound = sound;
        }
        
        @Override
        public String getName() {
            return this.name();
        }
        
        @Override
        public int getId() {
            return this.ordinal();
        }
        
        @Override
        public float getHardness() {
            return this.hardness;
        }
        
        @Override
        public float getExplosionResistance() {
            return this.explosionResistance;
        }
        
        @Override
        public SoundType getSound() {
            return this.sound;
        }
    }
}

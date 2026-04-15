// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import java.util.List;
import java.util.Collections;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileMunchdew extends SubTileGenerating
{
    private static final String TAG_COOLDOWN = "cooldown";
    private static final String TAG_ATE_ONCE = "ateOnce";
    private static final int RANGE = 8;
    private static final int RANGE_Y = 16;
    boolean ateOnce;
    int ticksWithoutEating;
    int cooldown;
    
    public SubTileMunchdew() {
        this.ateOnce = false;
        this.ticksWithoutEating = -1;
        this.cooldown = 0;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getWorld().field_72995_K) {
            return;
        }
        if (this.cooldown > 0) {
            --this.cooldown;
            this.ticksWithoutEating = 0;
            this.ateOnce = false;
            return;
        }
        final int manaPerLeaf = 160;
        if (this.getMaxMana() - this.mana >= manaPerLeaf && this.ticksExisted % 4 == 0) {
            final List<BlockPos> coords = new ArrayList<BlockPos>();
            final BlockPos pos = this.supertile.func_174877_v();
            for (final BlockPos pos_ : BlockPos.func_177980_a(pos.func_177982_a(-8, 0, -8), pos.func_177982_a(8, 16, 8))) {
                if (this.supertile.func_145831_w().func_180495_p(pos_).func_185904_a() == Material.field_151584_j) {
                    boolean exposed = false;
                    for (final EnumFacing dir : EnumFacing.field_82609_l) {
                        final IBlockState offState = this.supertile.func_145831_w().func_180495_p(pos_.func_177972_a(dir));
                        if (offState.func_177230_c().isAir(offState, (IBlockAccess)this.supertile.func_145831_w(), pos_.func_177972_a(dir))) {
                            exposed = true;
                            break;
                        }
                    }
                    if (!exposed) {
                        continue;
                    }
                    coords.add(pos_);
                }
            }
            if (!coords.isEmpty()) {
                Collections.shuffle(coords);
                final BlockPos breakCoords = coords.get(0);
                final IBlockState state = this.supertile.func_145831_w().func_180495_p(breakCoords);
                this.supertile.func_145831_w().func_175698_g(breakCoords);
                this.ticksWithoutEating = 0;
                this.ateOnce = true;
                if (ConfigHandler.blockBreakParticles) {
                    this.supertile.func_145831_w().func_175718_b(2001, breakCoords, Block.func_176210_f(state));
                }
                this.mana += manaPerLeaf;
            }
        }
        if (this.ateOnce) {
            ++this.ticksWithoutEating;
            if (this.ticksWithoutEating >= 5) {
                this.cooldown = 1600;
                this.sync();
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 8);
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("cooldown", this.cooldown);
        cmp.func_74757_a("ateOnce", this.ateOnce);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.cooldown = cmp.func_74762_e("cooldown");
        this.ateOnce = cmp.func_74767_n("ateOnce");
    }
    
    @Override
    public List<ItemStack> getDrops(final List<ItemStack> list) {
        final List<ItemStack> drops = super.getDrops(list);
        if (this.cooldown > 0) {
            ItemNBTHelper.setInt(drops.get(0), "cooldown", this.cooldown);
        }
        return drops;
    }
    
    @Override
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, entity, stack);
        this.cooldown = ItemNBTHelper.getInt(stack, "cooldown", 0);
    }
    
    @Override
    public int getColor() {
        return 7980079;
    }
    
    @Override
    public int getMaxMana() {
        return 10000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.munchdew;
    }
}

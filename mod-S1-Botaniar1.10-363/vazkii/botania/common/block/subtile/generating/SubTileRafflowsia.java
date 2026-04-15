// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.ISubTileContainer;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileRafflowsia extends SubTileGenerating
{
    private static final String TAG_LAST_FLOWER = "lastFlower";
    private static final String TAG_LAST_FLOWER_TIMES = "lastFlowerTimes";
    String lastFlower;
    int lastFlowerTimes;
    private static final int RANGE = 5;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        final int mana = 2100;
        if (this.getMaxMana() - this.mana >= mana && !this.supertile.func_145831_w().field_72995_K && this.ticksExisted % 40 == 0) {
            for (int i = 0; i < 11; ++i) {
                for (int j = 0; j < 11; ++j) {
                    for (int k = 0; k < 11; ++k) {
                        final BlockPos pos = this.supertile.func_174877_v().func_177982_a(i - 5, j - 5, k - 5);
                        final TileEntity tile = this.supertile.func_145831_w().func_175625_s(pos);
                        if (tile instanceof ISubTileContainer) {
                            final SubTileEntity stile = ((ISubTileContainer)tile).getSubTile();
                            final String name = stile.getUnlocalizedName();
                            if (!(stile instanceof SubTileRafflowsia)) {
                                final boolean last = name.equals(this.lastFlower);
                                if (last) {
                                    ++this.lastFlowerTimes;
                                }
                                else {
                                    this.lastFlower = name;
                                    this.lastFlowerTimes = 1;
                                }
                                final float mod = 1.0f / this.lastFlowerTimes;
                                this.getWorld().func_175655_b(pos, false);
                                this.mana += (int)(mana * mod);
                                this.sync();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74778_a("lastFlower", this.lastFlower);
        cmp.func_74768_a("lastFlowerTimes", this.lastFlowerTimes);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.lastFlower = cmp.func_74779_i("lastFlower");
        this.lastFlowerTimes = cmp.func_74762_e("lastFlowerTimes");
    }
    
    @Override
    public void populateDropStackNBTs(final List<ItemStack> drops) {
        super.populateDropStackNBTs(drops);
        final ItemStack stack = drops.get(0);
        ItemNBTHelper.setString(stack, "lastFlower", this.lastFlower);
        ItemNBTHelper.setInt(stack, "lastFlowerTimes", this.lastFlowerTimes);
    }
    
    @Override
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, entity, stack);
        this.lastFlower = ItemNBTHelper.getString(stack, "lastFlower", "");
        this.lastFlowerTimes = ItemNBTHelper.getInt(stack, "lastFlowerTimes", 0);
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public int getColor() {
        return 5254262;
    }
    
    @Override
    public int getMaxMana() {
        return 9000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.rafflowsia;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ic2.core.ref.BlockName;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import ic2.core.item.type.CropResItemType;
import net.minecraft.init.Items;
import ic2.core.util.LiquidUtil;
import ic2.api.util.FluidContainerOutputMode;
import net.minecraftforge.fluids.FluidRegistry;
import ic2.core.ref.ItemName;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.item.ItemBooze;

public class TileEntityBarrel extends TileEntityBlock
{
    private int type;
    private int boozeAmount;
    private int age;
    private boolean opened;
    private byte hopsCount;
    private byte wheatCount;
    private byte solidRatio;
    private byte hopsRatio;
    private byte timeRatio;
    
    public TileEntityBarrel() {
        this.type = 0;
        this.boozeAmount = 0;
        this.age = 0;
        this.hopsCount = 0;
        this.wheatCount = 0;
        this.solidRatio = 0;
        this.hopsRatio = 0;
        this.timeRatio = 0;
    }
    
    public TileEntityBarrel(final int value) {
        this.type = 0;
        this.boozeAmount = 0;
        this.age = 0;
        this.hopsCount = 0;
        this.wheatCount = 0;
        this.solidRatio = 0;
        this.hopsRatio = 0;
        this.timeRatio = 0;
        this.type = ItemBooze.getTypeOfValue(value);
        if (this.type > 0) {
            this.boozeAmount = ItemBooze.getAmountOfValue(value);
        }
        if (this.type == 1) {
            this.opened = true;
            this.hopsRatio = (byte)ItemBooze.getHopsRatioOfBeerValue(value);
            this.solidRatio = (byte)ItemBooze.getSolidRatioOfBeerValue(value);
            this.timeRatio = (byte)ItemBooze.getTimeRatioOfBeerValue(value);
        }
        if (this.type == 2) {
            this.opened = false;
            this.age = this.timeNedForRum(this.boozeAmount) * ItemBooze.getProgressOfRumValue(value) / 100;
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.type = nbt.func_74771_c("type");
        this.boozeAmount = nbt.func_74771_c("waterCount");
        this.age = nbt.func_74762_e("age");
        this.opened = nbt.func_74767_n("opened");
        if (this.type == 1) {
            if (!this.opened) {
                this.hopsCount = nbt.func_74771_c("hopsCount");
                this.wheatCount = nbt.func_74771_c("wheatCount");
            }
            this.solidRatio = nbt.func_74771_c("solidRatio");
            this.hopsRatio = nbt.func_74771_c("hopsRatio");
            this.timeRatio = nbt.func_74771_c("timeRatio");
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("type", (byte)this.type);
        nbt.func_74774_a("waterCount", (byte)this.boozeAmount);
        nbt.func_74768_a("age", this.age);
        nbt.func_74757_a("opened", this.opened);
        if (this.type == 1) {
            if (!this.opened) {
                nbt.func_74774_a("hopsCount", this.hopsCount);
                nbt.func_74774_a("wheatCount", this.wheatCount);
            }
            nbt.func_74774_a("solidRatio", this.solidRatio);
            nbt.func_74774_a("hopsRatio", this.hopsRatio);
            nbt.func_74774_a("timeRatio", this.timeRatio);
        }
        return nbt;
    }
    
    @Override
    protected void updateEntityServer() {
        super.updateEntityServer();
        if (!this.isEmpty() && !this.getActive()) {
            ++this.age;
            if (this.type == 1 && this.timeRatio < 5) {
                int x = this.timeRatio;
                if (x == 4) {
                    x += 2;
                }
                if (this.age >= 24000.0 * Math.pow(3.0, x)) {
                    this.age = 0;
                    ++this.timeRatio;
                }
            }
        }
    }
    
    public boolean isEmpty() {
        return this.type == 0 || this.boozeAmount <= 0;
    }
    
    @Override
    protected boolean onActivated(final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = StackUtil.get(player, hand);
        if (stack == null) {
            return false;
        }
        if (side.func_176740_k() != EnumFacing.Axis.Y && !this.getActive() && StackUtil.consume(player, hand, StackUtil.sameStack(ItemName.treetap.getItemStack()), 1)) {
            if (!this.func_145831_w().field_72995_K) {
                this.setActive(true);
            }
            if (this.getFacing() != side) {
                this.setFacing(side);
            }
            return true;
        }
        if (!this.opened) {
            if (this.type == 0 || this.type == 1) {
                final int minAmount = 1000;
                int space = (32 - this.boozeAmount) * 1000;
                if (player.func_70093_af()) {
                    space = Math.min(space, 1000);
                }
                FluidStack fs;
                if (space >= 1000 && (fs = LiquidUtil.drainContainer(player, hand, FluidRegistry.WATER, space, FluidContainerOutputMode.InPlacePreferred, true)) != null && fs.amount >= 1000) {
                    final int amount = fs.amount / 1000 * 1000;
                    fs = LiquidUtil.drainContainer(player, hand, FluidRegistry.WATER, amount, FluidContainerOutputMode.InPlacePreferred, true);
                    if (fs.amount != amount) {
                        return false;
                    }
                    LiquidUtil.drainContainer(player, hand, FluidRegistry.WATER, amount, FluidContainerOutputMode.InPlacePreferred, false);
                    this.type = 1;
                    this.boozeAmount += amount / 1000;
                    return true;
                }
                else if (stack.func_77973_b() == Items.field_151015_O) {
                    this.type = 1;
                    int amount = StackUtil.getSize(stack);
                    if (player.func_70093_af()) {
                        amount = 1;
                    }
                    if (amount > 64 - this.wheatCount) {
                        amount = 64 - this.wheatCount;
                    }
                    if (amount <= 0) {
                        return false;
                    }
                    this.wheatCount += (byte)amount;
                    StackUtil.consumeOrError(player, hand, amount);
                    this.alterComposition();
                    return true;
                }
                else if (StackUtil.checkItemEquality(stack, ItemName.crop_res.getItemStack(CropResItemType.hops))) {
                    this.type = 1;
                    int amount = StackUtil.getSize(stack);
                    if (player.func_70093_af()) {
                        amount = 1;
                    }
                    if (amount > 64 - this.hopsCount) {
                        amount = 64 - this.hopsCount;
                    }
                    if (amount <= 0) {
                        return false;
                    }
                    this.hopsCount += (byte)amount;
                    StackUtil.consumeOrError(player, hand, amount);
                    this.alterComposition();
                    return true;
                }
            }
            if ((this.type == 0 || this.type == 2) && stack.func_77973_b() == Items.field_151120_aE) {
                if (this.age > 600) {
                    return false;
                }
                this.type = 2;
                int amount2 = StackUtil.getSize(stack);
                if (player.func_70093_af()) {
                    amount2 = 1;
                }
                if (this.boozeAmount + amount2 > 32) {
                    amount2 = 32 - this.boozeAmount;
                }
                if (amount2 <= 0) {
                    return false;
                }
                this.boozeAmount += amount2;
                StackUtil.consumeOrError(player, hand, amount2);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void onClicked(final EntityPlayer player) {
        super.onClicked(player);
        final World world = this.func_145831_w();
        if (this.getActive()) {
            if (!world.field_72995_K) {
                StackUtil.dropAsEntity(world, this.field_174879_c, ItemName.treetap.getItemStack());
                this.setActive(false);
            }
            this.drainLiquid(1);
            return;
        }
        if (!world.field_72995_K) {
            StackUtil.dropAsEntity(world, this.field_174879_c, new ItemStack(ItemName.barrel.getInstance(), 1, this.calculateMetaValue()));
        }
        world.func_175656_a(this.field_174879_c, BlockName.scaffold.getBlockState(BlockScaffold.ScaffoldType.wood));
    }
    
    private void alterComposition() {
        if (this.timeRatio <= 0) {
            this.age = 0;
        }
        else if (this.timeRatio == 1) {
            final World world = this.func_145831_w();
            if (world.field_73012_v.nextBoolean()) {
                this.timeRatio = 0;
            }
            else if (world.field_73012_v.nextBoolean()) {
                this.timeRatio = 5;
            }
        }
        else if (this.timeRatio == 2) {
            if (this.func_145831_w().field_73012_v.nextBoolean()) {
                this.timeRatio = 5;
            }
        }
        else {
            this.timeRatio = 5;
        }
    }
    
    public boolean drainLiquid(final int amount) {
        if (this.isEmpty()) {
            return false;
        }
        if (amount > this.boozeAmount) {
            return false;
        }
        this.open();
        if (this.type == 2) {
            final int progress = this.age * 100 / this.timeNedForRum(this.boozeAmount);
            this.boozeAmount -= amount;
            this.age = progress / 100 * this.timeNedForRum(this.boozeAmount);
        }
        else {
            this.boozeAmount -= amount;
        }
        if (this.boozeAmount <= 0) {
            if (this.type == 1) {
                this.hopsCount = 0;
                this.wheatCount = 0;
                this.hopsRatio = 0;
                this.solidRatio = 0;
                this.timeRatio = 0;
            }
            this.type = 0;
            this.opened = false;
            this.boozeAmount = 0;
        }
        return true;
    }
    
    private void open() {
        if (this.opened) {
            return;
        }
        this.opened = true;
        if (this.type == 1) {
            float ratio;
            if (this.hopsCount <= 0) {
                ratio = 0.0f;
            }
            else {
                ratio = this.hopsCount / (float)this.wheatCount;
            }
            if (ratio <= 0.25f) {
                this.hopsRatio = 0;
            }
            else if (ratio <= 0.33333334f) {
                this.hopsRatio = 1;
            }
            else if (ratio <= 0.5f) {
                this.hopsRatio = 2;
            }
            else if (ratio < 2.0f) {
                this.hopsRatio = 3;
            }
            else {
                this.hopsRatio = (byte)Math.min(6.0, Math.floor(ratio) + 2.0);
                if (ratio >= 5.0f) {
                    this.timeRatio = 5;
                }
            }
            if (this.boozeAmount <= 0) {
                ratio = Float.POSITIVE_INFINITY;
            }
            else {
                ratio = (this.hopsCount + this.wheatCount) / (float)this.boozeAmount;
            }
            if (ratio <= 0.41666666f) {
                this.solidRatio = 0;
            }
            else if (ratio <= 0.5f) {
                this.solidRatio = 1;
            }
            else if (ratio < 1.0f) {
                this.solidRatio = 2;
            }
            else if (ratio == 1.0f) {
                this.solidRatio = 3;
            }
            else if (ratio < 2.0f) {
                this.solidRatio = 4;
            }
            else if (ratio < 2.4f) {
                this.solidRatio = 5;
            }
            else {
                this.solidRatio = 6;
                if (ratio >= 4.0f) {
                    this.timeRatio = 5;
                }
            }
        }
    }
    
    public int calculateMetaValue() {
        if (this.isEmpty()) {
            return 0;
        }
        if (this.type == 1) {
            this.open();
            int value = 0;
            value |= this.timeRatio;
            value <<= 3;
            value |= this.hopsRatio;
            value <<= 3;
            value |= this.solidRatio;
            value <<= 5;
            value |= this.boozeAmount - 1;
            value <<= 2;
            value |= this.type;
            return value;
        }
        if (this.type == 2) {
            this.open();
            int value = 0;
            int progress = this.age * 100 / this.timeNedForRum(this.boozeAmount);
            if (progress > 100) {
                progress = 100;
            }
            value |= progress;
            value <<= 5;
            value |= this.boozeAmount - 1;
            value <<= 2;
            value |= this.type;
            return value;
        }
        return 0;
    }
    
    public int timeNedForRum(final int amount) {
        return (int)(1200 * amount * Math.pow(0.95, amount - 1));
    }
    
    @Override
    protected ItemStack getPickBlock(final EntityPlayer player, final RayTraceResult target) {
        return BlockName.scaffold.getItemStack(BlockScaffold.ScaffoldType.wood);
    }
    
    @Override
    protected List<ItemStack> getAuxDrops(final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>(super.getAuxDrops(fortune));
        ret.add(ItemName.barrel.getItemStack());
        return ret;
    }
}

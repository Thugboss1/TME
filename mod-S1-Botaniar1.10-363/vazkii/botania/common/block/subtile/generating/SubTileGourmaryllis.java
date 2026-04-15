// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemFood;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileGourmaryllis extends SubTileGenerating
{
    private static final String TAG_COOLDOWN = "cooldown";
    private static final String TAG_DIGESTING_MANA = "digestingMana";
    private static final String TAG_LAST_FOOD = "lastFood";
    private static final String TAG_LAST_FOOD_COUNT = "lastFoodCount";
    private static final int RANGE = 1;
    private int cooldown;
    private int digestingMana;
    private ItemStack lastFood;
    private int lastFoodCount;
    
    public SubTileGourmaryllis() {
        this.cooldown = 0;
        this.digestingMana = 0;
        this.lastFood = ItemStack.field_190927_a;
        this.lastFoodCount = 0;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        if (this.cooldown > -1) {
            --this.cooldown;
        }
        if (this.digestingMana != 0) {
            final int munchInterval = 2 + 2 * this.lastFoodCount;
            if (this.cooldown == 0) {
                this.mana = Math.min(this.getMaxMana(), this.mana + this.digestingMana);
                this.digestingMana = 0;
                final float burpPitch = 1.0f - (this.lastFoodCount - 1) * 0.05f;
                this.getWorld().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), SoundEvents.field_187739_dZ, SoundCategory.BLOCKS, 1.0f, burpPitch);
                this.sync();
            }
            else if (this.cooldown % munchInterval == 0) {
                this.getWorld().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), SoundEvents.field_187537_bA, SoundCategory.BLOCKS, 0.5f, 1.0f);
                final Vec3d offset = this.getWorld().func_180495_p(this.getPos()).func_191059_e((IBlockAccess)this.getWorld(), this.getPos()).func_72441_c(0.4, 0.6, 0.4);
                ((WorldServer)this.supertile.func_145831_w()).func_175739_a(EnumParticleTypes.ITEM_CRACK, this.supertile.func_174877_v().func_177958_n() + offset.field_72450_a, this.supertile.func_174877_v().func_177956_o() + offset.field_72448_b, this.supertile.func_174877_v().func_177952_p() + offset.field_72449_c, 10, 0.1, 0.1, 0.1, 0.03, new int[] { Item.func_150891_b(this.lastFood.func_77973_b()), this.lastFood.func_77952_i() });
            }
        }
        final int slowdown = this.getSlowdownFactor();
        final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)));
        for (final EntityItem item : items) {
            final ItemStack stack = item.func_92059_d();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFood && !item.field_70128_L && item.field_70292_b >= slowdown) {
                if (this.cooldown <= 0) {
                    if (ItemHandlerHelper.canItemStacksStack(this.lastFood, stack)) {
                        ++this.lastFoodCount;
                    }
                    else {
                        (this.lastFood = stack.func_77946_l()).func_190920_e(1);
                        this.lastFoodCount = 1;
                    }
                    final int val = Math.min(12, ((ItemFood)stack.func_77973_b()).func_150905_g(stack));
                    this.digestingMana = val * val * 70;
                    this.digestingMana *= (int)(1.0f / this.lastFoodCount);
                    this.cooldown = val * 10;
                    item.func_184185_a(SoundEvents.field_187537_bA, 0.2f, 0.6f);
                    this.sync();
                    ((WorldServer)this.supertile.func_145831_w()).func_180505_a(EnumParticleTypes.ITEM_CRACK, false, item.field_70165_t, item.field_70163_u, item.field_70161_v, 20, 0.1, 0.1, 0.1, 0.05, new int[] { Item.func_150891_b(stack.func_77973_b()), stack.func_77952_i() });
                }
                item.func_70106_y();
            }
        }
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("cooldown", this.cooldown);
        cmp.func_74768_a("digestingMana", this.digestingMana);
        cmp.func_74782_a("lastFood", (NBTBase)this.lastFood.func_77955_b(new NBTTagCompound()));
        cmp.func_74768_a("lastFoodCount", this.lastFoodCount);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.cooldown = cmp.func_74762_e("cooldown");
        this.digestingMana = cmp.func_74762_e("digestingMana");
        this.lastFood = new ItemStack(cmp.func_74775_l("lastFood"));
        this.lastFoodCount = cmp.func_74762_e("lastFoodCount");
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    @Override
    public int getMaxMana() {
        return 9000;
    }
    
    @Override
    public int getColor() {
        return 13882884;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.gourmaryllis;
    }
}

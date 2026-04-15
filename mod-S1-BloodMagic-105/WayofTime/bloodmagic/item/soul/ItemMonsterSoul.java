// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soul;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.soul.IDemonWill;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemMonsterSoul extends Variant<WillType> implements IDemonWill
{
    public ItemMonsterSoul() {
        super(WillType.class, "monster_soul");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.add(TextHelper.localize("tooltip.bloodmagic.will", this.getWill(this.getType(stack), stack)));
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    @Override
    public EnumDemonWillType getType(final ItemStack stack) {
        return EnumDemonWillType.values()[stack.func_77952_i() % 5];
    }
    
    @Override
    public double getWill(final EnumDemonWillType type, final ItemStack soulStack) {
        if (type != this.getType(soulStack)) {
            return 0.0;
        }
        NBTHelper.checkNBT(soulStack);
        final NBTTagCompound tag = soulStack.func_77978_p();
        return tag.func_74769_h("souls");
    }
    
    @Override
    public void setWill(final EnumDemonWillType type, final ItemStack soulStack, final double souls) {
        NBTHelper.checkNBT(soulStack);
        final NBTTagCompound tag = soulStack.func_77978_p();
        soulStack.func_77964_b(type.ordinal());
        tag.func_74780_a("souls", souls);
    }
    
    @Override
    public double drainWill(final EnumDemonWillType type, final ItemStack soulStack, final double drainAmount) {
        final double souls = this.getWill(type, soulStack);
        final double soulsDrained = Math.min(drainAmount, souls);
        this.setWill(type, soulStack, souls - soulsDrained);
        return soulsDrained;
    }
    
    @Override
    public ItemStack createWill(final int meta, final double number) {
        final ItemStack soulStack = new ItemStack((Item)this, 1, meta % 5);
        this.setWill(this.getType(soulStack), soulStack, number);
        return soulStack;
    }
    
    @Override
    public double getWill(final ItemStack willStack) {
        return this.getWill(EnumDemonWillType.DEFAULT, willStack);
    }
    
    @Override
    public void setWill(final ItemStack willStack, final double will) {
        this.setWill(EnumDemonWillType.DEFAULT, willStack, will);
    }
    
    @Override
    public double drainWill(final ItemStack willStack, final double drainAmount) {
        return this.drainWill(EnumDemonWillType.DEFAULT, willStack, drainAmount);
    }
    
    public enum WillType implements ISubItem
    {
        RAW, 
        CORROSIVE, 
        DESTRUCTIVE, 
        VENGEFUL, 
        STEADFAST;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.MONSTER_SOUL, count, this.ordinal());
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import ic2.core.init.Localization;
import ic2.api.crops.CropCard;
import ic2.api.crops.Crops;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.crop.TileEntityCrop;
import ic2.core.util.Util;
import ic2.core.ref.ItemName;
import ic2.api.crops.ICropSeed;

public class ItemCropSeed extends ItemIC2 implements ICropSeed
{
    public ItemCropSeed() {
        super(ItemName.crop_seed_bag);
        this.func_77625_d(1);
        if (!Util.inDev() || !TileEntityCrop.debug) {
            this.func_77637_a((CreativeTabs)null);
        }
    }
    
    @Override
    public String func_77667_c(final ItemStack itemstack) {
        if (itemstack == null) {
            return "ic2.crop.unknown";
        }
        final CropCard cropCard = Crops.instance.getCropCard(itemstack);
        final int level = this.getScannedFromStack(itemstack);
        if (level == 0) {
            return "ic2.crop.unknown";
        }
        if (level < 0 || cropCard == null) {
            return "ic2.crop.invalid";
        }
        return cropCard.getUnlocalizedName();
    }
    
    @Override
    public String func_77653_i(final ItemStack stack) {
        final CropCard crop = Crops.instance.getCropCard(stack);
        return Localization.translate((crop == null) ? "ic2.crop.seeds" : crop.getSeedType(), super.func_77653_i(stack));
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> info, final ITooltipFlag debugTooltips) {
        if (this.getScannedFromStack(stack) >= 4) {
            info.add("§2Gr§7 " + this.getGrowthFromStack(stack));
            info.add("§6Ga§7 " + this.getGainFromStack(stack));
            info.add("§3Re§7 " + this.getResistanceFromStack(stack));
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float a, final float b, final float c) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityCrop) {
            final TileEntityCrop crop = (TileEntityCrop)te;
            final ItemStack stack = StackUtil.get(player, hand);
            if (crop.tryPlantIn(Crops.instance.getCropCard(stack), 1, this.getGrowthFromStack(stack), this.getGainFromStack(stack), this.getResistanceFromStack(stack), this.getScannedFromStack(stack))) {
                if (!player.field_71075_bZ.field_75098_d) {
                    player.field_71071_by.field_70462_a.set(player.field_71071_by.field_70461_c, (Object)StackUtil.emptyStack);
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public void func_150895_a(final CreativeTabs tabs, final NonNullList<ItemStack> items) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        for (final CropCard crop : Crops.instance.getCrops()) {
            items.add((Object)generateItemStackFromValues(crop, 1, 1, 1, 4));
        }
    }
    
    public static ItemStack generateItemStackFromValues(final CropCard crop, final int statGrowth, final int statGain, final int statResistance, final int scan) {
        final ItemStack stack = ItemName.crop_seed_bag.getItemStack();
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("owner", crop.getOwner());
        tag.func_74778_a("id", crop.getId());
        tag.func_74774_a("growth", (byte)statGrowth);
        tag.func_74774_a("gain", (byte)statGain);
        tag.func_74774_a("resistance", (byte)statResistance);
        tag.func_74774_a("scan", (byte)scan);
        stack.func_77982_d(tag);
        return stack;
    }
    
    @Override
    public CropCard getCropFromStack(final ItemStack is) {
        final NBTTagCompound nbt = is.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("owner", 8) || !nbt.func_150297_b("id", 8)) {
            return null;
        }
        final String owner = nbt.func_74779_i("owner");
        final String id = nbt.func_74779_i("id");
        return Crops.instance.getCropCard(owner, id);
    }
    
    @Override
    public void setCropFromStack(final ItemStack is, final CropCard crop) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74778_a("owner", crop.getOwner());
        is.func_77978_p().func_74778_a("id", crop.getId());
    }
    
    @Override
    public int getGrowthFromStack(final ItemStack is) {
        if (is.func_77978_p() == null) {
            return -1;
        }
        return is.func_77978_p().func_74771_c("growth");
    }
    
    @Override
    public void setGrowthFromStack(final ItemStack is, final int value) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74774_a("growth", (byte)value);
    }
    
    @Override
    public int getGainFromStack(final ItemStack is) {
        if (is.func_77978_p() == null) {
            return -1;
        }
        return is.func_77978_p().func_74771_c("gain");
    }
    
    @Override
    public void setGainFromStack(final ItemStack is, final int value) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74774_a("gain", (byte)value);
    }
    
    @Override
    public int getResistanceFromStack(final ItemStack is) {
        if (is.func_77978_p() == null) {
            return -1;
        }
        return is.func_77978_p().func_74771_c("resistance");
    }
    
    @Override
    public void setResistanceFromStack(final ItemStack is, final int value) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74774_a("resistance", (byte)value);
    }
    
    @Override
    public int getScannedFromStack(final ItemStack is) {
        if (is.func_77978_p() == null) {
            return -1;
        }
        return is.func_77978_p().func_74771_c("scan");
    }
    
    @Override
    public void setScannedFromStack(final ItemStack is, final int value) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74774_a("scan", (byte)value);
    }
    
    @Override
    public void incrementScannedFromStack(final ItemStack is) {
        if (is.func_77978_p() == null) {
            return;
        }
        is.func_77978_p().func_74774_a("scan", (byte)(this.getScannedFromStack(is) + 1));
    }
}
